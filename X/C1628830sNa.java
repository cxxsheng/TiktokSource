package X;

import io.reactivex.SingleObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: X.0sNa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1628830sNa<T> implements SingleObserver<T> {
    public final AtomicReference<Disposable> a;
    public final SingleObserver<? super T> b;

    @Override // io.reactivex.SingleObserver
    public final void onError(Throwable th) {
        this.b.onError(th);
    }

    @Override // io.reactivex.SingleObserver
    public final void onSubscribe(Disposable disposable) {
        DisposableHelper.replace(this.a, disposable);
    }

    @Override // io.reactivex.SingleObserver
    public final void onSuccess(T t2) {
        this.b.onSuccess(t2);
    }

    public C1628830sNa(AtomicReference<Disposable> atomicReference, SingleObserver<? super T> singleObserver) {
        this.a = atomicReference;
        this.b = singleObserver;
    }
}
