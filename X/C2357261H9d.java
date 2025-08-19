package X;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import rx.Observable;
import rx.Subscriber;
import rx.internal.operators.NotificationLite;
import rx.subjects.UnicastSubject;

/* JADX INFO: Add missing generic type declarations: [T] */
/* renamed from: X.1H9d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2357261H9d<T> extends Subscriber<T> {
    public final C1H9I a;
    public final C1HAL b;
    public List<Object> d;
    public boolean e;
    public final /* synthetic */ C2357271H9e g;
    public final Object c = new Object();
    public volatile C2357291H9g<T> f = (C2357291H9g<T>) C2357291H9g.LIZLLL;

    @Override // rx.Subscriber
    public final void onStart() {
        request(Long.MAX_VALUE);
    }

    public final boolean LIZLLL() {
        InterfaceC2355561H2p<T> interfaceC2355561H2p = this.f.LIZ;
        if (interfaceC2355561H2p != null) {
            interfaceC2355561H2p.onCompleted();
        }
        if (this.a.isUnsubscribed()) {
            this.f.getClass();
            this.f = (C2357291H9g<T>) C2357291H9g.LIZLLL;
            unsubscribe();
            return false;
        }
        UnicastSubject unicastSubjectLIZ = UnicastSubject.LIZ();
        this.f.getClass();
        this.f = new C2357291H9g<>(unicastSubjectLIZ, unicastSubjectLIZ, 0);
        this.a.onNext(unicastSubjectLIZ);
        return true;
    }

    @Override // rx.Subscriber, X.InterfaceC2355561H2p
    public final void onCompleted() {
        synchronized (this.c) {
            if (this.e) {
                if (this.d == null) {
                    this.d = new ArrayList();
                }
                this.d.add(NotificationLite.LIZ);
                return;
            }
            List<Object> list = this.d;
            this.d = null;
            this.e = true;
            try {
                LIZ(list);
                InterfaceC2355561H2p<T> interfaceC2355561H2p = this.f.LIZ;
                this.f.getClass();
                this.f = (C2357291H9g<T>) C2357291H9g.LIZLLL;
                if (interfaceC2355561H2p != null) {
                    interfaceC2355561H2p.onCompleted();
                }
                this.a.onCompleted();
                unsubscribe();
            } catch (Throwable th) {
                LIZJ(th);
            }
        }
    }

    public final void LIZJ(Throwable th) {
        InterfaceC2355561H2p<T> interfaceC2355561H2p = this.f.LIZ;
        this.f.getClass();
        this.f = (C2357291H9g<T>) C2357291H9g.LIZLLL;
        if (interfaceC2355561H2p != null) {
            interfaceC2355561H2p.onError(th);
        }
        this.a.onError(th);
        unsubscribe();
    }

    public final boolean LIZIZ(T t2) {
        C2357291H9g<T> c2357291H9g;
        C2357291H9g<T> c2357291H9g2 = this.f;
        if (c2357291H9g2.LIZ == null) {
            if (!LIZLLL()) {
                return false;
            }
            c2357291H9g2 = this.f;
        }
        c2357291H9g2.LIZ.onNext(t2);
        if (c2357291H9g2.LIZJ == this.g.e - 1) {
            c2357291H9g2.LIZ.onCompleted();
            c2357291H9g = (C2357291H9g<T>) C2357291H9g.LIZLLL;
        } else {
            c2357291H9g = new C2357291H9g<>(c2357291H9g2.LIZ, c2357291H9g2.LIZIZ, c2357291H9g2.LIZJ + 1);
        }
        this.f = c2357291H9g;
        return true;
    }

    @Override // rx.Subscriber, X.InterfaceC2355561H2p
    public final void onError(Throwable th) {
        synchronized (this.c) {
            if (this.e) {
                this.d = Collections.singletonList(new NotificationLite.OnErrorSentinel(th));
                return;
            }
            this.d = null;
            this.e = true;
            LIZJ(th);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0029, code lost:
    
        return true;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZ(java.util.List<java.lang.Object> r6) {
        /*
            r5 = this;
            r4 = 1
            if (r6 != 0) goto L4
            return r4
        L4:
            java.util.Iterator r3 = r6.iterator()
        L8:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L29
            java.lang.Object r2 = r3.next()
            java.lang.Object r0 = X.C2357271H9e.f
            r1 = 0
            if (r2 != r0) goto L1e
            boolean r0 = r5.LIZLLL()
            if (r0 != 0) goto L8
            return r1
        L1e:
            boolean r0 = r2 instanceof rx.internal.operators.NotificationLite.OnErrorSentinel
            if (r0 == 0) goto L2a
            rx.internal.operators.NotificationLite$OnErrorSentinel r2 = (rx.internal.operators.NotificationLite.OnErrorSentinel) r2
            java.lang.Throwable r0 = r2.e
            r5.LIZJ(r0)
        L29:
            return r4
        L2a:
            boolean r0 = rx.internal.operators.NotificationLite.LIZJ(r2)
            if (r0 == 0) goto L4b
            X.1H9g<T> r0 = r5.f
            X.1H2p<T> r1 = r0.LIZ
            X.1H9g<T> r0 = r5.f
            r0.getClass()
            X.1H9g<java.lang.Object> r0 = X.C2357291H9g.LIZLLL
            r5.f = r0
            if (r1 == 0) goto L42
            r1.onCompleted()
        L42:
            X.1H9I r0 = r5.a
            r0.onCompleted()
            r5.unsubscribe()
            return r4
        L4b:
            boolean r0 = r5.LIZIZ(r2)
            if (r0 != 0) goto L8
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2357261H9d.LIZ(java.util.List):boolean");
    }

    @Override // rx.Subscriber, X.InterfaceC2355561H2p
    public final void onNext(T t2) throws Throwable {
        List<Object> list;
        synchronized (this.c) {
            if (this.e) {
                if (this.d == null) {
                    this.d = new ArrayList();
                }
                this.d.add(t2);
                return;
            }
            boolean z = true;
            this.e = true;
            if (!LIZIZ(t2)) {
                synchronized (this.c) {
                    this.e = false;
                }
                return;
            }
            do {
                try {
                    synchronized (this.c) {
                        try {
                            list = this.d;
                            if (list == null) {
                                this.e = false;
                                return;
                            }
                            this.d = null;
                        } catch (Throwable th) {
                            th = th;
                            z = false;
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
                try {
                    throw th;
                } catch (Throwable th3) {
                    th = th3;
                    if (z) {
                        throw th;
                    }
                    synchronized (this.c) {
                        this.e = false;
                    }
                }
            } while (LIZ(list));
            synchronized (this.c) {
                this.e = false;
            }
        }
    }

    public C2357261H9d(C2357271H9e c2357271H9e, Subscriber<? super Observable<T>> subscriber, C1HAL c1hal) {
        this.g = c2357271H9e;
        this.a = new C1H9I(subscriber, true);
        this.b = c1hal;
        subscriber.add(new C1H9X(new C1H48() { // from class: X.1H9q
            @Override // X.C1H48
            public final void call() {
                if (this.a.f.LIZ == null) {
                    this.a.unsubscribe();
                }
            }
        }));
    }
}
