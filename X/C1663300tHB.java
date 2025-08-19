package X;

import com.bytedance.android.horizon.base.model.HorizonScaleType;
import com.bytedance.lighten.core.ScaleType;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tHB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1663300tHB {
    public static final /* synthetic */ int LIZ = 0;

    public static ScaleType LIZ(int i, int i2, HorizonScaleType scaleType) {
        Intrinsics.checkNotNullParameter(scaleType, "scaleType");
        ScaleType scaleType2 = ScaleType.CENTER_CROP;
        if (i2 <= 0) {
            return scaleType2;
        }
        float f = (i * 1.0f) / (i2 * 1.0f);
        int i3 = C1663290tHA.LIZ[scaleType.ordinal()];
        if (i3 != 1) {
            if (i3 != 2) {
                if (i3 == 3) {
                    return ScaleType.FIT_CENTER;
                }
                throw new NoWhenBranchMatchedException();
            }
            return scaleType2;
        }
        if (f == 0.5625f) {
            return scaleType2;
        }
        return ScaleType.FIT_CENTER;
    }
}
