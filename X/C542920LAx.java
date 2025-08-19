package X;

import androidx.core.view.ViewCompat;
import com.ss.android.ugc.aweme.familiar.canvas.CanvasVideoData;
import com.ss.android.ugc.aweme.familiar.canvas.PhotoCanvasBackground;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LAx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C542920LAx {
    public static final boolean LIZ(CanvasVideoData canvasVideoData) {
        Intrinsics.checkNotNullParameter(canvasVideoData, "<this>");
        if (canvasVideoData.getBackground() != null) {
            PhotoCanvasBackground background = canvasVideoData.getBackground();
            Intrinsics.checkNotNull(background);
            Intrinsics.checkNotNullParameter(background, "<this>");
            PhotoCanvasBackground.Companion.getClass();
            if (!Intrinsics.areEqual(background, C0L96.LIZ(ViewCompat.MEASURED_STATE_MASK))) {
                return false;
            }
            return true;
        }
        return true;
    }
}
