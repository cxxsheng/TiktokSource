package X;

import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.Collection;
import java.util.concurrent.Callable;
import org.reactivestreams.Subscription;

/* renamed from: X.0sUT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1633100sUT<T, C extends Collection<? super T>> implements InterfaceC1630820sQn<T>, Subscription {
    public final InterfaceC1631510sRu<? super C> a;
    public final Callable<C> b;
    public final int c;
    public C d;
    public Subscription e;
    public boolean f;
    public int g;

    @Override // org.reactivestreams.Subscription
    public final void cancel() {
        this.e.cancel();
    }

    @Override // X.InterfaceC1631510sRu
    public final void onComplete() {
        if (this.f) {
            return;
        }
        this.f = true;
        C c = this.d;
        if (c != null && !c.isEmpty()) {
            this.a.onNext(c);
        }
        this.a.onComplete();
    }

    @Override // X.InterfaceC1630820sQn, X.InterfaceC1631510sRu
    public final void onSubscribe(Subscription subscription) {
        if (SubscriptionHelper.validate(this.e, subscription)) {
            this.e = subscription;
            this.a.onSubscribe(this);
        }
    }

    @Override // X.InterfaceC1631510sRu
    public final void onError(Throwable th) {
        if (this.f) {
            RxJavaPlugins.LIZJ(th);
        } else {
            this.f = true;
            this.a.onError(th);
        }
    }

    @Override // org.reactivestreams.Subscription
    public final void request(long j) {
        if (SubscriptionHelper.validate(j)) {
            this.e.request(C1632400sTL.LIZJ(j, this.c));
        }
    }

    @Override // X.InterfaceC1631510sRu
    public final void onNext(T t2) throws Throwable {
        if (this.f) {
            return;
        }
        C c = this.d;
        if (c == null) {
            try {
                C cCall = this.b.call();
                ObjectHelper.requireNonNull(cCall, "The bufferSupplier returned a null buffer");
                c = cCall;
                this.d = c;
            } catch (Throwable th) {
                C19882812k3.LIZ(th);
                cancel();
                onError(th);
                return;
            }
        }
        c.add(t2);
        int i = this.g + 1;
        if (i == this.c) {
            this.g = 0;
            this.d = null;
            this.a.onNext(c);
            return;
        }
        this.g = i;
    }

    public C1633100sUT(InterfaceC1631510sRu<? super C> interfaceC1631510sRu, int i, Callable<C> callable) {
        this.a = interfaceC1631510sRu;
        this.c = i;
        this.b = callable;
    }
}
