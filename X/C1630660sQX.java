package X;

import io.reactivex.disposables.Disposable;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import org.reactivestreams.Subscription;

/* renamed from: X.0sQX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1630660sQX<T> implements InterfaceC1630820sQn<T>, Disposable {
    public final InterfaceC1629370sOS<? super T> a;
    public Subscription b;
    public boolean c;
    public T d;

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
        if (this.c) {
            return;
        }
        this.c = true;
        this.b = SubscriptionHelper.CANCELLED;
        T t2 = this.d;
        this.d = null;
        if (t2 == null) {
            this.a.onComplete();
        } else {
            this.a.onSuccess(t2);
        }
    }

    public C1630660sQX(InterfaceC1629370sOS<? super T> interfaceC1629370sOS) {
        this.a = interfaceC1629370sOS;
    }

    @Override // X.InterfaceC1631510sRu
    public final void onError(Throwable th) {
        if (this.c) {
            RxJavaPlugins.LIZJ(th);
            return;
        }
        this.c = true;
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

    @Override // X.InterfaceC1631510sRu
    public final void onNext(T t2) {
        if (this.c) {
            return;
        }
        if (this.d != null) {
            this.c = true;
            this.b.cancel();
            this.b = SubscriptionHelper.CANCELLED;
            this.a.onError(new IllegalArgumentException("Sequence contains more than one element!"));
            return;
        }
        this.d = t2;
    }
}
