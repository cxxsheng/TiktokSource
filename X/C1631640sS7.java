package X;

import io.reactivex.SingleObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.BiFunction;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import org.reactivestreams.Subscription;

/* renamed from: X.0sS7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1631640sS7<T, R> implements InterfaceC1630820sQn<T>, Disposable {
    public final SingleObserver<? super R> a;
    public final BiFunction<R, ? super T, R> b;
    public R c;
    public Subscription d;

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
        R r = this.c;
        if (r != null) {
            this.c = null;
            this.d = SubscriptionHelper.CANCELLED;
            this.a.onSuccess(r);
        }
    }

    @Override // X.InterfaceC1631510sRu
    public final void onError(Throwable th) {
        if (this.c != null) {
            this.c = null;
            this.d = SubscriptionHelper.CANCELLED;
            this.a.onError(th);
            return;
        }
        RxJavaPlugins.LIZJ(th);
    }

    @Override // X.InterfaceC1631510sRu
    public final void onNext(T t2) throws Throwable {
        R r = this.c;
        if (r != null) {
            try {
                R rApply = this.b.apply(r, t2);
                ObjectHelper.requireNonNull(rApply, "The reducer returned a null value");
                this.c = rApply;
            } catch (Throwable th) {
                C19882812k3.LIZ(th);
                this.d.cancel();
                onError(th);
            }
        }
    }

    @Override // X.InterfaceC1630820sQn, X.InterfaceC1631510sRu
    public final void onSubscribe(Subscription subscription) {
        if (SubscriptionHelper.validate(this.d, subscription)) {
            this.d = subscription;
            this.a.onSubscribe(this);
            subscription.request(Long.MAX_VALUE);
        }
    }

    public C1631640sS7(SingleObserver<? super R> singleObserver, BiFunction<R, ? super T, R> biFunction, R r) {
        this.a = singleObserver;
        this.c = r;
        this.b = biFunction;
    }
}
