package X;

import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.NotificationLite;
import io.reactivex.plugins.RxJavaPlugins;
import org.reactivestreams.Subscription;

/* renamed from: X.0sUM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1633030sUM<T> implements InterfaceC1630820sQn<T>, Subscription {
    public final InterfaceC1631510sRu<? super T> a;
    public Subscription b;
    public boolean c;
    public C1633050sUO<Object> d;
    public volatile boolean e;

    @Override // org.reactivestreams.Subscription
    public final void cancel() {
        this.b.cancel();
    }

    public final void LIZ() {
        C1633050sUO<Object> c1633050sUO;
        do {
            synchronized (this) {
                c1633050sUO = this.d;
                if (c1633050sUO == null) {
                    this.c = false;
                    return;
                }
                this.d = null;
            }
        } while (!c1633050sUO.LIZ(this.a));
    }

    @Override // X.InterfaceC1631510sRu
    public final void onComplete() {
        if (this.e) {
            return;
        }
        synchronized (this) {
            if (this.e) {
                return;
            }
            if (this.c) {
                C1633050sUO<Object> c1633050sUO = this.d;
                if (c1633050sUO == null) {
                    c1633050sUO = new C1633050sUO<>();
                    this.d = c1633050sUO;
                }
                c1633050sUO.LIZIZ(NotificationLite.complete());
                return;
            }
            this.e = true;
            this.c = true;
            this.a.onComplete();
        }
    }

    public C1633030sUM(InterfaceC1631510sRu<? super T> interfaceC1631510sRu) {
        this.a = interfaceC1631510sRu;
    }

    @Override // org.reactivestreams.Subscription
    public final void request(long j) {
        this.b.request(j);
    }

    @Override // X.InterfaceC1630820sQn, X.InterfaceC1631510sRu
    public final void onSubscribe(Subscription subscription) {
        if (SubscriptionHelper.validate(this.b, subscription)) {
            this.b = subscription;
            this.a.onSubscribe(this);
        }
    }

    @Override // X.InterfaceC1631510sRu
    public final void onError(Throwable th) {
        if (this.e) {
            RxJavaPlugins.LIZJ(th);
            return;
        }
        synchronized (this) {
            boolean z = true;
            if (!this.e) {
                if (this.c) {
                    this.e = true;
                    C1633050sUO<Object> c1633050sUO = this.d;
                    if (c1633050sUO == null) {
                        c1633050sUO = new C1633050sUO<>();
                        this.d = c1633050sUO;
                    }
                    c1633050sUO.LIZ[0] = NotificationLite.error(th);
                    return;
                }
                this.e = true;
                this.c = true;
                z = false;
            }
            if (z) {
                RxJavaPlugins.LIZJ(th);
            } else {
                this.a.onError(th);
            }
        }
    }

    @Override // X.InterfaceC1631510sRu
    public final void onNext(T t2) {
        if (this.e) {
            return;
        }
        if (t2 == null) {
            this.b.cancel();
            onError(new NullPointerException("onNext called with null. Null values are generally not allowed in 2.x operators and sources."));
            return;
        }
        synchronized (this) {
            if (this.e) {
                return;
            }
            if (this.c) {
                C1633050sUO<Object> c1633050sUO = this.d;
                if (c1633050sUO == null) {
                    c1633050sUO = new C1633050sUO<>();
                    this.d = c1633050sUO;
                }
                NotificationLite.next(t2);
                c1633050sUO.LIZIZ(t2);
                return;
            }
            this.c = true;
            this.a.onNext(t2);
            LIZ();
        }
    }
}
