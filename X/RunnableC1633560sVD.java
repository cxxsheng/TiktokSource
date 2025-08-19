package X;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.queue.MpscLinkedQueue;
import io.reactivex.internal.util.NotificationLite;
import io.reactivex.subjects.UnicastSubject;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: X.0sVD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class RunnableC1633560sVD<T> extends AbstractC1633650sVM<T, Object, Observable<T>> implements Disposable, Runnable {
    public static final Object o = new Object();
    public CallbackRunnable _d_p;
    public final long g;
    public final TimeUnit h;
    public final Scheduler i;
    public final int j;
    public Disposable k;
    public UnicastSubject<T> l;

    /* renamed from: m, reason: collision with root package name */
    public final AtomicReference<Disposable> f3515m;
    public volatile boolean n;

    @Override // io.reactivex.disposables.Disposable
    public final void dispose() {
        this.d = true;
    }

    @Override // io.reactivex.disposables.Disposable
    public final boolean isDisposed() {
        return this.d;
    }

    @Override // io.reactivex.Observer
    public final void onComplete() {
        this.e = true;
        if (LIZIZ()) {
            LJI();
        }
        DisposableHelper.dispose(this.f3515m);
        this.b.onComplete();
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.d) {
            this.n = true;
            DisposableHelper.dispose(this.f3515m);
        }
        this.c.offer(o);
        if (LIZIZ()) {
            LJI();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x002b, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0057, code lost:
    
        r1.onComplete();
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x005a, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0019, code lost:
    
        r8.l = null;
        r7.clear();
        io.reactivex.internal.disposables.DisposableHelper.dispose(r8.f3515m);
        r0 = r8.f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0026, code lost:
    
        if (r0 == null) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0028, code lost:
    
        r1.onError(r0);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [io.reactivex.subjects.UnicastSubject<T>] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJI() {
        /*
            r8 = this;
            X.0sT8<U> r7 = r8.c
            io.reactivex.internal.queue.MpscLinkedQueue r7 = (io.reactivex.internal.queue.MpscLinkedQueue) r7
            io.reactivex.Observer<? super V> r6 = r8.b
            io.reactivex.subjects.UnicastSubject<T> r1 = r8.l
            r5 = 1
        L9:
            boolean r4 = r8.n
            boolean r3 = r8.e
            java.lang.Object r2 = r7.poll()
            java.lang.Object r0 = X.RunnableC1633560sVD.o
            if (r3 == 0) goto L2c
            if (r2 == 0) goto L19
            if (r2 != r0) goto L36
        L19:
            r0 = 0
            r8.l = r0
            r7.clear()
            java.util.concurrent.atomic.AtomicReference<io.reactivex.disposables.Disposable> r0 = r8.f3515m
            io.reactivex.internal.disposables.DisposableHelper.dispose(r0)
            java.lang.Throwable r0 = r8.f
            if (r0 == 0) goto L57
            r1.onError(r0)
            return
        L2c:
            if (r2 != 0) goto L36
            int r0 = -r5
            int r5 = r8.LJFF(r0)
            if (r5 != 0) goto L9
            return
        L36:
            if (r2 != r0) goto L50
            r1.onComplete()
            if (r4 != 0) goto L4a
            int r0 = r8.j
            io.reactivex.subjects.UnicastSubject r1 = new io.reactivex.subjects.UnicastSubject
            r1.<init>(r0)
            r8.l = r1
            r6.onNext(r1)
            goto L9
        L4a:
            io.reactivex.disposables.Disposable r0 = r8.k
            r0.dispose()
            goto L9
        L50:
            io.reactivex.internal.util.NotificationLite.getValue(r2)
            r1.onNext(r2)
            goto L9
        L57:
            r1.onComplete()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.RunnableC1633560sVD.LJI():void");
    }

    @Override // io.reactivex.Observer
    public final void onError(Throwable th) {
        this.f = th;
        this.e = true;
        if (LIZIZ()) {
            LJI();
        }
        DisposableHelper.dispose(this.f3515m);
        this.b.onError(th);
    }

    @Override // io.reactivex.Observer
    public final void onNext(T t2) {
        if (this.n) {
            return;
        }
        if (LIZJ()) {
            this.l.onNext(t2);
            if (LJFF(-1) == 0) {
                return;
            }
        } else {
            InterfaceC1630070sPa interfaceC1630070sPa = this.c;
            NotificationLite.next(t2);
            interfaceC1630070sPa.offer(t2);
            if (!LIZIZ()) {
                return;
            }
        }
        LJI();
    }

    @Override // io.reactivex.Observer
    public final void onSubscribe(Disposable disposable) {
        if (DisposableHelper.validate(this.k, disposable)) {
            this.k = disposable;
            this.l = UnicastSubject.LIZJ(this.j);
            Observer<? super V> observer = this.b;
            observer.onSubscribe(this);
            observer.onNext(this.l);
            if (!this.d) {
                Scheduler scheduler = this.i;
                long j = this.g;
                DisposableHelper.replace(this.f3515m, scheduler.schedulePeriodicallyDirect(this, j, j, this.h));
            }
        }
    }

    public RunnableC1633560sVD(C1633020sUL c1633020sUL, long j, TimeUnit timeUnit, Scheduler scheduler, int i) {
        super(c1633020sUL, new MpscLinkedQueue());
        this.f3515m = new AtomicReference<>();
        this.g = j;
        this.h = timeUnit;
        this.i = scheduler;
        this.j = i;
    }
}
