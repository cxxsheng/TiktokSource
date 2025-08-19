package X;

import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.drawable.GradientDrawable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Bnv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2220001Bnv {
    public final boolean LIZ;
    public float LIZIZ;
    public float LIZJ;
    public final PointF LIZLLL;
    public final PointF LJ;
    public final PointF LJFF;
    public PointF LJI;
    public final PointF LJII;
    public final PointF LJIIIIZZ;
    public final PointF LJIIIZ;
    public PointF LJIIJ;
    public float LJIIJJI;
    public float LJIIL;
    public float LJIILIIL;
    public float LJIILJJIL;
    public float LJIILL;
    public final ColorMatrixColorFilter LJIILLIIL;
    public final Matrix LJIIZILJ;
    public final Matrix LJIJ;
    public final float[] LJIJI;
    public boolean LJIJJ;
    public float LJIJJLI;
    public final int LJIL;
    public final int LJJ;
    public GradientDrawable LJJI;
    public GradientDrawable LJJIFFI;
    public GradientDrawable LJJII;
    public GradientDrawable LJJIII;
    public GradientDrawable LJJIIJ;
    public GradientDrawable LJJIIJZLJL;
    public GradientDrawable LJJIIZ;
    public GradientDrawable LJJIIZI;
    public float LJJIJ;
    public float LJJIJIIJI;
    public float LJJIJIIJIL;
    public float LJJIJIL;
    public boolean LJJIJL;
    public final Paint LJJIJLIJ;

    /* JADX WARN: Removed duplicated region for block: B:9:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final float LIZLLL() {
        /*
            r3 = this;
            boolean r0 = r3.LIZ
            if (r0 == 0) goto L1b
            float r2 = r3.LJJIJIIJIL
            float r1 = r3.LIZIZ
            r0 = 2
            float r0 = (float) r0
            float r0 = r1 / r0
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r0 >= 0) goto L1b
            float r0 = r3.LJIILL
            float r1 = kotlin.ranges.RangesKt.coerceAtMost(r0, r1)
            int r0 = r3.LJJ
        L18:
            float r0 = (float) r0
            float r1 = r1 / r0
            return r1
        L1b:
            float r1 = r3.LJIILJJIL
            float r0 = r3.LIZIZ
            float r1 = kotlin.ranges.RangesKt.coerceAtMost(r1, r0)
            int r0 = r3.LJJ
            goto L18
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2220001Bnv.LIZLLL():float");
    }

    public final void LIZIZ() {
        boolean z;
        float f = this.LJJIJIIJIL;
        float f2 = this.LJIIJJI;
        float f3 = 2;
        float f4 = (f + f2) / f3;
        float f5 = this.LJJIJIL;
        float f6 = this.LJIIL;
        float f7 = (f5 + f6) / f3;
        if (this.LIZ) {
            float f8 = f6 - f7;
            this.LJ.x = Math.max(f4 - ((f8 * f8) / (f2 - f4)), this.LIZIZ / f3);
        } else {
            float f9 = f6 - f7;
            this.LJ.x = f4 - ((f9 * f9) / (f2 - f4));
        }
        PointF pointF = this.LJ;
        float f10 = this.LJIIL;
        pointF.y = f10;
        PointF pointF2 = this.LJIIIIZZ;
        float f11 = this.LJIIJJI;
        pointF2.x = f11;
        float f12 = f10 - f7;
        if (f12 == 0.0f) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            float f13 = f11 - f4;
            pointF2.y = f7 - ((f13 * f13) / 0.1f);
        } else {
            float f14 = f11 - f4;
            pointF2.y = f7 - ((f14 * f14) / f12);
        }
        if (this.LIZ) {
            PointF pointF3 = this.LIZLLL;
            float f15 = this.LIZIZ / f3;
            float f16 = pointF.x;
            pointF3.x = Math.max(f15, f16 - ((f11 - f16) / f3));
        } else {
            PointF pointF4 = this.LIZLLL;
            float f17 = pointF.x;
            pointF4.x = f17 - ((f11 - f17) / f3);
        }
        PointF pointF5 = this.LIZLLL;
        pointF5.y = this.LJIIL;
        float f18 = this.LJJIJIIJIL;
        if (f18 > 0.0f) {
            float f19 = this.LIZIZ;
            if (f18 < f19) {
                float f20 = pointF5.x;
                if (f20 >= 0.0f) {
                    if (f20 > f19) {
                    }
                } else {
                    pointF5.x = f19 - f20;
                }
                float fAbs = Math.abs(this.LJIIJJI - f18);
                float fAbs2 = Math.abs(this.LJIIJJI - ((this.LIZIZ * fAbs) / this.LIZLLL.x));
                this.LJJIJIIJIL = fAbs2;
                float fAbs3 = Math.abs(this.LJIIL - ((Math.abs(this.LJIIJJI - fAbs2) * Math.abs(this.LJIIL - this.LJJIJIL)) / fAbs));
                this.LJJIJIL = fAbs3;
                float f21 = this.LJJIJIIJIL;
                float f22 = this.LJIIJJI;
                float f23 = (f21 + f22) / f3;
                float f24 = this.LJIIL;
                float f25 = (fAbs3 + f24) / f3;
                PointF pointF6 = this.LJ;
                float f26 = f24 - f25;
                float f27 = f22 - f23;
                pointF6.x = f23 - ((f26 * f26) / f27);
                pointF6.y = f24;
                PointF pointF7 = this.LJIIIIZZ;
                pointF7.x = f22;
                if (f26 == 0.0f) {
                    pointF7.y = f25 - ((f27 * f27) / 0.1f);
                } else {
                    pointF7.y = f25 - ((f27 * f27) / f26);
                }
                PointF pointF8 = this.LIZLLL;
                float f28 = pointF6.x;
                pointF8.x = f28 - ((f22 - f28) / f3);
            }
        }
        PointF pointF9 = this.LJII;
        pointF9.x = this.LJIIJJI;
        float f29 = this.LJIIIIZZ.y;
        pointF9.y = f29 - ((this.LJIIL - f29) / f3);
        this.LJIILJJIL = (float) Math.hypot(this.LJJIJIIJIL - r3, this.LJJIJIL - r1);
        this.LJIILL = (float) Math.hypot(this.LJJIJIIJIL - 0, this.LJJIJIL - this.LJIIL);
        this.LJI = LJ(new PointF(this.LJJIJIIJIL, this.LJJIJIL), this.LJ, this.LIZLLL, this.LJII);
        PointF pointFLJ = LJ(new PointF(this.LJJIJIIJIL, this.LJJIJIL), this.LJIIIIZZ, this.LIZLLL, this.LJII);
        this.LJIIJ = pointFLJ;
        PointF pointF10 = this.LJFF;
        PointF pointF11 = this.LIZLLL;
        float f30 = pointF11.x;
        PointF pointF12 = this.LJ;
        float f31 = f30 + (pointF12.x * f3);
        PointF pointF13 = this.LJI;
        float f32 = 4;
        pointF10.x = (f31 + pointF13.x) / f32;
        pointF10.y = (((pointF12.y * f3) + pointF11.y) + pointF13.y) / f32;
        PointF pointF14 = this.LJIIIZ;
        PointF pointF15 = this.LJII;
        float f33 = pointF15.x;
        PointF pointF16 = this.LJIIIIZZ;
        pointF14.x = ((f33 + (pointF16.x * f3)) + pointFLJ.x) / f32;
        pointF14.y = (((f3 * pointF16.y) + pointF15.y) + pointFLJ.y) / f32;
    }

    public final void LIZ(float f, float f2) {
        float f3 = this.LIZIZ;
        float f4 = 2;
        if (f <= f3 / f4) {
            this.LJIIJJI = 0.0f;
        } else {
            this.LJIIJJI = f3;
        }
        float f5 = this.LIZJ;
        if (f2 <= f5 / f4) {
            this.LJIIL = 0.0f;
        } else {
            this.LJIIL = f5;
        }
        float f6 = this.LJIIJJI;
        boolean z = true;
        if ((f6 != 0.0f || this.LJIIL != f5) && (f6 != f3 || this.LJIIL != 0.0f)) {
            z = false;
        }
        this.LJIJJ = z;
    }

    public final void LJFF(float f, float f2) {
        PointF pointFLIZJ;
        this.LJJIJIIJIL = f;
        this.LJJIJIL = f2;
        if (this.LIZ && f2 > 1.0f) {
            float f3 = this.LIZJ;
            if (f2 < f3) {
                if (this.LJIJJ) {
                    float f4 = this.LIZIZ / 2;
                    pointFLIZJ = LIZJ(f4, f4, 0.0f, f, f2);
                } else {
                    float f5 = this.LIZIZ / 2;
                    pointFLIZJ = LIZJ(f5, f5, f3, f, f2);
                }
                this.LJJIJIIJIL = pointFLIZJ.x;
                this.LJJIJIL = pointFLIZJ.y;
            }
        }
    }

    public C2220001Bnv(int[] backShadowColors, int[] frontShadowColors) {
        Intrinsics.checkNotNullParameter(backShadowColors, "backShadowColors");
        Intrinsics.checkNotNullParameter(frontShadowColors, "frontShadowColors");
        this.LIZ = false;
        this.LIZIZ = 1.0f;
        this.LIZJ = 1.0f;
        this.LIZLLL = new PointF();
        this.LJ = new PointF();
        this.LJFF = new PointF();
        this.LJI = new PointF();
        this.LJII = new PointF();
        this.LJIIIIZZ = new PointF();
        this.LJIIIZ = new PointF();
        this.LJIIJ = new PointF();
        this.LJIIJJI = 1.0f;
        this.LJIIL = 1.0f;
        this.LJIJ = new Matrix();
        this.LJIJI = new float[]{0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f};
        this.LJIL = 20;
        this.LJJ = 4;
        Paint paint = new Paint();
        this.LJJIJLIJ = paint;
        paint.setStyle(Paint.Style.FILL);
        ColorMatrix colorMatrix = new ColorMatrix();
        colorMatrix.set(new float[]{1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f});
        this.LJIILLIIL = new ColorMatrixColorFilter(colorMatrix);
        this.LJIIZILJ = new Matrix();
        this.LJJIJIIJIL = 0.01f;
        this.LJJIJIL = 0.01f;
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.RIGHT_LEFT, backShadowColors);
        this.LJJIII = gradientDrawable;
        gradientDrawable.setGradientType(0);
        GradientDrawable gradientDrawable2 = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, backShadowColors);
        this.LJJII = gradientDrawable2;
        gradientDrawable2.setGradientType(0);
        GradientDrawable gradientDrawable3 = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, backShadowColors);
        this.LJJIFFI = gradientDrawable3;
        gradientDrawable3.setGradientType(0);
        GradientDrawable gradientDrawable4 = new GradientDrawable(GradientDrawable.Orientation.RIGHT_LEFT, backShadowColors);
        this.LJJI = gradientDrawable4;
        gradientDrawable4.setGradientType(0);
        GradientDrawable gradientDrawable5 = new GradientDrawable(GradientDrawable.Orientation.RIGHT_LEFT, frontShadowColors);
        this.LJJIIZ = gradientDrawable5;
        gradientDrawable5.setGradientType(0);
        GradientDrawable gradientDrawable6 = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, frontShadowColors);
        this.LJJIIZI = gradientDrawable6;
        gradientDrawable6.setGradientType(0);
        GradientDrawable gradientDrawable7 = new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, frontShadowColors);
        this.LJJIIJZLJL = gradientDrawable7;
        gradientDrawable7.setGradientType(0);
        GradientDrawable gradientDrawable8 = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, frontShadowColors);
        this.LJJIIJ = gradientDrawable8;
        gradientDrawable8.setGradientType(0);
    }

    public static PointF LJ(PointF pointF, PointF pointF2, PointF pointF3, PointF pointF4) {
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

    public static PointF LIZJ(float f, float f2, float f3, float f4, float f5) {
        float f6 = f4 - f2;
        float f7 = f5 - f3;
        if (((float) Math.sqrt((f6 * f6) + (f7 * f7))) > f) {
            double dAtan2 = (float) Math.atan2(f7, f6);
            return new PointF(f2 + (((float) Math.cos(dAtan2)) * f), f3 + (f * ((float) Math.sin(dAtan2))));
        }
        return new PointF(f4, f5);
    }
}
