package X;

import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.internal.disposables.EmptyDisposable;

/* renamed from: X.0sNj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1628920sNj<T> extends Single<T> {
    public final T a;

    public C1628920sNj(T t2) {
        this.a = t2;
    }

    @Override // io.reactivex.Single
    public final void subscribeActual(SingleObserver<? super T> singleObserver) {
        singleObserver.onSubscribe(EmptyDisposable.INSTANCE);
        singleObserver.onSuccess(this.a);
    }
}
