package X;

import io.reactivex.SingleObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.NoSuchElementException;
import org.reactivestreams.Subscription;

/* renamed from: X.0sQc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1630710sQc<T> implements InterfaceC1630820sQn<T>, Disposable {
    public final SingleObserver<? super T> a;
    public final T b;
    public Subscription c;
    public T d;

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
        this.c = SubscriptionHelper.CANCELLED;
        T t2 = this.d;
        if (t2 != null) {
            this.d = null;
            this.a.onSuccess(t2);
            return;
        }
        T t3 = this.b;
        if (t3 != null) {
            this.a.onSuccess(t3);
        } else {
            this.a.onError(new NoSuchElementException());
        }
    }

    @Override // X.InterfaceC1631510sRu
    public final void onNext(T t2) {
        this.d = t2;
    }

    @Override // X.InterfaceC1631510sRu
    public final void onError(Throwable th) {
        this.c = SubscriptionHelper.CANCELLED;
        this.d = null;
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

    public C1630710sQc(SingleObserver<? super T> singleObserver, T t2) {
        this.a = singleObserver;
        this.b = t2;
    }
}
