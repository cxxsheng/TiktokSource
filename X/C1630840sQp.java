package X;

import io.reactivex.Flowable;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.functions.Predicate;
import io.reactivex.internal.operators.flowable.FlowableAll;

/* renamed from: X.0sQp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1630840sQp<T> extends Single<Boolean> implements InterfaceC1630900sQv<Boolean> {
    public final Flowable<T> a;
    public final Predicate<? super T> b;

    @Override // X.InterfaceC1630900sQv
    public final Flowable<Boolean> LIZ() {
        return new FlowableAll(this.a, this.b);
    }

    @Override // io.reactivex.Single
    public final void subscribeActual(SingleObserver<? super Boolean> singleObserver) {
        this.a.LJJIJIL(new C1630700sQb(singleObserver, this.b));
    }

    public C1630840sQp(Flowable flowable, C17Y8 c17y8) {
        this.a = flowable;
        this.b = c17y8;
    }
}
