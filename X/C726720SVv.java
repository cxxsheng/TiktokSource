package X;

import android.graphics.Point;
import com.ss.ugc.android.editor.track.fuctiontrack.TrackGroup;
import com.ss.ugc.android.editor.track.utils.OrientationManager;

/* renamed from: X.0SVv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C726720SVv {
    public static void LIZ() {
        Point pointLIZIZ = C0SW1.LIZIZ(C0SYK.LIZ());
        OrientationManager orientationManager = OrientationManager.LIZ;
        if (OrientationManager.LIZIZ == 2) {
            TrackGroup.R = pointLIZIZ.y / 2;
        } else {
            TrackGroup.R = pointLIZIZ.x / 2;
        }
    }
}
