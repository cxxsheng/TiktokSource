package X;

import io.reactivex.Observer;
import io.reactivex.SingleObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.NoSuchElementException;

/* renamed from: X.0sOs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1629630sOs<T> implements Observer<T>, Disposable {
    public final SingleObserver<? super T> a;
    public final T b;
    public Disposable c;
    public T d;
    public boolean e;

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
        if (this.e) {
            return;
        }
        this.e = true;
        T t2 = this.d;
        this.d = null;
        if (t2 == null && (t2 = this.b) == null) {
            this.a.onError(new NoSuchElementException());
        } else {
            this.a.onSuccess(t2);
        }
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
        if (this.e) {
            RxJavaPlugins.LIZJ(th);
        } else {
            this.e = true;
            this.a.onError(th);
        }
    }

    @Override // io.reactivex.Observer
    public final void onNext(T t2) {
        if (this.e) {
            return;
        }
        if (this.d != null) {
            this.e = true;
            this.c.dispose();
            this.a.onError(new IllegalArgumentException("Sequence contains more than one element!"));
            return;
        }
        this.d = t2;
    }

    public C1629630sOs(SingleObserver<? super T> singleObserver, T t2) {
        this.a = singleObserver;
        this.b = t2;
    }
}
