package X;

import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;

/* renamed from: X.0sN7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1628540sN7<T> implements Observer<T>, Disposable {
    public final Observer<? super T> a;
    public Disposable b;

    @Override // io.reactivex.Observer
    public final void onNext(T t2) {
    }

    @Override // io.reactivex.disposables.Disposable
    public final void dispose() {
        this.b.dispose();
    }

    @Override // io.reactivex.disposables.Disposable
    public final boolean isDisposed() {
        return this.b.isDisposed();
    }

    @Override // io.reactivex.Observer
    public final void onComplete() {
        this.a.onComplete();
    }

    public C1628540sN7(Observer<? super T> observer) {
        this.a = observer;
    }

    @Override // io.reactivex.Observer
    public final void onError(Throwable th) {
        this.a.onError(th);
    }

    @Override // io.reactivex.Observer
    public final void onSubscribe(Disposable disposable) {
        this.b = disposable;
        this.a.onSubscribe(this);
    }
}
