package X;

import io.reactivex.ObservableSource;
import io.reactivex.Single;
import io.reactivex.SingleObserver;

/* renamed from: X.0sOt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1629640sOt<T> extends Single<T> {
    public final ObservableSource<? extends T> a;
    public final T b;

    @Override // io.reactivex.Single
    public final void subscribeActual(SingleObserver<? super T> singleObserver) {
        this.a.subscribe(new C1629630sOs(singleObserver, this.b));
    }

    public C1629640sOt(ObservableSource<? extends T> observableSource, T t2) {
        this.a = observableSource;
        this.b = t2;
    }
}
