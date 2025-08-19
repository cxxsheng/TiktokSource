package X;

import android.graphics.Bitmap;
import android.view.animation.Interpolator;
import com.ss.android.ugc.aweme.commerce.sdk.mall.homepage.animate.base.CubicBezierInterpolatorFactory;
import kotlin.internal.ProgressionUtilKt;

/* renamed from: X.1BUm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2209931BUm {
    public Bitmap LIZJ;
    public final int LIZ = 10;
    public final int LIZIZ = 10;
    public final float[] LIZLLL = new float[242];
    public final Interpolator LJ = CubicBezierInterpolatorFactory.Type.EASE_OUT.create();

    public final float[] LIZ(float f) {
        Bitmap bitmap = this.LIZJ;
        if (bitmap == null) {
            return this.LIZLLL;
        }
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        float f2 = width;
        int i = this.LIZ;
        float f3 = f2 / i;
        float f4 = ((1 - (0.7f * f)) * f2) / i;
        float f5 = f2 * f * 0.15f;
        float f6 = height / this.LIZIZ;
        int i2 = 0;
        int progressionLastElement = ProgressionUtilKt.getProgressionLastElement(0, this.LIZLLL.length - 1, 2);
        if (progressionLastElement >= 0) {
            while (true) {
                float f7 = (i2 / 2) / (this.LIZ + 1);
                float interpolation = this.LJ.getInterpolation(f7 / this.LIZIZ);
                float[] fArr = this.LIZLLL;
                fArr[i2] = (f5 * interpolation) + ((r10 % (r2 + 1)) * (((f4 - f3) * interpolation) + f3));
                fArr[i2 + 1] = f7 * f6;
                if (i2 == progressionLastElement) {
                    break;
                }
                i2 += 2;
            }
        }
        return this.LIZLLL;
    }
}
