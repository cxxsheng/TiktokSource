package X;

import rx.Observable;
import rx.Subscriber;
import rx.exceptions.Exceptions;
import rx.exceptions.OnErrorThrowable;

/* renamed from: X.1H5K, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1H5K<T, U, R> implements InterfaceC2356021H4j<Observable<? extends R>, T> {
    public final InterfaceC2214731BfQ<? super T, ? extends Observable<? extends U>> a;
    public final InterfaceC1358280lLD<? super T, ? super U, ? extends R> b;

    @Override // X.InterfaceC2214731BfQ
    public final Object call(Object obj) {
        final Subscriber subscriber = (Subscriber) obj;
        final InterfaceC2214731BfQ<? super T, ? extends Observable<? extends U>> interfaceC2214731BfQ = this.a;
        final InterfaceC1358280lLD<? super T, ? super U, ? extends R> interfaceC1358280lLD = this.b;
        Subscriber<T> subscriber2 = new Subscriber<T>(subscriber, interfaceC2214731BfQ, interfaceC1358280lLD) { // from class: X.1H5J
            public final Subscriber<? super Observable<? extends R>> a;
            public final InterfaceC2214731BfQ<? super T, ? extends Observable<? extends U>> b;
            public final InterfaceC1358280lLD<? super T, ? super U, ? extends R> c;
            public boolean d;

            @Override // rx.Subscriber, X.InterfaceC2355561H2p
            public final void onCompleted() {
                if (this.d) {
                    return;
                }
                this.a.onCompleted();
            }

            @Override // rx.Subscriber
            public final void setProducer(InterfaceC2355971H4e interfaceC2355971H4e) {
                this.a.setProducer(interfaceC2355971H4e);
            }

            @Override // rx.Subscriber, X.InterfaceC2355561H2p
            public final void onError(Throwable th) {
                if (this.d) {
                    C2356161H4x.LIZ(th);
                } else {
                    this.d = true;
                    this.a.onError(th);
                }
            }

            @Override // rx.Subscriber, X.InterfaceC2355561H2p
            public final void onNext(T t2) throws Throwable {
                try {
                    this.a.onNext(this.b.call(t2).map(new InterfaceC2214731BfQ<U, R>(t2, this.c) { // from class: X.1H5I
                        public final T a;
                        public final InterfaceC1358280lLD<? super T, ? super U, ? extends R> b;

                        @Override // X.InterfaceC2214731BfQ
                        public final R call(U u) {
                            return this.b.call(this.a, u);
                        }

                        {
                            this.a = t2;
                            this.b = interfaceC1358280lLD;
                        }
                    }));
                } catch (Throwable th) {
                    Exceptions.throwIfFatal(th);
                    unsubscribe();
                    onError(OnErrorThrowable.addValueAsLastCause(th, t2));
                }
            }

            {
                this.a = subscriber;
                this.b = interfaceC2214731BfQ;
                this.c = interfaceC1358280lLD;
            }
        };
        subscriber.add(subscriber2);
        return subscriber2;
    }

    public C1H5K(InterfaceC2214731BfQ<? super T, ? extends Observable<? extends U>> interfaceC2214731BfQ, InterfaceC1358280lLD<? super T, ? super U, ? extends R> interfaceC1358280lLD) {
        this.a = interfaceC2214731BfQ;
        this.b = interfaceC1358280lLD;
    }
}
