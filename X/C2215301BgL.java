package X;

import android.app.NotificationChannel;
import android.app.NotificationChannelGroup;
import java.util.List;

/* renamed from: X.1BgL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public class C2215301BgL {
    public static List<NotificationChannel> LIZIZ(NotificationChannelGroup notificationChannelGroup) {
        return notificationChannelGroup.getChannels();
    }

    public static String LIZJ(NotificationChannel notificationChannel) {
        return notificationChannel.getGroup();
    }

    public static String LIZLLL(NotificationChannelGroup notificationChannelGroup) {
        return notificationChannelGroup.getId();
    }

    public static CharSequence LJ(NotificationChannelGroup notificationChannelGroup) {
        return notificationChannelGroup.getName();
    }

    public static NotificationChannelGroup LIZ(String str, CharSequence charSequence) {
        return new NotificationChannelGroup(str, charSequence);
    }
}
