package X;

import android.graphics.Matrix;
import android.graphics.RectF;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.17FR, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17FR {
    public final RectF LIZ = new RectF();

    public static RectF LIZIZ(float f, float f2, RectF rectF) {
        float f3;
        float f4 = f2 * 1.0f;
        float fCoerceAtMost = RangesKt___RangesKt.coerceAtMost(f4, f * 1.0f);
        RectF rectF2 = new RectF(rectF);
        Matrix matrix = new Matrix();
        float f5 = fCoerceAtMost / f4;
        if (fCoerceAtMost >= f4) {
            f3 = 0.0f;
        } else {
            f3 = 1.0f - f5;
        }
        matrix.postScale(f5, 1.0f);
        matrix.postTranslate(f3, 0.0f);
        matrix.mapRect(rectF2);
        return rectF2;
    }

    public static RectF LIZ(float f, float f2, float f3, RectF rectF) {
        float f4 = f * 1.0f;
        float f5 = f3 * f4;
        float fCoerceAtMost = RangesKt___RangesKt.coerceAtMost(f5, f2 * 1.0f);
        RectF rectF2 = new RectF(rectF);
        Matrix matrix = new Matrix();
        float f6 = fCoerceAtMost / f5;
        matrix.postScale(f6, (f4 * 1.0f) / f4);
        matrix.postTranslate((1.0f - f6) / 2.0f, 0.0f);
        matrix.mapRect(rectF2);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("computeRule1Pos visibleRelativePos = ");
        sb.append(rectF2.left);
        sb.append(", ");
        sb.append(rectF2.top);
        sb.append(", ");
        sb.append(rectF2.right);
        sb.append(", ");
        sb.append(rectF2.bottom);
        C21223317um.LIZLLL("DefaultStream2VisibleAreaConvert", StringBuilderCache.release(sb));
        return rectF2;
    }
}
