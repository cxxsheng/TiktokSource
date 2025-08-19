package X;

import android.app.Notification;
import androidx.core.graphics.drawable.IconCompat;

/* renamed from: X.1Ise, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes50.dex */
public class C2401291Ise {
    public static C2401271Isc LIZ(Notification.BubbleMetadata bubbleMetadata) {
        if (bubbleMetadata == null || bubbleMetadata.getIntent() == null) {
            return null;
        }
        C2401261Isb c2401261Isb = new C2401261Isb(bubbleMetadata.getIntent(), IconCompat.createFromIcon(bubbleMetadata.getIcon()));
        c2401261Isb.LIZIZ(1, bubbleMetadata.getAutoExpandBubble());
        c2401261Isb.LJFF = bubbleMetadata.getDeleteIntent();
        c2401261Isb.LIZIZ(2, bubbleMetadata.isNotificationSuppressed());
        if (bubbleMetadata.getDesiredHeight() != 0) {
            c2401261Isb.LIZJ = Math.max(bubbleMetadata.getDesiredHeight(), 0);
            c2401261Isb.LIZLLL = 0;
        }
        if (bubbleMetadata.getDesiredHeightResId() != 0) {
            c2401261Isb.LIZLLL = bubbleMetadata.getDesiredHeightResId();
            c2401261Isb.LIZJ = 0;
        }
        return c2401261Isb.LIZ();
    }

    public static Notification.BubbleMetadata LIZIZ(C2401271Isc c2401271Isc) {
        boolean z;
        if (c2401271Isc == null || c2401271Isc.LIZ == null) {
            return null;
        }
        Notification.BubbleMetadata.Builder deleteIntent = new Notification.BubbleMetadata.Builder().setIcon(c2401271Isc.LIZJ.toIcon()).setIntent(c2401271Isc.LIZ).setDeleteIntent(c2401271Isc.LIZIZ);
        boolean z2 = true;
        if ((c2401271Isc.LJFF & 1) != 0) {
            z = true;
        } else {
            z = false;
        }
        Notification.BubbleMetadata.Builder autoExpandBubble = deleteIntent.setAutoExpandBubble(z);
        if ((c2401271Isc.LJFF & 2) == 0) {
            z2 = false;
        }
        Notification.BubbleMetadata.Builder suppressNotification = autoExpandBubble.setSuppressNotification(z2);
        int i = c2401271Isc.LIZLLL;
        if (i != 0) {
            suppressNotification.setDesiredHeight(i);
        }
        int i2 = c2401271Isc.LJ;
        if (i2 != 0) {
            suppressNotification.setDesiredHeightResId(i2);
        }
        return suppressNotification.build();
    }
}
