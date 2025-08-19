package X;

import rx.Observable;
import rx.Subscriber;
import rx.exceptions.Exceptions;
import rx.subjects.PublishSubject;

/* renamed from: X.1H5o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2356331H5o<T, V> implements InterfaceC2356021H4j<T, T> {
    public final InterfaceC2214731BfQ<? super T, ? extends Observable<V>> a;

    public C2356331H5o(InterfaceC2214731BfQ interfaceC2214731BfQ) {
        this.a = interfaceC2214731BfQ;
    }

    @Override // X.InterfaceC2214731BfQ
    public final Object call(Object obj) {
        final Subscriber subscriber = (Subscriber) obj;
        final C1H9I c1h9i = new C1H9I(subscriber, true);
        final PublishSubject publishSubjectLIZ = PublishSubject.LIZ();
        subscriber.add(Observable.merge(publishSubjectLIZ).unsafeSubscribe(new C1H33(c1h9i)));
        return new Subscriber<Object>(subscriber) { // from class: X.1H5s
            @Override // rx.Subscriber, X.InterfaceC2355561H2p
            public final void onCompleted() {
                publishSubjectLIZ.onCompleted();
            }

            @Override // rx.Subscriber, X.InterfaceC2355561H2p
            public final void onError(Throwable th) {
                c1h9i.onError(th);
            }

            @Override // rx.Subscriber, X.InterfaceC2355561H2p
            public final void onNext(final Object obj2) {
                try {
                    publishSubjectLIZ.onNext(((Observable) this.c.a.call(obj2)).take(1).defaultIfEmpty(null).map(new InterfaceC2214731BfQ<Object, Object>() { // from class: X.1Bfn
                        @Override // X.InterfaceC2214731BfQ
                        public final Object call(Object obj3) {
                            return obj2;
                        }
                    }));
                } catch (Throwable th) {
                    Exceptions.throwOrReport(th, this);
                }
            }
        };
    }
}
