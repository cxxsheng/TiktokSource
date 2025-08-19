package X;

import io.reactivex.Observer;
import io.reactivex.SingleObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.Collection;

/* renamed from: X.0sPL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1629920sPL<T, U extends Collection<? super T>> implements Observer<T>, Disposable {
    public final SingleObserver<? super U> a;
    public U b;
    public Disposable c;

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
        U u = this.b;
        this.b = null;
        this.a.onSuccess(u);
    }

    @Override // io.reactivex.Observer
    public final void onNext(T t2) {
        this.b.add(t2);
    }

    @Override // io.reactivex.Observer
    public final void onError(Throwable th) {
        this.b = null;
        this.a.onError(th);
    }

    @Override // io.reactivex.Observer
    public final void onSubscribe(Disposable disposable) {
        if (DisposableHelper.validate(this.c, disposable)) {
            this.c = disposable;
            this.a.onSubscribe(this);
        }
    }

    public C1629920sPL(SingleObserver<? super U> singleObserver, U u) {
        this.a = singleObserver;
        this.b = u;
    }
}
