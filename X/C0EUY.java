package X;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0EUY, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0EUY {
    public static final /* synthetic */ int LIZ = 0;

    public final String toString() {
        throw null;
    }

    public final int hashCode() {
        return Arrays.hashCode((float[]) null);
    }

    public static float[] LIZ() {
        return new float[]{1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f};
    }

    public static final void LJ(float[] fArr) {
        float f;
        for (int i = 0; i < 4; i++) {
            int i2 = 0;
            do {
                if (i == i2) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                fArr[(i2 * 4) + i] = f;
                i2++;
            } while (i2 < 4);
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C0EUY)) {
            return false;
        }
        obj.getClass();
        if (!Intrinsics.areEqual((Object) null, (Object) null)) {
            return false;
        }
        return true;
    }

    public static final void LIZIZ(float[] fArr) {
        float f = fArr[0];
        float f2 = fArr[1];
        float f3 = fArr[2];
        float f4 = fArr[3];
        float f5 = fArr[4];
        float f6 = fArr[5];
        float f7 = fArr[6];
        float f8 = fArr[7];
        float f9 = fArr[8];
        float f10 = fArr[9];
        float f11 = fArr[10];
        float f12 = fArr[11];
        float f13 = fArr[12];
        float f14 = fArr[13];
        float f15 = fArr[14];
        float f16 = fArr[15];
        float f17 = (f * f6) - (f2 * f5);
        float f18 = (f * f7) - (f3 * f5);
        float f19 = (f * f8) - (f4 * f5);
        float f20 = (f2 * f7) - (f3 * f6);
        float f21 = (f2 * f8) - (f4 * f6);
        float f22 = (f3 * f8) - (f4 * f7);
        float f23 = (f9 * f14) - (f10 * f13);
        float f24 = (f9 * f15) - (f11 * f13);
        float f25 = (f9 * f16) - (f12 * f13);
        float f26 = (f10 * f15) - (f11 * f14);
        float f27 = (f10 * f16) - (f12 * f14);
        float f28 = (f11 * f16) - (f12 * f15);
        float f29 = (((((f17 * f28) - (f18 * f27)) + (f19 * f26)) + (f20 * f25)) - (f21 * f24)) + (f22 * f23);
        if (f29 == 0.0f) {
            return;
        }
        float f30 = 1.0f / f29;
        fArr[0] = (((f6 * f28) - (f7 * f27)) + (f8 * f26)) * f30;
        fArr[1] = ((((-f2) * f28) + (f3 * f27)) - (f4 * f26)) * f30;
        fArr[2] = (((f14 * f22) - (f15 * f21)) + (f16 * f20)) * f30;
        fArr[3] = ((((-f10) * f22) + (f11 * f21)) - (f12 * f20)) * f30;
        float f31 = -f5;
        fArr[4] = (((f31 * f28) + (f7 * f25)) - (f8 * f24)) * f30;
        fArr[5] = (((f28 * f) - (f3 * f25)) + (f4 * f24)) * f30;
        float f32 = -f13;
        fArr[6] = (((f32 * f22) + (f15 * f19)) - (f16 * f18)) * f30;
        fArr[7] = (((f22 * f9) - (f11 * f19)) + (f12 * f18)) * f30;
        fArr[8] = (((f5 * f27) - (f6 * f25)) + (f8 * f23)) * f30;
        fArr[9] = ((((-f) * f27) + (f25 * f2)) - (f4 * f23)) * f30;
        fArr[10] = (((f13 * f21) - (f14 * f19)) + (f16 * f17)) * f30;
        fArr[11] = ((((-f9) * f21) + (f19 * f10)) - (f12 * f17)) * f30;
        fArr[12] = (((f31 * f26) + (f6 * f24)) - (f7 * f23)) * f30;
        fArr[13] = (((f * f26) - (f2 * f24)) + (f3 * f23)) * f30;
        fArr[14] = (((f32 * f20) + (f14 * f18)) - (f15 * f17)) * f30;
        fArr[15] = (((f9 * f20) - (f10 * f18)) + (f11 * f17)) * f30;
    }

    public static final long LIZJ(long j, float[] fArr) {
        float fLIZLLL = C0EYM.LIZLLL(j);
        float fLJ = C0EYM.LJ(j);
        float f = 1 / (((fArr[3] * fLIZLLL) + (fArr[7] * fLJ)) + fArr[15]);
        if (Float.isInfinite(f) || Float.isNaN(f)) {
            f = 0.0f;
        }
        return C0EX3.LIZ(((fArr[0] * fLIZLLL) + (fArr[4] * fLJ) + fArr[12]) * f, f * ((fArr[1] * fLIZLLL) + (fArr[5] * fLJ) + fArr[13]));
    }

    public static final void LJFF(float f, float[] fArr) {
        double d = (f * 3.141592653589793d) / 180.0d;
        float fCos = (float) Math.cos(d);
        float fSin = (float) Math.sin(d);
        float f2 = fArr[0];
        float f3 = fArr[4];
        float f4 = (fCos * f2) + (fSin * f3);
        float f5 = -fSin;
        float f6 = (f2 * f5) + (f3 * fCos);
        float f7 = fArr[1];
        float f8 = fArr[5];
        float f9 = (fCos * f7) + (fSin * f8);
        float f10 = (f7 * f5) + (f8 * fCos);
        float f11 = fArr[2];
        float f12 = fArr[6];
        float f13 = (fCos * f11) + (fSin * f12);
        float f14 = (f11 * f5) + (f12 * fCos);
        float f15 = fArr[3];
        float f16 = fArr[7];
        fArr[0] = f4;
        fArr[1] = f9;
        fArr[2] = f13;
        fArr[3] = (fCos * f15) + (fSin * f16);
        fArr[4] = f6;
        fArr[5] = f10;
        fArr[6] = f14;
        fArr[7] = (f5 * f15) + (fCos * f16);
    }

    public static final void LJII(float[] fArr, float[] fArr2) {
        float fLIZ = C369530EUa.LIZ(fArr, 0, fArr2, 0);
        float fLIZ2 = C369530EUa.LIZ(fArr, 0, fArr2, 1);
        float fLIZ3 = C369530EUa.LIZ(fArr, 0, fArr2, 2);
        float fLIZ4 = C369530EUa.LIZ(fArr, 0, fArr2, 3);
        float fLIZ5 = C369530EUa.LIZ(fArr, 1, fArr2, 0);
        float fLIZ6 = C369530EUa.LIZ(fArr, 1, fArr2, 1);
        float fLIZ7 = C369530EUa.LIZ(fArr, 1, fArr2, 2);
        float fLIZ8 = C369530EUa.LIZ(fArr, 1, fArr2, 3);
        float fLIZ9 = C369530EUa.LIZ(fArr, 2, fArr2, 0);
        float fLIZ10 = C369530EUa.LIZ(fArr, 2, fArr2, 1);
        float fLIZ11 = C369530EUa.LIZ(fArr, 2, fArr2, 2);
        float fLIZ12 = C369530EUa.LIZ(fArr, 2, fArr2, 3);
        float fLIZ13 = C369530EUa.LIZ(fArr, 3, fArr2, 0);
        float fLIZ14 = C369530EUa.LIZ(fArr, 3, fArr2, 1);
        float fLIZ15 = C369530EUa.LIZ(fArr, 3, fArr2, 2);
        float fLIZ16 = C369530EUa.LIZ(fArr, 3, fArr2, 3);
        fArr[0] = fLIZ;
        fArr[1] = fLIZ2;
        fArr[2] = fLIZ3;
        fArr[3] = fLIZ4;
        fArr[4] = fLIZ5;
        fArr[5] = fLIZ6;
        fArr[6] = fLIZ7;
        fArr[7] = fLIZ8;
        fArr[8] = fLIZ9;
        fArr[9] = fLIZ10;
        fArr[10] = fLIZ11;
        fArr[11] = fLIZ12;
        fArr[12] = fLIZ13;
        fArr[13] = fLIZ14;
        fArr[14] = fLIZ15;
        fArr[15] = fLIZ16;
    }

    public static final void LIZLLL(float[] fArr, C369590EUg c369590EUg) {
        long jLIZJ = LIZJ(C0EX3.LIZ(c369590EUg.LIZ, c369590EUg.LIZIZ), fArr);
        long jLIZJ2 = LIZJ(C0EX3.LIZ(c369590EUg.LIZ, c369590EUg.LIZLLL), fArr);
        long jLIZJ3 = LIZJ(C0EX3.LIZ(c369590EUg.LIZJ, c369590EUg.LIZIZ), fArr);
        long jLIZJ4 = LIZJ(C0EX3.LIZ(c369590EUg.LIZJ, c369590EUg.LIZLLL), fArr);
        c369590EUg.LIZ = Math.min(Math.min(C0EYM.LIZLLL(jLIZJ), C0EYM.LIZLLL(jLIZJ2)), Math.min(C0EYM.LIZLLL(jLIZJ3), C0EYM.LIZLLL(jLIZJ4)));
        c369590EUg.LIZIZ = Math.min(Math.min(C0EYM.LJ(jLIZJ), C0EYM.LJ(jLIZJ2)), Math.min(C0EYM.LJ(jLIZJ3), C0EYM.LJ(jLIZJ4)));
        c369590EUg.LIZJ = Math.max(Math.max(C0EYM.LIZLLL(jLIZJ), C0EYM.LIZLLL(jLIZJ2)), Math.max(C0EYM.LIZLLL(jLIZJ3), C0EYM.LIZLLL(jLIZJ4)));
        c369590EUg.LIZLLL = Math.max(Math.max(C0EYM.LJ(jLIZJ), C0EYM.LJ(jLIZJ2)), Math.max(C0EYM.LJ(jLIZJ3), C0EYM.LJ(jLIZJ4)));
    }

    public static void LJIIIIZZ(float[] fArr, float f, float f2) {
        float f3 = (fArr[0] * f) + (fArr[4] * f2) + (fArr[8] * 0.0f) + fArr[12];
        float f4 = (fArr[1] * f) + (fArr[5] * f2) + (fArr[9] * 0.0f) + fArr[13];
        float f5 = (fArr[2] * f) + (fArr[6] * f2) + (fArr[10] * 0.0f) + fArr[14];
        float f6 = (fArr[3] * f) + (fArr[7] * f2) + (fArr[11] * 0.0f) + fArr[15];
        fArr[12] = f3;
        fArr[13] = f4;
        fArr[14] = f5;
        fArr[15] = f6;
    }

    public static final void LJI(float f, float f2, float f3, float[] fArr) {
        fArr[0] = fArr[0] * f;
        fArr[1] = fArr[1] * f;
        fArr[2] = fArr[2] * f;
        fArr[3] = fArr[3] * f;
        fArr[4] = fArr[4] * f2;
        fArr[5] = fArr[5] * f2;
        fArr[6] = fArr[6] * f2;
        fArr[7] = fArr[7] * f2;
        fArr[8] = fArr[8] * f3;
        fArr[9] = fArr[9] * f3;
        fArr[10] = fArr[10] * f3;
        fArr[11] = fArr[11] * f3;
    }
}
