package X;

import android.app.Notification;
import android.content.Context;
import android.widget.RemoteViews;

/* renamed from: X.0HuA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public class C460030HuA {
    public static RemoteViews LIZ(Notification.Builder builder) {
        return builder.createHeadsUpContentView();
    }

    public static RemoteViews LIZIZ(Notification.Builder builder) {
        return builder.createContentView();
    }

    public static RemoteViews LIZJ(Notification.Builder builder) {
        return builder.createHeadsUpContentView();
    }

    public static Notification.Builder LIZLLL(Context context, Notification notification) {
        return Notification.Builder.recoverBuilder(context, notification);
    }
}
