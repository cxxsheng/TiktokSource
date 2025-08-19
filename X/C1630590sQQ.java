package X;

import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.internal.operators.observable.ObservableScalarXMap;

/* renamed from: X.0sQQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1630590sQQ<T> extends Observable<T> implements InterfaceCallableC1629710sP0<T> {
    public final T a;

    @Override // X.InterfaceCallableC1629710sP0, java.util.concurrent.Callable
    public final T call() {
        return this.a;
    }

    public C1630590sQQ(T t2) {
        this.a = t2;
    }

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super T> observer) {
        ObservableScalarXMap.ScalarDisposable scalarDisposable = new ObservableScalarXMap.ScalarDisposable(observer, this.a);
        observer.onSubscribe(scalarDisposable);
        scalarDisposable.run();
    }
}
