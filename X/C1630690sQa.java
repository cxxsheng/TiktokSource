package X;

import io.reactivex.SingleObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.Collection;
import org.reactivestreams.Subscription;

/* renamed from: X.0sQa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1630690sQa<T, U extends Collection<? super T>> implements InterfaceC1630820sQn<T>, Disposable {
    public final SingleObserver<? super U> a;
    public Subscription b;
    public U c;

    @Override // io.reactivex.disposables.Disposable
    public final void dispose() {
        this.b.cancel();
        this.b = SubscriptionHelper.CANCELLED;
    }

    @Override // io.reactivex.disposables.Disposable
    public final boolean isDisposed() {
        if (this.b == SubscriptionHelper.CANCELLED) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1631510sRu
    public final void onComplete() {
        this.b = SubscriptionHelper.CANCELLED;
        this.a.onSuccess(this.c);
    }

    @Override // X.InterfaceC1631510sRu
    public final void onNext(T t2) {
        this.c.add(t2);
    }

    @Override // X.InterfaceC1631510sRu
    public final void onError(Throwable th) {
        this.c = null;
        this.b = SubscriptionHelper.CANCELLED;
        this.a.onError(th);
    }

    @Override // X.InterfaceC1630820sQn, X.InterfaceC1631510sRu
    public final void onSubscribe(Subscription subscription) {
        if (SubscriptionHelper.validate(this.b, subscription)) {
            this.b = subscription;
            this.a.onSubscribe(this);
            subscription.request(Long.MAX_VALUE);
        }
    }

    public C1630690sQa(SingleObserver<? super U> singleObserver, U u) {
        this.a = singleObserver;
        this.c = u;
    }
}
