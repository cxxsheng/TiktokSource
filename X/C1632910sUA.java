package X;

import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.operators.observable.ObservableDebounceTimed;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.TimeUnit;

/* renamed from: X.0sUA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1632910sUA<T> implements Observer<T>, Disposable {
    public final Observer<? super T> a;
    public final long b;
    public final TimeUnit c;
    public final AbstractC1633840sVf d;
    public Disposable e;
    public Disposable f;
    public volatile long g;
    public boolean h;

    @Override // io.reactivex.disposables.Disposable
    public final boolean isDisposed() {
        return this.d.isDisposed();
    }

    @Override // io.reactivex.disposables.Disposable
    public final void dispose() {
        this.e.dispose();
        this.d.dispose();
    }

    @Override // io.reactivex.Observer
    public final void onComplete() {
        if (this.h) {
            return;
        }
        this.h = true;
        Disposable disposable = this.f;
        if (disposable != null) {
            disposable.dispose();
        }
        ObservableDebounceTimed.DebounceEmitter debounceEmitter = (ObservableDebounceTimed.DebounceEmitter) disposable;
        if (debounceEmitter != null) {
            debounceEmitter.run();
        }
        this.a.onComplete();
        this.d.dispose();
    }

    @Override // io.reactivex.Observer
    public final void onSubscribe(Disposable disposable) {
        if (DisposableHelper.validate(this.e, disposable)) {
            this.e = disposable;
            this.a.onSubscribe(this);
        }
    }

    @Override // io.reactivex.Observer
    public final void onError(Throwable th) {
        if (this.h) {
            RxJavaPlugins.LIZJ(th);
            return;
        }
        Disposable disposable = this.f;
        if (disposable != null) {
            disposable.dispose();
        }
        this.h = true;
        this.a.onError(th);
        this.d.dispose();
    }

    @Override // io.reactivex.Observer
    public final void onNext(T t2) {
        if (this.h) {
            return;
        }
        long j = this.g + 1;
        this.g = j;
        Disposable disposable = this.f;
        if (disposable != null) {
            disposable.dispose();
        }
        ObservableDebounceTimed.DebounceEmitter debounceEmitter = new ObservableDebounceTimed.DebounceEmitter(t2, j, this);
        this.f = debounceEmitter;
        debounceEmitter.setResource(this.d.LIZJ(debounceEmitter, this.b, this.c));
    }

    public C1632910sUA(C1633020sUL c1633020sUL, long j, TimeUnit timeUnit, AbstractC1633840sVf abstractC1633840sVf) {
        this.a = c1633020sUL;
        this.b = j;
        this.c = timeUnit;
        this.d = abstractC1633840sVf;
    }
}
