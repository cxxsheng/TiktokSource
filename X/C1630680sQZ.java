package X;

import io.reactivex.SingleObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.NoSuchElementException;
import org.reactivestreams.Subscription;

/* renamed from: X.0sQZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1630680sQZ<T> implements InterfaceC1630820sQn<T>, Disposable {
    public final SingleObserver<? super T> a;
    public final T b;
    public Subscription c;
    public boolean d;
    public T e;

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
        T t2 = this.e;
        this.e = null;
        if (t2 == null && (t2 = this.b) == null) {
            this.a.onError(new NoSuchElementException());
        } else {
            this.a.onSuccess(t2);
        }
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
    public final void onNext(T t2) {
        if (this.d) {
            return;
        }
        if (this.e != null) {
            this.d = true;
            this.c.cancel();
            this.c = SubscriptionHelper.CANCELLED;
            this.a.onError(new IllegalArgumentException("Sequence contains more than one element!"));
            return;
        }
        this.e = t2;
    }

    public C1630680sQZ(SingleObserver<? super T> singleObserver, T t2) {
        this.a = singleObserver;
        this.b = t2;
    }
}
