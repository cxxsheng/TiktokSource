package X;

import io.reactivex.Flowable;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.internal.operators.flowable.FlowableElementAt;

/* renamed from: X.0sQq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1630850sQq<T> extends Single<T> implements InterfaceC1630900sQv<T> {
    public final Flowable<T> a;
    public final long b = 0;
    public final T c = null;

    @Override // X.InterfaceC1630900sQv
    public final Flowable<T> LIZ() {
        return new FlowableElementAt(this.a, this.b, this.c);
    }

    public C1630850sQq(Flowable flowable) {
        this.a = flowable;
    }

    @Override // io.reactivex.Single
    public final void subscribeActual(SingleObserver<? super T> singleObserver) {
        this.a.LJJIJIL(new C1630670sQY(singleObserver, this.b, this.c));
    }
}
