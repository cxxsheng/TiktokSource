package X;

import rx.Subscriber;

/* renamed from: X.1H9y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2357471H9y extends Subscriber<Object> {
    public final C2357481H9z<Object> a;
    public final C2357471H9y b;
    public final /* synthetic */ C2357211H8y c;
    public final /* synthetic */ C1HAL d;
    public final /* synthetic */ C1H9I e;
    public final /* synthetic */ C1H9A f;

    @Override // rx.Subscriber, X.InterfaceC2355561H2p
    public final void onCompleted() throws Throwable {
        this.a.LIZIZ(this.e, this);
    }

    @Override // rx.Subscriber
    public final void onStart() {
        request(Long.MAX_VALUE);
    }

    @Override // rx.Subscriber, X.InterfaceC2355561H2p
    public final void onError(Throwable th) {
        this.e.onError(th);
        unsubscribe();
        C2357481H9z<Object> c2357481H9z = this.a;
        synchronized (c2357481H9z) {
            c2357481H9z.LIZ++;
            c2357481H9z.LIZIZ = null;
            c2357481H9z.LIZJ = false;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // rx.Subscriber, X.InterfaceC2355561H2p
    public final void onNext(Object obj) {
        final int i;
        C2357481H9z<Object> c2357481H9z = this.a;
        synchronized (c2357481H9z) {
            c2357481H9z.LIZIZ = obj;
            c2357481H9z.LIZJ = true;
            i = c2357481H9z.LIZ + 1;
            c2357481H9z.LIZ = i;
        }
        C2357211H8y c2357211H8y = this.c;
        C1HAL c1hal = this.d;
        C1H48 c1h48 = new C1H48() { // from class: X.1HA8
            @Override // X.C1H48
            public final void call() throws Throwable {
                C2357471H9y c2357471H9y = this.b;
                c2357471H9y.a.LIZ(i, c2357471H9y.e, c2357471H9y.b);
            }
        };
        C1H9A c1h9a = this.f;
        c2357211H8y.LIZ(c1hal.LIZJ(c1h48, c1h9a.a, c1h9a.b));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2357471H9y(C1H9A c1h9a, Subscriber subscriber, C2357211H8y c2357211H8y, C1HAL c1hal, C1H9I c1h9i) {
        super(subscriber);
        this.f = c1h9a;
        this.c = c2357211H8y;
        this.d = c1hal;
        this.e = c1h9i;
        this.a = new C2357481H9z<>();
        this.b = this;
    }
}
