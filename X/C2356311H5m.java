package X;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import rx.Notification;
import rx.Observable;
import rx.Scheduler;
import rx.Subscriber;
import rx.schedulers.Schedulers;

/* renamed from: X.1H5m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2356311H5m<T> implements Observable.OnSubscribe<T> {
    public static final C2356671H6w f = new InterfaceC2214731BfQ<Observable<? extends Notification<?>>, Observable<?>>() { // from class: X.1H6w
        @Override // X.InterfaceC2214731BfQ
        public final Observable<?> call(Observable<? extends Notification<?>> observable) {
            return observable.map(new InterfaceC2214731BfQ<Notification<?>, Notification<?>>() { // from class: X.1H6x
                @Override // X.InterfaceC2214731BfQ
                public final Notification<?> call(Notification<?> notification) {
                    return new Notification<>(Notification.Kind.OnNext, null, null);
                }
            });
        }
    };
    public final Observable<T> a;
    public final InterfaceC2214731BfQ<? super Observable<? extends Notification<?>>, ? extends Observable<?>> b;
    public final boolean c;
    public final boolean d;
    public final Scheduler e;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.1H9H] */
    /* JADX WARN: Type inference failed for: r5v0, types: [X.1H9M] */
    @Override // rx.Observable.OnSubscribe, X.C1H4I
    public final void call(Object obj) {
        C1H9H c1h9h;
        Subscriber subscriber = (Subscriber) obj;
        final AtomicBoolean atomicBoolean = new AtomicBoolean(true);
        final AtomicLong atomicLong = new AtomicLong();
        final C1HAL c1halCreateWorker = this.e.createWorker();
        subscriber.add(c1halCreateWorker);
        C2357211H8y c2357211H8y = new C2357211H8y();
        subscriber.add(c2357211H8y);
        final ?? LIZ = C1H9M.LIZ();
        if (C1H9M.class == C1H9H.class) {
            c1h9h = (C1H9H) LIZ;
        } else {
            c1h9h = new C1H4E<T, R>(LIZ) { // from class: X.1H9H
                public final C1H9F<T> a;

                @Override // X.InterfaceC2355561H2p
                public final void onCompleted() {
                    this.a.onCompleted();
                }

                @Override // X.InterfaceC2355561H2p
                public final void onError(Throwable th) throws Throwable {
                    this.a.onError(th);
                }

                @Override // X.InterfaceC2355561H2p
                public final void onNext(T t2) throws Throwable {
                    this.a.onNext(t2);
                }

                {
                    super(new Observable.OnSubscribe<Object>() { // from class: X.1H9K
                        @Override // rx.Observable.OnSubscribe, X.C1H4I
                        public final void call(Object obj2) {
                            LIZ.unsafeSubscribe((Subscriber) obj2);
                        }
                    });
                    this.a = new C1H9F<>(LIZ);
                }
            };
        }
        c1h9h.subscribe((Subscriber) new C1H33(C2355671H3a.LIZ));
        final C2356591H6o c2356591H6o = new C2356591H6o();
        final C1H6H c1h6h = new C1H6H(this, subscriber, c1h9h, c2356591H6o, atomicLong, c2357211H8y);
        c1halCreateWorker.LIZIZ(new C1HA4(this.b.call(c1h9h.lift(new C1H75(this))), subscriber, atomicLong, c1halCreateWorker, c1h6h, atomicBoolean));
        subscriber.setProducer(new InterfaceC2355971H4e() { // from class: X.1H6Y
            @Override // X.InterfaceC2355971H4e
            public final void request(long j) {
                if (j > 0) {
                    C2355771H3k.LIZIZ(atomicLong, j);
                    c2356591H6o.request(j);
                    if (atomicBoolean.compareAndSet(true, false)) {
                        c1halCreateWorker.LIZIZ(c1h6h);
                    }
                }
            }
        });
    }

    public static <T> Observable<T> LIZIZ(Observable<T> observable, InterfaceC2214731BfQ<? super Observable<? extends Notification<?>>, ? extends Observable<?>> interfaceC2214731BfQ) {
        return Observable.unsafeCreate(new C2356311H5m(observable, interfaceC2214731BfQ, true, false, Schedulers.trampoline()));
    }

    public static <T> Observable<T> LIZ(Observable<T> observable, long j, Scheduler scheduler) {
        if (j == 0) {
            return Observable.empty();
        }
        if (j >= 0) {
            return Observable.unsafeCreate(new C2356311H5m(observable, new C2356541H6j(j - 1), false, true, scheduler));
        }
        throw new IllegalArgumentException("count >= 0 expected");
    }

    public C2356311H5m(Observable<T> observable, InterfaceC2214731BfQ<? super Observable<? extends Notification<?>>, ? extends Observable<?>> interfaceC2214731BfQ, boolean z, boolean z2, Scheduler scheduler) {
        this.a = observable;
        this.b = interfaceC2214731BfQ;
        this.c = z;
        this.d = z2;
        this.e = scheduler;
    }
}
