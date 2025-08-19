package X;

import rx.Observable;
import rx.Subscriber;
import rx.exceptions.Exceptions;

/* renamed from: X.1H9x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2357461H9x extends Subscriber<Object> {
    public final C2357481H9z<Object> a;
    public final C2357461H9x b;
    public final /* synthetic */ C1H9I c;
    public final /* synthetic */ C2357211H8y d;
    public final /* synthetic */ C2356411H5w e;

    @Override // rx.Subscriber, X.InterfaceC2355561H2p
    public final void onCompleted() throws Throwable {
        this.a.LIZIZ(this.c, this);
    }

    @Override // rx.Subscriber
    public final void onStart() {
        request(Long.MAX_VALUE);
    }

    @Override // rx.Subscriber, X.InterfaceC2355561H2p
    public final void onError(Throwable th) {
        this.c.onError(th);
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
        try {
            Observable observable = (Observable) this.e.a.call(obj);
            C2357481H9z<Object> c2357481H9z = this.a;
            synchronized (c2357481H9z) {
                c2357481H9z.LIZIZ = obj;
                c2357481H9z.LIZJ = true;
                i = c2357481H9z.LIZ + 1;
                c2357481H9z.LIZ = i;
            }
            Subscriber<Object> subscriber = new Subscriber<Object>() { // from class: X.1HA1
                @Override // rx.Subscriber, X.InterfaceC2355561H2p
                public final void onCompleted() throws Throwable {
                    C2357461H9x c2357461H9x = this.b;
                    c2357461H9x.a.LIZ(i, c2357461H9x.c, c2357461H9x.b);
                    unsubscribe();
                }

                @Override // rx.Subscriber, X.InterfaceC2355561H2p
                public final void onNext(Object obj2) {
                    onCompleted();
                }

                @Override // rx.Subscriber, X.InterfaceC2355561H2p
                public final void onError(Throwable th) {
                    this.b.b.onError(th);
                }
            };
            this.d.LIZ(subscriber);
            observable.unsafeSubscribe(subscriber);
        } catch (Throwable th) {
            Exceptions.throwOrReport(th, this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2357461H9x(C2356411H5w c2356411H5w, Subscriber subscriber, C1H9I c1h9i, C2357211H8y c2357211H8y) {
        super(subscriber);
        this.e = c2356411H5w;
        this.c = c1h9i;
        this.d = c2357211H8y;
        this.a = new C2357481H9z<>();
        this.b = this;
    }
}
