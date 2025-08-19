package X;

import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.SingleSource;

/* renamed from: X.0sNW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1628790sNW<T> extends Single<T> {
    public final SingleSource<T> a;

    public C1628790sNW(SingleSource<T> singleSource) {
        this.a = singleSource;
    }

    @Override // io.reactivex.Single
    public final void subscribeActual(SingleObserver<? super T> singleObserver) {
        this.a.subscribe(singleObserver);
    }
}
