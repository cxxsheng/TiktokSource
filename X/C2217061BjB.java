package X;

import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.drawable.GradientDrawable;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.1BjB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2217061BjB {
    public float LJIIL;
    public float LJIILIIL;
    public final ColorMatrixColorFilter LJIILJJIL;
    public final Matrix LJIILL;
    public boolean LJIIZILJ;
    public float LJIJ;
    public GradientDrawable LJIJJLI;
    public GradientDrawable LJIL;
    public GradientDrawable LJJ;
    public GradientDrawable LJJI;
    public GradientDrawable LJJIFFI;
    public GradientDrawable LJJII;
    public GradientDrawable LJJIII;
    public GradientDrawable LJJIIJ;
    public Integer LJJIIJZLJL;
    public float LJJIIZ;
    public float LJJIIZI;
    public float LJJIJ;
    public float LJJIJIIJI;
    public boolean LJJIJIIJIL;
    public final Paint LJJIJIL;
    public float LIZ = 1.0f;
    public float LIZIZ = 1.0f;
    public final PointF LIZJ = new PointF();
    public final PointF LIZLLL = new PointF();
    public final PointF LJ = new PointF();
    public PointF LJFF = new PointF();
    public final PointF LJI = new PointF();
    public final PointF LJII = new PointF();
    public final PointF LJIIIIZZ = new PointF();
    public PointF LJIIIZ = new PointF();
    public float LJIIJ = 1.0f;
    public float LJIIJJI = 1.0f;
    public final float[] LJIILLIIL = {0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f};
    public final int LJIJI = 16;
    public final int LJIJJ = 3;

    public final float LIZIZ() {
        return RangesKt___RangesKt.coerceAtMost(this.LJIILIIL, this.LIZ) / this.LJIJJ;
    }

    public final void LJ(boolean z) {
        this.LJJIJIIJIL = z;
        if (z) {
            float f = this.LIZ;
            float f2 = f / 2;
            float f3 = this.LJJIIZ;
            if (f2 > f3) {
                LIZ(f - f3, this.LJJIIZI);
                return;
            }
            return;
        }
        float f4 = this.LJJIIZ;
        float f5 = this.LIZ;
        if (f4 > f5 / 2) {
            LIZ(f4, this.LIZIZ);
        } else {
            LIZ(f5 - f4, this.LIZIZ);
        }
    }

    public C2217061BjB(int i) {
        Paint paint = new Paint();
        this.LJJIJIL = paint;
        paint.setStyle(Paint.Style.FILL);
        ColorMatrix colorMatrix = new ColorMatrix();
        colorMatrix.set(new float[]{1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f});
        this.LJIILJJIL = new ColorMatrixColorFilter(colorMatrix);
        this.LJIILL = new Matrix();
        this.LJJIJ = 0.01f;
        this.LJJIJIIJI = 0.01f;
        int[] iArr = {0, i};
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.RIGHT_LEFT, iArr);
        this.LJJI = gradientDrawable;
        gradientDrawable.setGradientType(0);
        GradientDrawable gradientDrawable2 = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, iArr);
        this.LJJ = gradientDrawable2;
        gradientDrawable2.setGradientType(0);
        GradientDrawable gradientDrawable3 = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, iArr);
        this.LJIL = gradientDrawable3;
        gradientDrawable3.setGradientType(0);
        GradientDrawable gradientDrawable4 = new GradientDrawable(GradientDrawable.Orientation.RIGHT_LEFT, iArr);
        this.LJIJJLI = gradientDrawable4;
        gradientDrawable4.setGradientType(0);
        GradientDrawable gradientDrawable5 = new GradientDrawable(GradientDrawable.Orientation.RIGHT_LEFT, iArr);
        this.LJJIII = gradientDrawable5;
        gradientDrawable5.setGradientType(0);
        GradientDrawable gradientDrawable6 = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, iArr);
        this.LJJIIJ = gradientDrawable6;
        gradientDrawable6.setGradientType(0);
        GradientDrawable gradientDrawable7 = new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, iArr);
        this.LJJII = gradientDrawable7;
        gradientDrawable7.setGradientType(0);
        GradientDrawable gradientDrawable8 = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, iArr);
        this.LJJIFFI = gradientDrawable8;
        gradientDrawable8.setGradientType(0);
    }

    public final void LIZ(float f, float f2) {
        boolean z;
        float f3 = this.LIZ;
        float f4 = 2;
        if (f <= f3 / f4) {
            this.LJIIJ = 0.0f;
        } else {
            this.LJIIJ = f3;
        }
        float f5 = this.LIZIZ;
        if (f2 <= f5 / f4) {
            this.LJIIJJI = 0.0f;
        } else {
            this.LJIIJJI = f5;
        }
        float f6 = this.LJIIJ;
        if ((f6 == 0.0f && this.LJIIJJI == f5) || (f6 == f3 && this.LJIIJJI == 0.0f)) {
            z = true;
        } else {
            z = false;
        }
        this.LJIIZILJ = z;
    }

    public final void LIZLLL(float f, float f2) {
        this.LJJIJ = f;
        this.LJJIJIIJI = f2;
        float f3 = this.LJJIIZI;
        float f4 = this.LIZIZ;
        float f5 = 3;
        if ((f3 > f4 / f5 && f3 < (2 * f4) / f5) || !this.LJJIJIIJIL) {
            this.LJJIJIIJI = f4;
        }
        if (f3 > f4 / f5 && f3 <= f4 / 2 && this.LJJIJIIJIL) {
            this.LJJIJIIJI = 1.0f;
        }
    }

    public static PointF LIZJ(PointF pointF, PointF pointF2, PointF pointF3, PointF pointF4) {
        PointF pointF5 = new PointF();
        float f = pointF2.y;
        float f2 = pointF.y;
        float f3 = pointF2.x;
        float f4 = pointF.x;
        float f5 = (f - f2) / (f3 - f4);
        float f6 = ((f * f4) - (f2 * f3)) / (f4 - f3);
        float f7 = pointF4.y;
        float f8 = pointF3.y;
        float f9 = pointF4.x;
        float f10 = pointF3.x;
        float f11 = ((((f7 * f10) - (f8 * f9)) / (f10 - f9)) - f6) / (f5 - ((f7 - f8) / (f9 - f10)));
        pointF5.x = f11;
        pointF5.y = (f5 * f11) + f6;
        return pointF5;
    }
}
