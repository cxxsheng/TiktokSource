package X;

import java.util.Iterator;
import java.util.LinkedList;
import rx.Observable;
import rx.Subscriber;
import rx.subjects.UnicastSubject;

/* renamed from: X.1H8i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2357051H8i<T, U, V> implements InterfaceC2356021H4j<Observable<T>, T> {
    public final Observable<? extends U> a;
    public final InterfaceC2214731BfQ<? super U, ? extends Observable<? extends V>> b;

    @Override // X.InterfaceC2214731BfQ
    public final Object call(Object obj) {
        Subscriber subscriber = (Subscriber) obj;
        C2356191H5a c2356191H5a = new C2356191H5a();
        subscriber.add(c2356191H5a);
        final C1H9E c1h9e = new C1H9E(this, subscriber, c2356191H5a);
        Subscriber<? super Object> subscriber2 = new Subscriber<Object>() { // from class: X.1H9D
            @Override // rx.Subscriber, X.InterfaceC2355561H2p
            public final void onCompleted() {
                c1h9e.onCompleted();
            }

            @Override // rx.Subscriber
            public final void onStart() {
                request(Long.MAX_VALUE);
            }

            @Override // rx.Subscriber, X.InterfaceC2355561H2p
            public final void onError(Throwable th) {
                c1h9e.onError(th);
            }

            @Override // rx.Subscriber, X.InterfaceC2355561H2p
            public final void onNext(Object obj2) {
                final C1H9E c1h9e2 = c1h9e;
                c1h9e2.getClass();
                UnicastSubject unicastSubjectLIZ = UnicastSubject.LIZ();
                final C1H9J c1h9j = new C1H9J(unicastSubjectLIZ, unicastSubjectLIZ);
                synchronized (c1h9e2.c) {
                    if (c1h9e2.e) {
                        return;
                    }
                    ((LinkedList) c1h9e2.d).add(c1h9j);
                    c1h9e2.a.onNext(unicastSubjectLIZ);
                    try {
                        Observable observable = (Observable) c1h9e2.f.b.call(obj2);
                        Subscriber<Object> subscriber3 = new Subscriber<Object>() { // from class: X.1H9G
                            public boolean a = true;

                            @Override // rx.Subscriber, X.InterfaceC2355561H2p
                            public final void onCompleted() {
                                if (this.a) {
                                    boolean z = false;
                                    this.a = false;
                                    C1H9E c1h9e3 = c1h9e2;
                                    C1H9J c1h9j2 = c1h9j;
                                    synchronized (c1h9e3.c) {
                                        if (!c1h9e3.e) {
                                            Iterator it = c1h9e3.d.iterator();
                                            while (true) {
                                                if (!it.hasNext()) {
                                                    break;
                                                }
                                                if (((C1H9J) it.next()) == c1h9j2) {
                                                    it.remove();
                                                    z = true;
                                                    break;
                                                }
                                            }
                                            if (z) {
                                                c1h9j2.LIZ.onCompleted();
                                            }
                                        }
                                    }
                                    c1h9e2.b.LIZIZ(this);
                                }
                            }

                            @Override // rx.Subscriber, X.InterfaceC2355561H2p
                            public final void onNext(Object obj3) {
                                onCompleted();
                            }

                            @Override // rx.Subscriber, X.InterfaceC2355561H2p
                            public final void onError(Throwable th) {
                                c1h9e2.onError(th);
                            }
                        };
                        c1h9e2.b.LIZ(subscriber3);
                        observable.unsafeSubscribe(subscriber3);
                    } catch (Throwable th) {
                        c1h9e2.onError(th);
                    }
                }
            }
        };
        c2356191H5a.LIZ(c1h9e);
        c2356191H5a.LIZ(subscriber2);
        this.a.unsafeSubscribe(subscriber2);
        return c1h9e;
    }

    public C2357051H8i(Observable<? extends U> observable, InterfaceC2214731BfQ<? super U, ? extends Observable<? extends V>> interfaceC2214731BfQ) {
        this.a = observable;
        this.b = interfaceC2214731BfQ;
    }
}
