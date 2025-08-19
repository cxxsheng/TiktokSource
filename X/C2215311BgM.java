package X;

import android.app.NotificationChannel;
import android.app.NotificationManager;

/* renamed from: X.1BgM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public class C2215311BgM {
    public static String LIZIZ(NotificationChannel notificationChannel) {
        return notificationChannel.getParentChannelId();
    }

    public static NotificationChannel LIZ(NotificationManager notificationManager, String str, String str2) {
        return notificationManager.getNotificationChannel(str, str2);
    }
}
