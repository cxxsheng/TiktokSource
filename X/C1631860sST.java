package X;

import io.reactivex.Flowable;
import io.reactivex.internal.subscriptions.ScalarSubscription;

/* renamed from: X.0sST, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1631860sST<T> extends Flowable<T> implements InterfaceCallableC1629710sP0<T> {
    public final T b;

    @Override // X.InterfaceCallableC1629710sP0, java.util.concurrent.Callable
    public final T call() {
        return this.b;
    }

    public C1631860sST(T t2) {
        this.b = t2;
    }

    @Override // io.reactivex.Flowable
    public final void LJJIJL(InterfaceC1631510sRu<? super T> interfaceC1631510sRu) {
        interfaceC1631510sRu.onSubscribe(new ScalarSubscription(interfaceC1631510sRu, this.b));
    }
}
