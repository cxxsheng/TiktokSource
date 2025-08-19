package X;

import android.app.NotificationChannel;

/* renamed from: X.1BpL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public class C2220881BpL {
    public static String LIZ(NotificationChannel notificationChannel) {
        return notificationChannel.getConversationId();
    }

    public static String LIZIZ(NotificationChannel notificationChannel) {
        return notificationChannel.getParentChannelId();
    }

    public static boolean LIZJ(NotificationChannel notificationChannel) {
        return notificationChannel.isImportantConversation();
    }

    public static void LIZLLL(NotificationChannel notificationChannel, String str, String str2) {
        notificationChannel.setConversationId(str, str2);
    }
}
