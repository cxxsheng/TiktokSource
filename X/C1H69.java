package X;

import rx.Subscriber;
import rx.exceptions.MissingBackpressureException;
import rx.internal.operators.NotificationLite;
import rx.internal.operators.OperatorZip;

/* renamed from: X.1H69, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1H69 extends Subscriber {
    public final C1H6A a;
    public final /* synthetic */ OperatorZip.Zip b;

    @Override // rx.Subscriber
    public final void onStart() {
        request(C1H6A.c);
    }

    @Override // rx.Subscriber, X.InterfaceC2355561H2p
    public final void onCompleted() throws Throwable {
        C1H6A c1h6a = this.a;
        if (c1h6a.b == null) {
            c1h6a.b = NotificationLite.LIZ;
        }
        this.b.tick();
    }

    @Override // rx.Subscriber, X.InterfaceC2355561H2p
    public final void onError(Throwable th) {
        this.b.child.onError(th);
    }

    @Override // rx.Subscriber, X.InterfaceC2355561H2p
    public final void onNext(Object obj) throws Throwable {
        try {
            this.a.LIZ(obj);
        } catch (MissingBackpressureException e) {
            onError(e);
        }
        this.b.tick();
    }

    public C1H69(OperatorZip.Zip zip) {
        C1H6A c1h6a;
        this.b = zip;
        int i = C1H6A.c;
        if (C2357711HAw.LIZIZ()) {
            c1h6a = new C1H6A(true, C1H6A.c);
        } else {
            c1h6a = new C1H6A();
        }
        this.a = c1h6a;
    }
}
