package X;

import io.reactivex.functions.Action;
import io.reactivex.functions.Consumer;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import org.reactivestreams.Subscription;

/* renamed from: X.0sT0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1632190sT0<T> implements InterfaceC1630820sQn<T>, Subscription {
    public final InterfaceC1631510sRu<? super T> a;
    public final Consumer<? super Subscription> b;
    public final InterfaceC1632300sTB c;
    public final Action d;
    public Subscription e;

    @Override // X.InterfaceC1631510sRu
    public final void onComplete() {
        if (this.e != SubscriptionHelper.CANCELLED) {
            this.a.onComplete();
        }
    }

    @Override // org.reactivestreams.Subscription
    public final void cancel() throws Throwable {
        Subscription subscription = this.e;
        SubscriptionHelper subscriptionHelper = SubscriptionHelper.CANCELLED;
        if (subscription != subscriptionHelper) {
            this.e = subscriptionHelper;
            try {
                this.d.run();
            } catch (Throwable th) {
                C19882812k3.LIZ(th);
                RxJavaPlugins.LIZJ(th);
            }
            subscription.cancel();
        }
    }

    @Override // X.InterfaceC1631510sRu
    public final void onNext(T t2) {
        this.a.onNext(t2);
    }

    @Override // X.InterfaceC1631510sRu
    public final void onError(Throwable th) {
        if (this.e != SubscriptionHelper.CANCELLED) {
            this.a.onError(th);
        } else {
            RxJavaPlugins.LIZJ(th);
        }
    }

    @Override // org.reactivestreams.Subscription
    public final void request(long j) throws Throwable {
        try {
            this.c.getClass();
        } catch (Throwable th) {
            C19882812k3.LIZ(th);
            RxJavaPlugins.LIZJ(th);
        }
        this.e.request(j);
    }

    @Override // X.InterfaceC1630820sQn, X.InterfaceC1631510sRu
    public final void onSubscribe(Subscription subscription) throws Throwable {
        try {
            this.b.accept(subscription);
            if (SubscriptionHelper.validate(this.e, subscription)) {
                this.e = subscription;
                this.a.onSubscribe(this);
            }
        } catch (Throwable th) {
            C19882812k3.LIZ(th);
            subscription.cancel();
            this.e = SubscriptionHelper.CANCELLED;
            EmptySubscription.error(th, this.a);
        }
    }

    public C1632190sT0(InterfaceC1631510sRu<? super T> interfaceC1631510sRu, Consumer<? super Subscription> consumer, InterfaceC1632300sTB interfaceC1632300sTB, Action action) {
        this.a = interfaceC1631510sRu;
        this.b = consumer;
        this.d = action;
        this.c = interfaceC1632300sTB;
    }
}
