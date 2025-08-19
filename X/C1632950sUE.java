package X;

import io.reactivex.Flowable;
import io.reactivex.internal.subscriptions.DeferredScalarSubscription;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

/* renamed from: X.0sUE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1632950sUE<T> extends Flowable<T> {
    public final Future<? extends T> b;
    public final long c;
    public final TimeUnit d;

    @Override // io.reactivex.Flowable
    public final void LJJIJL(InterfaceC1631510sRu<? super T> interfaceC1631510sRu) throws Throwable {
        T t2;
        DeferredScalarSubscription deferredScalarSubscription = new DeferredScalarSubscription(interfaceC1631510sRu);
        interfaceC1631510sRu.onSubscribe(deferredScalarSubscription);
        try {
            TimeUnit timeUnit = this.d;
            if (timeUnit != null) {
                t2 = this.b.get(this.c, timeUnit);
            } else {
                t2 = this.b.get();
            }
            if (t2 == null) {
                interfaceC1631510sRu.onError(new NullPointerException("The future returned null"));
            } else {
                deferredScalarSubscription.complete(t2);
            }
        } catch (Throwable th) {
            C19882812k3.LIZ(th);
            if (!deferredScalarSubscription.isCancelled()) {
                interfaceC1631510sRu.onError(th);
            }
        }
    }

    public C1632950sUE(Future<? extends T> future, long j, TimeUnit timeUnit) {
        this.b = future;
        this.c = j;
        this.d = timeUnit;
    }
}
