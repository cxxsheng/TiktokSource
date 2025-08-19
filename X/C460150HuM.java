package X;

import android.app.Notification;

/* renamed from: X.0HuM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public class C460150HuM {
    public static Notification.BigTextStyle LIZIZ(Notification.Builder builder) {
        return new Notification.BigTextStyle(builder);
    }

    public static void LIZLLL(Notification.Style style, Notification.Builder builder) {
        style.setBuilder(builder);
    }

    public static Notification.BigTextStyle LIZ(Notification.BigTextStyle bigTextStyle, CharSequence charSequence) {
        return bigTextStyle.bigText(charSequence);
    }

    public static Notification.BigTextStyle LIZJ(Notification.BigTextStyle bigTextStyle, CharSequence charSequence) {
        return bigTextStyle.setBigContentTitle(charSequence);
    }
}
