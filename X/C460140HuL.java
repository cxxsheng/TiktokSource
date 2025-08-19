package X;

import android.app.Notification;

/* renamed from: X.0HuL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public class C460140HuL {
    public static Notification.InboxStyle LIZIZ(Notification.Builder builder) {
        return new Notification.InboxStyle(builder);
    }

    public static Notification.InboxStyle LIZ(Notification.InboxStyle inboxStyle, CharSequence charSequence) {
        return inboxStyle.addLine(charSequence);
    }

    public static Notification.InboxStyle LIZJ(Notification.InboxStyle inboxStyle, CharSequence charSequence) {
        return inboxStyle.setBigContentTitle(charSequence);
    }

    public static Notification.InboxStyle LIZLLL(Notification.InboxStyle inboxStyle, CharSequence charSequence) {
        return inboxStyle.setSummaryText(charSequence);
    }
}
