package X;

import io.reactivex.Observable;
import io.reactivex.observables.ConnectableObservable;
import java.util.concurrent.Callable;

/* renamed from: X.0sSk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class CallableC1632030sSk<T> implements Callable<ConnectableObservable<T>> {
    public final Observable<T> a;
    public final int b;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        return this.a.replay(this.b);
    }

    public CallableC1632030sSk(int i, Observable observable) {
        this.a = observable;
        this.b = i;
    }
}
