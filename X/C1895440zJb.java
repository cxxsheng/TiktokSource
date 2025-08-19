package X;

import com.bytedance.android.live.core.gl.primitive.Align;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zJb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1895440zJb {
    public static float[] LIZIZ(float f, float f2, boolean z, boolean z2) {
        if (f <= 0.0f || f2 <= 0.0f) {
            return null;
        }
        if (z) {
            if (z2) {
                float f3 = f * 1.0f;
                float f4 = 1.0f * f2;
                float f5 = f2 * 0.0f;
                float f6 = f * 0.0f;
                return new float[]{f3, f4, f3, f5, f6, f5, f6, f4};
            }
            float f7 = f * 0.0f;
            float f8 = f2 * 1.0f;
            float f9 = f2 * 0.0f;
            float f10 = f * 1.0f;
            return new float[]{f7, f8, f7, f9, f10, f9, f10, f8};
        }
        if (z2) {
            float f11 = f * 1.0f;
            float f12 = f2 * 0.0f;
            float f13 = f2 * 1.0f;
            float f14 = f * 0.0f;
            return new float[]{f11, f12, f11, f13, f14, f13, f14, f12};
        }
        float f15 = f * 0.0f;
        float f16 = 0.0f * f2;
        float f17 = f2 * 1.0f;
        float f18 = f * 1.0f;
        return new float[]{f15, f16, f15, f17, f18, f17, f18, f16};
    }

    public static float[] LIZ(boolean z, boolean z2) {
        if (!z) {
            return null;
        }
        if (z2) {
            return new float[]{0.0f, 1.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 1.0f, 0.0f};
        }
        return new float[]{0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 1.0f};
    }

    public static float[] LIZJ(float f, float f2, boolean z, Align align) {
        Intrinsics.checkNotNullParameter(align, "align");
        if (z) {
            return new float[]{-align.getLeftMargin(f), align.getTopMargin(f2), 0.0f, -align.getLeftMargin(f), -align.getBottomMargin(f2), 0.0f, align.getRightMargin(f), -align.getBottomMargin(f2), 0.0f, align.getRightMargin(f), align.getTopMargin(f2), 0.0f};
        }
        return new float[]{-align.getLeftMargin(f), 0.0f, align.getTopMargin(f2), -align.getLeftMargin(f), 0.0f, -align.getBottomMargin(f2), align.getRightMargin(f), 0.0f, -align.getBottomMargin(f2), align.getRightMargin(f), 0.0f, align.getTopMargin(f2)};
    }
}
