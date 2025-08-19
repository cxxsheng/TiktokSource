package X;

import androidx.compose.ui.graphics.colorspace.Rgb;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1I2R, reason: invalid class name */
/* loaded from: classes49.dex */
public final class C1I2R {
    public static C0FBE LIZ(C0FBE c0fbe) {
        C1GTJ c1gtj = C1I2Y.LIZIZ;
        C2380911I2c c2380911I2c = AbstractC2380901I2b.LIZIZ;
        if (!C0FBF.LIZ(c0fbe.LIZIZ, C0FBF.LIZ)) {
            return c0fbe;
        }
        Intrinsics.checkNotNull(c0fbe, "null cannot be cast to non-null type androidx.compose.ui.graphics.colorspace.Rgb");
        Rgb rgb = (Rgb) c0fbe;
        if (LIZJ(rgb.LIZLLL, c1gtj)) {
            return c0fbe;
        }
        return new Rgb(rgb.LIZ, rgb.LJII, c1gtj, LJ(LIZIZ(c2380911I2c.LIZ, rgb.LIZLLL.LIZIZ(), c1gtj.LIZIZ()), rgb.LJIIIIZZ), rgb.LJIIJ, rgb.LJIILIIL, rgb.LJ, rgb.LJFF, rgb.LJI, -1);
    }

    public static final float[] LIZLLL(float[] fArr) {
        float f = fArr[0];
        float f2 = fArr[3];
        float f3 = fArr[6];
        float f4 = fArr[1];
        float f5 = fArr[4];
        float f6 = fArr[7];
        float f7 = fArr[2];
        float f8 = fArr[5];
        float f9 = fArr[8];
        float f10 = (f5 * f9) - (f6 * f8);
        float f11 = (f6 * f7) - (f4 * f9);
        float f12 = (f4 * f8) - (f5 * f7);
        float f13 = (f * f10) + (f2 * f11) + (f3 * f12);
        float[] fArr2 = new float[fArr.length];
        fArr2[0] = f10 / f13;
        fArr2[1] = f11 / f13;
        fArr2[2] = f12 / f13;
        fArr2[3] = ((f3 * f8) - (f2 * f9)) / f13;
        fArr2[4] = ((f9 * f) - (f3 * f7)) / f13;
        fArr2[5] = ((f7 * f2) - (f8 * f)) / f13;
        fArr2[6] = ((f2 * f6) - (f3 * f5)) / f13;
        fArr2[7] = ((f3 * f4) - (f6 * f)) / f13;
        fArr2[8] = ((f * f5) - (f2 * f4)) / f13;
        return fArr2;
    }

    public static final boolean LIZJ(C1GTJ c1gtj, C1GTJ c1gtj2) {
        if (c1gtj == c1gtj2) {
            return true;
        }
        if (Math.abs(c1gtj.LIZ - c1gtj2.LIZ) < 0.001f && Math.abs(c1gtj.LIZIZ - c1gtj2.LIZIZ) < 0.001f) {
            return true;
        }
        return false;
    }

    public static final void LJI(float[] fArr, float[] fArr2) {
        float f = fArr2[0];
        float f2 = fArr2[1];
        float f3 = fArr2[2];
        fArr2[0] = (fArr[0] * f) + (fArr[3] * f2) + (fArr[6] * f3);
        fArr2[1] = (fArr[1] * f) + (fArr[4] * f2) + (fArr[7] * f3);
        fArr2[2] = (fArr[2] * f) + (fArr[5] * f2) + (fArr[8] * f3);
    }

    public static final float[] LJFF(float[] fArr, float[] fArr2) {
        float f = fArr[0];
        float f2 = fArr[1];
        float f3 = fArr[2];
        return new float[]{fArr[0] * fArr2[0], fArr[1] * fArr2[1], fArr[2] * fArr2[2], fArr2[3] * f, fArr2[4] * f2, fArr2[5] * f3, f * fArr2[6], f2 * fArr2[7], f3 * fArr2[8]};
    }

    public static final float[] LJ(float[] fArr, float[] fArr2) {
        float f = fArr[0] * fArr2[0];
        float f2 = fArr[3];
        float f3 = fArr2[1];
        float f4 = fArr[6];
        float f5 = fArr2[2];
        float f6 = fArr[1];
        float f7 = fArr2[0];
        float f8 = fArr[4];
        float f9 = fArr[7];
        float f10 = fArr[2] * f7;
        float f11 = fArr[5];
        float f12 = f10 + (fArr2[1] * f11);
        float f13 = fArr[8];
        float f14 = fArr[0];
        float f15 = fArr2[3] * f14;
        float f16 = fArr2[4];
        float f17 = fArr2[5];
        float f18 = fArr[1];
        float f19 = fArr2[3];
        float f20 = fArr[2];
        float f21 = f14 * fArr2[6];
        float f22 = fArr[3];
        float f23 = fArr2[7];
        float f24 = fArr2[8];
        float f25 = fArr2[6];
        return new float[]{f + (f2 * f3) + (f4 * f5), (f6 * f7) + (f3 * f8) + (f9 * f5), f12 + (f5 * f13), f15 + (f2 * f16) + (f4 * f17), (f18 * f19) + (f8 * f16) + (f9 * f17), (f19 * f20) + (f11 * fArr2[4]) + (f17 * f13), f21 + (f22 * f23) + (f4 * f24), (f18 * f25) + (fArr[4] * f23) + (f9 * f24), (f20 * f25) + (fArr[5] * fArr2[7]) + (f13 * f24)};
    }

    public static final float[] LIZIZ(float[] fArr, float[] fArr2, float[] fArr3) {
        LJI(fArr, fArr2);
        LJI(fArr, fArr3);
        return LJ(LIZLLL(fArr), LJFF(new float[]{fArr3[0] / fArr2[0], fArr3[1] / fArr2[1], fArr3[2] / fArr2[2]}, fArr));
    }

    public static final float LJII(float f, float f2, float f3, float[] fArr) {
        return (fArr[0] * f) + (fArr[3] * f2) + (fArr[6] * f3);
    }

    public static final float LJIIIIZZ(float f, float f2, float f3, float[] fArr) {
        return (fArr[1] * f) + (fArr[4] * f2) + (fArr[7] * f3);
    }

    public static final float LJIIIZ(float f, float f2, float f3, float[] fArr) {
        return (fArr[2] * f) + (fArr[5] * f2) + (fArr[8] * f3);
    }
}
