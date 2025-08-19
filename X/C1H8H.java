package X;

import java.util.Queue;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import rx.Subscriber;
import rx.exceptions.Exceptions;
import rx.exceptions.MissingBackpressureException;
import rx.internal.operators.NotificationLite;
import rx.internal.operators.OperatorPublish;

/* renamed from: X.1H8H, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1H8H<T> extends Subscriber<T> {
    public static final OperatorPublish.InnerProducer[] h = new OperatorPublish.InnerProducer[0];
    public static final OperatorPublish.InnerProducer[] i = new OperatorPublish.InnerProducer[0];
    public final Queue<Object> a;
    public final AtomicReference<C1H8H<T>> b;
    public volatile Object c;
    public final AtomicReference<OperatorPublish.InnerProducer[]> d;
    public final AtomicBoolean e;
    public boolean f;
    public boolean g;

    @Override // rx.Subscriber
    public final void onStart() {
        request(C1H6A.c);
    }

    @Override // rx.Subscriber, X.InterfaceC2355561H2p
    public final void onCompleted() {
        if (this.c == null) {
            this.c = NotificationLite.LIZ;
            LIZIZ();
        }
    }

    public final void LIZIZ() {
        boolean z;
        long j;
        boolean z2;
        synchronized (this) {
            boolean z3 = true;
            if (this.f) {
                this.g = true;
                return;
            }
            this.f = true;
            this.g = false;
            while (true) {
                Object obj = this.c;
                boolean zIsEmpty = this.a.isEmpty();
                if (!LIZ(obj, zIsEmpty)) {
                    if (!zIsEmpty) {
                        OperatorPublish.InnerProducer[] innerProducerArr = this.d.get();
                        int length = innerProducerArr.length;
                        long jMin = Long.MAX_VALUE;
                        int i2 = 0;
                        for (OperatorPublish.InnerProducer innerProducer : innerProducerArr) {
                            long j2 = innerProducer.get();
                            if (j2 >= 0) {
                                jMin = Math.min(jMin, j2);
                            } else if (j2 == Long.MIN_VALUE) {
                                i2++;
                            }
                        }
                        if (length == i2) {
                            Object obj2 = this.c;
                            if (this.a.poll() == null) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (!LIZ(obj2, z)) {
                                request(1L);
                            } else {
                                return;
                            }
                        } else {
                            int i3 = 0;
                            while (true) {
                                j = i3;
                                if (j >= jMin) {
                                    break;
                                }
                                Object obj3 = this.c;
                                Object objPoll = this.a.poll();
                                if (objPoll == null) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                if (!LIZ(obj3, z2)) {
                                    if (z2) {
                                        zIsEmpty = true;
                                        break;
                                    }
                                    if (objPoll == NotificationLite.LIZIZ) {
                                        objPoll = null;
                                    }
                                    for (OperatorPublish.InnerProducer innerProducer2 : innerProducerArr) {
                                        if (innerProducer2.get() > 0) {
                                            try {
                                                innerProducer2.child.onNext(objPoll);
                                                innerProducer2.produced(1L);
                                            } catch (Throwable th) {
                                                innerProducer2.unsubscribe();
                                                Exceptions.throwOrReport(th, innerProducer2.child, objPoll);
                                            }
                                        }
                                    }
                                    i3++;
                                    zIsEmpty = false;
                                    z3 = true;
                                } else {
                                    return;
                                }
                            }
                            if (i3 > 0) {
                                request(j);
                            }
                            if (jMin == 0 || zIsEmpty) {
                            }
                        }
                    }
                    synchronized (this) {
                        try {
                            if (!this.g) {
                                this.f = false;
                                try {
                                    return;
                                } catch (Throwable th2) {
                                    th = th2;
                                    while (true) {
                                        try {
                                            break;
                                        } catch (Throwable th3) {
                                            th = th3;
                                        }
                                    }
                                    throw th;
                                }
                            }
                            this.g = false;
                        } catch (Throwable th4) {
                            th = th4;
                            z3 = false;
                        }
                    }
                    break;
                    try {
                        throw th;
                    } catch (Throwable th5) {
                        th = th5;
                        if (z3) {
                            throw th;
                        }
                        synchronized (this) {
                            this.f = false;
                        }
                    }
                }
                return;
            }
        }
    }

    @Override // rx.Subscriber, X.InterfaceC2355561H2p
    public final void onError(Throwable th) {
        if (this.c == null) {
            this.c = new NotificationLite.OnErrorSentinel(th);
            LIZIZ();
        }
    }

    @Override // rx.Subscriber, X.InterfaceC2355561H2p
    public final void onNext(T t2) {
        Queue<Object> queue = this.a;
        if (t2 == null) {
            t2 = (T) NotificationLite.LIZIZ;
        }
        if (!queue.offer(t2)) {
            onError(new MissingBackpressureException());
        } else {
            LIZIZ();
        }
    }

    public C1H8H(AtomicReference<C1H8H<T>> atomicReference) {
        Queue<Object> c1634330sWS;
        if (C2357711HAw.LIZIZ()) {
            c1634330sWS = new C1HB3<>(C1H6A.c);
        } else {
            c1634330sWS = new C1634330sWS<>(C1H6A.c);
        }
        this.a = c1634330sWS;
        this.d = new AtomicReference<>(h);
        this.b = atomicReference;
        this.e = new AtomicBoolean();
    }

    public final boolean LIZ(Object obj, boolean z) {
        int i2 = 0;
        if (obj != null) {
            boolean zLIZJ = NotificationLite.LIZJ(obj);
            OperatorPublish.InnerProducer[] innerProducerArr = i;
            if (zLIZJ) {
                if (z) {
                    AtomicReference<C1H8H<T>> atomicReference = this.b;
                    while (!atomicReference.compareAndSet(this, null) && atomicReference.get() == this) {
                    }
                    try {
                        OperatorPublish.InnerProducer[] andSet = this.d.getAndSet(innerProducerArr);
                        int length = andSet.length;
                        while (i2 < length) {
                            andSet[i2].child.onCompleted();
                            i2++;
                        }
                        return true;
                    } finally {
                    }
                }
            } else {
                Throwable th = ((NotificationLite.OnErrorSentinel) obj).e;
                AtomicReference<C1H8H<T>> atomicReference2 = this.b;
                while (!atomicReference2.compareAndSet(this, null) && atomicReference2.get() == this) {
                }
                try {
                    OperatorPublish.InnerProducer[] andSet2 = this.d.getAndSet(innerProducerArr);
                    int length2 = andSet2.length;
                    while (i2 < length2) {
                        andSet2[i2].child.onError(th);
                        i2++;
                    }
                    return true;
                } finally {
                }
            }
        }
        return false;
    }
}
