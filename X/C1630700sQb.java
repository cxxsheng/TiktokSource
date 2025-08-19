package X;

import io.reactivex.SingleObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Predicate;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import org.reactivestreams.Subscription;

/* renamed from: X.0sQb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1630700sQb<T> implements InterfaceC1630820sQn<T>, Disposable {
    public final SingleObserver<? super Boolean> a;
    public final Predicate<? super T> b;
    public Subscription c;
    public boolean d;

    @Override // io.reactivex.disposables.Disposable
    public final void dispose() {
        this.c.cancel();
        this.c = SubscriptionHelper.CANCELLED;
    }

    @Override // io.reactivex.disposables.Disposable
    public final boolean isDisposed() {
        if (this.c == SubscriptionHelper.CANCELLED) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1631510sRu
    public final void onComplete() {
        if (this.d) {
            return;
        }
        this.d = true;
        this.c = SubscriptionHelper.CANCELLED;
        this.a.onSuccess(Boolean.TRUE);
    }

    @Override // X.InterfaceC1631510sRu
    public final void onError(Throwable th) {
        if (this.d) {
            RxJavaPlugins.LIZJ(th);
            return;
        }
        this.d = true;
        this.c = SubscriptionHelper.CANCELLED;
        this.a.onError(th);
    }

    @Override // X.InterfaceC1630820sQn, X.InterfaceC1631510sRu
    public final void onSubscribe(Subscription subscription) {
        if (SubscriptionHelper.validate(this.c, subscription)) {
            this.c = subscription;
            this.a.onSubscribe(this);
            subscription.request(Long.MAX_VALUE);
        }
    }

    @Override // X.InterfaceC1631510sRu
    public final void onNext(T t2) throws Throwable {
        if (this.d) {
            return;
        }
        try {
            if (!this.b.test(t2)) {
                this.d = true;
                this.c.cancel();
                this.c = SubscriptionHelper.CANCELLED;
                this.a.onSuccess(Boolean.FALSE);
            }
        } catch (Throwable th) {
            C19882812k3.LIZ(th);
            this.c.cancel();
            this.c = SubscriptionHelper.CANCELLED;
            onError(th);
        }
    }

    public C1630700sQb(SingleObserver<? super Boolean> singleObserver, Predicate<? super T> predicate) {
        this.a = singleObserver;
        this.b = predicate;
    }
}
