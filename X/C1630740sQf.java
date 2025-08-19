package X;

import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import org.reactivestreams.Subscription;

/* renamed from: X.0sQf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1630740sQf<T> implements InterfaceC1630820sQn<T>, Disposable {
    public final Observer<? super T> a;
    public Subscription b;

    @Override // X.InterfaceC1631510sRu
    public final void onComplete() {
        this.a.onComplete();
    }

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

    public C1630740sQf(Observer<? super T> observer) {
        this.a = observer;
    }

    @Override // X.InterfaceC1631510sRu
    public final void onError(Throwable th) {
        this.a.onError(th);
    }

    @Override // X.InterfaceC1631510sRu
    public final void onNext(T t2) {
        this.a.onNext(t2);
    }

    @Override // X.InterfaceC1630820sQn, X.InterfaceC1631510sRu
    public final void onSubscribe(Subscription subscription) {
        if (SubscriptionHelper.validate(this.b, subscription)) {
            this.b = subscription;
            this.a.onSubscribe(this);
            subscription.request(Long.MAX_VALUE);
        }
    }
}
