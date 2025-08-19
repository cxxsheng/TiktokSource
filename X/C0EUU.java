package X;

import io.github.alexzhirkevich.compottie.internal.animation.AnimatedNumber;
import io.github.alexzhirkevich.compottie.internal.animation.AnimatedVector2;
import java.util.List;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0EUU, reason: invalid class name */
/* loaded from: classes54.dex */
public abstract class C0EUU {
    public final float[] LIZ = C0EUY.LIZ();
    public final float[] LIZIZ = C0EUY.LIZ();
    public final float[] LIZJ = C0EUY.LIZ();
    public final float[] LIZLLL = C0EUY.LIZ();
    public final float[] LJ = new float[9];

    public abstract AnimatedVector2 LIZLLL();

    public boolean LJIJ(C0EV2 state) {
        Intrinsics.checkNotNullParameter(state, "state");
        return false;
    }

    public abstract AnimatedNumber LJJ();

    public abstract AnimatedVector2 LJJI();

    public abstract AnimatedNumber LJJIFFI();

    public AnimatedNumber LJJII() {
        return null;
    }

    public AnimatedNumber LJJIII() {
        return null;
    }

    public AnimatedNumber LJJIIJ() {
        return null;
    }

    public abstract AnimatedVector2 LJJIIJZLJL();

    public abstract AnimatedNumber LJJIIZ();

    public abstract AnimatedNumber LJJIIZI();

    public final float[] LJJIJ(C0EV2 state) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        float fSin;
        Intrinsics.checkNotNullParameter(state, "state");
        C0EUV.LIZ(this.LIZ);
        if (LJIJ(state)) {
            return this.LIZ;
        }
        C0EYM c0eymLIZIZ = LJJI().LIZIZ(state);
        long j = c0eymLIZIZ.LIZ;
        C0EUV.LJFF(this.LIZ, C0EYM.LIZLLL(j), C0EYM.LJ(j));
        long j2 = c0eymLIZIZ.LIZ;
        if (state.LJIIL.LJI()) {
            if (!C0EYM.LIZIZ(j2, C0EYM.LIZIZ)) {
                float fLIZLLL = C0EYM.LIZLLL(j2);
                float fLJ = C0EYM.LJ(j2);
                float f = state.LIZLLL + 0.1f;
                AnimatedVector2 animatedVector2LJJI = LJJI();
                float f2 = state.LIZLLL;
                try {
                    state.LIZLLL = f;
                    long j3 = animatedVector2LJJI.LIZIZ(state).LIZ;
                    state.LIZLLL = f2;
                    C0EUV.LIZLLL(((float) Math.atan2(C0EYM.LJ(j3) - fLJ, C0EYM.LIZLLL(j3) - fLIZLLL)) / C369340ETh.LIZ, this.LIZ);
                } catch (Throwable th) {
                    state.LIZLLL = f2;
                    throw th;
                }
            }
        } else {
            Float fLIZIZ = LJJIFFI().LIZIZ(state);
            if (fLIZIZ.floatValue() == 0.0f) {
                z = true;
            } else {
                z = false;
            }
            if (!(!z)) {
                fLIZIZ = null;
            }
            Float f3 = fLIZIZ;
            if (f3 != null) {
                C0EUV.LIZLLL(f3.floatValue(), this.LIZ);
            }
        }
        AnimatedNumber animatedNumberLJJII = LJJII();
        if (animatedNumberLJJII != null) {
            float[] preRotateX = this.LIZ;
            float fFloatValue = animatedNumberLJJII.LIZIZ(state).floatValue();
            Intrinsics.checkNotNullParameter(preRotateX, "$this$preRotateX");
            if (Math.abs(fFloatValue) >= Float.MIN_VALUE) {
                float[] fArr = C0EUV.LIZIZ;
                C0EUV.LIZ(fArr);
                double d = (fFloatValue * 3.141592653589793d) / 180.0d;
                float fCos = (float) Math.cos(d);
                float fSin2 = (float) Math.sin(d);
                float f4 = fArr[1];
                float f5 = fArr[2];
                float f6 = (f4 * fCos) - (f5 * fSin2);
                float f7 = (f4 * fSin2) + (f5 * fCos);
                float f8 = fArr[5];
                float f9 = fArr[6];
                float f10 = (f8 * fCos) - (f9 * fSin2);
                float f11 = (f8 * fSin2) + (f9 * fCos);
                float f12 = fArr[9];
                float f13 = fArr[10];
                float f14 = (f12 * fCos) - (f13 * fSin2);
                float f15 = fArr[13];
                float f16 = fArr[14];
                fArr[1] = f6;
                fArr[2] = f7;
                fArr[5] = f10;
                fArr[6] = f11;
                fArr[9] = f14;
                fArr[10] = (f12 * fSin2) + (f13 * fCos);
                fArr[13] = (f15 * fCos) - (f16 * fSin2);
                fArr[14] = (f15 * fSin2) + (f16 * fCos);
                C0EUV.LIZJ(preRotateX, fArr);
            }
        }
        AnimatedNumber animatedNumberLJJIII = LJJIII();
        if (animatedNumberLJJIII != null) {
            float[] preRotateY = this.LIZ;
            float fFloatValue2 = animatedNumberLJJIII.LIZIZ(state).floatValue();
            Intrinsics.checkNotNullParameter(preRotateY, "$this$preRotateY");
            if (Math.abs(fFloatValue2) >= Float.MIN_VALUE) {
                float[] fArr2 = C0EUV.LIZIZ;
                C0EUV.LIZ(fArr2);
                double d2 = (fFloatValue2 * 3.141592653589793d) / 180.0d;
                float fCos2 = (float) Math.cos(d2);
                float fSin3 = (float) Math.sin(d2);
                float f17 = fArr2[0];
                float f18 = fArr2[2];
                float f19 = (f17 * fCos2) + (f18 * fSin3);
                float f20 = ((-f17) * fSin3) + (f18 * fCos2);
                float f21 = fArr2[4];
                float f22 = fArr2[6];
                float f23 = (f21 * fCos2) + (f22 * fSin3);
                float f24 = ((-f21) * fSin3) + (f22 * fCos2);
                float f25 = fArr2[8];
                float f26 = fArr2[10];
                float f27 = (f25 * fCos2) + (f26 * fSin3);
                float f28 = ((-f25) * fSin3) + (f26 * fCos2);
                float f29 = fArr2[12];
                float f30 = fArr2[14];
                fArr2[0] = f19;
                fArr2[2] = f20;
                fArr2[4] = f23;
                fArr2[6] = f24;
                fArr2[8] = f27;
                fArr2[10] = f28;
                fArr2[12] = (f29 * fCos2) + (f30 * fSin3);
                fArr2[14] = ((-f29) * fSin3) + (f30 * fCos2);
                C0EUV.LIZJ(preRotateY, fArr2);
            }
        }
        AnimatedNumber animatedNumberLJJIIJ = LJJIIJ();
        if (animatedNumberLJJIIJ != null) {
            float[] preRotateZ = this.LIZ;
            float fFloatValue3 = animatedNumberLJJIIJ.LIZIZ(state).floatValue();
            Intrinsics.checkNotNullParameter(preRotateZ, "$this$preRotateZ");
            if (Math.abs(fFloatValue3) >= Float.MIN_VALUE) {
                float[] fArr3 = C0EUV.LIZIZ;
                C0EUV.LIZ(fArr3);
                C0EUY.LJFF(fFloatValue3, fArr3);
                C0EUV.LIZJ(preRotateZ, fArr3);
            }
        }
        Float fLIZIZ2 = LJJIIZ().LIZIZ(state);
        float fCos3 = 0.0f;
        if (fLIZIZ2.floatValue() == 0.0f) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!(!z2)) {
            fLIZIZ2 = null;
        }
        Float f31 = fLIZIZ2;
        if (f31 != null) {
            float fFloatValue4 = f31.floatValue();
            float fFloatValue5 = LJJIIZI().LIZIZ(state).floatValue();
            if (fFloatValue5 == 0.0f) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (!z3) {
                fCos3 = (float) Math.cos(((-fFloatValue5) + 90) * C369340ETh.LIZ);
            }
            if (fFloatValue5 == 0.0f) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (z4) {
                fSin = 1.0f;
            } else {
                fSin = (float) Math.sin(((-fFloatValue5) + 90) * C369340ETh.LIZ);
            }
            float fTan = (float) Math.tan(fFloatValue4 * C369340ETh.LIZ);
            ArraysKt___ArraysJvmKt.fill$default(this.LJ, 0.0f, 0, 0, 6, (Object) null);
            float[] fArr4 = this.LJ;
            fArr4[0] = fCos3;
            fArr4[1] = fSin;
            float f32 = -fSin;
            fArr4[3] = f32;
            fArr4[4] = fCos3;
            fArr4[8] = 1.0f;
            C0EUV.LJI(this.LIZIZ, fArr4);
            ArraysKt___ArraysJvmKt.fill$default(this.LJ, 0.0f, 0, 0, 6, (Object) null);
            float[] fArr5 = this.LJ;
            fArr5[0] = 1.0f;
            fArr5[3] = fTan;
            fArr5[4] = 1.0f;
            fArr5[8] = 1.0f;
            C0EUV.LJI(this.LIZJ, fArr5);
            ArraysKt___ArraysJvmKt.fill$default(this.LJ, 0.0f, 0, 0, 6, (Object) null);
            float[] fArr6 = this.LJ;
            fArr6[0] = fCos3;
            fArr6[1] = f32;
            fArr6[3] = fSin;
            fArr6[4] = fCos3;
            fArr6[8] = 1.0f;
            C0EUV.LJI(this.LIZLLL, fArr6);
            C0EUV.LIZJ(this.LIZJ, this.LIZIZ);
            C0EUV.LIZJ(this.LIZLLL, this.LIZJ);
            C0EUV.LIZJ(this.LIZ, this.LIZLLL);
        }
        AnimatedVector2 animatedVector2LJJIIJZLJL = LJJIIJZLJL();
        List<Float> list = C0EUE.LIZ;
        Intrinsics.checkNotNullParameter(animatedVector2LJJIIJZLJL, "<this>");
        long j4 = animatedVector2LJJIIJZLJL.LIZIZ(state).LIZ;
        long jLIZ = C0EX3.LIZ(C0EYM.LIZLLL(j4) / 100.0f, C0EYM.LJ(j4) / 100.0f);
        C0EUV.LJ(this.LIZ, C0EYM.LIZLLL(jLIZ), C0EYM.LJ(jLIZ));
        long j5 = LIZLLL().LIZIZ(state).LIZ;
        C0EUV.LJFF(this.LIZ, -C0EYM.LIZLLL(j5), -C0EYM.LJ(j5));
        return this.LIZ;
    }
}
