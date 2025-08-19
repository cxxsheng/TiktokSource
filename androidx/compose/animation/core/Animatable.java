package androidx.compose.animation.core;

import X.AbstractC386260EyT;
import X.C373210EdQ;
import X.C385960Exz;
import X.C386170EyK;
import X.C386310EyY;
import X.C386420Eyj;
import X.C386450Eym;
import X.C386480Eyp;
import X.C386500Eyr;
import X.C386560Eyx;
import X.C386710EzC;
import X.C388910F6o;
import X.InterfaceC386000Ey3;
import X.InterfaceC386270EyU;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes54.dex */
public final class Animatable<T, V extends AbstractC386260EyT> {
    public final InterfaceC386270EyU<T, V> LIZ;
    public final T LIZIZ;
    public final C386420Eyj<T, V> LIZJ;
    public final ParcelableSnapshotMutableState LIZLLL;
    public final ParcelableSnapshotMutableState LJ;
    public final C386710EzC LJFF;
    public final C386310EyY<T> LJI;
    public final V LJII;
    public final V LJIIIIZZ;
    public final V LJIIIZ;
    public final V LJIIJ;

    public final T LIZLLL() {
        return this.LIZJ.getValue();
    }

    public final void LIZJ() {
        C386420Eyj<T, V> c386420Eyj = this.LIZJ;
        c386420Eyj.c.LIZLLL();
        c386420Eyj.d = Long.MIN_VALUE;
        this.LIZLLL.setValue(Boolean.FALSE);
    }

    public final Object LJFF(Continuation<? super Unit> continuation) {
        Object objLIZ = C386710EzC.LIZ(this.LJFF, new Animatable$stop$2(this, null), continuation);
        if (objLIZ == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return objLIZ;
        }
        return Unit.INSTANCE;
    }

    public final T LIZIZ(T t2) {
        if (Intrinsics.areEqual(this.LJIIIZ, this.LJII) && Intrinsics.areEqual(this.LJIIJ, this.LJIIIIZZ)) {
            return t2;
        }
        V vInvoke = this.LIZ.LIZ().invoke(t2);
        int iLIZIZ = vInvoke.LIZIZ();
        boolean z = false;
        for (int i = 0; i < iLIZIZ; i++) {
            if (vInvoke.LIZ(i) < this.LJIIIZ.LIZ(i) || vInvoke.LIZ(i) > this.LJIIJ.LIZ(i)) {
                vInvoke.LJ(RangesKt___RangesKt.coerceIn(vInvoke.LIZ(i), this.LJIIIZ.LIZ(i), this.LJIIJ.LIZ(i)), i);
                z = true;
            }
        }
        if (z) {
            return this.LIZ.LIZIZ().invoke(vInvoke);
        }
        return t2;
    }

    public final Object LJ(T t2, Continuation<? super Unit> continuation) {
        Object objLIZ = C386710EzC.LIZ(this.LJFF, new Animatable$snapTo$2(this, t2, null), continuation);
        if (objLIZ == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return objLIZ;
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Animatable(Object obj, InterfaceC386270EyU interfaceC386270EyU, Object obj2) {
        V v;
        V v2;
        this.LIZ = interfaceC386270EyU;
        this.LIZIZ = obj2;
        C386420Eyj<T, V> c386420Eyj = new C386420Eyj<>(interfaceC386270EyU, obj, null, 60);
        this.LIZJ = c386420Eyj;
        Boolean bool = Boolean.FALSE;
        C388910F6o.LJIILIIL();
        this.LIZLLL = C388910F6o.LJ(bool, C385960Exz.LIZ);
        C388910F6o.LJIILIIL();
        this.LJ = C388910F6o.LJ(obj, C385960Exz.LIZ);
        this.LJFF = new C386710EzC();
        this.LJI = new C386310EyY<>(obj2, 3);
        V v3 = c386420Eyj.c;
        if (v3 instanceof C373210EdQ) {
            v = C386450Eym.LJ;
        } else if (v3 instanceof C386500Eyr) {
            v = C386450Eym.LJFF;
        } else if (v3 instanceof C386480Eyp) {
            v = C386450Eym.LJI;
        } else {
            v = C386450Eym.LJII;
        }
        Intrinsics.checkNotNull(v, "null cannot be cast to non-null type V of androidx.compose.animation.core.Animatable");
        this.LJII = v;
        V v4 = c386420Eyj.c;
        if (v4 instanceof C373210EdQ) {
            v2 = C386450Eym.LIZ;
        } else if (v4 instanceof C386500Eyr) {
            v2 = C386450Eym.LIZIZ;
        } else if (v4 instanceof C386480Eyp) {
            v2 = C386450Eym.LIZJ;
        } else {
            v2 = C386450Eym.LIZLLL;
        }
        Intrinsics.checkNotNull(v2, "null cannot be cast to non-null type V of androidx.compose.animation.core.Animatable");
        this.LJIIIIZZ = v2;
        this.LJIIIZ = v;
        this.LJIIJ = v2;
    }

    public /* synthetic */ Animatable(Object obj, C386560Eyx c386560Eyx, Object obj2, int i) {
        this(obj, c386560Eyx, (i & 4) != 0 ? null : obj2);
    }

    public static Object LIZ(Animatable animatable, Object obj, InterfaceC386000Ey3 interfaceC386000Ey3, Function1 function1, Continuation continuation, int i) {
        T tInvoke;
        InterfaceC386000Ey3 interfaceC386000Ey32 = interfaceC386000Ey3;
        if ((i & 2) != 0) {
            interfaceC386000Ey32 = animatable.LJI;
        }
        Function1 function12 = null;
        if ((i & 4) != 0) {
            tInvoke = animatable.LIZ.LIZIZ().invoke(animatable.LIZJ.c);
        } else {
            tInvoke = null;
        }
        if ((i & 8) == 0) {
            function12 = function1;
        }
        Object objLIZLLL = animatable.LIZLLL();
        InterfaceC386270EyU<T, V> interfaceC386270EyU = animatable.LIZ;
        return C386710EzC.LIZ(animatable.LJFF, new Animatable$runAnimation$2(animatable, tInvoke, new C386170EyK(interfaceC386000Ey32, interfaceC386270EyU, objLIZLLL, obj, (AbstractC386260EyT) interfaceC386270EyU.LIZ().invoke(tInvoke)), animatable.LIZJ.d, function12, null), continuation);
    }
}
