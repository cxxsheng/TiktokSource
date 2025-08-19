package X;

import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;

/* renamed from: X.0sSA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1631670sSA<T> implements Observer<T>, Disposable {
    public final Observer<? super C1631820sSP<T>> a;
    public Disposable b;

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
        this.a.onNext(C1631820sSP.LIZIZ);
        this.a.onComplete();
    }

    public C1631670sSA(Observer<? super C1631820sSP<T>> observer) {
        this.a = observer;
    }

    @Override // io.reactivex.Observer
    public final void onError(Throwable th) {
        this.a.onNext(C1631820sSP.LIZ(th));
        this.a.onComplete();
    }

    @Override // io.reactivex.Observer
    public final void onNext(T t2) {
        Observer<? super C1631820sSP<T>> observer = this.a;
        ObjectHelper.requireNonNull(t2, "value is null");
        observer.onNext(new C1631820sSP(t2));
    }

    @Override // io.reactivex.Observer
    public final void onSubscribe(Disposable disposable) {
        if (DisposableHelper.validate(this.b, disposable)) {
            this.b = disposable;
            this.a.onSubscribe(this);
        }
    }
}
