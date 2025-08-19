package X;

import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;

/* renamed from: X.0sN3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1628500sN3<T> implements Observer<T>, Disposable {
    public final Observer<? super T> a;
    public Disposable b;
    public T c;

    @Override // io.reactivex.disposables.Disposable
    public final boolean isDisposed() {
        return this.b.isDisposed();
    }

    @Override // io.reactivex.disposables.Disposable
    public final void dispose() {
        this.c = null;
        this.b.dispose();
    }

    @Override // io.reactivex.Observer
    public final void onComplete() {
        T t2 = this.c;
        if (t2 != null) {
            this.c = null;
            this.a.onNext(t2);
        }
        this.a.onComplete();
    }

    @Override // io.reactivex.Observer
    public final void onNext(T t2) {
        this.c = t2;
    }

    public C1628500sN3(Observer<? super T> observer) {
        this.a = observer;
    }

    @Override // io.reactivex.Observer
    public final void onError(Throwable th) {
        this.c = null;
        this.a.onError(th);
    }

    @Override // io.reactivex.Observer
    public final void onSubscribe(Disposable disposable) {
        if (DisposableHelper.validate(this.b, disposable)) {
            this.b = disposable;
            this.a.onSubscribe(this);
        }
    }
}
