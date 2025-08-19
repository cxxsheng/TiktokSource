package X;

import rx.Subscriber;
import rx.exceptions.Exceptions;
import rx.functions.Func0;

/* renamed from: X.1H7W, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1H7W<R, T> implements InterfaceC2356021H4j<R, T> {
    public static final Object c = new Object();
    public final Func0<R> a;
    public final InterfaceC1358280lLD<R, ? super T, R> b;

    @Override // X.InterfaceC2214731BfQ
    public final Object call(Object obj) {
        final Subscriber subscriber = (Subscriber) obj;
        final R rCall = this.a.call();
        if (rCall == c) {
            return new Subscriber<Object>(subscriber) { // from class: X.1H7Z
                public boolean a;
                public Object b;

                @Override // rx.Subscriber, X.InterfaceC2355561H2p
                public final void onCompleted() {
                    subscriber.onCompleted();
                }

                @Override // rx.Subscriber, X.InterfaceC2355561H2p
                public final void onError(Throwable th) {
                    subscriber.onError(th);
                }

                @Override // rx.Subscriber, X.InterfaceC2355561H2p
                public final void onNext(Object obj2) throws Throwable {
                    if (!this.a) {
                        this.a = true;
                    } else {
                        try {
                            obj2 = this.d.b.call(this.b, obj2);
                        } catch (Throwable th) {
                            Exceptions.throwOrReport(th, subscriber, obj2);
                            return;
                        }
                    }
                    this.b = obj2;
                    subscriber.onNext(obj2);
                }
            };
        }
        final C1H7Y c1h7y = new C1H7Y(subscriber, rCall);
        Subscriber<Object> subscriber2 = new Subscriber<Object>(rCall, c1h7y) { // from class: X.1H7X
            public Object a;
            public final /* synthetic */ Object b;
            public final /* synthetic */ C1H7Y c;

            @Override // rx.Subscriber, X.InterfaceC2355561H2p
            public final void onCompleted() throws Throwable {
                this.c.onCompleted();
            }

            @Override // rx.Subscriber, X.InterfaceC2355561H2p
            public final void onError(Throwable th) throws Throwable {
                this.c.onError(th);
            }

            @Override // rx.Subscriber, X.InterfaceC2355561H2p
            public final void onNext(Object obj2) throws Throwable {
                try {
                    Object objCall = this.d.b.call(this.a, obj2);
                    this.a = objCall;
                    this.c.onNext(objCall);
                } catch (Throwable th) {
                    Exceptions.throwOrReport(th, this, obj2);
                }
            }

            @Override // rx.Subscriber
            public final void setProducer(InterfaceC2355971H4e interfaceC2355971H4e) throws Throwable {
                long j;
                C1H7Y c1h7y2 = this.c;
                if (interfaceC2355971H4e != null) {
                    synchronized (c1h7y2.f) {
                        if (c1h7y2.g == null) {
                            j = c1h7y2.e;
                            if (j != Long.MAX_VALUE) {
                                j--;
                            }
                            c1h7y2.e = 0L;
                            c1h7y2.g = interfaceC2355971H4e;
                        } else {
                            throw new IllegalStateException("Can't set more than one Producer!");
                        }
                    }
                    if (j > 0) {
                        interfaceC2355971H4e.request(j);
                    }
                    c1h7y2.LIZ();
                    return;
                }
                c1h7y2.getClass();
                throw null;
            }

            {
                this.b = rCall;
                this.c = c1h7y;
                this.a = rCall;
            }
        };
        subscriber.add(subscriber2);
        subscriber.setProducer(c1h7y);
        return subscriber2;
    }

    public C1H7W(final R r, InterfaceC1358280lLD<R, ? super T, R> interfaceC1358280lLD) {
        this.a = new Func0<R>() { // from class: X.1H83
            @Override // rx.functions.Func0, java.util.concurrent.Callable
            public final R call() {
                return (R) r;
            }
        };
        this.b = interfaceC1358280lLD;
    }
}
