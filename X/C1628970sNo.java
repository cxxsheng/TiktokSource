package X;

import io.reactivex.SingleObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;

/* renamed from: X.0sNo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1628970sNo<T> implements SingleObserver<T>, Disposable {
    public SingleObserver<? super T> a;
    public Disposable b;

    @Override // io.reactivex.disposables.Disposable
    public final boolean isDisposed() {
        return this.b.isDisposed();
    }

    @Override // io.reactivex.disposables.Disposable
    public final void dispose() {
        this.a = null;
        this.b.dispose();
        this.b = DisposableHelper.DISPOSED;
    }

    public C1628970sNo(SingleObserver<? super T> singleObserver) {
        this.a = singleObserver;
    }

    @Override // io.reactivex.SingleObserver
    public final void onError(Throwable th) {
        this.b = DisposableHelper.DISPOSED;
        SingleObserver<? super T> singleObserver = this.a;
        if (singleObserver != null) {
            this.a = null;
            singleObserver.onError(th);
        }
    }

    @Override // io.reactivex.SingleObserver
    public final void onSubscribe(Disposable disposable) {
        if (DisposableHelper.validate(this.b, disposable)) {
            this.b = disposable;
            this.a.onSubscribe(this);
        }
    }

    @Override // io.reactivex.SingleObserver
    public final void onSuccess(T t2) {
        this.b = DisposableHelper.DISPOSED;
        SingleObserver<? super T> singleObserver = this.a;
        if (singleObserver != null) {
            this.a = null;
            singleObserver.onSuccess(t2);
        }
    }
}
