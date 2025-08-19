package X;

import io.reactivex.Observer;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.TimeUnit;

/* renamed from: X.0sSF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1631720sSF<T> implements Observer<T>, Disposable {
    public final Observer<? super C1632560sTb<T>> a;
    public final TimeUnit b;
    public final Scheduler c;
    public long d;
    public Disposable e;

    @Override // io.reactivex.disposables.Disposable
    public final void dispose() {
        this.e.dispose();
    }

    @Override // io.reactivex.disposables.Disposable
    public final boolean isDisposed() {
        return this.e.isDisposed();
    }

    @Override // io.reactivex.Observer
    public final void onComplete() {
        this.a.onComplete();
    }

    @Override // io.reactivex.Observer
    public final void onError(Throwable th) {
        this.a.onError(th);
    }

    @Override // io.reactivex.Observer
    public final void onNext(T t2) {
        long jNow = this.c.now(this.b);
        long j = this.d;
        this.d = jNow;
        this.a.onNext(new C1632560sTb(t2, jNow - j, this.b));
    }

    @Override // io.reactivex.Observer
    public final void onSubscribe(Disposable disposable) {
        if (DisposableHelper.validate(this.e, disposable)) {
            this.e = disposable;
            this.d = this.c.now(this.b);
            this.a.onSubscribe(this);
        }
    }

    public C1631720sSF(Observer<? super C1632560sTb<T>> observer, TimeUnit timeUnit, Scheduler scheduler) {
        this.a = observer;
        this.c = scheduler;
        this.b = timeUnit;
    }
}
