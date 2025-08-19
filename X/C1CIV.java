package X;

import android.graphics.Color;

/* renamed from: X.1CIV, reason: invalid class name */
/* loaded from: classes43.dex */
public final class C1CIV {
    public final float LIZ;
    public final float LIZIZ;
    public final float LIZJ;
    public final float LIZLLL;
    public final float LJ;
    public final float LJFF;

    public static C1CIV LIZ(int i) {
        float[] fArr = new float[7];
        float[] fArr2 = new float[3];
        LIZIZ(i, C1CIW.LJIIJ, fArr, fArr2);
        return new C1CIV(fArr2[0], fArr2[1], fArr[0], fArr[4], fArr[5], fArr[6]);
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0183  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int LJ(X.C1CIW r18) {
        /*
            Method dump skipped, instructions count: 390
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1CIV.LJ(X.1CIW):int");
    }

    public static C1CIV LIZJ(float f, float f2, float f3) {
        C1CIW c1ciw = C1CIW.LJIIJ;
        Math.sqrt(f / 100.0d);
        float f4 = c1ciw.LJIIIIZZ * f2;
        Math.sqrt(((f2 / ((float) Math.sqrt(r3))) * c1ciw.LIZLLL) / (c1ciw.LIZ + 4.0f));
        float f5 = (3.1415927f * f3) / 180.0f;
        float fLog = ((float) Math.log((f4 * 0.0228d) + 1.0d)) * 43.85965f;
        double d = f5;
        return new C1CIV(f3, f2, f, (1.7f * f) / ((0.007f * f) + 1.0f), fLog * ((float) Math.cos(d)), fLog * ((float) Math.sin(d)));
    }

    public static int LIZLLL(float f, float f2, float f3) {
        float fMin;
        float f4 = f2;
        C1CIW c1ciw = C1CIW.LJIIJ;
        if (f4 >= 1.0d && Math.round(f3) > 0.0d && Math.round(f3) < 100.0d) {
            if (f < 0.0f) {
                fMin = 0.0f;
            } else {
                fMin = Math.min(360.0f, f);
            }
            float f5 = 0.0f;
            boolean z = true;
            C1CIV c1civ = null;
            float f6 = f4;
            while (Math.abs(f5 - f4) >= 0.4f) {
                float f7 = 100.0f;
                float f8 = 1000.0f;
                float f9 = 0.0f;
                float f10 = 1000.0f;
                C1CIV c1civ2 = null;
                while (Math.abs(f9 - f7) > 0.01f) {
                    float f11 = ((f7 - f9) / 2.0f) + f9;
                    int iLJ = LIZJ(f11, f6, fMin).LJ(C1CIW.LJIIJ);
                    float fLIZIZ = C1CIX.LIZIZ(iLJ);
                    float fAbs = Math.abs(f3 - fLIZIZ);
                    if (fAbs < 0.2f) {
                        C1CIV c1civLIZ = LIZ(iLJ);
                        C1CIV c1civLIZJ = LIZJ(c1civLIZ.LIZJ, c1civLIZ.LIZIZ, fMin);
                        float f12 = c1civLIZ.LIZLLL - c1civLIZJ.LIZLLL;
                        float f13 = c1civLIZ.LJ - c1civLIZJ.LJ;
                        float f14 = c1civLIZ.LJFF - c1civLIZJ.LJFF;
                        float fPow = (float) (Math.pow(Math.sqrt((f12 * f12) + (f13 * f13) + (f14 * f14)), 0.63d) * 1.41d);
                        if (fPow <= 1.0f) {
                            c1civ2 = c1civLIZ;
                            f10 = fPow;
                            f8 = fAbs;
                        }
                    }
                    if (f8 == 0.0f && f10 == 0.0f) {
                        break;
                    }
                    if (fLIZIZ < f3) {
                        f9 = f11;
                    } else {
                        f7 = f11;
                    }
                }
                if (z) {
                    if (c1civ2 != null) {
                        return c1civ2.LJ(c1ciw);
                    }
                    f6 = ((f4 - f5) / 2.0f) + f5;
                    z = false;
                } else {
                    if (c1civ2 == null) {
                        f4 = f6;
                    } else {
                        c1civ = c1civ2;
                        f5 = f6;
                    }
                    f6 = ((f4 - f5) / 2.0f) + f5;
                }
            }
            if (c1civ == null) {
                return C1CIX.LIZ(f3);
            }
            return c1civ.LJ(c1ciw);
        }
        return C1CIX.LIZ(f3);
    }

    public static void LIZIZ(int i, C1CIW c1ciw, float[] fArr, float[] fArr2) {
        float f;
        float fLIZJ = C1CIX.LIZJ(Color.red(i));
        float fLIZJ2 = C1CIX.LIZJ(Color.green(i));
        float fLIZJ3 = C1CIX.LIZJ(Color.blue(i));
        float[][] fArr3 = C1CIX.LIZLLL;
        float[] fArr4 = fArr3[0];
        float f2 = (fArr4[0] * fLIZJ) + (fArr4[1] * fLIZJ2) + (fArr4[2] * fLIZJ3);
        fArr2[0] = f2;
        float[] fArr5 = fArr3[1];
        float f3 = (fArr5[0] * fLIZJ) + (fArr5[1] * fLIZJ2) + (fArr5[2] * fLIZJ3);
        fArr2[1] = f3;
        float[] fArr6 = fArr3[2];
        float f4 = (fLIZJ * fArr6[0]) + (fLIZJ2 * fArr6[1]) + (fLIZJ3 * fArr6[2]);
        fArr2[2] = f4;
        float[][] fArr7 = C1CIX.LIZ;
        float[] fArr8 = fArr7[0];
        float f5 = (fArr8[0] * f2) + (fArr8[1] * f3) + (fArr8[2] * f4);
        float[] fArr9 = fArr7[1];
        float f6 = (fArr9[0] * f2) + (fArr9[1] * f3) + (fArr9[2] * f4);
        float[] fArr10 = fArr7[2];
        float f7 = (f2 * fArr10[0]) + (f3 * fArr10[1]) + (f4 * fArr10[2]);
        float[] fArr11 = c1ciw.LJI;
        float f8 = fArr11[0] * f5;
        float f9 = fArr11[1] * f6;
        float f10 = fArr11[2] * f7;
        float fPow = (float) Math.pow((c1ciw.LJII * Math.abs(f8)) / 100.0d, 0.42d);
        float fPow2 = (float) Math.pow((c1ciw.LJII * Math.abs(f9)) / 100.0d, 0.42d);
        float fPow3 = (float) Math.pow((c1ciw.LJII * Math.abs(f10)) / 100.0d, 0.42d);
        float fSignum = ((Math.signum(f8) * 400.0f) * fPow) / (fPow + 27.13f);
        float fSignum2 = ((Math.signum(f9) * 400.0f) * fPow2) / (fPow2 + 27.13f);
        float fSignum3 = ((Math.signum(f10) * 400.0f) * fPow3) / (fPow3 + 27.13f);
        double d = fSignum3;
        float f11 = ((float) (((fSignum * 11.0d) + (fSignum2 * (-12.0d))) + d)) / 11.0f;
        float f12 = ((float) ((fSignum + fSignum2) - (d * 2.0d))) / 9.0f;
        float f13 = fSignum2 * 20.0f;
        float f14 = (((fSignum * 20.0f) + f13) + (21.0f * fSignum3)) / 20.0f;
        float f15 = (((fSignum * 40.0f) + f13) + fSignum3) / 20.0f;
        float fAtan2 = (((float) Math.atan2(f12, f11)) * 180.0f) / 3.1415927f;
        if (fAtan2 < 0.0f) {
            fAtan2 += 360.0f;
        } else if (fAtan2 >= 360.0f) {
            fAtan2 -= 360.0f;
        }
        float f16 = (3.1415927f * fAtan2) / 180.0f;
        float fPow4 = ((float) Math.pow((f15 * c1ciw.LIZIZ) / c1ciw.LIZ, c1ciw.LIZLLL * c1ciw.LJIIIZ)) * 100.0f;
        float fSqrt = (4.0f / c1ciw.LIZLLL) * ((float) Math.sqrt(fPow4 / 100.0f)) * (c1ciw.LIZ + 4.0f) * c1ciw.LJIIIIZZ;
        if (fAtan2 < 20.14d) {
            f = 360.0f + fAtan2;
        } else {
            f = fAtan2;
        }
        float fSqrt2 = ((float) Math.sqrt(fPow4 / 100.0d)) * ((float) Math.pow(1.64d - Math.pow(0.29d, c1ciw.LJFF), 0.73d)) * ((float) Math.pow((((((((float) (Math.cos(((f * 3.141592653589793d) / 180.0d) + 2.0d) + 3.8d)) * 0.25f) * 3846.1538f) * c1ciw.LJ) * c1ciw.LIZJ) * ((float) Math.sqrt((f11 * f11) + (f12 * f12)))) / (f14 + 0.305f), 0.9d));
        float f17 = c1ciw.LJIIIIZZ * fSqrt2;
        float fSqrt3 = ((float) Math.sqrt((r7 * c1ciw.LIZLLL) / (c1ciw.LIZ + 4.0f))) * 50.0f;
        float f18 = (1.7f * fPow4) / ((0.007f * fPow4) + 1.0f);
        float fLog = ((float) Math.log((0.0228f * f17) + 1.0f)) * 43.85965f;
        double d2 = f16;
        float fCos = ((float) Math.cos(d2)) * fLog;
        float fSin = fLog * ((float) Math.sin(d2));
        fArr2[0] = fAtan2;
        fArr2[1] = fSqrt2;
        if (fArr != null) {
            fArr[0] = fPow4;
            fArr[1] = fSqrt;
            fArr[2] = f17;
            fArr[3] = fSqrt3;
            fArr[4] = f18;
            fArr[5] = fCos;
            fArr[6] = fSin;
        }
    }

    public C1CIV(float f, float f2, float f3, float f4, float f5, float f6) {
        this.LIZ = f;
        this.LIZIZ = f2;
        this.LIZJ = f3;
        this.LIZLLL = f4;
        this.LJ = f5;
        this.LJFF = f6;
    }
}
