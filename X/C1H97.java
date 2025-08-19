package X;

import java.util.concurrent.atomic.AtomicLong;
import rx.Subscriber;

/* renamed from: X.1H97, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1H97 extends Subscriber<Object> {
    public int a;
    public boolean b;
    public final /* synthetic */ Subscriber c;
    public final /* synthetic */ C1H96 d;

    @Override // rx.Subscriber, X.InterfaceC2355561H2p
    public final void onCompleted() {
        if (!this.b) {
            this.b = true;
            this.c.onCompleted();
        }
    }

    @Override // rx.Subscriber
    public final void setProducer(final InterfaceC2355971H4e interfaceC2355971H4e) {
        this.c.setProducer(new InterfaceC2355971H4e() { // from class: X.1H98
            public final AtomicLong a = new AtomicLong(0);

            @Override // X.InterfaceC2355971H4e
            public final void request(long j) {
                long j2;
                long jMin;
                if (j > 0 && !this.c.b) {
                    do {
                        j2 = this.a.get();
                        jMin = Math.min(j, this.c.d.a - j2);
                        if (jMin == 0) {
                            return;
                        }
                    } while (!this.a.compareAndSet(j2, j2 + jMin));
                    interfaceC2355971H4e.request(jMin);
                }
            }
        });
    }

    @Override // rx.Subscriber, X.InterfaceC2355561H2p
    public final void onError(Throwable th) {
        if (!this.b) {
            this.b = true;
            try {
                this.c.onError(th);
            } finally {
                unsubscribe();
            }
        }
    }

    @Override // rx.Subscriber, X.InterfaceC2355561H2p
    public final void onNext(Object obj) {
        boolean z;
        if (!isUnsubscribed()) {
            int i = this.a;
            int i2 = i + 1;
            this.a = i2;
            int i3 = this.d.a;
            if (i < i3) {
                if (i2 == i3) {
                    z = true;
                } else {
                    z = false;
                }
                this.c.onNext(obj);
                if (z && !this.b) {
                    this.b = true;
                    try {
                        this.c.onCompleted();
                    } finally {
                        unsubscribe();
                    }
                }
            }
        }
    }

    public C1H97(C1H96 c1h96, Subscriber subscriber) {
        this.d = c1h96;
        this.c = subscriber;
    }
}
