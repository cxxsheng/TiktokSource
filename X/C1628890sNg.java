package X;

import io.reactivex.Observer;
import io.reactivex.SingleObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;

/* renamed from: X.0sNg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1628890sNg implements Observer<Object>, Disposable {
    public final SingleObserver<? super Long> a;
    public Disposable b;
    public long c;

    @Override // io.reactivex.disposables.Disposable
    public final boolean isDisposed() {
        return this.b.isDisposed();
    }

    @Override // io.reactivex.disposables.Disposable
    public final void dispose() {
        this.b.dispose();
        this.b = DisposableHelper.DISPOSED;
    }

    @Override // io.reactivex.Observer
    public final void onComplete() {
        this.b = DisposableHelper.DISPOSED;
        this.a.onSuccess(Long.valueOf(this.c));
    }

    public C1628890sNg(SingleObserver<? super Long> singleObserver) {
        this.a = singleObserver;
    }

    @Override // io.reactivex.Observer
    public final void onNext(Object obj) {
        this.c++;
    }

    @Override // io.reactivex.Observer
    public final void onError(Throwable th) {
        this.b = DisposableHelper.DISPOSED;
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
