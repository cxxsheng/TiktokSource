package X;

import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Predicate;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.plugins.RxJavaPlugins;

/* renamed from: X.0sNA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1628570sNA<T> implements Observer<T>, Disposable {
    public final Observer<? super Boolean> a;
    public final Predicate<? super T> b;
    public Disposable c;
    public boolean d;

    @Override // io.reactivex.disposables.Disposable
    public final void dispose() {
        this.c.dispose();
    }

    @Override // io.reactivex.disposables.Disposable
    public final boolean isDisposed() {
        return this.c.isDisposed();
    }

    @Override // io.reactivex.Observer
    public final void onComplete() {
        if (this.d) {
            return;
        }
        this.d = true;
        this.a.onNext(Boolean.TRUE);
        this.a.onComplete();
    }

    @Override // io.reactivex.Observer
    public final void onSubscribe(Disposable disposable) {
        if (DisposableHelper.validate(this.c, disposable)) {
            this.c = disposable;
            this.a.onSubscribe(this);
        }
    }

    @Override // io.reactivex.Observer
    public final void onError(Throwable th) {
        if (this.d) {
            RxJavaPlugins.LIZJ(th);
        } else {
            this.d = true;
            this.a.onError(th);
        }
    }

    @Override // io.reactivex.Observer
    public final void onNext(T t2) throws Throwable {
        if (this.d) {
            return;
        }
        try {
            if (!this.b.test(t2)) {
                this.d = true;
                this.c.dispose();
                this.a.onNext(Boolean.FALSE);
                this.a.onComplete();
            }
        } catch (Throwable th) {
            C19882812k3.LIZ(th);
            this.c.dispose();
            onError(th);
        }
    }

    public C1628570sNA(Observer<? super Boolean> observer, Predicate<? super T> predicate) {
        this.a = observer;
        this.b = predicate;
    }
}
