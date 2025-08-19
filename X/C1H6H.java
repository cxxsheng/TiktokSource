package X;

import java.util.concurrent.atomic.AtomicLong;
import rx.Notification;
import rx.Subscriber;

/* renamed from: X.1H6H, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1H6H implements C1H48 {
    public final /* synthetic */ Subscriber a;
    public final /* synthetic */ C1H4E b;
    public final /* synthetic */ C2356591H6o c;
    public final /* synthetic */ AtomicLong d;
    public final /* synthetic */ C2357211H8y e;
    public final /* synthetic */ C2356311H5m f;

    @Override // X.C1H48
    public final void call() {
        if (this.a.isUnsubscribed()) {
            return;
        }
        Subscriber<Object> subscriber = new Subscriber<Object>() { // from class: X.1H6b
            public boolean a;

            @Override // rx.Subscriber, X.InterfaceC2355561H2p
            public final void onCompleted() {
                if (!this.a) {
                    this.a = true;
                    unsubscribe();
                    this.b.b.onNext(Notification.LIZLLL);
                }
            }

            @Override // rx.Subscriber
            public final void setProducer(InterfaceC2355971H4e interfaceC2355971H4e) {
                this.b.c.LIZJ(interfaceC2355971H4e);
            }

            @Override // rx.Subscriber, X.InterfaceC2355561H2p
            public final void onError(Throwable th) {
                if (!this.a) {
                    this.a = true;
                    unsubscribe();
                    this.b.b.onNext(new Notification(Notification.Kind.OnError, null, th));
                }
            }

            @Override // rx.Subscriber, X.InterfaceC2355561H2p
            public final void onNext(Object obj) {
                long j;
                if (!this.a) {
                    this.b.a.onNext(obj);
                    do {
                        j = this.b.d.get();
                        if (j == Long.MAX_VALUE) {
                            break;
                        }
                    } while (!this.b.d.compareAndSet(j, j - 1));
                    this.b.c.LIZIZ(1L);
                }
            }
        };
        this.e.LIZ(subscriber);
        this.f.a.unsafeSubscribe(subscriber);
    }

    public C1H6H(C2356311H5m c2356311H5m, Subscriber subscriber, C1H9H c1h9h, C2356591H6o c2356591H6o, AtomicLong atomicLong, C2357211H8y c2357211H8y) {
        this.f = c2356311H5m;
        this.a = subscriber;
        this.b = c1h9h;
        this.c = c2356591H6o;
        this.d = atomicLong;
        this.e = c2357211H8y;
    }
}
