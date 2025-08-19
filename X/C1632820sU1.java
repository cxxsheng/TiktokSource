package X;

import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.observers.DeferredScalarDisposable;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

/* renamed from: X.0sU1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1632820sU1<T> extends Observable<T> {
    public final Future<? extends T> a;
    public final long b;
    public final TimeUnit c;

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super T> observer) throws Throwable {
        T t2;
        DeferredScalarDisposable deferredScalarDisposable = new DeferredScalarDisposable(observer);
        observer.onSubscribe(deferredScalarDisposable);
        if (!deferredScalarDisposable.isDisposed()) {
            try {
                TimeUnit timeUnit = this.c;
                if (timeUnit != null) {
                    t2 = this.a.get(this.b, timeUnit);
                } else {
                    t2 = this.a.get();
                }
                ObjectHelper.requireNonNull(t2, "Future returned null");
                deferredScalarDisposable.complete(t2);
            } catch (Throwable th) {
                C19882812k3.LIZ(th);
                if (!deferredScalarDisposable.isDisposed()) {
                    observer.onError(th);
                }
            }
        }
    }

    public C1632820sU1(Future<? extends T> future, long j, TimeUnit timeUnit) {
        this.a = future;
        this.b = j;
        this.c = timeUnit;
    }
}
