package X;

import android.graphics.RectF;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.17FT, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17FT {
    public Float LIZ;
    public Float LIZIZ;

    public final RectF LIZIZ(float f) {
        float f2;
        Float f3 = this.LIZ;
        if (f3 != null) {
            float fFloatValue = f3.floatValue();
            Float f4 = this.LIZIZ;
            if (f4 != null) {
                float fFloatValue2 = f4.floatValue() * 1.0f;
                float fCoerceAtMost = RangesKt___RangesKt.coerceAtMost(f * fFloatValue2, fFloatValue);
                float f5 = fFloatValue2 * 1.0f;
                if (fCoerceAtMost >= fFloatValue) {
                    f2 = 0.0f;
                } else {
                    f2 = (fFloatValue - fCoerceAtMost) / 2.0f;
                }
                return new RectF(f2, 0.0f, fCoerceAtMost + f2, f5);
            }
        }
        return null;
    }

    public final RectF LIZ(float f, float f2, int i) {
        Float f3 = this.LIZ;
        if (f3 != null) {
            float fFloatValue = f3.floatValue();
            Float f4 = this.LIZIZ;
            if (f4 != null) {
                float fFloatValue2 = f4.floatValue() * f;
                float fCoerceAtMost = RangesKt___RangesKt.coerceAtMost(f2 * fFloatValue2, fFloatValue);
                float f5 = (fFloatValue - fCoerceAtMost) / 2.0f;
                float f6 = i;
                return new RectF(f5, f6, fCoerceAtMost + f5, (fFloatValue2 * 1.0f) + f6);
            }
        }
        return null;
    }
}
