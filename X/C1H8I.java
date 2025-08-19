package X;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import rx.Subscriber;
import rx.internal.operators.OperatorReplay;

/* renamed from: X.1H8I, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1H8I<T> extends Subscriber<T> {
    public static final OperatorReplay.InnerProducer[] p = new OperatorReplay.InnerProducer[0];
    public final InterfaceC2357091H8m<T> a;
    public boolean b;
    public volatile boolean c;
    public volatile long f;
    public long g;
    public boolean i;
    public boolean j;
    public long k;
    public long l;

    /* renamed from: m, reason: collision with root package name */
    public volatile InterfaceC2355971H4e f4963m;
    public List<OperatorReplay.InnerProducer<T>> n;
    public boolean o;
    public final C2357101H8n<OperatorReplay.InnerProducer<T>> d = new C2357101H8n<>();
    public OperatorReplay.InnerProducer<T>[] e = p;
    public final AtomicBoolean h = new AtomicBoolean();

    public final OperatorReplay.InnerProducer<T>[] LIZ() {
        OperatorReplay.InnerProducer<T>[] innerProducerArr;
        synchronized (this.d) {
            OperatorReplay.InnerProducer<T>[] innerProducerArr2 = this.d.LIZLLL;
            int length = innerProducerArr2.length;
            innerProducerArr = new OperatorReplay.InnerProducer[length];
            System.arraycopy(innerProducerArr2, 0, innerProducerArr, 0, length);
        }
        return innerProducerArr;
    }

    @Override // rx.Subscriber, X.InterfaceC2355561H2p
    public final void onCompleted() {
        if (!this.b) {
            this.b = true;
            try {
                this.a.complete();
                LIZLLL();
            } finally {
                unsubscribe();
            }
        }
    }

    public final void LIZLLL() {
        OperatorReplay.InnerProducer<T>[] innerProducerArr = this.e;
        if (this.g != this.f) {
            synchronized (this.d) {
                innerProducerArr = this.e;
                OperatorReplay.InnerProducer<T>[] innerProducerArr2 = this.d.LIZLLL;
                int length = innerProducerArr2.length;
                if (innerProducerArr.length != length) {
                    innerProducerArr = new OperatorReplay.InnerProducer[length];
                    this.e = innerProducerArr;
                }
                System.arraycopy(innerProducerArr2, 0, innerProducerArr, 0, length);
                this.g = this.f;
            }
        }
        InterfaceC2357091H8m<T> interfaceC2357091H8m = this.a;
        for (OperatorReplay.InnerProducer<T> innerProducer : innerProducerArr) {
            if (innerProducer != null) {
                interfaceC2357091H8m.replay(innerProducer);
            }
        }
    }

    @Override // rx.Subscriber, X.InterfaceC2355561H2p
    public final void onNext(T t2) {
        if (!this.b) {
            this.a.next(t2);
            LIZLLL();
        }
    }

    public C1H8I(InterfaceC2357091H8m<T> interfaceC2357091H8m) {
        this.a = interfaceC2357091H8m;
        request(0L);
    }

    @Override // rx.Subscriber, X.InterfaceC2355561H2p
    public final void onError(Throwable th) {
        if (!this.b) {
            this.b = true;
            try {
                this.a.error(th);
                LIZLLL();
            } finally {
                unsubscribe();
            }
        }
    }

    @Override // rx.Subscriber
    public final void setProducer(InterfaceC2355971H4e interfaceC2355971H4e) {
        if (this.f4963m == null) {
            this.f4963m = interfaceC2355971H4e;
            LIZJ(null);
            LIZLLL();
            return;
        }
        throw new IllegalStateException("Only a single producer can be set on a Subscriber.");
    }

    public final void LIZJ(OperatorReplay.InnerProducer<T> innerProducer) {
        long jMax;
        List<OperatorReplay.InnerProducer<T>> list;
        boolean z;
        long jMax2;
        if (isUnsubscribed()) {
            return;
        }
        synchronized (this) {
            if (this.i) {
                if (innerProducer == null) {
                    this.o = true;
                } else {
                    List arrayList = this.n;
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                        this.n = arrayList;
                    }
                    arrayList.add(innerProducer);
                }
                this.j = true;
                return;
            }
            this.i = true;
            long j = this.k;
            if (innerProducer != null) {
                jMax = Math.max(j, innerProducer.totalRequested.get());
            } else {
                jMax = j;
                for (OperatorReplay.InnerProducer<T> innerProducer2 : LIZ()) {
                    if (innerProducer2 != null) {
                        jMax = Math.max(jMax, innerProducer2.totalRequested.get());
                    }
                }
            }
            LIZIZ(jMax, j);
            while (!isUnsubscribed()) {
                synchronized (this) {
                    if (!this.j) {
                        this.i = false;
                        return;
                    }
                    this.j = false;
                    list = this.n;
                    this.n = null;
                    z = this.o;
                    this.o = false;
                }
                long j2 = this.k;
                if (list != null) {
                    Iterator<OperatorReplay.InnerProducer<T>> it = list.iterator();
                    jMax2 = j2;
                    while (it.hasNext()) {
                        jMax2 = Math.max(jMax2, it.next().totalRequested.get());
                    }
                } else {
                    jMax2 = j2;
                }
                if (z) {
                    for (OperatorReplay.InnerProducer<T> innerProducer3 : LIZ()) {
                        if (innerProducer3 != null) {
                            jMax2 = Math.max(jMax2, innerProducer3.totalRequested.get());
                        }
                    }
                }
                LIZIZ(jMax2, j2);
            }
        }
    }

    public final void LIZIZ(long j, long j2) {
        long j3 = this.l;
        InterfaceC2355971H4e interfaceC2355971H4e = this.f4963m;
        long j4 = j - j2;
        if (j4 != 0) {
            this.k = j;
            if (interfaceC2355971H4e != null) {
                if (j3 != 0) {
                    this.l = 0L;
                    interfaceC2355971H4e.request(j3 + j4);
                    return;
                } else {
                    interfaceC2355971H4e.request(j4);
                    return;
                }
            }
            long j5 = j3 + j4;
            if (j5 < 0) {
                j5 = Long.MAX_VALUE;
            }
            this.l = j5;
            return;
        }
        if (j3 == 0 || interfaceC2355971H4e == null) {
            return;
        }
        this.l = 0L;
        interfaceC2355971H4e.request(j3);
    }
}
