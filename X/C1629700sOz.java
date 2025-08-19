package X;

import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.internal.disposables.EmptyDisposable;

/* renamed from: X.0sOz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1629700sOz extends Observable<Object> implements InterfaceCallableC1629710sP0<Object> {
    public static final C1629700sOz a = new C1629700sOz();

    @Override // X.InterfaceCallableC1629710sP0, java.util.concurrent.Callable
    public final Object call() {
        return null;
    }

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super Object> observer) {
        EmptyDisposable.complete(observer);
    }
}
