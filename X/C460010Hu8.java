package X;

import android.app.Notification;
import android.graphics.Bitmap;

/* renamed from: X.0Hu8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public class C460010Hu8 {
    public static Notification.BigPictureStyle LIZIZ(Notification.Builder builder) {
        return new Notification.BigPictureStyle(builder);
    }

    public static void LIZLLL(Notification.BigPictureStyle bigPictureStyle, Bitmap bitmap) {
        bigPictureStyle.bigLargeIcon(bitmap);
    }

    public static void LJ(Notification.BigPictureStyle bigPictureStyle, CharSequence charSequence) {
        bigPictureStyle.setSummaryText(charSequence);
    }

    public static Notification.BigPictureStyle LIZ(Notification.BigPictureStyle bigPictureStyle, Bitmap bitmap) {
        return bigPictureStyle.bigPicture(bitmap);
    }

    public static Notification.BigPictureStyle LIZJ(Notification.BigPictureStyle bigPictureStyle, CharSequence charSequence) {
        return bigPictureStyle.setBigContentTitle(charSequence);
    }
}
