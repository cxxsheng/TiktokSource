package X;

import androidx.compose.ui.graphics.colorspace.Rgb;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.lego.experiment.EnvExperiment;
import kotlin.ULong;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FB9, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FB9 {
    public static final long LIZIZ(int i) {
        long j = i;
        ULong.m2040constructorimpl(j);
        long j2 = j << 32;
        ULong.m2040constructorimpl(j2);
        int i2 = C0FBA.LJIIIIZZ;
        return j2;
    }

    public static final int LJII(long j) {
        float[] fArr = C1I2V.LIZ;
        long jLIZ = C0FBA.LIZ(j, C1I2V.LIZJ) >>> 32;
        ULong.m2040constructorimpl(jLIZ);
        return (int) jLIZ;
    }

    public static final long LIZLLL(long j) {
        ULong.m2040constructorimpl(j);
        long j2 = j & 4294967295L;
        ULong.m2040constructorimpl(j2);
        long j3 = j2 << 32;
        ULong.m2040constructorimpl(j3);
        int i = C0FBA.LJIIIIZZ;
        return j3;
    }

    public static final float LJI(long j) {
        C0FBE c0fbeLJ = C0FBA.LJ(j);
        if (C0FBF.LIZ(c0fbeLJ.LIZIZ, C0FBF.LIZ)) {
            Intrinsics.checkNotNull(c0fbeLJ, "null cannot be cast to non-null type androidx.compose.ui.graphics.colorspace.Rgb");
            C1I2X c1i2x = ((Rgb) c0fbeLJ).LJIILL;
            float fLIZ = (float) ((c1i2x.LIZ(C0FBA.LJI(j)) * 0.2126d) + (c1i2x.LIZ(C0FBA.LJFF(j)) * 0.7152d) + (c1i2x.LIZ(C0FBA.LIZLLL(j)) * 0.0722d));
            float f = 0.0f;
            if (fLIZ > 0.0f) {
                f = 1.0f;
                if (fLIZ < 1.0f) {
                    return fLIZ;
                }
            }
            return f;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("The specified color must be encoded in an RGB color space. The supplied color space is ");
        sb.append((Object) C0FBF.LIZIZ(c0fbeLJ.LIZIZ));
        String strRelease = StringBuilderCache.release(sb);
        strRelease.toString();
        throw new IllegalArgumentException(strRelease);
    }

    public static final long LJFF(float f, long j, long j2) {
        C1I2T c1i2t = C1I2V.LJIJI;
        long jLIZ = C0FBA.LIZ(j, c1i2t);
        long jLIZ2 = C0FBA.LIZ(j2, c1i2t);
        float fLIZJ = C0FBA.LIZJ(jLIZ);
        float fLJI = C0FBA.LJI(jLIZ);
        float fLJFF = C0FBA.LJFF(jLIZ);
        float fLIZLLL = C0FBA.LIZLLL(jLIZ);
        float fLIZJ2 = C0FBA.LIZJ(jLIZ2);
        float fLJI2 = C0FBA.LJI(jLIZ2);
        float fLJFF2 = C0FBA.LJFF(jLIZ2);
        float fLIZLLL2 = C0FBA.LIZLLL(jLIZ2);
        return C0FBA.LIZ(LIZ(C0ESY.LIZ(fLJI, fLJI2, f), C0ESY.LIZ(fLJFF, fLJFF2, f), C0ESY.LIZ(fLIZLLL, fLIZLLL2, f), C0ESY.LIZ(fLIZJ, fLIZJ2, f), c1i2t), C0FBA.LJ(j2));
    }

    public static final long LIZJ(int i, int i2, int i3, int i4) {
        return LIZIZ(((i & 255) << 16) | ((i4 & 255) << 24) | ((i2 & 255) << 8) | (i3 & 255));
    }

    public static long LJ(float f, float f2, float f3, float f4, int i) {
        Rgb rgb;
        if ((i & 8) != 0) {
            f4 = 1.0f;
        }
        if ((i & 16) != 0) {
            rgb = C1I2V.LIZJ;
        } else {
            rgb = null;
        }
        return LIZ(f, f2, f3, f4, rgb);
    }

    public static final long LIZ(float f, float f2, float f3, float f4, C0FBE c0fbe) {
        float fLIZJ = c0fbe.LIZJ(0);
        if (f <= c0fbe.LIZIZ(0) && fLIZJ <= f && 1 != 0) {
            float fLIZJ2 = c0fbe.LIZJ(1);
            if (f2 <= c0fbe.LIZIZ(1) && fLIZJ2 <= f2) {
                float fLIZJ3 = c0fbe.LIZJ(2);
                if (f3 <= c0fbe.LIZIZ(2) && fLIZJ3 <= f3 && 0.0f <= f4 && f4 <= 1.0f) {
                    if (c0fbe.LIZLLL()) {
                        long j = (((int) ((f * 255.0f) + 0.5f)) << 16) | (((int) ((f4 * 255.0f) + 0.5f)) << 24) | (((int) ((f2 * 255.0f) + 0.5f)) << 8) | ((int) ((f3 * 255.0f) + 0.5f));
                        ULong.m2040constructorimpl(j);
                        long j2 = j & 4294967295L;
                        ULong.m2040constructorimpl(j2);
                        long j3 = j2 << 32;
                        ULong.m2040constructorimpl(j3);
                        int i = C0FBA.LJIIIIZZ;
                        return j3;
                    }
                    if (((int) (c0fbe.LIZIZ >> 32)) == 3) {
                        int i2 = c0fbe.LIZJ;
                        if (i2 != -1) {
                            short sLIZIZ = C0FBB.LIZIZ(f);
                            short sLIZIZ2 = C0FBB.LIZIZ(f2);
                            short sLIZIZ3 = C0FBB.LIZIZ(f3);
                            int iMax = (int) ((Math.max(0.0f, Math.min(f4, 1.0f)) * 1023.0f) + 0.5f);
                            long j4 = sLIZIZ;
                            ULong.m2040constructorimpl(j4);
                            long j5 = j4 & EnvExperiment.INTERVAL_MASK;
                            ULong.m2040constructorimpl(j5);
                            long j6 = j5 << 48;
                            ULong.m2040constructorimpl(j6);
                            long j7 = sLIZIZ2;
                            ULong.m2040constructorimpl(j7);
                            long j8 = j7 & EnvExperiment.INTERVAL_MASK;
                            ULong.m2040constructorimpl(j8);
                            long j9 = j8 << 32;
                            ULong.m2040constructorimpl(j9);
                            long j10 = j9 | j6;
                            ULong.m2040constructorimpl(j10);
                            long j11 = sLIZIZ3;
                            ULong.m2040constructorimpl(j11);
                            long j12 = j11 & EnvExperiment.INTERVAL_MASK;
                            ULong.m2040constructorimpl(j12);
                            long j13 = j12 << 16;
                            ULong.m2040constructorimpl(j13);
                            long j14 = j10 | j13;
                            ULong.m2040constructorimpl(j14);
                            long j15 = iMax;
                            ULong.m2040constructorimpl(j15);
                            long j16 = j15 & 1023;
                            ULong.m2040constructorimpl(j16);
                            long j17 = j16 << 6;
                            ULong.m2040constructorimpl(j17);
                            long j18 = j14 | j17;
                            ULong.m2040constructorimpl(j18);
                            long j19 = i2;
                            ULong.m2040constructorimpl(j19);
                            long j20 = j19 & 63;
                            ULong.m2040constructorimpl(j20);
                            long j21 = j18 | j20;
                            ULong.m2040constructorimpl(j21);
                            int i3 = C0FBA.LJIIIIZZ;
                            return j21;
                        }
                        "Unknown color space, please use a color space in ColorSpaces".toString();
                        throw new IllegalArgumentException("Unknown color space, please use a color space in ColorSpaces");
                    }
                    "Color only works with ColorSpaces with 3 components".toString();
                    throw new IllegalArgumentException("Color only works with ColorSpaces with 3 components");
                }
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("red = ");
        sb.append(f);
        sb.append(", green = ");
        sb.append(f2);
        sb.append(", blue = ");
        sb.append(f3);
        sb.append(", alpha = ");
        sb.append(f4);
        sb.append(" outside the range for ");
        sb.append(c0fbe);
        String strRelease = StringBuilderCache.release(sb);
        strRelease.toString();
        throw new IllegalArgumentException(strRelease);
    }
}
