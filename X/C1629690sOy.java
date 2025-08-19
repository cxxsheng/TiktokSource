package X;

import io.reactivex.Maybe;
import io.reactivex.internal.disposables.EmptyDisposable;

/* renamed from: X.0sOy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1629690sOy<T> extends Maybe<T> implements InterfaceCallableC1629710sP0<T> {
    public final T a;

    @Override // X.InterfaceCallableC1629710sP0, java.util.concurrent.Callable
    public final T call() {
        return this.a;
    }

    public C1629690sOy(T t2) {
        this.a = t2;
    }

    @Override // io.reactivex.Maybe
    public final void LJIILJJIL(InterfaceC1629370sOS<? super T> interfaceC1629370sOS) {
        interfaceC1629370sOS.onSubscribe(EmptyDisposable.INSTANCE);
        interfaceC1629370sOS.onSuccess(this.a);
    }
}
