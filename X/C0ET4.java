package X;

import Y.AObjectS490S0100000_8;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ET4, reason: invalid class name */
/* loaded from: classes54.dex */
public abstract class C0ET4<T> implements C0ET6<T> {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(new AObjectS490S0100000_8(this, 57));

    public abstract String LJFF();

    public abstract T LJII(Object obj);

    public final C0ET7 LJI() {
        return (C0ET7) this.LIZ.getValue();
    }

    @Override // X.C0ET6
    public T LIZIZ(C0EV2 state) {
        Intrinsics.checkNotNullParameter(state, "state");
        Object objLIZ = LJI().LIZ(this, state);
        if (objLIZ instanceof C0ET6) {
            T t2 = (T) ((C0ET6) objLIZ).LIZIZ(state);
            Intrinsics.checkNotNull(t2, "null cannot be cast to non-null type T of io.github.alexzhirkevich.compottie.internal.animation.ExpressionProperty");
            return t2;
        }
        return LJII(objLIZ);
    }
}
