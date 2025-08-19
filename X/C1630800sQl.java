package X;

import io.reactivex.SingleObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.NoSuchElementException;
import org.reactivestreams.Subscription;

/* renamed from: X.0sQl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1630800sQl<T> implements InterfaceC1630820sQn<T>, Disposable {
    public final SingleObserver<? super T> a;
    public Subscription b;
    public T c;
    public boolean d;
    public volatile boolean e;

    @Override // io.reactivex.disposables.Disposable
    public final boolean isDisposed() {
        return this.e;
    }

    @Override // io.reactivex.disposables.Disposable
    public final void dispose() {
        this.e = true;
        this.b.cancel();
    }

    @Override // X.InterfaceC1631510sRu
    public final void onComplete() {
        if (this.d) {
            return;
        }
        this.d = true;
        T t2 = this.c;
        this.c = null;
        if (t2 == null) {
            this.a.onError(new NoSuchElementException("The source Publisher is empty"));
        } else {
            this.a.onSuccess(t2);
        }
    }

    public C1630800sQl(SingleObserver<? super T> singleObserver) {
        this.a = singleObserver;
    }

    @Override // X.InterfaceC1631510sRu
    public final void onError(Throwable th) {
        if (this.d) {
            RxJavaPlugins.LIZJ(th);
            return;
        }
        this.d = true;
        this.c = null;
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
        if (this.d) {
            return;
        }
        if (this.c != null) {
            this.b.cancel();
            this.d = true;
            this.c = null;
            this.a.onError(new IndexOutOfBoundsException("Too many elements in the Publisher"));
            return;
        }
        this.c = t2;
    }
}
