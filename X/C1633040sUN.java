package X;

import io.reactivex.internal.util.NotificationLite;
import io.reactivex.plugins.RxJavaPlugins;
import io.reactivex.processors.UnicastProcessor;
import org.reactivestreams.Subscription;

/* renamed from: X.0sUN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1633040sUN<T> extends AbstractC1632920sUB<T> {
    public final AbstractC1632920sUB<T> b;
    public boolean c;
    public C1633050sUO<Object> d;
    public volatile boolean e;

    public final void LJJIZ() {
        C1633050sUO<Object> c1633050sUO;
        while (true) {
            synchronized (this) {
                c1633050sUO = this.d;
                if (c1633050sUO == null) {
                    this.c = false;
                    return;
                }
                this.d = null;
            }
            c1633050sUO.LIZ(this.b);
        }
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
            this.e = true;
            if (this.c) {
                C1633050sUO<Object> c1633050sUO = this.d;
                if (c1633050sUO == null) {
                    c1633050sUO = new C1633050sUO<>();
                    this.d = c1633050sUO;
                }
                c1633050sUO.LIZIZ(NotificationLite.complete());
                return;
            }
            this.c = true;
            this.b.onComplete();
        }
    }

    public C1633040sUN(UnicastProcessor unicastProcessor) {
        this.b = unicastProcessor;
    }

    @Override // io.reactivex.Flowable
    public final void LJJIJL(InterfaceC1631510sRu<? super T> interfaceC1631510sRu) {
        this.b.subscribe(interfaceC1631510sRu);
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
                this.e = true;
                if (this.c) {
                    C1633050sUO<Object> c1633050sUO = this.d;
                    if (c1633050sUO == null) {
                        c1633050sUO = new C1633050sUO<>();
                        this.d = c1633050sUO;
                    }
                    c1633050sUO.LIZ[0] = NotificationLite.error(th);
                    return;
                }
                this.c = true;
                z = false;
            }
            if (z) {
                RxJavaPlugins.LIZJ(th);
            } else {
                this.b.onError(th);
            }
        }
    }

    @Override // X.InterfaceC1631510sRu
    public final void onNext(T t2) {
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
                NotificationLite.next(t2);
                c1633050sUO.LIZIZ(t2);
                return;
            }
            this.c = true;
            this.b.onNext(t2);
            LJJIZ();
        }
    }

    @Override // X.InterfaceC1631510sRu
    public final void onSubscribe(Subscription subscription) {
        boolean z = true;
        if (!this.e) {
            synchronized (this) {
                if (!this.e) {
                    if (this.c) {
                        C1633050sUO<Object> c1633050sUO = this.d;
                        if (c1633050sUO == null) {
                            c1633050sUO = new C1633050sUO<>();
                            this.d = c1633050sUO;
                        }
                        c1633050sUO.LIZIZ(NotificationLite.subscription(subscription));
                        return;
                    }
                    this.c = true;
                    z = false;
                }
                if (!z) {
                    this.b.onSubscribe(subscription);
                    LJJIZ();
                    return;
                }
            }
        }
        subscription.cancel();
    }
}
