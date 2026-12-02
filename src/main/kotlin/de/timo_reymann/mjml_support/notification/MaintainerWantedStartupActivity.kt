package de.timo_reymann.mjml_support.notification

import com.intellij.ide.BrowserUtil
import com.intellij.ide.util.PropertiesComponent
import com.intellij.notification.NotificationAction
import com.intellij.notification.NotificationGroupManager
import com.intellij.notification.NotificationType
import com.intellij.openapi.project.DumbAware
import com.intellij.openapi.project.Project
import com.intellij.openapi.startup.StartupActivity
import de.timo_reymann.mjml_support.bundle.MjmlBundle

/**
 * Shows a one-time notification that the plugin is looking for a new maintainer.
 */
class MaintainerWantedStartupActivity : StartupActivity, DumbAware {
    companion object {
        const val NOTIFICATION_GROUP_ID = "MJML Support Announcements"
        private const val SHOWN_KEY = "de.timo_reymann.mjml_support.maintainer_wanted_shown"
        private const val URL = "https://github.com/timo-reymann/intellij-mjml-support/issues/new"
    }

    override fun runActivity(project: Project) {
        val properties = PropertiesComponent.getInstance()
        if (properties.getBoolean(SHOWN_KEY)) {
            return
        }
        properties.setValue(SHOWN_KEY, true)

        NotificationGroupManager.getInstance()
            .getNotificationGroup(NOTIFICATION_GROUP_ID)
            .createNotification(
                MjmlBundle.message("notification.maintainer_wanted.title"),
                MjmlBundle.message("notification.maintainer_wanted.content"),
                NotificationType.INFORMATION
            )
            .addAction(NotificationAction.createSimpleExpiring(MjmlBundle.message("notification.maintainer_wanted.action")) {
                BrowserUtil.browse(URL)
            })
            .notify(project)
    }
}
