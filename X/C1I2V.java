package X;

import androidx.compose.ui.graphics.colorspace.Rgb;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.1I2V, reason: invalid class name */
/* loaded from: classes49.dex */
public final class C1I2V {
    public static final float[] LIZ;
    public static final float[] LIZIZ;
    public static final Rgb LIZJ;
    public static final Rgb LIZLLL;
    public static final Rgb LJ;
    public static final Rgb LJFF;
    public static final Rgb LJI;
    public static final Rgb LJII;
    public static final Rgb LJIIIIZZ;
    public static final Rgb LJIIIZ;
    public static final Rgb LJIIJ;
    public static final Rgb LJIIJJI;
    public static final Rgb LJIIL;
    public static final Rgb LJIILIIL;
    public static final Rgb LJIILJJIL;
    public static final Rgb LJIILL;
    public static final C0FBG LJIILLIIL;
    public static final C0FBL LJIIZILJ;
    public static final Rgb LJIJ;
    public static final C1I2T LJIJI;
    public static final C0FBE[] LJIJJ;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [X.1I2T] */
    /* JADX WARN: Type inference failed for: r3v1, types: [X.0FBL] */
    /* JADX WARN: Type inference failed for: r5v1, types: [X.0FBG] */
    static {
        float[] fArr = {0.64f, 0.33f, 0.3f, 0.6f, 0.15f, 0.06f};
        LIZ = fArr;
        float[] fArr2 = {0.67f, 0.33f, 0.21f, 0.71f, 0.14f, 0.08f};
        LIZIZ = fArr2;
        C1I2I c1i2i = new C1I2I(2.4d, 0.9478672985781991d, 0.05213270142180095d, 0.07739938080495357d, 0.04045d);
        C1I2I c1i2i2 = new C1I2I(2.2d, 0.9478672985781991d, 0.05213270142180095d, 0.07739938080495357d, 0.04045d);
        C1GTJ c1gtj = C1I2Y.LIZLLL;
        Rgb rgb = new Rgb("sRGB IEC61966-2.1", fArr, c1gtj, c1i2i, 0);
        LIZJ = rgb;
        Rgb rgb2 = new Rgb("sRGB IEC61966-2.1 (Linear)", fArr, c1gtj, 1.0d, 0.0f, 1.0f, 1);
        LIZLLL = rgb2;
        Rgb rgb3 = new Rgb("scRGB-nl IEC 61966-2-2:2003", fArr, c1gtj, null, new InterfaceC2380931I2e() { // from class: X.1I2P
            @Override // X.InterfaceC2380931I2e
            public final double LIZ(double d) {
                double dPow;
                double d2;
                if (d < 0.0d) {
                    dPow = -d;
                } else {
                    dPow = d;
                }
                if (dPow >= 0.0031308049535603718d) {
                    dPow = Math.pow(dPow, 0.4166666666666667d) - 0.05213270142180095d;
                    d2 = 0.9478672985781991d;
                } else {
                    d2 = 0.07739938080495357d;
                }
                return Math.copySign(dPow / d2, d);
            }
        }, new InterfaceC2380931I2e() { // from class: X.1I2Q
            @Override // X.InterfaceC2380931I2e
            public final double LIZ(double d) {
                double d2;
                double dPow;
                if (d < 0.0d) {
                    d2 = -d;
                } else {
                    d2 = d;
                }
                if (d2 >= 0.04045d) {
                    dPow = Math.pow((0.9478672985781991d * d2) + 0.05213270142180095d, 2.4d);
                } else {
                    dPow = d2 * 0.07739938080495357d;
                }
                return Math.copySign(dPow, d);
            }
        }, -0.799f, 2.399f, c1i2i, 2);
        LJ = rgb3;
        Rgb rgb4 = new Rgb("scRGB IEC 61966-2-2:2003", fArr, c1gtj, 1.0d, -0.5f, 7.499f, 3);
        LJFF = rgb4;
        Rgb rgb5 = new Rgb("Rec. ITU-R BT.709-5", new float[]{0.64f, 0.33f, 0.3f, 0.6f, 0.15f, 0.06f}, c1gtj, new C1I2I(2.2222222222222223d, 0.9099181073703367d, 0.09008189262966333d, 0.2222222222222222d, 0.081d), 4);
        LJI = rgb5;
        Rgb rgb6 = new Rgb("Rec. ITU-R BT.2020-1", new float[]{0.708f, 0.292f, 0.17f, 0.797f, 0.131f, 0.046f}, c1gtj, new C1I2I(2.2222222222222223d, 0.9096697898662786d, 0.09033021013372146d, 0.2222222222222222d, 0.08145d), 5);
        LJII = rgb6;
        Rgb rgb7 = new Rgb("SMPTE RP 431-2-2007 DCI (P3)", new float[]{0.68f, 0.32f, 0.265f, 0.69f, 0.15f, 0.06f}, new C1GTJ(0.314f, 0.351f), 2.6d, 0.0f, 1.0f, 6);
        LJIIIIZZ = rgb7;
        Rgb rgb8 = new Rgb("Display P3", new float[]{0.68f, 0.32f, 0.265f, 0.69f, 0.15f, 0.06f}, c1gtj, c1i2i, 7);
        LJIIIZ = rgb8;
        Rgb rgb9 = new Rgb("NTSC (1953)", fArr2, C1I2Y.LIZ, new C1I2I(2.2222222222222223d, 0.9099181073703367d, 0.09008189262966333d, 0.2222222222222222d, 0.081d), 8);
        LJIIJ = rgb9;
        Rgb rgb10 = new Rgb("SMPTE-C RGB", new float[]{0.63f, 0.34f, 0.31f, 0.595f, 0.155f, 0.07f}, c1gtj, new C1I2I(2.2222222222222223d, 0.9099181073703367d, 0.09008189262966333d, 0.2222222222222222d, 0.081d), 9);
        LJIIJJI = rgb10;
        Rgb rgb11 = new Rgb("Adobe RGB (1998)", new float[]{0.64f, 0.33f, 0.21f, 0.71f, 0.15f, 0.06f}, c1gtj, 2.2d, 0.0f, 1.0f, 10);
        LJIIL = rgb11;
        Rgb rgb12 = new Rgb("ROMM RGB ISO 22028-2:2013", new float[]{0.7347f, 0.2653f, 0.1596f, 0.8404f, 0.0366f, 1.0E-4f}, C1I2Y.LIZIZ, new C1I2I(1.8d, 1.0d, 0.0d, 0.0625d, 0.031248d), 11);
        LJIILIIL = rgb12;
        C1GTJ c1gtj2 = C1I2Y.LIZJ;
        Rgb rgb13 = new Rgb("SMPTE ST 2065-1:2012 ACES", new float[]{0.7347f, 0.2653f, 0.0f, 1.0f, 1.0E-4f, -0.077f}, c1gtj2, 1.0d, -65504.0f, 65504.0f, 12);
        LJIILJJIL = rgb13;
        Rgb rgb14 = new Rgb("Academy S-2014-004 ACEScg", new float[]{0.713f, 0.293f, 0.165f, 0.83f, 0.128f, 0.044f}, c1gtj2, 1.0d, -65504.0f, 65504.0f, 13);
        LJIILL = rgb14;
        ?? r5 = new C0FBE() { // from class: X.0FBG
            @Override // X.C0FBE
            public final float LIZIZ(int i) {
                return 2.0f;
            }

            @Override // X.C0FBE
            public final float LIZJ(int i) {
                return -2.0f;
            }

            {
                long j = C0FBF.LIZIZ;
            }

            public static float LJIIIIZZ(float f) {
                return RangesKt___RangesKt.coerceIn(f, -2.0f, 2.0f);
            }

            @Override // X.C0FBE
            public final float[] LIZ(float[] fArr3) {
                fArr3[0] = LJIIIIZZ(fArr3[0]);
                fArr3[1] = LJIIIIZZ(fArr3[1]);
                fArr3[2] = LJIIIIZZ(fArr3[2]);
                return fArr3;
            }

            @Override // X.C0FBE
            public final float[] LJFF(float[] fArr3) {
                fArr3[0] = LJIIIIZZ(fArr3[0]);
                fArr3[1] = LJIIIIZZ(fArr3[1]);
                fArr3[2] = LJIIIIZZ(fArr3[2]);
                return fArr3;
            }

            @Override // X.C0FBE
            public final float LJI(float f, float f2, float f3) {
                return LJIIIIZZ(f3);
            }

            @Override // X.C0FBE
            public final long LJ(float f, float f2, float f3) {
                float fLJIIIIZZ = LJIIIIZZ(f);
                float fLJIIIIZZ2 = LJIIIIZZ(f2);
                return (Float.floatToRawIntBits(fLJIIIIZZ2) & 4294967295L) | (Float.floatToRawIntBits(fLJIIIIZZ) << 32);
            }

            @Override // X.C0FBE
            public final long LJII(float f, float f2, float f3, float f4, C0FBE c0fbe) {
                return C0FB9.LIZ(LJIIIIZZ(f), LJIIIIZZ(f2), LJIIIIZZ(f3), f4, c0fbe);
            }
        };
        LJIILLIIL = r5;
        ?? r3 = new C0FBE() { // from class: X.0FBL
            @Override // X.C0FBE
            public final float LIZIZ(int i) {
                return i == 0 ? 100.0f : 128.0f;
            }

            @Override // X.C0FBE
            public final float LIZJ(int i) {
                return i == 0 ? 0.0f : -128.0f;
            }

            {
                long j = C0FBF.LIZJ;
            }

            @Override // X.C0FBE
            public final float[] LIZ(float[] fArr3) {
                float fPow;
                float fPow2;
                float fPow3;
                float f = fArr3[0];
                float[] fArr4 = C1I2Y.LJ;
                float f2 = f / fArr4[0];
                float f3 = fArr3[1] / fArr4[1];
                float f4 = fArr3[2] / fArr4[2];
                if (f2 > 0.008856452f) {
                    fPow = (float) Math.pow(f2, 0.33333334f);
                } else {
                    fPow = (f2 * 7.787037f) + 0.13793103f;
                }
                if (f3 > 0.008856452f) {
                    fPow2 = (float) Math.pow(f3, 0.33333334f);
                } else {
                    fPow2 = (f3 * 7.787037f) + 0.13793103f;
                }
                if (f4 > 0.008856452f) {
                    fPow3 = (float) Math.pow(f4, 0.33333334f);
                } else {
                    fPow3 = (f4 * 7.787037f) + 0.13793103f;
                }
                fArr3[0] = RangesKt___RangesKt.coerceIn((116.0f * fPow2) - 16.0f, 0.0f, 100.0f);
                fArr3[1] = RangesKt___RangesKt.coerceIn((fPow - fPow2) * 500.0f, -128.0f, 128.0f);
                fArr3[2] = RangesKt___RangesKt.coerceIn((fPow2 - fPow3) * 200.0f, -128.0f, 128.0f);
                return fArr3;
            }

            @Override // X.C0FBE
            public final float[] LJFF(float[] fArr3) {
                float f;
                float f2;
                float f3;
                fArr3[0] = RangesKt___RangesKt.coerceIn(fArr3[0], 0.0f, 100.0f);
                fArr3[1] = RangesKt___RangesKt.coerceIn(fArr3[1], -128.0f, 128.0f);
                float fCoerceIn = RangesKt___RangesKt.coerceIn(fArr3[2], -128.0f, 128.0f);
                fArr3[2] = fCoerceIn;
                float f4 = (fArr3[0] + 16.0f) / 116.0f;
                float f5 = (fArr3[1] * 0.002f) + f4;
                float f6 = f4 - (fCoerceIn * 0.005f);
                if (f5 > 0.20689656f) {
                    f = f5 * f5 * f5;
                } else {
                    f = (f5 - 0.13793103f) * 0.12841855f;
                }
                if (f4 > 0.20689656f) {
                    f2 = f4 * f4 * f4;
                } else {
                    f2 = (f4 - 0.13793103f) * 0.12841855f;
                }
                if (f6 > 0.20689656f) {
                    f3 = f6 * f6 * f6;
                } else {
                    f3 = (f6 - 0.13793103f) * 0.12841855f;
                }
                float[] fArr4 = C1I2Y.LJ;
                fArr3[0] = f * fArr4[0];
                fArr3[1] = f2 * fArr4[1];
                fArr3[2] = f3 * fArr4[2];
                return fArr3;
            }

            @Override // X.C0FBE
            public final float LJI(float f, float f2, float f3) {
                float f4;
                float fCoerceIn = ((RangesKt___RangesKt.coerceIn(f, 0.0f, 100.0f) + 16.0f) / 116.0f) - (RangesKt___RangesKt.coerceIn(f3, -128.0f, 128.0f) * 0.005f);
                if (fCoerceIn > 0.20689656f) {
                    f4 = fCoerceIn * fCoerceIn * fCoerceIn;
                } else {
                    f4 = 0.12841855f * (fCoerceIn - 0.13793103f);
                }
                return f4 * C1I2Y.LJ[2];
            }

            @Override // X.C0FBE
            public final long LJ(float f, float f2, float f3) {
                float f4;
                float f5;
                float fCoerceIn = (RangesKt___RangesKt.coerceIn(f, 0.0f, 100.0f) + 16.0f) / 116.0f;
                float fCoerceIn2 = (RangesKt___RangesKt.coerceIn(f2, -128.0f, 128.0f) * 0.002f) + fCoerceIn;
                if (fCoerceIn2 > 0.20689656f) {
                    f4 = fCoerceIn2 * fCoerceIn2 * fCoerceIn2;
                } else {
                    f4 = (fCoerceIn2 - 0.13793103f) * 0.12841855f;
                }
                if (fCoerceIn > 0.20689656f) {
                    f5 = fCoerceIn * fCoerceIn * fCoerceIn;
                } else {
                    f5 = (fCoerceIn - 0.13793103f) * 0.12841855f;
                }
                float[] fArr3 = C1I2Y.LJ;
                float f6 = f4 * fArr3[0];
                float f7 = f5 * fArr3[1];
                return (Float.floatToRawIntBits(f7) & 4294967295L) | (Float.floatToRawIntBits(f6) << 32);
            }

            @Override // X.C0FBE
            public final long LJII(float f, float f2, float f3, float f4, C0FBE c0fbe) {
                float fPow;
                float fPow2;
                float fPow3;
                float[] fArr3 = C1I2Y.LJ;
                float f5 = f / fArr3[0];
                float f6 = f2 / fArr3[1];
                float f7 = f3 / fArr3[2];
                if (f5 > 0.008856452f) {
                    fPow = (float) Math.pow(f5, 0.33333334f);
                } else {
                    fPow = (f5 * 7.787037f) + 0.13793103f;
                }
                if (f6 > 0.008856452f) {
                    fPow2 = (float) Math.pow(f6, 0.33333334f);
                } else {
                    fPow2 = (f6 * 7.787037f) + 0.13793103f;
                }
                if (f7 > 0.008856452f) {
                    fPow3 = (float) Math.pow(f7, 0.33333334f);
                } else {
                    fPow3 = (f7 * 7.787037f) + 0.13793103f;
                }
                return C0FB9.LIZ(RangesKt___RangesKt.coerceIn((116.0f * fPow2) - 16.0f, 0.0f, 100.0f), RangesKt___RangesKt.coerceIn((fPow - fPow2) * 500.0f, -128.0f, 128.0f), RangesKt___RangesKt.coerceIn((fPow2 - fPow3) * 200.0f, -128.0f, 128.0f), f4, c0fbe);
            }
        };
        LJIIZILJ = r3;
        Rgb rgb15 = new Rgb("None", fArr, c1gtj, c1i2i2, 16);
        LJIJ = rgb15;
        ?? r2 = new C0FBE() { // from class: X.1I2T
            public static final float[] LIZLLL;
            public static final float[] LJ;
            public static final float[] LJFF;
            public static final float[] LJI;

            @Override // X.C0FBE
            public final float LIZIZ(int i) {
                return i == 0 ? 1.0f : 0.5f;
            }

            @Override // X.C0FBE
            public final float LIZJ(int i) {
                return i == 0 ? 0.0f : -0.5f;
            }

            {
                long j = C0FBF.LIZJ;
            }

            static {
                float[] fArrLJ = C1I2R.LJ(new float[]{0.818933f, 0.032984544f, 0.0482003f, 0.36186674f, 0.9293119f, 0.26436627f, -0.12885971f, 0.03614564f, 0.6338517f}, C1I2R.LIZIZ(AbstractC2380901I2b.LIZIZ.LIZ, C1I2Y.LIZIZ.LIZIZ(), C1I2Y.LIZLLL.LIZIZ()));
                LIZLLL = fArrLJ;
                float[] fArr3 = {0.21045426f, 1.9779985f, 0.025904037f, 0.7936178f, -2.4285922f, 0.78277177f, -0.004072047f, 0.4505937f, -0.80867577f};
                LJ = fArr3;
                LJFF = C1I2R.LIZLLL(fArrLJ);
                LJI = C1I2R.LIZLLL(fArr3);
            }

            @Override // X.C0FBE
            public final float[] LIZ(float[] fArr3) {
                C1I2R.LJI(LIZLLL, fArr3);
                double d = 0.33333334f;
                fArr3[0] = Math.signum(fArr3[0]) * ((float) Math.pow(Math.abs(fArr3[0]), d));
                fArr3[1] = Math.signum(fArr3[1]) * ((float) Math.pow(Math.abs(fArr3[1]), d));
                fArr3[2] = Math.signum(fArr3[2]) * ((float) Math.pow(Math.abs(fArr3[2]), d));
                C1I2R.LJI(LJ, fArr3);
                return fArr3;
            }

            @Override // X.C0FBE
            public final float[] LJFF(float[] fArr3) {
                fArr3[0] = RangesKt___RangesKt.coerceIn(fArr3[0], 0.0f, 1.0f);
                fArr3[1] = RangesKt___RangesKt.coerceIn(fArr3[1], -0.5f, 0.5f);
                fArr3[2] = RangesKt___RangesKt.coerceIn(fArr3[2], -0.5f, 0.5f);
                C1I2R.LJI(LJI, fArr3);
                float f = fArr3[0];
                fArr3[0] = f * f * f;
                float f2 = fArr3[1];
                fArr3[1] = f2 * f2 * f2;
                float f3 = fArr3[2];
                fArr3[2] = f3 * f3 * f3;
                C1I2R.LJI(LJFF, fArr3);
                return fArr3;
            }

            @Override // X.C0FBE
            public final float LJI(float f, float f2, float f3) {
                float fCoerceIn = RangesKt___RangesKt.coerceIn(f, 0.0f, 1.0f);
                float fCoerceIn2 = RangesKt___RangesKt.coerceIn(f2, -0.5f, 0.5f);
                float fCoerceIn3 = RangesKt___RangesKt.coerceIn(f3, -0.5f, 0.5f);
                float[] fArr3 = LJI;
                float fLJII = C1I2R.LJII(fCoerceIn, fCoerceIn2, fCoerceIn3, fArr3);
                float fLJIIIIZZ = C1I2R.LJIIIIZZ(fCoerceIn, fCoerceIn2, fCoerceIn3, fArr3);
                float fLJIIIZ = C1I2R.LJIIIZ(fCoerceIn, fCoerceIn2, fCoerceIn3, fArr3);
                return C1I2R.LJIIIZ(fLJII * fLJII * fLJII, fLJIIIIZZ * fLJIIIIZZ * fLJIIIIZZ, fLJIIIZ * fLJIIIZ * fLJIIIZ, LJFF);
            }

            @Override // X.C0FBE
            public final long LJ(float f, float f2, float f3) {
                float fCoerceIn = RangesKt___RangesKt.coerceIn(f, 0.0f, 1.0f);
                float fCoerceIn2 = RangesKt___RangesKt.coerceIn(f2, -0.5f, 0.5f);
                float fCoerceIn3 = RangesKt___RangesKt.coerceIn(f3, -0.5f, 0.5f);
                float[] fArr3 = LJI;
                float fLJII = C1I2R.LJII(fCoerceIn, fCoerceIn2, fCoerceIn3, fArr3);
                float fLJIIIIZZ = C1I2R.LJIIIIZZ(fCoerceIn, fCoerceIn2, fCoerceIn3, fArr3);
                float fLJIIIZ = C1I2R.LJIIIZ(fCoerceIn, fCoerceIn2, fCoerceIn3, fArr3);
                float f4 = fLJII * fLJII * fLJII;
                float f5 = fLJIIIIZZ * fLJIIIIZZ * fLJIIIIZZ;
                float f6 = fLJIIIZ * fLJIIIZ * fLJIIIZ;
                float[] fArr4 = LJFF;
                float fLJII2 = C1I2R.LJII(f4, f5, f6, fArr4);
                float fLJIIIIZZ2 = C1I2R.LJIIIIZZ(f4, f5, f6, fArr4);
                return (Float.floatToRawIntBits(fLJII2) << 32) | (Float.floatToRawIntBits(fLJIIIIZZ2) & 4294967295L);
            }

            @Override // X.C0FBE
            public final long LJII(float f, float f2, float f3, float f4, C0FBE c0fbe) {
                float[] fArr3 = LIZLLL;
                float fLJII = C1I2R.LJII(f, f2, f3, fArr3);
                float fLJIIIIZZ = C1I2R.LJIIIIZZ(f, f2, f3, fArr3);
                float fLJIIIZ = C1I2R.LJIIIZ(f, f2, f3, fArr3);
                double d = 0.33333334f;
                float fSignum = Math.signum(fLJII) * ((float) Math.pow(Math.abs(fLJII), d));
                float fSignum2 = Math.signum(fLJIIIIZZ) * ((float) Math.pow(Math.abs(fLJIIIIZZ), d));
                float fSignum3 = Math.signum(fLJIIIZ) * ((float) Math.pow(Math.abs(fLJIIIZ), d));
                float[] fArr4 = LJ;
                return C0FB9.LIZ(C1I2R.LJII(fSignum, fSignum2, fSignum3, fArr4), C1I2R.LJIIIIZZ(fSignum, fSignum2, fSignum3, fArr4), C1I2R.LJIIIZ(fSignum, fSignum2, fSignum3, fArr4), f4, c0fbe);
            }
        };
        LJIJI = r2;
        LJIJJ = new C0FBE[]{rgb, rgb2, rgb3, rgb4, rgb5, rgb6, rgb7, rgb8, rgb9, rgb10, rgb11, rgb12, rgb13, rgb14, r5, r3, rgb15, r2};
    }
}
