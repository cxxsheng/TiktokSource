package X;

import Y.AObjectS17S0000000_8;
import android.graphics.Matrix;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import io.github.alexzhirkevich.compottie.internal.animation.AnimatedGradient;
import io.github.alexzhirkevich.compottie.internal.animation.AnimatedVector2;
import io.github.alexzhirkevich.compottie.internal.helpers.GradientColors;
import io.github.alexzhirkevich.compottie.internal.helpers.GradientType;
import java.util.Arrays;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ETd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C369300ETd {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(new AObjectS17S0000000_8(33));

    public static final Shader LIZ(byte b, AnimatedVector2 startPoint, AnimatedVector2 endPoint, GradientColors colors, C0EV2 state, final float[] matrix, C23614096z cache) {
        Intrinsics.checkNotNullParameter(startPoint, "startPoint");
        Intrinsics.checkNotNullParameter(endPoint, "endPoint");
        Intrinsics.checkNotNullParameter(colors, "colors");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(matrix, "matrix");
        Intrinsics.checkNotNullParameter(cache, "cache");
        long j = startPoint.LIZIZ(state).LIZ;
        long j2 = endPoint.LIZIZ(state).LIZ;
        AnimatedGradient animatedGradient = colors.LIZ;
        animatedGradient.LIZIZ = colors.LIZIZ;
        C0ETT c0ettLIZIZ = animatedGradient.LIZIZ(state);
        GradientType.Companion.getClass();
        final int i = 0;
        if (b == GradientType.LIZIZ) {
            final long jLIZ = C0EX3.LIZ(C0EYM.LIZLLL(j), C0EYM.LJ(j));
            final long jLIZ2 = C0EX3.LIZ(C0EYM.LIZLLL(j2), C0EYM.LJ(j2));
            final List<C0FBA> list = c0ettLIZIZ.LIZIZ;
            final List<Float> list2 = c0ettLIZIZ.LIZ;
            return cache.LIZ((((((C0EYM.LJFF(jLIZ) * 31) + C0EYM.LJFF(jLIZ2)) * 31) + list.hashCode()) * 31 * 31) + Arrays.hashCode(matrix), true, new Function0() { // from class: X.0EUh
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    long j3 = jLIZ;
                    long j4 = jLIZ2;
                    List colors2 = list;
                    List colorStops = list2;
                    int i2 = i;
                    float[] matrix2 = matrix;
                    Matrix matrix3 = C0ET3.LIZ;
                    Intrinsics.checkNotNullParameter(colors2, "colors");
                    Intrinsics.checkNotNullParameter(colorStops, "colorStops");
                    Intrinsics.checkNotNullParameter(matrix2, "matrix");
                    Shader shaderLIZ = C0EV0.LIZ(i2, colors2, colorStops, j3, j4);
                    Matrix matrix4 = C0ET3.LIZ;
                    C369760EUx.LIZIZ(matrix4, matrix2);
                    shaderLIZ.setLocalMatrix(matrix4);
                    return shaderLIZ;
                }
            });
        }
        final float fHypot = (float) Math.hypot(C0EYM.LIZLLL(j2) - C0EYM.LIZLLL(j), C0EYM.LJ(j2) - C0EYM.LJ(j));
        final long jLIZ3 = C0EX3.LIZ(C0EYM.LIZLLL(j), C0EYM.LJ(j));
        final List<C0FBA> list3 = c0ettLIZIZ.LIZIZ;
        final List<Float> list4 = c0ettLIZIZ.LIZ;
        final int i2 = 0;
        return cache.LIZ((((((C0EYM.LJFF(jLIZ3) * 31) + Float.floatToIntBits(fHypot)) * 31) + list3.hashCode()) * 31 * 31) + Arrays.hashCode(matrix), false, new Function0() { // from class: X.0EUz
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                long j3 = jLIZ3;
                float f = fHypot;
                List colors2 = list3;
                List colorStops = list4;
                int i3 = i2;
                float[] matrix2 = matrix;
                Matrix matrix3 = C0ET3.LIZ;
                Intrinsics.checkNotNullParameter(colors2, "colors");
                Intrinsics.checkNotNullParameter(colorStops, "colorStops");
                Intrinsics.checkNotNullParameter(matrix2, "matrix");
                C0EV1.LIZLLL(colors2, colorStops);
                int iLIZ = C0EV1.LIZ(colors2);
                RadialGradient radialGradient = new RadialGradient(C0EYM.LIZLLL(j3), C0EYM.LJ(j3), f, C0EV1.LIZIZ(iLIZ, colors2), C0EV1.LIZJ(iLIZ, colorStops, colors2), C1CIZ.LIZ(i3));
                Matrix matrix4 = C0ET3.LIZ;
                C369760EUx.LIZIZ(matrix4, matrix2);
                radialGradient.setLocalMatrix(matrix4);
                return radialGradient;
            }
        });
    }
}
