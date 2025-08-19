package X;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import rx.Observable;
import rx.Subscriber;

/* renamed from: X.1HA4, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1HA4 implements C1H48 {
    public final /* synthetic */ Observable a;
    public final /* synthetic */ Subscriber b;
    public final /* synthetic */ AtomicLong c;
    public final /* synthetic */ C1HAL d;
    public final /* synthetic */ C1H48 e;
    public final /* synthetic */ AtomicBoolean f;

    @Override // X.C1H48
    public final void call() {
        Observable observable = this.a;
        final Subscriber subscriber = this.b;
        observable.unsafeSubscribe(new Subscriber<Object>(subscriber) { // from class: X.1HA3
            @Override // rx.Subscriber, X.InterfaceC2355561H2p
            public final void onCompleted() {
                this.a.b.onCompleted();
            }

            @Override // rx.Subscriber, X.InterfaceC2355561H2p
            public final void onError(Throwable th) {
                this.a.b.onError(th);
            }

            @Override // rx.Subscriber
            public final void setProducer(InterfaceC2355971H4e interfaceC2355971H4e) {
                interfaceC2355971H4e.request(Long.MAX_VALUE);
            }

            @Override // rx.Subscriber, X.InterfaceC2355561H2p
            public final void onNext(Object obj) {
                if (!this.a.b.isUnsubscribed()) {
                    if (this.a.c.get() > 0) {
                        C1HA4 c1ha4 = this.a;
                        c1ha4.d.LIZIZ(c1ha4.e);
                    } else {
                        this.a.f.compareAndSet(false, true);
                    }
                }
            }
        });
    }

    public C1HA4(Observable observable, Subscriber subscriber, AtomicLong atomicLong, C1HAL c1hal, C1H6H c1h6h, AtomicBoolean atomicBoolean) {
        this.a = observable;
        this.b = subscriber;
        this.c = atomicLong;
        this.d = c1hal;
        this.e = c1h6h;
        this.f = atomicBoolean;
    }
}
