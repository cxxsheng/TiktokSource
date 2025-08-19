package X;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import rx.Observable;
import rx.Subscriber;
import rx.internal.operators.NotificationLite;
import rx.subjects.UnicastSubject;

/* renamed from: X.1H8J, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1H8J<T> extends Subscriber<T> {
    public final C1H9I a;
    public final Object b = new Object();
    public UnicastSubject c;
    public boolean d;
    public List<Object> e;

    @Override // rx.Subscriber
    public final void onStart() {
        request(Long.MAX_VALUE);
    }

    public final void LIZJ() {
        synchronized (this.b) {
            if (this.d) {
                if (this.e == null) {
                    this.e = new ArrayList();
                }
                this.e.add(C1H8R.b);
                return;
            }
            List<Object> list = this.e;
            this.e = null;
            boolean z = true;
            this.d = true;
            boolean z2 = true;
            do {
                LIZ(list);
                if (z2) {
                    UnicastSubject unicastSubject = this.c;
                    if (unicastSubject != null) {
                        unicastSubject.onCompleted();
                    }
                    UnicastSubject unicastSubjectLIZ = UnicastSubject.LIZ();
                    this.c = unicastSubjectLIZ;
                    this.a.onNext(unicastSubjectLIZ);
                    z2 = false;
                }
                try {
                    synchronized (this.b) {
                        try {
                            list = this.e;
                            this.e = null;
                            if (list == null) {
                                this.d = false;
                                return;
                            }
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
                    synchronized (this.b) {
                        this.d = false;
                    }
                }
            } while (!this.a.isUnsubscribed());
            synchronized (this.b) {
                this.d = false;
            }
        }
    }

    @Override // rx.Subscriber, X.InterfaceC2355561H2p
    public final void onCompleted() {
        synchronized (this.b) {
            if (this.d) {
                if (this.e == null) {
                    this.e = new ArrayList();
                }
                this.e.add(NotificationLite.LIZ);
                return;
            }
            List<Object> list = this.e;
            this.e = null;
            this.d = true;
            try {
                LIZ(list);
                UnicastSubject unicastSubject = this.c;
                this.c = null;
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

    public C1H8J(Subscriber<? super Observable<T>> subscriber) {
        this.a = new C1H9I(subscriber, true);
    }

    public final void LIZIZ(Throwable th) {
        UnicastSubject unicastSubject = this.c;
        this.c = null;
        if (unicastSubject != null) {
            unicastSubject.onError(th);
        }
        this.a.onError(th);
        unsubscribe();
    }

    @Override // rx.Subscriber, X.InterfaceC2355561H2p
    public final void onError(Throwable th) {
        synchronized (this.b) {
            if (this.d) {
                this.e = Collections.singletonList(new NotificationLite.OnErrorSentinel(th));
                return;
            }
            this.e = null;
            this.d = true;
            LIZIZ(th);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZ(List<Object> list) {
        if (list == null) {
            return;
        }
        for (Object obj : list) {
            if (obj == C1H8R.b) {
                UnicastSubject unicastSubject = this.c;
                if (unicastSubject != null) {
                    unicastSubject.onCompleted();
                }
                UnicastSubject unicastSubjectLIZ = UnicastSubject.LIZ();
                this.c = unicastSubjectLIZ;
                this.a.onNext(unicastSubjectLIZ);
            } else {
                if (obj instanceof NotificationLite.OnErrorSentinel) {
                    LIZIZ(((NotificationLite.OnErrorSentinel) obj).e);
                    return;
                }
                if (NotificationLite.LIZJ(obj)) {
                    UnicastSubject unicastSubject2 = this.c;
                    this.c = null;
                    if (unicastSubject2 != null) {
                        unicastSubject2.onCompleted();
                    }
                    this.a.onCompleted();
                    unsubscribe();
                    return;
                }
                UnicastSubject unicastSubject3 = this.c;
                if (unicastSubject3 != 0) {
                    unicastSubject3.onNext(obj);
                }
            }
        }
    }

    @Override // rx.Subscriber, X.InterfaceC2355561H2p
    public final void onNext(T t2) throws Throwable {
        synchronized (this.b) {
            if (this.d) {
                if (this.e == null) {
                    this.e = new ArrayList();
                }
                this.e.add(t2);
                return;
            }
            List<Object> list = this.e;
            this.e = null;
            boolean z = true;
            this.d = true;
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
                        list = this.e;
                        this.e = null;
                        if (list == null) {
                            this.d = false;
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
                        this.d = false;
                    }
                }
            } while (!this.a.isUnsubscribed());
            synchronized (this.b) {
                this.d = false;
            }
        }
    }
}
