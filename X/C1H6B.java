package X;

import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.util.ArrayList;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import rx.Observable;
import rx.Subscriber;
import rx.exceptions.CompositeException;
import rx.exceptions.Exceptions;
import rx.exceptions.MissingBackpressureException;
import rx.exceptions.OnErrorThrowable;
import rx.internal.operators.NotificationLite;
import rx.internal.operators.OperatorMerge;
import rx.internal.util.ScalarSynchronousObservable;
import rx.internal.util.atomic.SpscExactAtomicArrayQueue;

/* renamed from: X.1H6B, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1H6B<T> extends Subscriber<Observable<? extends T>> {
    public static final C1H6D<?>[] r = new C1H6D[0];
    public final Subscriber<? super T> a;
    public final boolean b;
    public final int c;
    public OperatorMerge.MergeProducer<T> d;
    public volatile Queue<Object> e;
    public volatile C2356191H5a f;
    public volatile ConcurrentLinkedQueue<Throwable> g;
    public volatile boolean h;
    public boolean i;
    public boolean j;
    public final Object k = new Object();
    public volatile C1H6D<?>[] l = r;

    /* renamed from: m, reason: collision with root package name */
    public long f4960m;
    public long n;
    public int o;
    public final int p;
    public int q;

    @Override // rx.Subscriber, X.InterfaceC2355561H2p
    public final void onCompleted() {
        this.h = true;
        LIZIZ();
    }

    public final void LIZIZ() {
        synchronized (this) {
            if (this.i) {
                this.j = true;
            } else {
                this.i = true;
                LIZJ();
            }
        }
    }

    public final C2356191H5a LJFF() {
        boolean z;
        C2356191H5a c2356191H5a = this.f;
        if (c2356191H5a == null) {
            synchronized (this) {
                c2356191H5a = this.f;
                if (c2356191H5a == null) {
                    c2356191H5a = new C2356191H5a();
                    this.f = c2356191H5a;
                    z = true;
                } else {
                    z = false;
                }
            }
            if (z) {
                add(c2356191H5a);
            }
        }
        return c2356191H5a;
    }

    public final Queue<Throwable> LJI() {
        ConcurrentLinkedQueue<Throwable> concurrentLinkedQueue;
        ConcurrentLinkedQueue<Throwable> concurrentLinkedQueue2 = this.g;
        if (concurrentLinkedQueue2 == null) {
            synchronized (this) {
                concurrentLinkedQueue = this.g;
                if (concurrentLinkedQueue == null) {
                    concurrentLinkedQueue = new ConcurrentLinkedQueue<>();
                    this.g = concurrentLinkedQueue;
                }
            }
            return concurrentLinkedQueue;
        }
        return concurrentLinkedQueue2;
    }

    public final boolean LIZ() {
        if (this.a.isUnsubscribed()) {
            return true;
        }
        ConcurrentLinkedQueue<Throwable> concurrentLinkedQueue = this.g;
        if (!this.b && concurrentLinkedQueue != null && !concurrentLinkedQueue.isEmpty()) {
            try {
                LJIIJ();
                return true;
            } finally {
                unsubscribe();
            }
        }
        return false;
    }

    public final void LJIIJ() {
        ArrayList arrayList = new ArrayList(this.g);
        if (arrayList.size() == 1) {
            this.a.onError((Throwable) arrayList.get(0));
        } else {
            this.a.onError(new CompositeException(arrayList));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:205:0x0160 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:208:0x0004 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:211:0x0079 A[EDGE_INSN: B:211:0x0079->B:42:0x0079 BREAK  A[LOOP:1: B:14:0x002a->B:214:?], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0093  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ() throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 441
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1H6B.LIZJ():void");
    }

    @Override // rx.Subscriber, X.InterfaceC2355561H2p
    public final void onError(Throwable th) {
        LJI().offer(th);
        this.h = true;
        LIZIZ();
    }

    public final void LJII(T t2) {
        Object obj;
        Queue<Object> spscExactAtomicArrayQueue = this.e;
        if (spscExactAtomicArrayQueue == null) {
            int i = this.c;
            if (i == Integer.MAX_VALUE) {
                spscExactAtomicArrayQueue = new C1634270sWM<>(C1H6A.c);
            } else if (((i - 1) & i) == 0) {
                if (C2357711HAw.LIZIZ()) {
                    spscExactAtomicArrayQueue = new C1HB3<>(i);
                } else {
                    spscExactAtomicArrayQueue = new C1634330sWS<>(i);
                }
            } else {
                spscExactAtomicArrayQueue = new SpscExactAtomicArrayQueue<>(i);
            }
            this.e = spscExactAtomicArrayQueue;
        }
        if (t2 == null) {
            obj = NotificationLite.LIZIZ;
        } else {
            obj = t2;
        }
        if (!spscExactAtomicArrayQueue.offer(obj)) {
            unsubscribe();
            onError(OnErrorThrowable.addValueAsLastCause(new MissingBackpressureException(), t2));
        }
    }

    public final void LJIIIZ(C1H6D<T> c1h6d) {
        C1H6A c1h6a = c1h6d.d;
        if (c1h6a != null) {
            c1h6a.LIZLLL();
        }
        this.f.LIZIZ(c1h6d);
        synchronized (this.k) {
            C1H6D<?>[] c1h6dArr = this.l;
            int length = c1h6dArr.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                if (!c1h6d.equals(c1h6dArr[i])) {
                    i++;
                } else if (i >= 0) {
                    if (length == 1) {
                        this.l = r;
                        return;
                    }
                    C1H6D<?>[] c1h6dArr2 = new C1H6D[length - 1];
                    System.arraycopy(c1h6dArr, 0, c1h6dArr2, 0, i);
                    System.arraycopy(c1h6dArr, i + 1, c1h6dArr2, i, (length - i) - 1);
                    this.l = c1h6dArr2;
                    return;
                }
            }
        }
    }

    public final void LJIIJJI(T t2) throws Throwable {
        long j;
        boolean z = false;
        if (this.d.get() != 0) {
            synchronized (this) {
                j = this.d.get();
                if (!this.i && j != 0) {
                    this.i = true;
                    z = true;
                }
            }
            if (z) {
                Queue<Object> queue = this.e;
                if (queue != null && !queue.isEmpty()) {
                    LJII(t2);
                    LIZJ();
                    return;
                } else {
                    LIZLLL(j, t2);
                    return;
                }
            }
        }
        LJII(t2);
        LIZIZ();
    }

    @Override // rx.Subscriber, X.InterfaceC2355561H2p
    public final void onNext(Object obj) throws Throwable {
        Observable observable = (Observable) obj;
        if (observable != null) {
            if (observable == Observable.empty()) {
                int i = this.q + 1;
                if (i == this.p) {
                    this.q = 0;
                    request(i);
                    return;
                } else {
                    this.q = i;
                    return;
                }
            }
            if (observable instanceof ScalarSynchronousObservable) {
                LJIIJJI(((ScalarSynchronousObservable) observable).a);
                return;
            }
            long j = this.f4960m;
            this.f4960m = 1 + j;
            C1H6D<?> c1h6d = new C1H6D<>(this, j);
            LJFF().LIZ(c1h6d);
            synchronized (this.k) {
                C1H6D<?>[] c1h6dArr = this.l;
                int length = c1h6dArr.length;
                C1H6D<?>[] c1h6dArr2 = new C1H6D[length + 1];
                System.arraycopy(c1h6dArr, 0, c1h6dArr2, 0, length);
                c1h6dArr2[length] = c1h6d;
                this.l = c1h6dArr2;
            }
            observable.unsafeSubscribe(c1h6d);
            LIZIZ();
        }
    }

    public static void LJIIIIZZ(C1H6D c1h6d, Object obj) {
        C1H6A c1h6a = c1h6d.d;
        if (c1h6a == null) {
            if (C2357711HAw.LIZIZ()) {
                c1h6a = new C1H6A(false, C1H6A.c);
            } else {
                c1h6a = new C1H6A();
            }
            c1h6d.add(c1h6a);
            c1h6d.d = c1h6a;
        }
        if (obj == null) {
            try {
                obj = NotificationLite.LIZIZ;
            } catch (IllegalStateException e) {
                if (!c1h6d.isUnsubscribed()) {
                    c1h6d.unsubscribe();
                    c1h6d.onError(e);
                    return;
                }
                return;
            } catch (MissingBackpressureException e2) {
                c1h6d.unsubscribe();
                c1h6d.onError(e2);
                return;
            }
        }
        c1h6a.LIZ(obj);
    }

    public final void LIZLLL(long j, Object obj) throws Throwable {
        try {
            this.a.onNext(obj);
        } catch (Throwable th) {
            try {
                if (!this.b) {
                    Exceptions.throwIfFatal(th);
                    unsubscribe();
                    onError(th);
                    return;
                }
                LJI().offer(th);
            } catch (Throwable th2) {
                synchronized (this) {
                    this.i = false;
                    throw th2;
                }
            }
        }
        if (j != Long.MAX_VALUE) {
            this.d.produced(1);
        }
        int i = this.q + 1;
        if (i == this.p) {
            this.q = 0;
            request(i);
        } else {
            this.q = i;
        }
        synchronized (this) {
            if (!this.j) {
                this.i = false;
            } else {
                this.j = false;
                LIZJ();
            }
        }
    }

    public C1H6B(Subscriber<? super T> subscriber, boolean z, int i) {
        this.a = subscriber;
        this.b = z;
        this.c = i;
        if (i == Integer.MAX_VALUE) {
            this.p = UserPublishActiveness.INVALID_VALUE;
            request(Long.MAX_VALUE);
        } else {
            this.p = Math.max(1, i >> 1);
            request(i);
        }
    }

    public final void LJ(C1H6D<T> c1h6d, T t2, long j) throws Throwable {
        try {
            this.a.onNext(t2);
        } catch (Throwable th) {
            try {
                if (!this.b) {
                    Exceptions.throwIfFatal(th);
                    c1h6d.unsubscribe();
                    c1h6d.onError(th);
                    return;
                }
                LJI().offer(th);
            } catch (Throwable th2) {
                synchronized (this) {
                    this.i = false;
                    throw th2;
                }
            }
        }
        if (j != Long.MAX_VALUE) {
            this.d.produced(1);
        }
        int i = c1h6d.e - ((int) 1);
        if (i > C1H6D.f) {
            c1h6d.e = i;
        } else {
            int i2 = C1H6A.c;
            c1h6d.e = i2;
            int i3 = i2 - i;
            if (i3 > 0) {
                c1h6d.request(i3);
            }
        }
        synchronized (this) {
            if (!this.j) {
                this.i = false;
            } else {
                this.j = false;
                LIZJ();
            }
        }
    }
}
