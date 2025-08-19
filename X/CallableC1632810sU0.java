package X;

import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.observers.DeferredScalarDisposable;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.Callable;

/* renamed from: X.0sU0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class CallableC1632810sU0<T> extends Observable<T> implements Callable<T> {
    public final Callable<? extends T> a;

    @Override // java.util.concurrent.Callable
    public final T call() throws Exception {
        T tCall = this.a.call();
        ObjectHelper.requireNonNull(tCall, "The callable returned a null value");
        return tCall;
    }

    public CallableC1632810sU0(Callable<? extends T> callable) {
        this.a = callable;
    }

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super T> observer) throws Throwable {
        DeferredScalarDisposable deferredScalarDisposable = new DeferredScalarDisposable(observer);
        observer.onSubscribe(deferredScalarDisposable);
        if (deferredScalarDisposable.isDisposed()) {
            return;
        }
        try {
            T tCall = this.a.call();
            ObjectHelper.requireNonNull(tCall, "Callable returned null");
            deferredScalarDisposable.complete(tCall);
        } catch (Throwable th) {
            C19882812k3.LIZ(th);
            if (!deferredScalarDisposable.isDisposed()) {
                observer.onError(th);
            } else {
                RxJavaPlugins.LIZJ(th);
            }
        }
    }
}
