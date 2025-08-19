package X;

import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: X.0sTR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1632460sTR<T, U> implements Observer<T>, Disposable {
    public final Observer<? super T> a;
    public final Function<? super T, ? extends ObservableSource<U>> b;
    public Disposable c;
    public final AtomicReference<Disposable> d = new AtomicReference<>();
    public volatile long e;
    public boolean f;

    @Override // io.reactivex.disposables.Disposable
    public final boolean isDisposed() {
        return this.c.isDisposed();
    }

    @Override // io.reactivex.disposables.Disposable
    public final void dispose() {
        this.c.dispose();
        DisposableHelper.dispose(this.d);
    }

    @Override // io.reactivex.Observer
    public final void onComplete() {
        if (this.f) {
            return;
        }
        this.f = true;
        Disposable disposable = this.d.get();
        if (disposable != DisposableHelper.DISPOSED) {
            ((C1632470sTS) disposable).LIZ();
            DisposableHelper.dispose(this.d);
            this.a.onComplete();
        }
    }

    @Override // io.reactivex.Observer
    public final void onError(Throwable th) {
        DisposableHelper.dispose(this.d);
        this.a.onError(th);
    }

    @Override // io.reactivex.Observer
    public final void onSubscribe(Disposable disposable) {
        if (DisposableHelper.validate(this.c, disposable)) {
            this.c = disposable;
            this.a.onSubscribe(this);
        }
    }

    @Override // io.reactivex.Observer
    public final void onNext(T t2) throws Throwable {
        if (this.f) {
            return;
        }
        long j = this.e + 1;
        this.e = j;
        Disposable disposable = this.d.get();
        if (disposable != null) {
            disposable.dispose();
        }
        try {
            ObservableSource<U> observableSourceApply = this.b.apply(t2);
            ObjectHelper.requireNonNull(observableSourceApply, "The ObservableSource supplied is null");
            ObservableSource<U> observableSource = observableSourceApply;
            C1632470sTS c1632470sTS = new C1632470sTS(this, j, t2);
            AtomicReference<Disposable> atomicReference = this.d;
            while (!atomicReference.compareAndSet(disposable, c1632470sTS)) {
                if (atomicReference.get() != disposable) {
                    return;
                }
            }
            observableSource.subscribe(c1632470sTS);
        } catch (Throwable th) {
            C19882812k3.LIZ(th);
            dispose();
            this.a.onError(th);
        }
    }

    public C1632460sTR(C1633020sUL c1633020sUL, Function function) {
        this.a = c1633020sUL;
        this.b = function;
    }
}
