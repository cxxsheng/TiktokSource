package X;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import rx.Observable;
import rx.Subscriber;
import rx.exceptions.Exceptions;

/* renamed from: X.1H5h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2356261H5h<T, TOpening, TClosing> implements InterfaceC2356021H4j<List<T>, T> {
    public final Observable<? extends TOpening> a;
    public final InterfaceC2214731BfQ<? super TOpening, ? extends Observable<? extends TClosing>> b;

    @Override // X.InterfaceC2214731BfQ
    public final Object call(Object obj) {
        Subscriber subscriber = (Subscriber) obj;
        final C2356281H5j c2356281H5j = new C2356281H5j(this, new C1H9I(subscriber, true));
        Subscriber<? super Object> subscriber2 = new Subscriber<Object>() { // from class: X.1H5i
            @Override // rx.Subscriber, X.InterfaceC2355561H2p
            public final void onCompleted() {
                c2356281H5j.onCompleted();
            }

            @Override // rx.Subscriber, X.InterfaceC2355561H2p
            public final void onError(Throwable th) {
                c2356281H5j.onError(th);
            }

            @Override // rx.Subscriber, X.InterfaceC2355561H2p
            public final void onNext(Object obj2) {
                final C2356281H5j c2356281H5j2 = c2356281H5j;
                c2356281H5j2.getClass();
                final ArrayList arrayList = new ArrayList();
                synchronized (c2356281H5j2) {
                    if (c2356281H5j2.c) {
                        return;
                    }
                    ((LinkedList) c2356281H5j2.b).add(arrayList);
                    try {
                        Observable observable = (Observable) c2356281H5j2.e.b.call(obj2);
                        Subscriber<Object> subscriber3 = new Subscriber<Object>() { // from class: X.1H6O
                            @Override // rx.Subscriber, X.InterfaceC2355561H2p
                            public final void onCompleted() {
                                c2356281H5j2.d.LIZIZ(this);
                                c2356281H5j2.LIZ(arrayList);
                            }

                            @Override // rx.Subscriber, X.InterfaceC2355561H2p
                            public final void onError(Throwable th) {
                                c2356281H5j2.onError(th);
                            }

                            @Override // rx.Subscriber, X.InterfaceC2355561H2p
                            public final void onNext(Object obj3) {
                                c2356281H5j2.d.LIZIZ(this);
                                c2356281H5j2.LIZ(arrayList);
                            }
                        };
                        c2356281H5j2.d.LIZ(subscriber3);
                        observable.unsafeSubscribe(subscriber3);
                    } catch (Throwable th) {
                        Exceptions.throwOrReport(th, c2356281H5j2);
                    }
                }
            }
        };
        subscriber.add(subscriber2);
        subscriber.add(c2356281H5j);
        this.a.unsafeSubscribe(subscriber2);
        return c2356281H5j;
    }

    public C2356261H5h(Observable<? extends TOpening> observable, InterfaceC2214731BfQ<? super TOpening, ? extends Observable<? extends TClosing>> interfaceC2214731BfQ) {
        this.a = observable;
        this.b = interfaceC2214731BfQ;
    }
}
