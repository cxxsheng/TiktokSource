package X;

import java.util.Queue;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import rx.Observable;
import rx.Subscriber;
import rx.exceptions.Exceptions;
import rx.exceptions.MissingBackpressureException;
import rx.internal.operators.NotificationLite;
import rx.internal.util.ExceptionsUtils;
import rx.internal.util.ScalarSynchronousObservable;

/* renamed from: X.1H7a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2356711H7a<T, R> extends Subscriber<T> {
    public final Subscriber<? super R> a;
    public final InterfaceC2214731BfQ<? super T, ? extends Observable<? extends R>> b;
    public final int c;
    public final Queue<Object> e;
    public final C2357211H8y h;
    public volatile boolean i;
    public volatile boolean j;
    public final C2356591H6o d = new C2356591H6o();
    public final AtomicInteger f = new AtomicInteger();
    public final AtomicReference<Throwable> g = new AtomicReference<>();

    @Override // rx.Subscriber, X.InterfaceC2355561H2p
    public final void onCompleted() throws Throwable {
        this.i = true;
        LIZ();
    }

    public final void LIZ() throws Throwable {
        boolean z;
        if (this.f.getAndIncrement() != 0) {
            return;
        }
        int i = this.c;
        while (!this.a.isUnsubscribed()) {
            if (!this.j) {
                if (i == 1 && this.g.get() != null) {
                    Throwable thTerminate = ExceptionsUtils.terminate(this.g);
                    if (!ExceptionsUtils.isTerminated(thTerminate)) {
                        this.a.onError(thTerminate);
                        return;
                    }
                    return;
                }
                boolean z2 = this.i;
                Object objPoll = this.e.poll();
                if (objPoll == null) {
                    z = true;
                } else {
                    z = false;
                }
                if (z2) {
                    if (z) {
                        Throwable thTerminate2 = ExceptionsUtils.terminate(this.g);
                        if (thTerminate2 == null) {
                            this.a.onCompleted();
                            return;
                        } else {
                            if (ExceptionsUtils.isTerminated(thTerminate2)) {
                                return;
                            }
                            this.a.onError(thTerminate2);
                            return;
                        }
                    }
                } else if (!z) {
                }
                try {
                    InterfaceC2214731BfQ<? super T, ? extends Observable<? extends R>> interfaceC2214731BfQ = this.b;
                    if (objPoll == NotificationLite.LIZIZ) {
                        objPoll = null;
                    }
                    Observable<? extends R> observableCall = interfaceC2214731BfQ.call(objPoll);
                    if (observableCall != null) {
                        if (observableCall != Observable.empty()) {
                            if (observableCall instanceof ScalarSynchronousObservable) {
                                this.j = true;
                                C2356591H6o c2356591H6o = this.d;
                                final T t2 = ((ScalarSynchronousObservable) observableCall).a;
                                c2356591H6o.LIZJ(new InterfaceC2355971H4e(t2, this) { // from class: X.1H7d
                                    public final R a;
                                    public final C2356711H7a<T, R> b;
                                    public boolean c;

                                    @Override // X.InterfaceC2355971H4e
                                    public final void request(long j) throws Throwable {
                                        if (!this.c && j > 0) {
                                            this.c = true;
                                            C2356711H7a<T, R> c2356711H7a = this.b;
                                            c2356711H7a.a.onNext(this.a);
                                            c2356711H7a.d.LIZIZ(1L);
                                            c2356711H7a.j = false;
                                            c2356711H7a.LIZ();
                                        }
                                    }

                                    {
                                        this.a = t2;
                                        this.b = this;
                                    }
                                });
                            } else {
                                Subscriber<R> subscriber = new Subscriber<R>(this) { // from class: X.1H7b
                                    public final C2356711H7a<T, R> a;
                                    public long b;

                                    @Override // rx.Subscriber, X.InterfaceC2355561H2p
                                    public final void onCompleted() throws Throwable {
                                        C2356711H7a<T, R> c2356711H7a = this.a;
                                        long j = this.b;
                                        if (j != 0) {
                                            c2356711H7a.d.LIZIZ(j);
                                        }
                                        c2356711H7a.j = false;
                                        c2356711H7a.LIZ();
                                    }

                                    {
                                        this.a = this;
                                    }

                                    @Override // rx.Subscriber
                                    public final void setProducer(InterfaceC2355971H4e interfaceC2355971H4e) {
                                        this.a.d.LIZJ(interfaceC2355971H4e);
                                    }

                                    @Override // rx.Subscriber, X.InterfaceC2355561H2p
                                    public final void onNext(R r) {
                                        this.b++;
                                        this.a.a.onNext(r);
                                    }

                                    @Override // rx.Subscriber, X.InterfaceC2355561H2p
                                    public final void onError(Throwable th) throws Throwable {
                                        C2356711H7a<T, R> c2356711H7a = this.a;
                                        long j = this.b;
                                        if (!ExceptionsUtils.addThrowable(c2356711H7a.g, th)) {
                                            C2356161H4x.LIZ(th);
                                            return;
                                        }
                                        if (c2356711H7a.c == 0) {
                                            Throwable thTerminate3 = ExceptionsUtils.terminate(c2356711H7a.g);
                                            if (!ExceptionsUtils.isTerminated(thTerminate3)) {
                                                c2356711H7a.a.onError(thTerminate3);
                                            }
                                            c2356711H7a.unsubscribe();
                                            return;
                                        }
                                        if (j != 0) {
                                            c2356711H7a.d.LIZIZ(j);
                                        }
                                        c2356711H7a.j = false;
                                        c2356711H7a.LIZ();
                                    }
                                };
                                this.h.LIZ(subscriber);
                                if (!subscriber.isUnsubscribed()) {
                                    this.j = true;
                                    observableCall.unsafeSubscribe(subscriber);
                                } else {
                                    return;
                                }
                            }
                            request(1L);
                        } else {
                            request(1L);
                        }
                    } else {
                        LIZIZ(new NullPointerException("The source returned by the mapper was null"));
                        return;
                    }
                } catch (Throwable th) {
                    Exceptions.throwIfFatal(th);
                    LIZIZ(th);
                    return;
                }
            }
            if (this.f.decrementAndGet() == 0) {
                return;
            }
        }
    }

    @Override // rx.Subscriber, X.InterfaceC2355561H2p
    public final void onNext(T t2) throws Throwable {
        Queue<Object> queue = this.e;
        if (t2 == null) {
            t2 = (T) NotificationLite.LIZIZ;
        }
        if (!queue.offer(t2)) {
            unsubscribe();
            onError(new MissingBackpressureException());
        } else {
            LIZ();
        }
    }

    public final void LIZIZ(Throwable th) {
        unsubscribe();
        if (ExceptionsUtils.addThrowable(this.g, th)) {
            Throwable thTerminate = ExceptionsUtils.terminate(this.g);
            if (!ExceptionsUtils.isTerminated(thTerminate)) {
                this.a.onError(thTerminate);
                return;
            }
            return;
        }
        C2356161H4x.LIZ(th);
    }

    @Override // rx.Subscriber, X.InterfaceC2355561H2p
    public final void onError(Throwable th) throws Throwable {
        if (ExceptionsUtils.addThrowable(this.g, th)) {
            this.i = true;
            if (this.c == 0) {
                Throwable thTerminate = ExceptionsUtils.terminate(this.g);
                if (!ExceptionsUtils.isTerminated(thTerminate)) {
                    this.a.onError(thTerminate);
                }
                this.h.unsubscribe();
                return;
            }
            LIZ();
            return;
        }
        C2356161H4x.LIZ(th);
    }

    public C2356711H7a(int i, Subscriber subscriber, InterfaceC2214731BfQ interfaceC2214731BfQ) {
        Queue<Object> c1634330sWS;
        this.a = subscriber;
        this.b = interfaceC2214731BfQ;
        this.c = i;
        if (C2357711HAw.LIZIZ()) {
            c1634330sWS = new C1HB3<>(2);
        } else {
            c1634330sWS = new C1634330sWS<>(2);
        }
        this.e = c1634330sWS;
        this.h = new C2357211H8y();
        request(2);
    }
}
