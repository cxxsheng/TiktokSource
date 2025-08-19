package X;

import android.app.NotificationManager;
import android.service.notification.StatusBarNotification;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* renamed from: X.1BfX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public class C2214801BfX {
    public static int LIZIZ(NotificationManager notificationManager) {
        return notificationManager.getCurrentInterruptionFilter();
    }

    public static List<StatusBarNotification> LIZ(NotificationManager notificationManager) {
        StatusBarNotification[] activeNotifications = notificationManager.getActiveNotifications();
        if (activeNotifications == null) {
            return new ArrayList();
        }
        return Arrays.asList(activeNotifications);
    }
}
