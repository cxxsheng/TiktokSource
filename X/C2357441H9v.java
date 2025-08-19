package X;

import rx.Subscriber;

/* renamed from: X.1H9v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2357441H9v extends Subscriber<Object> {
    public final /* synthetic */ Subscriber a;
    public final /* synthetic */ C2356191H5a b;
    public final /* synthetic */ C2357421H9t c;

    @Override // rx.Subscriber, X.InterfaceC2355561H2p
    public final void onCompleted() {
        LIZ();
        this.a.onCompleted();
    }

    public final void LIZ() {
        this.c.d.lock();
        try {
            if (this.c.b == this.b) {
                Object obj = this.c.a;
                if (obj instanceof InterfaceC2356081H4p) {
                    ((InterfaceC2356081H4p) obj).unsubscribe();
                }
                this.c.b.unsubscribe();
                this.c.b = new C2356191H5a();
                this.c.c.set(0);
            }
        } finally {
            this.c.d.unlock();
        }
    }

    @Override // rx.Subscriber, X.InterfaceC2355561H2p
    public final void onNext(Object obj) {
        this.a.onNext(obj);
    }

    @Override // rx.Subscriber, X.InterfaceC2355561H2p
    public final void onError(Throwable th) {
        LIZ();
        this.a.onError(th);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2357441H9v(C2357421H9t c2357421H9t, Subscriber subscriber, Subscriber subscriber2, C2356191H5a c2356191H5a) {
        super(subscriber);
        this.c = c2357421H9t;
        this.a = subscriber2;
        this.b = c2356191H5a;
    }
}
