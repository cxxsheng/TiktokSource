package X;

import android.app.Notification;

/* renamed from: X.1C9I, reason: invalid class name */
/* loaded from: classes43.dex */
public class C1C9I {
    public static Notification LIZ(Notification.Builder builder) {
        return builder.build();
    }

    public static Notification.Builder LIZIZ(Notification.Builder builder, int i) {
        return builder.setPriority(i);
    }

    public static Notification.Builder LIZJ(Notification.Builder builder, CharSequence charSequence) {
        return builder.setSubText(charSequence);
    }

    public static Notification.Builder LIZLLL(Notification.Builder builder, boolean z) {
        return builder.setUsesChronometer(z);
    }
}
