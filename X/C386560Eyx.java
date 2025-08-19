package X;

import X.AbstractC386260EyT;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0Eyx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C386560Eyx<T, V extends AbstractC386260EyT> implements InterfaceC386270EyU<T, V> {
    public final Function1<T, V> LIZ;
    public final Function1<V, T> LIZIZ;

    @Override // X.InterfaceC386270EyU
    public final Function1<T, V> LIZ() {
        return this.LIZ;
    }

    @Override // X.InterfaceC386270EyU
    public final Function1<V, T> LIZIZ() {
        return this.LIZIZ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C386560Eyx(Function1<? super T, ? extends V> function1, Function1<? super V, ? extends T> function12) {
        this.LIZ = function1;
        this.LIZIZ = function12;
    }
}
