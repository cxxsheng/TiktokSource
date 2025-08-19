package X;

import io.reactivex.Observer;
import io.reactivex.SingleObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.NoSuchElementException;

/* renamed from: X.0sOu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1629650sOu<T> implements Observer<T>, Disposable {
    public final SingleObserver<? super T> a;
    public final T b;
    public Disposable c;
    public T d;

    @Override // io.reactivex.disposables.Disposable
    public final void dispose() {
        this.c.dispose();
        this.c = DisposableHelper.DISPOSED;
    }

    @Override // io.reactivex.disposables.Disposable
    public final boolean isDisposed() {
        if (this.c == DisposableHelper.DISPOSED) {
            return true;
        }
        return false;
    }

    @Override // io.reactivex.Observer
    public final void onComplete() {
        this.c = DisposableHelper.DISPOSED;
        T t2 = this.d;
        if (t2 != null) {
            this.d = null;
            this.a.onSuccess(t2);
            return;
        }
        T t3 = this.b;
        if (t3 != null) {
            this.a.onSuccess(t3);
        } else {
            this.a.onError(new NoSuchElementException());
        }
    }

    @Override // io.reactivex.Observer
    public final void onNext(T t2) {
        this.d = t2;
    }

    @Override // io.reactivex.Observer
    public final void onError(Throwable th) {
        this.c = DisposableHelper.DISPOSED;
        this.d = null;
        this.a.onError(th);
    }

    @Override // io.reactivex.Observer
    public final void onSubscribe(Disposable disposable) {
        if (DisposableHelper.validate(this.c, disposable)) {
            this.c = disposable;
            this.a.onSubscribe(this);
        }
    }

    public C1629650sOu(SingleObserver<? super T> singleObserver, T t2) {
        this.a = singleObserver;
        this.b = t2;
    }
}
