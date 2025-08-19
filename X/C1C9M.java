package X;

import android.app.Notification;
import android.content.LocusId;

/* renamed from: X.1C9M, reason: invalid class name */
/* loaded from: classes43.dex */
public class C1C9M {
    public static Notification.Builder LIZ(Notification.Builder builder, boolean z) {
        return builder.setAllowSystemGeneratedContextualActions(z);
    }

    public static Notification.Builder LIZIZ(Notification.Builder builder, Notification.BubbleMetadata bubbleMetadata) {
        return builder.setBubbleMetadata(bubbleMetadata);
    }

    public static Notification.Action.Builder LIZJ(Notification.Action.Builder builder, boolean z) {
        return builder.setContextual(z);
    }

    public static Notification.Builder LIZLLL(Notification.Builder builder, Object obj) {
        return builder.setLocusId((LocusId) obj);
    }
}
