package androidx.compose.animation.core;

import X.AbstractC386260EyT;
import X.C386170EyK;
import X.C386420Eyj;
import X.C386430Eyk;
import X.C386560Eyx;
import X.InterfaceC373180EdN;
import X.InterfaceC384990EwQ;
import X.InterfaceC386000Ey3;
import X.InterfaceC386270EyU;
import X.InterfaceC386460Eyn;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS481S0200000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes54.dex */
public final class SuspendAnimationKt {
    public static final float LJI(CoroutineContext coroutineContext) {
        InterfaceC373180EdN interfaceC373180EdN = (InterfaceC373180EdN) coroutineContext.get(InterfaceC373180EdN.LJ);
        if (interfaceC373180EdN != null) {
            float scaleFactor = interfaceC373180EdN.getScaleFactor();
            if (scaleFactor < 0.0f) {
                "negative scale factor".toString();
                throw new IllegalStateException("negative scale factor");
            }
            return scaleFactor;
        }
        return 1.0f;
    }

    public static final <T, V extends AbstractC386260EyT> void LJII(C386430Eyk<T, V> c386430Eyk, C386420Eyj<T, V> c386420Eyj) {
        c386420Eyj.b.setValue(c386430Eyk.LIZIZ());
        V v = c386420Eyj.c;
        V v2 = c386430Eyk.LJFF;
        int iLIZIZ = v.LIZIZ();
        for (int i = 0; i < iLIZIZ; i++) {
            v.LJ(v2.LIZ(i), i);
        }
        c386420Eyj.e = c386430Eyk.LJII;
        c386420Eyj.d = c386430Eyk.LJI;
        c386420Eyj.f = ((Boolean) c386430Eyk.LJIIIIZZ.getValue()).booleanValue();
    }

    public static Object LIZIZ(float f, InterfaceC386000Ey3 interfaceC386000Ey3, Function2 function2, Continuation continuation) {
        AbstractC386260EyT abstractC386260EyTLIZJ;
        C386560Eyx c386560Eyx = VectorConvertersKt.LIZ;
        Float fBoxFloat = Boxing.boxFloat(0.0f);
        Float fBoxFloat2 = Boxing.boxFloat(f);
        Float fBoxFloat3 = Boxing.boxFloat(0.0f);
        if (fBoxFloat3 == null || (abstractC386260EyTLIZJ = (AbstractC386260EyT) c386560Eyx.LIZ.invoke(fBoxFloat3)) == null) {
            abstractC386260EyTLIZJ = ((AbstractC386260EyT) c386560Eyx.LIZ.invoke(fBoxFloat)).LIZJ();
            Intrinsics.checkNotNull(abstractC386260EyTLIZJ, "null cannot be cast to non-null type T of androidx.compose.animation.core.AnimationVectorsKt.newInstance");
        }
        Object objLIZ = LIZ(new C386420Eyj(c386560Eyx, fBoxFloat, abstractC386260EyTLIZJ, 56), new C386170EyK(interfaceC386000Ey3, c386560Eyx, fBoxFloat, fBoxFloat2, abstractC386260EyTLIZJ), Long.MIN_VALUE, new ALambdaS481S0200000_8(function2, (Function2<Object, Object, Unit>) c386560Eyx, (InterfaceC386270EyU<Object, Object>) 7), continuation);
        if (objLIZ != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            objLIZ = Unit.INSTANCE;
        }
        if (objLIZ != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return Unit.INSTANCE;
        }
        return objLIZ;
    }

    public static final <T, V extends AbstractC386260EyT> Object LIZJ(C386420Eyj<T, V> c386420Eyj, final InterfaceC384990EwQ<T> interfaceC384990EwQ, boolean z, Function1<? super C386430Eyk<T, V>, Unit> function1, Continuation<? super Unit> continuation) {
        long j;
        final T value = c386420Eyj.getValue();
        final V v = c386420Eyj.c;
        final InterfaceC386270EyU<T, V> interfaceC386270EyU = c386420Eyj.a;
        InterfaceC386460Eyn<T, V> interfaceC386460Eyn = new InterfaceC386460Eyn<T, V>(interfaceC384990EwQ, interfaceC386270EyU, value, v) { // from class: X.0EyP
            public final InterfaceC386240EyR<V> LIZ;
            public final InterfaceC386270EyU<T, V> LIZIZ;
            public final T LIZJ;
            public final V LIZLLL;
            public final V LJ;
            public final V LJFF;
            public final T LJI;
            public final long LJII;

            @Override // X.InterfaceC386460Eyn
            public final /* synthetic */ boolean LIZ(long j2) {
                return C386010Ey4.LIZ(this, j2);
            }

            @Override // X.InterfaceC386460Eyn
            public final boolean isInfinite() {
                return false;
            }

            @Override // X.InterfaceC386460Eyn
            public final long LIZJ() {
                return this.LJII;
            }

            @Override // X.InterfaceC386460Eyn
            public final InterfaceC386270EyU<T, V> LIZLLL() {
                return this.LIZIZ;
            }

            @Override // X.InterfaceC386460Eyn
            public final T LJFF() {
                return this.LJI;
            }

            @Override // X.InterfaceC386460Eyn
            public final V LIZIZ(long j2) {
                if (!C386010Ey4.LIZ(this, j2)) {
                    return (V) this.LIZ.LIZIZ(j2, this.LIZLLL, this.LJ);
                }
                return this.LJFF;
            }

            @Override // X.InterfaceC386460Eyn
            public final T LJ(long j2) {
                if (!C386010Ey4.LIZ(this, j2)) {
                    return (T) this.LIZIZ.LIZIZ().invoke(this.LIZ.LIZJ(j2, this.LIZLLL, this.LJ));
                }
                return this.LJI;
            }

            {
                C386230EyQ c386230EyQLIZ = interfaceC384990EwQ.LIZ();
                this.LIZ = c386230EyQLIZ;
                this.LIZIZ = interfaceC386270EyU;
                this.LIZJ = value;
                V vInvoke = interfaceC386270EyU.LIZ().invoke(value);
                this.LIZLLL = vInvoke;
                this.LJ = (V) C386210EyO.LIZ(v);
                this.LJI = (T) interfaceC386270EyU.LIZIZ().invoke(c386230EyQLIZ.LJ(vInvoke, v));
                long jLIZLLL = c386230EyQLIZ.LIZLLL(vInvoke, v);
                this.LJII = jLIZLLL;
                V v2 = (V) C386210EyO.LIZ(c386230EyQLIZ.LIZIZ(jLIZLLL, vInvoke, v));
                this.LJFF = v2;
                int iLIZIZ = v2.LIZIZ();
                for (int i = 0; i < iLIZIZ; i++) {
                    V v3 = this.LJFF;
                    v3.LJ(RangesKt___RangesKt.coerceIn(v3.LIZ(i), -this.LIZ.LIZ(), this.LIZ.LIZ()), i);
                }
            }
        };
        if (z) {
            j = c386420Eyj.d;
        } else {
            j = Long.MIN_VALUE;
        }
        Object objLIZ = LIZ(c386420Eyj, interfaceC386460Eyn, j, function1, continuation);
        if (objLIZ == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return objLIZ;
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x013b  */
    /* JADX WARN: Type inference failed for: r15v0, types: [T, X.0Eyk] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final <T, V extends X.AbstractC386260EyT> java.lang.Object LIZ(X.C386420Eyj<T, V> r19, X.InterfaceC386460Eyn<T, V> r20, long r21, kotlin.jvm.functions.Function1<? super X.C386430Eyk<T, V>, kotlin.Unit> r23, kotlin.coroutines.Continuation<? super kotlin.Unit> r24) {
        /*
            Method dump skipped, instructions count: 317
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.animation.core.SuspendAnimationKt.LIZ(X.0Eyj, X.0Eyn, long, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static final <T, V extends AbstractC386260EyT> Object LIZLLL(C386420Eyj<T, V> c386420Eyj, T t2, InterfaceC386000Ey3<T> interfaceC386000Ey3, boolean z, Function1<? super C386430Eyk<T, V>, Unit> function1, Continuation<? super Unit> continuation) {
        long j;
        C386170EyK c386170EyK = new C386170EyK(interfaceC386000Ey3, c386420Eyj.a, c386420Eyj.getValue(), t2, c386420Eyj.c);
        if (z) {
            j = c386420Eyj.d;
        } else {
            j = Long.MIN_VALUE;
        }
        Object objLIZ = LIZ(c386420Eyj, c386170EyK, j, function1, continuation);
        if (objLIZ == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return objLIZ;
        }
        return Unit.INSTANCE;
    }

    public static final <T, V extends AbstractC386260EyT> void LJFF(C386430Eyk<T, V> c386430Eyk, long j, float f, InterfaceC386460Eyn<T, V> interfaceC386460Eyn, C386420Eyj<T, V> c386420Eyj, Function1<? super C386430Eyk<T, V>, Unit> function1) {
        long jLIZJ;
        if (f == 0.0f) {
            jLIZJ = interfaceC386460Eyn.LIZJ();
        } else {
            jLIZJ = (long) ((j - c386430Eyk.LIZJ) / f);
        }
        c386430Eyk.LJI = j;
        c386430Eyk.LJ.setValue(interfaceC386460Eyn.LJ(jLIZJ));
        c386430Eyk.LJFF = (V) interfaceC386460Eyn.LIZIZ(jLIZJ);
        if (interfaceC386460Eyn.LIZ(jLIZJ)) {
            c386430Eyk.LJII = c386430Eyk.LJI;
            c386430Eyk.LJIIIIZZ.setValue(Boolean.FALSE);
        }
        LJII(c386430Eyk, c386420Eyj);
        function1.invoke(c386430Eyk);
    }
}
