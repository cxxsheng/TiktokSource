package X;

import io.reactivex.SingleObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.NoSuchElementException;
import org.reactivestreams.Subscription;

/* renamed from: X.0sQY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1630670sQY<T> implements InterfaceC1630820sQn<T>, Disposable {
    public final SingleObserver<? super T> a;
    public final long b;
    public final T c;
    public Subscription d;
    public long e;
    public boolean f;

    @Override // io.reactivex.disposables.Disposable
    public final void dispose() {
        this.d.cancel();
        this.d = SubscriptionHelper.CANCELLED;
    }

    @Override // io.reactivex.disposables.Disposable
    public final boolean isDisposed() {
        if (this.d == SubscriptionHelper.CANCELLED) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1631510sRu
    public final void onComplete() {
        this.d = SubscriptionHelper.CANCELLED;
        if (!this.f) {
            this.f = true;
            T t2 = this.c;
            if (t2 != null) {
                this.a.onSuccess(t2);
            } else {
                this.a.onError(new NoSuchElementException());
            }
        }
    }

    @Override // X.InterfaceC1631510sRu
    public final void onError(Throwable th) {
        if (this.f) {
            RxJavaPlugins.LIZJ(th);
            return;
        }
        this.f = true;
        this.d = SubscriptionHelper.CANCELLED;
        this.a.onError(th);
    }

    @Override // X.InterfaceC1630820sQn, X.InterfaceC1631510sRu
    public final void onSubscribe(Subscription subscription) {
        if (SubscriptionHelper.validate(this.d, subscription)) {
            this.d = subscription;
            this.a.onSubscribe(this);
            subscription.request(Long.MAX_VALUE);
        }
    }

    @Override // X.InterfaceC1631510sRu
    public final void onNext(T t2) {
        if (this.f) {
            return;
        }
        long j = this.e;
        if (j == this.b) {
            this.f = true;
            this.d.cancel();
            this.d = SubscriptionHelper.CANCELLED;
            this.a.onSuccess(t2);
            return;
        }
        this.e = j + 1;
    }

    public C1630670sQY(SingleObserver<? super T> singleObserver, long j, T t2) {
        this.a = singleObserver;
        this.b = j;
        this.c = t2;
    }
}
