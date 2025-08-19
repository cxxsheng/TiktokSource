package X;

import com.bytedance.memoryx.StringBuilderCache;
import defpackage.DuxComposeApiImplAndroid;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import rx.Subscriber;
import rx.internal.operators.OperatorGroupBy;

/* renamed from: X.1H6Z, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1H6Z<T, K, V> extends Subscriber<T> {
    public static final Object q = new Object();
    public final Subscriber<? super C2356111H4s<K, V>> a;
    public final InterfaceC2214731BfQ<? super T, ? extends K> b;
    public final InterfaceC2214731BfQ<? super T, ? extends V> c;
    public final int d;
    public final Map<Object, C2356501H6f<K, V>> f;
    public final C2356481H6d h;
    public final Queue<K> i;
    public final C2356591H6o j;
    public final AtomicBoolean k;
    public final AtomicLong l;

    /* renamed from: m, reason: collision with root package name */
    public final AtomicInteger f4962m;
    public Throwable n;
    public volatile boolean o;
    public final AtomicInteger p;
    public final boolean e = false;
    public final Queue<C2356111H4s<K, V>> g = new ConcurrentLinkedQueue();

    @Override // rx.Subscriber, X.InterfaceC2355561H2p
    public final void onCompleted() {
        if (this.o) {
            return;
        }
        Iterator<C2356501H6f<K, V>> it = this.f.values().iterator();
        while (it.hasNext()) {
            it.next().b.onComplete();
        }
        this.f.clear();
        Queue<K> queue = this.i;
        if (queue != null) {
            ((ConcurrentLinkedQueue) queue).clear();
        }
        this.o = true;
        this.f4962m.decrementAndGet();
        LIZ();
    }

    public final void LIZ() {
        boolean z;
        if (this.p.getAndIncrement() != 0) {
            return;
        }
        Queue<C2356111H4s<K, V>> queue = this.g;
        Subscriber<? super C2356111H4s<K, V>> subscriber = this.a;
        int iAddAndGet = 1;
        do {
            boolean z2 = this.o;
            ConcurrentLinkedQueue concurrentLinkedQueue = (ConcurrentLinkedQueue) queue;
            boolean zIsEmpty = concurrentLinkedQueue.isEmpty();
            if (z2) {
                Throwable th = this.n;
                if (th != null) {
                    LIZIZ(subscriber, concurrentLinkedQueue, th);
                    return;
                } else if (zIsEmpty) {
                    this.a.onCompleted();
                    return;
                }
            }
            long j = this.l.get();
            long j2 = 0;
            while (j2 != j) {
                boolean z3 = this.o;
                DuxComposeApiImplAndroid duxComposeApiImplAndroid = (Object) concurrentLinkedQueue.poll();
                if (duxComposeApiImplAndroid == null) {
                    z = true;
                } else {
                    z = false;
                }
                if (z3) {
                    Throwable th2 = this.n;
                    if (th2 != null) {
                        LIZIZ(subscriber, concurrentLinkedQueue, th2);
                        return;
                    } else if (z) {
                        this.a.onCompleted();
                        return;
                    }
                } else if (z) {
                    break;
                }
                subscriber.onNext(duxComposeApiImplAndroid);
                j2++;
            }
            if (j2 != 0) {
                if (j != Long.MAX_VALUE) {
                    C2355771H3k.LJI(this.l, j2);
                }
                this.j.request(j2);
            }
            iAddAndGet = this.p.addAndGet(-iAddAndGet);
        } while (iAddAndGet != 0);
    }

    @Override // rx.Subscriber
    public final void setProducer(InterfaceC2355971H4e interfaceC2355971H4e) {
        this.j.LIZJ(interfaceC2355971H4e);
    }

    @Override // rx.Subscriber, X.InterfaceC2355561H2p
    public final void onError(Throwable th) {
        if (this.o) {
            C2356161H4x.LIZ(th);
            return;
        }
        this.n = th;
        this.o = true;
        this.f4962m.decrementAndGet();
        LIZ();
    }

    @Override // rx.Subscriber, X.InterfaceC2355561H2p
    public final void onNext(T t2) {
        Object obj;
        boolean z;
        if (this.o) {
            return;
        }
        Queue<C2356111H4s<K, V>> queue = this.g;
        Subscriber<? super C2356111H4s<K, V>> subscriber = this.a;
        try {
            K kCall = this.b.call(t2);
            if (kCall != null) {
                obj = kCall;
            } else {
                obj = q;
            }
            C2356501H6f<K, V> c2356501H6f = this.f.get(obj);
            if (c2356501H6f == null) {
                if (!this.k.get()) {
                    c2356501H6f = new C2356501H6f<>(kCall, new OperatorGroupBy.State(this.d, this, kCall, this.e));
                    this.f.put(obj, c2356501H6f);
                    this.f4962m.getAndIncrement();
                    z = true;
                } else {
                    return;
                }
            } else {
                z = false;
            }
            try {
                c2356501H6f.b.onNext(this.c.call(t2));
                if (this.i != null) {
                    while (true) {
                        Object objPoll = ((ConcurrentLinkedQueue) this.i).poll();
                        if (objPoll == null) {
                            break;
                        }
                        C2356501H6f<K, V> c2356501H6f2 = this.f.get(objPoll);
                        if (c2356501H6f2 != null) {
                            c2356501H6f2.b.onComplete();
                        }
                    }
                }
                if (z) {
                    ((ConcurrentLinkedQueue) queue).offer(c2356501H6f);
                    LIZ();
                }
            } catch (Throwable th) {
                unsubscribe();
                LIZIZ(subscriber, queue, th);
            }
        } catch (Throwable th2) {
            unsubscribe();
            LIZIZ(subscriber, queue, th2);
        }
    }

    public final void LIZIZ(Subscriber<? super C2356111H4s<K, V>> subscriber, Queue<?> queue, Throwable th) {
        queue.clear();
        ArrayList arrayList = new ArrayList(this.f.values());
        this.f.clear();
        Queue<K> queue2 = this.i;
        if (queue2 != null) {
            ((ConcurrentLinkedQueue) queue2).clear();
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((C2356501H6f) it.next()).b.onError(th);
        }
        subscriber.onError(th);
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.1H6d] */
    public C1H6Z(Subscriber subscriber, InterfaceC2214731BfQ interfaceC2214731BfQ, InterfaceC2214731BfQ interfaceC2214731BfQ2, int i, InterfaceC2214731BfQ interfaceC2214731BfQ3) {
        this.a = subscriber;
        this.b = interfaceC2214731BfQ;
        this.c = interfaceC2214731BfQ2;
        this.d = i;
        C2356591H6o c2356591H6o = new C2356591H6o();
        this.j = c2356591H6o;
        c2356591H6o.request(i);
        this.h = new InterfaceC2355971H4e(this) { // from class: X.1H6d
            public final C1H6Z<?, ?, ?> a;

            {
                this.a = this;
            }

            @Override // X.InterfaceC2355971H4e
            public final void request(long j) {
                C1H6Z<?, ?, ?> c1h6z = this.a;
                if (j >= 0) {
                    C2355771H3k.LIZIZ(c1h6z.l, j);
                    c1h6z.LIZ();
                } else {
                    c1h6z.getClass();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("n >= 0 required but it was ");
                    sb.append(j);
                    throw new IllegalArgumentException(StringBuilderCache.release(sb));
                }
            }
        };
        this.k = new AtomicBoolean();
        this.l = new AtomicLong();
        this.f4962m = new AtomicInteger(1);
        this.p = new AtomicInteger();
        if (interfaceC2214731BfQ3 == null) {
            this.f = new ConcurrentHashMap();
            this.i = null;
        } else {
            final ConcurrentLinkedQueue concurrentLinkedQueue = new ConcurrentLinkedQueue();
            this.i = concurrentLinkedQueue;
            this.f = (Map) interfaceC2214731BfQ3.call(new C1H4I<K>(concurrentLinkedQueue) { // from class: X.1H6m
                public final Queue<K> a;

                {
                    this.a = concurrentLinkedQueue;
                }

                @Override // X.C1H4I
                public final void call(K k) {
                    this.a.offer(k);
                }
            });
        }
    }
}
