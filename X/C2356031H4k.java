package X;

import java.util.NoSuchElementException;
import rx.Observable;
import rx.Subscriber;
import rx.internal.producers.SingleProducer;

/* renamed from: X.1H4k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2356031H4k implements InterfaceC1358280lLD<C2356011H4i, InterfaceC2356001H4h, InterfaceC2356001H4h> {
    /* JADX WARN: Type inference failed for: r0v2, types: [X.1H4L] */
    @Override // X.InterfaceC1358280lLD
    public final InterfaceC2356001H4h call(C2356011H4i c2356011H4i, InterfaceC2356001H4h interfaceC2356001H4h) {
        final InterfaceC2356001H4h interfaceC2356001H4h2 = interfaceC2356001H4h;
        AbstractC2356061H4n abstractC2356061H4nLJFF = C1H51.LJFF.LJFF();
        if (abstractC2356061H4nLJFF != C2356051H4m.LIZ) {
            final ?? r0 = new Observable.OnSubscribe<T>(interfaceC2356001H4h2) { // from class: X.1H4L
                public final InterfaceC2356001H4h<T> a;

                {
                    this.a = interfaceC2356001H4h2;
                }

                @Override // rx.Observable.OnSubscribe, X.C1H4I
                public final void call(Object obj) {
                    Subscriber subscriber = (Subscriber) obj;
                    AbstractC2355961H4d<T> abstractC2355961H4d = new AbstractC2355961H4d<T>(subscriber) { // from class: X.1H3u
                        public final Subscriber<? super T> b;

                        {
                            this.b = subscriber;
                        }

                        @Override // X.AbstractC2355961H4d
                        public final void LIZ(Throwable th) {
                            this.b.onError(th);
                        }

                        @Override // X.AbstractC2355961H4d
                        public final void LIZIZ(T t2) {
                            this.b.setProducer(new SingleProducer(this.b, t2));
                        }
                    };
                    subscriber.add(abstractC2355961H4d);
                    this.a.call(abstractC2355961H4d);
                }
            };
            abstractC2356061H4nLJFF.getClass();
            return new InterfaceC2356001H4h<T>(r0) { // from class: X.1H4f
                public final Observable.OnSubscribe<T> a;

                {
                    this.a = r0;
                }

                @Override // X.C1H4I
                public final void call(Object obj) {
                    final AbstractC2355961H4d abstractC2355961H4d = (AbstractC2355961H4d) obj;
                    Subscriber<T> subscriber = new Subscriber<T>(abstractC2355961H4d) { // from class: X.1H4g
                        public final AbstractC2355961H4d<? super T> a;
                        public T b;
                        public int c;

                        @Override // rx.Subscriber, X.InterfaceC2355561H2p
                        public final void onCompleted() {
                            int i = this.c;
                            if (i == 0) {
                                this.a.LIZ(new NoSuchElementException());
                            } else {
                                if (i != 1) {
                                    return;
                                }
                                this.c = 2;
                                T t2 = this.b;
                                this.b = null;
                                this.a.LIZIZ(t2);
                            }
                        }

                        {
                            this.a = abstractC2355961H4d;
                        }

                        @Override // rx.Subscriber, X.InterfaceC2355561H2p
                        public final void onError(Throwable th) {
                            if (this.c == 2) {
                                C2356161H4x.LIZ(th);
                            } else {
                                this.b = null;
                                this.a.LIZ(th);
                            }
                        }

                        @Override // rx.Subscriber, X.InterfaceC2355561H2p
                        public final void onNext(T t2) {
                            int i = this.c;
                            if (i == 0) {
                                this.c = 1;
                                this.b = t2;
                            } else {
                                if (i != 1) {
                                    return;
                                }
                                this.c = 2;
                                this.a.LIZ(new IndexOutOfBoundsException("The upstream produced more than one value"));
                            }
                        }
                    };
                    abstractC2355961H4d.a.LIZ(subscriber);
                    this.a.call(subscriber);
                }
            };
        }
        return interfaceC2356001H4h2;
    }
}
