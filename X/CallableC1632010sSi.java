package X;

import io.reactivex.Observable;
import io.reactivex.observables.ConnectableObservable;
import java.util.concurrent.Callable;

/* renamed from: X.0sSi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class CallableC1632010sSi<T> implements Callable<ConnectableObservable<T>> {
    public final Observable<T> a;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        return this.a.replay();
    }

    public CallableC1632010sSi(Observable<T> observable) {
        this.a = observable;
    }
}
