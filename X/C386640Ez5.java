package X;

import X.AbstractC386260EyT;
import androidx.compose.animation.core.Transition;
import kotlin.jvm.functions.Function1;

/* JADX WARN: Unknown type variable: S in type: kotlin.jvm.functions.Function1<? super S, ? extends T> */
/* JADX WARN: Unknown type variable: S in type: kotlin.jvm.functions.Function1<? super X.0EzB<S>, ? extends X.0EyJ<T>> */
/* renamed from: X.0Ez5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C386640Ez5<T, V extends AbstractC386260EyT> implements C0EV9<T> {
    public final Transition<S>.d<T, V> a;
    public Function1<? super InterfaceC386700EzB<S>, ? extends InterfaceC386160EyJ<T>> b;
    public Function1<? super S, ? extends T> c;
    public final /* synthetic */ Transition<S>.a<T, V> d;

    @Override // X.C0EV9
    public final T getValue() {
        LJI(Transition.this.LIZJ());
        return this.a.getValue();
    }

    /* JADX WARN: Unknown type variable: S in type: X.0EzB<S> */
    public final void LJI(InterfaceC386700EzB<S> interfaceC386700EzB) {
        T tInvoke = this.c.invoke(interfaceC386700EzB.LIZJ());
        if (Transition.this.LJ()) {
            ((Transition<S>.d<T, V>) this.a).LJIILL(this.c.invoke(interfaceC386700EzB.LIZ()), tInvoke, this.b.invoke(interfaceC386700EzB));
        } else {
            ((Transition<S>.d<T, V>) this.a).LJIILLIIL(tInvoke, this.b.invoke(interfaceC386700EzB));
        }
    }

    /* JADX WARN: Unknown type variable: S in type: kotlin.jvm.functions.Function1<? super S, ? extends T> */
    /* JADX WARN: Unknown type variable: S in type: kotlin.jvm.functions.Function1<? super X.0EzB<S>, ? extends X.0EyJ<T>> */
    public C386640Ez5(Transition.a aVar, Transition<S>.d<T, V> dVar, Function1<? super InterfaceC386700EzB<S>, ? extends InterfaceC386160EyJ<T>> function1, Function1<? super S, ? extends T> function12) {
        this.d = aVar;
        this.a = dVar;
        this.b = function1;
        this.c = function12;
    }
}
