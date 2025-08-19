package X;

import com.bytedance.memoryx.StringBuilderCache;
import io.github.alexzhirkevich.compottie.AnimateLottieCompositionAsStateKt$animateLottieCompositionAsState$3$1;
import io.github.alexzhirkevich.compottie.LottieAnimatableImpl;
import io.github.alexzhirkevich.compottie.LottieCancellationBehavior;
import io.github.alexzhirkevich.compottie.LottieComposition;
import kotlin.jvm.functions.Function2;

/* renamed from: X.0Ewi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C385170Ewi {
    /* JADX WARN: Multi-variable type inference failed */
    public static final LottieAnimatableImpl LIZ(LottieComposition lottieComposition, boolean z, boolean z2, boolean z3, AbstractC385380Ex3 abstractC385380Ex3, float f, int i, LottieCancellationBehavior lottieCancellationBehavior, boolean z4, C0F5S c0f5s, int i2, int i3) {
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13 = z4;
        LottieCancellationBehavior lottieCancellationBehavior2 = lottieCancellationBehavior;
        int iIntValue = i;
        boolean z14 = z;
        boolean z15 = z3;
        boolean z16 = z2;
        float fLIZIZ = f;
        AbstractC385380Ex3 abstractC385380Ex32 = abstractC385380Ex3;
        c0f5s.LJIILJJIL(612389544);
        if ((i3 & 2) != 0) {
            z14 = true;
        }
        if ((i3 & 4) != 0) {
            z16 = true;
        }
        if ((i3 & 8) != 0) {
            z15 = false;
        }
        if ((i3 & 16) != 0) {
            abstractC385380Ex32 = null;
        }
        if ((i3 & 32) != 0) {
            if (lottieComposition != null) {
                fLIZIZ = lottieComposition.LIZLLL.LIZIZ();
            } else {
                fLIZIZ = 1.0f;
            }
        }
        if ((i3 & 64) != 0) {
            if (lottieComposition != null) {
                iIntValue = ((Number) lottieComposition.LIZJ.getValue()).intValue();
            } else {
                iIntValue = 1;
            }
        }
        if ((i3 & 128) != 0) {
            lottieCancellationBehavior2 = LottieCancellationBehavior.Immediately;
        }
        if ((i3 & 256) != 0) {
            z13 = false;
        }
        if (iIntValue > 0) {
            if (!Float.isInfinite(fLIZIZ) && !Float.isNaN(fLIZIZ)) {
                c0f5s.LJIILJJIL(37972966);
                c0f5s.LJIILJJIL(1981856131);
                Object objLJII = c0f5s.LJII();
                C0F5S.LIZ.getClass();
                Object obj = C0F5X.LIZIZ;
                if (objLJII == obj) {
                    objLJII = new LottieAnimatableImpl();
                    c0f5s.LJIILIIL(objLJII);
                }
                LottieAnimatableImpl lottieAnimatableImpl = (LottieAnimatableImpl) objLJII;
                c0f5s.LJJIJIIJI();
                c0f5s.LJJIJIIJI();
                c0f5s.LJIILJJIL(-432103323);
                Object objLJII2 = c0f5s.LJII();
                if (objLJII2 == obj) {
                    Boolean boolValueOf = Boolean.valueOf(z14);
                    C388910F6o.LJIILIIL();
                    objLJII2 = C388910F6o.LJ(boolValueOf, C385960Exz.LIZ);
                    c0f5s.LJIILIIL(objLJII2);
                }
                AnonymousClass0974 anonymousClass0974 = (AnonymousClass0974) objLJII2;
                c0f5s.LJJIJIIJI();
                boolean z17 = true;
                Object[] objArr = {lottieComposition, Boolean.valueOf(z14), abstractC385380Ex32, Float.valueOf(fLIZIZ), Integer.valueOf(iIntValue)};
                c0f5s.LJIILJJIL(-432097652);
                if ((((i2 & 112) ^ 48) <= 32 || !c0f5s.LJJII(z14)) && (i2 & 48) != 32) {
                    z5 = false;
                } else {
                    z5 = true;
                }
                if ((((i2 & 896) ^ 384) <= 256 || !c0f5s.LJJII(z16)) && (i2 & 384) != 256) {
                    z6 = false;
                } else {
                    z6 = true;
                }
                boolean zLJIIJJI = z5 | z6 | c0f5s.LJIIJJI(lottieAnimatableImpl);
                if ((((i2 & 14) ^ 6) <= 4 || !c0f5s.LJIIJJI(lottieComposition)) && (i2 & 6) != 4) {
                    z7 = false;
                } else {
                    z7 = true;
                }
                boolean z18 = zLJIIJJI | z7;
                if ((((3670016 & i2) ^ 1572864) <= 1048576 || !c0f5s.LJJIIJ(iIntValue)) && (1572864 & i2) != 1048576) {
                    z8 = false;
                } else {
                    z8 = true;
                }
                boolean z19 = z18 | z8;
                if ((((i2 & 7168) ^ 3072) <= 2048 || !c0f5s.LJJII(z15)) && (i2 & 3072) != 2048) {
                    z9 = false;
                } else {
                    z9 = true;
                }
                boolean z20 = z19 | z9;
                if ((((458752 & i2) ^ 196608) <= 131072 || !c0f5s.LJJIII(fLIZIZ)) && (196608 & i2) != 131072) {
                    z10 = false;
                } else {
                    z10 = true;
                }
                boolean z21 = z20 | z10;
                if ((((57344 & i2) ^ 24576) <= 16384 || !c0f5s.LJIIJJI(abstractC385380Ex32)) && (i2 & 24576) != 16384) {
                    z11 = false;
                } else {
                    z11 = true;
                }
                boolean z22 = z21 | z11;
                if ((((29360128 & i2) ^ 12582912) <= 8388608 || !c0f5s.LJIIJJI(lottieCancellationBehavior2)) && (12582912 & i2) != 8388608) {
                    z12 = false;
                } else {
                    z12 = true;
                }
                boolean z23 = z22 | z12;
                if ((((234881024 & i2) ^ 100663296) <= 67108864 || !c0f5s.LJJII(z13)) && (i2 & 100663296) != 67108864) {
                    z17 = false;
                }
                boolean z24 = z23 | z17;
                Object objLJII3 = c0f5s.LJII();
                if (z24 || objLJII3 == obj) {
                    boolean z25 = z14;
                    boolean z26 = z16;
                    objLJII3 = new AnimateLottieCompositionAsStateKt$animateLottieCompositionAsState$3$1(z25, z26, lottieAnimatableImpl, lottieComposition, iIntValue, z15, fLIZIZ, abstractC385380Ex32, lottieCancellationBehavior2, z13, anonymousClass0974, null);
                    c0f5s.LJIILIIL(objLJII3);
                }
                c0f5s.LJJIJIIJI();
                C385290Ewu.LJ(objArr, (Function2) objLJII3, c0f5s);
                c0f5s.LJJIJIIJI();
                return lottieAnimatableImpl;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Speed must be a finite number. It is ");
            sb.append(fLIZIZ);
            sb.append('.');
            String strRelease = StringBuilderCache.release(sb);
            strRelease.toString();
            throw new IllegalArgumentException(strRelease);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("Iterations must be a positive number (");
        sb2.append(iIntValue);
        sb2.append(").");
        String strRelease2 = StringBuilderCache.release(sb2);
        strRelease2.toString();
        throw new IllegalArgumentException(strRelease2);
    }
}
