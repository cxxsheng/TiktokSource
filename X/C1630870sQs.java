package X;

import io.reactivex.Flowable;
import io.reactivex.Maybe;
import io.reactivex.internal.operators.flowable.FlowableRetryPredicate;
import io.reactivex.internal.operators.flowable.FlowableSingle;

/* renamed from: X.0sQs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1630870sQs<T> extends Maybe<T> implements InterfaceC1630900sQv<T> {
    public final Flowable<T> a;

    @Override // X.InterfaceC1630900sQv
    public final Flowable<T> LIZ() {
        return new FlowableSingle(this.a, null, false);
    }

    public C1630870sQs(FlowableRetryPredicate flowableRetryPredicate) {
        this.a = flowableRetryPredicate;
    }

    @Override // io.reactivex.Maybe
    public final void LJIILJJIL(InterfaceC1629370sOS<? super T> interfaceC1629370sOS) {
        this.a.LJJIJIL(new C1630660sQX(interfaceC1629370sOS));
    }
}
