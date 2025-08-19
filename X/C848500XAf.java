package X;

import com.bytedance.skity.graphics.Shader;
import com.bytedance.skity.graphics.TileMode;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XAf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C848500XAf {
    @JvmStatic
    public static Shader LIZ(float f, float f2, float f3, float f4, int[] colors, float[] fArr, TileMode tileMode) {
        Intrinsics.checkNotNullParameter(colors, "colors");
        Intrinsics.checkNotNullParameter(tileMode, "tileMode");
        if (colors.length >= 2) {
            if (fArr != null && fArr.length != colors.length) {
                throw new IllegalArgumentException("colors size must be equal to positions size");
            }
            return new Shader(Shader.nativeCreateLinearGradient(f, f2, f3, f4, colors, fArr, tileMode.ordinal()));
        }
        throw new IllegalArgumentException("colors size must be greater than 2");
    }
}
