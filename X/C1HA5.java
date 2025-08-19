package X;

import rx.Subscriber;

/* renamed from: X.1HA5, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1HA5 extends Subscriber<Object> {
    public boolean a;
    public final /* synthetic */ C1HAL b;
    public final /* synthetic */ Subscriber c;
    public final /* synthetic */ C1H9C d;

    @Override // rx.Subscriber, X.InterfaceC2355561H2p
    public final void onCompleted() {
        C1HAL c1hal = this.b;
        C1H48 c1h48 = new C1H48() { // from class: X.1HAI
            @Override // X.C1H48
            public final void call() {
                C1HA5 c1ha5 = this.a;
                if (!c1ha5.a) {
                    c1ha5.a = true;
                    c1ha5.c.onCompleted();
                }
            }
        };
        C1H9C c1h9c = this.d;
        c1hal.LIZJ(c1h48, c1h9c.a, c1h9c.b);
    }

    @Override // rx.Subscriber, X.InterfaceC2355561H2p
    public final void onError(final Throwable th) {
        this.b.LIZIZ(new C1H48() { // from class: X.1HA6
            @Override // X.C1H48
            public final void call() {
                C1HA5 c1ha5 = this.b;
                if (!c1ha5.a) {
                    c1ha5.a = true;
                    c1ha5.c.onError(th);
                    this.b.b.unsubscribe();
                }
            }
        });
    }

    @Override // rx.Subscriber, X.InterfaceC2355561H2p
    public final void onNext(final Object obj) {
        C1HAL c1hal = this.b;
        C1H48 c1h48 = new C1H48() { // from class: X.1HAJ
            @Override // X.C1H48
            public final void call() {
                C1HA5 c1ha5 = this.b;
                if (!c1ha5.a) {
                    c1ha5.c.onNext(obj);
                }
            }
        };
        C1H9C c1h9c = this.d;
        c1hal.LIZJ(c1h48, c1h9c.a, c1h9c.b);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1HA5(C1H9C c1h9c, Subscriber subscriber, C1HAL c1hal, Subscriber subscriber2) {
        super(subscriber);
        this.d = c1h9c;
        this.b = c1hal;
        this.c = subscriber2;
    }
}
