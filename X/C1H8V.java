package X;

import rx.Observable;
import rx.Scheduler;
import rx.Subscriber;

/* renamed from: X.1H8V, reason: invalid class name */
/* loaded from: classes48.dex */
public class C1H8V<T> implements InterfaceC2356021H4j<T, T> {
    public final InterfaceC2357161H8t<T> a;
    public final InterfaceC2357151H8s<T> b;
    public final Observable<? extends T> c;
    public final Scheduler d;

    @Override // X.InterfaceC2214731BfQ
    public final Object call(Object obj) {
        Subscriber subscriber = (Subscriber) obj;
        C1HAL c1halCreateWorker = this.d.createWorker();
        subscriber.add(c1halCreateWorker);
        C1H9I c1h9i = new C1H9I(subscriber, true);
        C2357211H8y c2357211H8y = new C2357211H8y();
        c1h9i.add(c2357211H8y);
        C1H8W c1h8w = new C1H8W(c1h9i, this.b, c2357211H8y, this.c, c1halCreateWorker);
        c1h9i.add(c1h8w);
        c1h9i.setProducer(c1h8w.f);
        c2357211H8y.LIZ(this.a.LIZ(c1h8w, 0L, c1halCreateWorker));
        return c1h8w;
    }

    public C1H8V(InterfaceC2357161H8t<T> interfaceC2357161H8t, InterfaceC2357151H8s<T> interfaceC2357151H8s, Observable<? extends T> observable, Scheduler scheduler) {
        this.a = interfaceC2357161H8t;
        this.b = interfaceC2357151H8s;
        this.c = observable;
        this.d = scheduler;
    }
}
