package X;

import android.util.TypedValue;
import com.GlobalProxyLancet;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0QTz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C675280QTz {
    public static final int LIZ = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));

    public static int LIZ() {
        if (!C2268221DjV.LIZ().LJJLIIIJLJLI().isZoomView()) {
            return LIZ;
        }
        float fViewZoomRatio = C2268221DjV.LIZ().LJJLIIIJLJLI().viewZoomRatio();
        if (fViewZoomRatio <= 0.0f) {
            return LIZ;
        }
        return (int) (LIZ / fViewZoomRatio);
    }
}
