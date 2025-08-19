package X;

import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0EUV, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0EUV {
    public static final float[] LIZ = C0EUY.LIZ();
    public static final float[] LIZIZ = C0EUY.LIZ();
    public static final float[] LIZJ = C0EUY.LIZ();

    static {
        float f = 1;
        double d = 2.0f;
        C0EX3.LIZ(f / ((float) Math.sqrt(d)), f / ((float) Math.sqrt(d)));
    }

    public static final void LIZ(float[] fastReset) {
        Intrinsics.checkNotNullParameter(fastReset, "$this$fastReset");
        LIZIZ(fastReset, LIZJ);
    }

    public static final void LIZIZ(float[] fastSetFrom, float[] other) {
        Intrinsics.checkNotNullParameter(fastSetFrom, "$this$fastSetFrom");
        Intrinsics.checkNotNullParameter(other, "other");
        ArraysKt.copyInto$default(other, fastSetFrom, 0, 0, 0, 14, (Object) null);
    }

    public static final void LIZLLL(float f, float[] preRotate) {
        Intrinsics.checkNotNullParameter(preRotate, "$this$preRotate");
        if (Math.abs(f) < Float.MIN_VALUE) {
            return;
        }
        C0EUY.LJFF(f, preRotate);
    }

    public static final void LIZJ(float[] preConcat, float[] other) {
        Intrinsics.checkNotNullParameter(preConcat, "$this$preConcat");
        Intrinsics.checkNotNullParameter(other, "other");
        if (C369530EUa.LIZIZ(other)) {
            return;
        }
        if (C369530EUa.LIZIZ(preConcat)) {
            LIZIZ(preConcat, other);
            return;
        }
        float[] fArr = LIZ;
        LIZIZ(fArr, other);
        C0EUY.LJII(fArr, preConcat);
        LIZIZ(preConcat, fArr);
    }

    public static final void LJI(float[] setValues, float[] values) {
        Intrinsics.checkNotNullParameter(setValues, "$this$setValues");
        Intrinsics.checkNotNullParameter(values, "values");
        setValues[0] = values[0];
        setValues[4] = values[1];
        setValues[12] = values[2];
        setValues[1] = values[3];
        setValues[5] = values[4];
        setValues[13] = values[5];
        setValues[3] = values[6];
        setValues[7] = values[7];
        setValues[15] = values[8];
    }

    public static final void LJ(float[] preScale, float f, float f2) {
        Intrinsics.checkNotNullParameter(preScale, "$this$preScale");
        if (f == 1.0f && f2 == 1.0f) {
            return;
        }
        C0EUY.LJI(f, f2, 1.0f, preScale);
    }

    public static final void LJFF(float[] preTranslate, float f, float f2) {
        Intrinsics.checkNotNullParameter(preTranslate, "$this$preTranslate");
        if (Math.abs(f) < Float.MIN_VALUE && Math.abs(f2) < Float.MIN_VALUE) {
            return;
        }
        C0EUY.LJIIIIZZ(preTranslate, f, f2);
    }
}
