package X;

import rx.Observable;
import rx.Subscriber;
import rx.exceptions.Exceptions;

/* renamed from: X.1H6a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2356451H6a extends Subscriber<Object> {
    public boolean a;
    public long b;
    public final /* synthetic */ Subscriber c;
    public final /* synthetic */ C2356591H6o d;
    public final /* synthetic */ C2357211H8y e;
    public final /* synthetic */ C2356391H5u f;

    @Override // rx.Subscriber, X.InterfaceC2355561H2p
    public final void onCompleted() {
        if (this.a) {
            return;
        }
        this.a = true;
        this.c.onCompleted();
    }

    @Override // rx.Subscriber
    public final void setProducer(InterfaceC2355971H4e interfaceC2355971H4e) {
        this.d.LIZJ(interfaceC2355971H4e);
    }

    @Override // rx.Subscriber, X.InterfaceC2355561H2p
    public final void onNext(Object obj) {
        if (this.a) {
            return;
        }
        this.b++;
        this.c.onNext(obj);
    }

    @Override // rx.Subscriber, X.InterfaceC2355561H2p
    public final void onError(Throwable th) throws Throwable {
        if (this.a) {
            Exceptions.throwIfFatal(th);
            C2356161H4x.LIZ(th);
            return;
        }
        this.a = true;
        try {
            unsubscribe();
            Subscriber<Object> subscriber = new Subscriber<Object>() { // from class: X.1H6e
                @Override // rx.Subscriber, X.InterfaceC2355561H2p
                public final void onCompleted() {
                    this.a.c.onCompleted();
                }

                @Override // rx.Subscriber, X.InterfaceC2355561H2p
                public final void onError(Throwable th2) {
                    this.a.c.onError(th2);
                }

                @Override // rx.Subscriber, X.InterfaceC2355561H2p
                public final void onNext(Object obj) {
                    this.a.c.onNext(obj);
                }

                @Override // rx.Subscriber
                public final void setProducer(InterfaceC2355971H4e interfaceC2355971H4e) {
                    this.a.d.LIZJ(interfaceC2355971H4e);
                }
            };
            this.e.LIZ(subscriber);
            long j = this.b;
            if (j != 0) {
                this.d.LIZIZ(j);
            }
            ((Observable) this.f.a.call(th)).unsafeSubscribe(subscriber);
        } catch (Throwable th2) {
            Exceptions.throwOrReport(th2, this.c);
        }
    }

    public C2356451H6a(C2356391H5u c2356391H5u, Subscriber subscriber, C2356591H6o c2356591H6o, C2357211H8y c2357211H8y) {
        this.f = c2356391H5u;
        this.c = subscriber;
        this.d = c2356591H6o;
        this.e = c2357211H8y;
    }
}
