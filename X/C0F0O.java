package X;

import androidx.compose.ui.graphics.colorspace.Rgb;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0F0O, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0F0O {
    public static long LIZ(float f, float f2, float f3) {
        int i = C0FBA.LJIIIIZZ;
        Rgb rgb = C1I2V.LIZJ;
        if (0.0f <= f && f <= 360.0f && 1 != 0 && 0.0f <= f2 && f2 <= 1.0f && 0.0f <= f3 && f3 <= 1.0f) {
            return C0FB9.LIZ(LIZIZ(f, f2, f3, 0), LIZIZ(f, f2, f3, 8), LIZIZ(f, f2, f3, 4), 1.0f, rgb);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HSL (");
        sb.append(f);
        sb.append(", ");
        sb.append(f2);
        sb.append(", ");
        sb.append(f3);
        sb.append(") must be in range (0..360, 0..1, 0..1)");
        String strRelease = StringBuilderCache.release(sb);
        strRelease.toString();
        throw new IllegalArgumentException(strRelease);
    }

    public static float LIZIZ(float f, float f2, float f3, int i) {
        float f4 = (i + (f / 30.0f)) % 12.0f;
        return f3 - ((f2 * Math.min(f3, 1.0f - f3)) * Math.max(-1.0f, Math.min(f4 - 3, Math.min(9 - f4, 1.0f))));
    }
}
