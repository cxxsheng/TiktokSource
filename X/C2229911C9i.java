package X;

import android.app.Notification;

/* renamed from: X.1C9i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public class C2229911C9i {
    public static Notification.MessagingStyle LIZIZ(CharSequence charSequence) {
        return new Notification.MessagingStyle(charSequence);
    }

    public static Notification.MessagingStyle LIZ(Notification.MessagingStyle messagingStyle, Notification.MessagingStyle.Message message) {
        return messagingStyle.addMessage(message);
    }

    public static Notification.MessagingStyle LIZJ(Notification.MessagingStyle messagingStyle, CharSequence charSequence) {
        return messagingStyle.setConversationTitle(charSequence);
    }
}
