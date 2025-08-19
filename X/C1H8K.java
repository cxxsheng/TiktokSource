package X;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import rx.Observable;
import rx.Subscriber;
import rx.functions.Func0;
import rx.internal.operators.NotificationLite;
import rx.subjects.UnicastSubject;

/* renamed from: X.1H8K, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1H8K<T, U> extends Subscriber<T> {
    public final C1H9I a;
    public final Object b = new Object();
    public UnicastSubject c;
    public UnicastSubject d;
    public boolean e;
    public List<Object> f;
    public final C2357211H8y g;
    public final Func0<? extends Observable<? extends U>> h;

    @Override // rx.Subscriber
    public final void onStart() {
        request(Long.MAX_VALUE);
    }

    public final void LIZJ() {
        UnicastSubject unicastSubject = this.c;
        if (unicastSubject != null) {
            unicastSubject.onCompleted();
        }
        UnicastSubject unicastSubjectLIZ = UnicastSubject.LIZ();
        this.c = unicastSubjectLIZ;
        this.d = unicastSubjectLIZ;
        try {
            Observable<? extends U> observableCall = this.h.call();
            Subscriber<U> subscriber = new Subscriber<U>(this) { // from class: X.1H8h
                public final C1H8K<T, U> a;
                public boolean b;

                @Override // rx.Subscriber, X.InterfaceC2355561H2p
                public final void onCompleted() {
                    if (!this.b) {
                        this.b = true;
                        this.a.onCompleted();
                    }
                }

                @Override // rx.Subscriber
                public final void onStart() {
                    request(Long.MAX_VALUE);
                }

                {
                    this.a = this;
                }

                @Override // rx.Subscriber, X.InterfaceC2355561H2p
                public final void onError(Throwable th) {
                    this.a.onError(th);
                }

                @Override // rx.Subscriber, X.InterfaceC2355561H2p
                public final void onNext(U u) {
                    if (!this.b) {
                        this.b = true;
                        this.a.LIZLLL();
                    }
                }
            };
            this.g.LIZ(subscriber);
            observableCall.unsafeSubscribe(subscriber);
        } catch (Throwable th) {
            this.a.onError(th);
            unsubscribe();
        }
        this.a.onNext(this.d);
    }

    public final void LIZLLL() {
        synchronized (this.b) {
            if (this.e) {
                if (this.f == null) {
                    this.f = new ArrayList();
                }
                this.f.add(C1H8N.b);
                return;
            }
            List<Object> list = this.f;
            this.f = null;
            boolean z = true;
            this.e = true;
            boolean z2 = true;
            do {
                LIZ(list);
                if (z2) {
                    LIZJ();
                    z2 = false;
                }
                synchronized (this.b) {
                    try {
                        list = this.f;
                        this.f = null;
                        if (list == null) {
                            this.e = false;
                            try {
                                return;
                            } catch (Throwable th) {
                                th = th;
                                while (true) {
                                    try {
                                        break;
                                    } catch (Throwable th2) {
                                        th = th2;
                                    }
                                }
                                throw th;
                            }
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        z = false;
                    }
                }
                break;
                try {
                    throw th;
                } catch (Throwable th4) {
                    th = th4;
                    if (z) {
                        throw th;
                    }
                    synchronized (this.b) {
                        this.e = false;
                    }
                }
            } while (!this.a.isUnsubscribed());
            synchronized (this.b) {
                this.e = false;
            }
        }
    }

    @Override // rx.Subscriber, X.InterfaceC2355561H2p
    public final void onCompleted() {
        synchronized (this.b) {
            if (this.e) {
                if (this.f == null) {
                    this.f = new ArrayList();
                }
                this.f.add(NotificationLite.LIZ);
                return;
            }
            List<Object> list = this.f;
            this.f = null;
            this.e = true;
            try {
                LIZ(list);
                UnicastSubject unicastSubject = this.c;
                this.c = null;
                this.d = null;
                if (unicastSubject != null) {
                    unicastSubject.onCompleted();
                }
                this.a.onCompleted();
                unsubscribe();
            } catch (Throwable th) {
                LIZIZ(th);
            }
        }
    }

    public final void LIZIZ(Throwable th) {
        UnicastSubject unicastSubject = this.c;
        this.c = null;
        this.d = null;
        if (unicastSubject != null) {
            unicastSubject.onError(th);
        }
        this.a.onError(th);
        unsubscribe();
    }

    @Override // rx.Subscriber, X.InterfaceC2355561H2p
    public final void onError(Throwable th) {
        synchronized (this.b) {
            if (this.e) {
                this.f = Collections.singletonList(new NotificationLite.OnErrorSentinel(th));
                return;
            }
            this.f = null;
            this.e = true;
            LIZIZ(th);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZ(List<Object> list) {
        if (list == null) {
            return;
        }
        for (Object obj : list) {
            if (obj == C1H8N.b) {
                LIZJ();
            } else {
                if (obj instanceof NotificationLite.OnErrorSentinel) {
                    LIZIZ(((NotificationLite.OnErrorSentinel) obj).e);
                    return;
                }
                if (NotificationLite.LIZJ(obj)) {
                    UnicastSubject unicastSubject = this.c;
                    this.c = null;
                    this.d = null;
                    if (unicastSubject != null) {
                        unicastSubject.onCompleted();
                    }
                    this.a.onCompleted();
                    unsubscribe();
                    return;
                }
                UnicastSubject unicastSubject2 = this.c;
                if (unicastSubject2 != 0) {
                    unicastSubject2.onNext(obj);
                }
            }
        }
    }

    @Override // rx.Subscriber, X.InterfaceC2355561H2p
    public final void onNext(T t2) throws Throwable {
        synchronized (this.b) {
            if (this.e) {
                if (this.f == null) {
                    this.f = new ArrayList();
                }
                this.f.add(t2);
                return;
            }
            List<Object> list = this.f;
            this.f = null;
            boolean z = true;
            this.e = true;
            boolean z2 = true;
            do {
                LIZ(list);
                if (z2) {
                    UnicastSubject unicastSubject = this.c;
                    if (unicastSubject != null) {
                        unicastSubject.onNext(t2);
                    }
                    z2 = false;
                }
                synchronized (this.b) {
                    try {
                        list = this.f;
                        this.f = null;
                        if (list == null) {
                            this.e = false;
                            try {
                                return;
                            } catch (Throwable th) {
                                th = th;
                                while (true) {
                                    try {
                                        break;
                                    } catch (Throwable th2) {
                                        th = th2;
                                    }
                                }
                                throw th;
                            }
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        z = false;
                    }
                }
                break;
                try {
                    throw th;
                } catch (Throwable th4) {
                    th = th4;
                    if (z) {
                        throw th;
                    }
                    synchronized (this.b) {
                        this.e = false;
                    }
                }
            } while (!this.a.isUnsubscribed());
            synchronized (this.b) {
                this.e = false;
            }
        }
    }

    public C1H8K(Subscriber<? super Observable<T>> subscriber, Func0<? extends Observable<? extends U>> func0) {
        this.a = new C1H9I(subscriber, true);
        C2357211H8y c2357211H8y = new C2357211H8y();
        this.g = c2357211H8y;
        this.h = func0;
        add(c2357211H8y);
    }
}
