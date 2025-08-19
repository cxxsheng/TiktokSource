package X;

import android.app.Notification;
import android.net.Uri;

/* renamed from: X.1C9l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public class C2229941C9l {
    public static Notification.MessagingStyle.Message LIZ(CharSequence charSequence, long j, CharSequence charSequence2) {
        return new Notification.MessagingStyle.Message(charSequence, j, charSequence2);
    }

    public static Notification.MessagingStyle.Message LIZIZ(Notification.MessagingStyle.Message message, String str, Uri uri) {
        return message.setData(str, uri);
    }
}
