package X;

import io.reactivex.Flowable;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.subscriptions.DeferredScalarSubscription;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.Callable;

/* renamed from: X.0sUF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class CallableC1632960sUF<T> extends Flowable<T> implements Callable<T> {
    public final Callable<? extends T> b;

    @Override // java.util.concurrent.Callable
    public final T call() throws Exception {
        T tCall = this.b.call();
        ObjectHelper.requireNonNull(tCall, "The callable returned a null value");
        return tCall;
    }

    public CallableC1632960sUF(Callable<? extends T> callable) {
        this.b = callable;
    }

    @Override // io.reactivex.Flowable
    public final void LJJIJL(InterfaceC1631510sRu<? super T> interfaceC1631510sRu) throws Throwable {
        DeferredScalarSubscription deferredScalarSubscription = new DeferredScalarSubscription(interfaceC1631510sRu);
        interfaceC1631510sRu.onSubscribe(deferredScalarSubscription);
        try {
            T tCall = this.b.call();
            ObjectHelper.requireNonNull(tCall, "The callable returned a null value");
            deferredScalarSubscription.complete(tCall);
        } catch (Throwable th) {
            C19882812k3.LIZ(th);
            if (deferredScalarSubscription.isCancelled()) {
                RxJavaPlugins.LIZJ(th);
            } else {
                interfaceC1631510sRu.onError(th);
            }
        }
    }
}
