package X;

import io.reactivex.Flowable;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.internal.operators.flowable.FlowableSingle;

/* renamed from: X.0sQr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1630860sQr<T> extends Single<T> implements InterfaceC1630900sQv<T> {
    public final Flowable<T> a;
    public final T b = null;

    @Override // X.InterfaceC1630900sQv
    public final Flowable<T> LIZ() {
        return new FlowableSingle(this.a, this.b, true);
    }

    public C1630860sQr(Flowable flowable) {
        this.a = flowable;
    }

    @Override // io.reactivex.Single
    public final void subscribeActual(SingleObserver<? super T> singleObserver) {
        this.a.LJJIJIL(new C1630680sQZ(singleObserver, this.b));
    }
}
