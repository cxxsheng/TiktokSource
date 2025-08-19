package X;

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

/* renamed from: X.0sVG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1633590sVG<T> extends AbstractC1633650sVM<T, Object, Observable<T>> implements Disposable {
    public final long g;
    public final TimeUnit h;
    public final Scheduler i;
    public final int j;
    public final boolean k;
    public final long l;

    /* renamed from: m, reason: collision with root package name */
    public final AbstractC1633840sVf f3518m;
    public long n;
    public long o;
    public Disposable p;
    public UnicastSubject<T> q;
    public volatile boolean r;
    public final AtomicReference<Disposable> s;

    @Override // io.reactivex.disposables.Disposable
    public final void dispose() {
        this.d = true;
    }

    @Override // io.reactivex.disposables.Disposable
    public final boolean isDisposed() {
        return this.d;
    }

    public final void LJI() {
        DisposableHelper.dispose(this.s);
        AbstractC1633840sVf abstractC1633840sVf = this.f3518m;
        if (abstractC1633840sVf != null) {
            abstractC1633840sVf.dispose();
        }
    }

    @Override // io.reactivex.Observer
    public final void onComplete() {
        this.e = true;
        if (LIZIZ()) {
            LJII();
        }
        this.b.onComplete();
        LJI();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0, types: [io.reactivex.subjects.UnicastSubject<T>] */
    public final void LJII() {
        boolean z;
        MpscLinkedQueue mpscLinkedQueue = (MpscLinkedQueue) this.c;
        Observer<? super V> observer = this.b;
        UnicastSubject<T> unicastSubject = this.q;
        int iLJFF = 1;
        while (!this.r) {
            boolean z2 = this.e;
            Object objPoll = mpscLinkedQueue.poll();
            if (objPoll == null) {
                z = true;
            } else {
                z = false;
            }
            boolean z3 = objPoll instanceof RunnableC1633720sVT;
            if (z2) {
                if (z || z3) {
                    this.q = null;
                    mpscLinkedQueue.clear();
                    LJI();
                    Throwable th = this.f;
                    if (th != null) {
                        unicastSubject.onError(th);
                        return;
                    } else {
                        unicastSubject.onComplete();
                        return;
                    }
                }
            } else if (z) {
                iLJFF = LJFF(-iLJFF);
                if (iLJFF == 0) {
                    return;
                }
            }
            if (z3) {
                RunnableC1633720sVT runnableC1633720sVT = (RunnableC1633720sVT) objPoll;
                if (this.k || this.o == runnableC1633720sVT.a) {
                    unicastSubject.onComplete();
                    this.n = 0L;
                    unicastSubject = (UnicastSubject<T>) UnicastSubject.LIZJ(this.j);
                    this.q = unicastSubject;
                    observer.onNext(unicastSubject);
                }
            } else {
                NotificationLite.getValue(objPoll);
                unicastSubject.onNext(objPoll);
                long j = this.n + 1;
                if (j >= this.l) {
                    this.o++;
                    this.n = 0L;
                    unicastSubject.onComplete();
                    unicastSubject = (UnicastSubject<T>) UnicastSubject.LIZJ(this.j);
                    this.q = unicastSubject;
                    this.b.onNext(unicastSubject);
                    if (this.k) {
                        Disposable disposable = this.s.get();
                        disposable.dispose();
                        AbstractC1633840sVf abstractC1633840sVf = this.f3518m;
                        RunnableC1633720sVT runnableC1633720sVT2 = new RunnableC1633720sVT(this.o, this);
                        long j2 = this.g;
                        Disposable disposableLIZLLL = abstractC1633840sVf.LIZLLL(runnableC1633720sVT2, j2, j2, this.h);
                        AtomicReference<Disposable> atomicReference = this.s;
                        while (true) {
                            if (atomicReference.compareAndSet(disposable, disposableLIZLLL)) {
                                break;
                            } else if (atomicReference.get() != disposable) {
                                disposableLIZLLL.dispose();
                                break;
                            }
                        }
                    }
                } else {
                    this.n = j;
                }
            }
        }
        this.p.dispose();
        mpscLinkedQueue.clear();
        LJI();
    }

    @Override // io.reactivex.Observer
    public final void onError(Throwable th) {
        this.f = th;
        this.e = true;
        if (LIZIZ()) {
            LJII();
        }
        this.b.onError(th);
        LJI();
    }

    @Override // io.reactivex.Observer
    public final void onNext(T t2) {
        if (this.r) {
            return;
        }
        if (LIZJ()) {
            UnicastSubject<T> unicastSubject = this.q;
            unicastSubject.onNext(t2);
            long j = this.n + 1;
            if (j >= this.l) {
                this.o++;
                this.n = 0L;
                unicastSubject.onComplete();
                UnicastSubject<T> unicastSubjectLIZJ = UnicastSubject.LIZJ(this.j);
                this.q = unicastSubjectLIZJ;
                this.b.onNext(unicastSubjectLIZJ);
                if (this.k) {
                    this.s.get().dispose();
                    AbstractC1633840sVf abstractC1633840sVf = this.f3518m;
                    RunnableC1633720sVT runnableC1633720sVT = new RunnableC1633720sVT(this.o, this);
                    long j2 = this.g;
                    DisposableHelper.replace(this.s, abstractC1633840sVf.LIZLLL(runnableC1633720sVT, j2, j2, this.h));
                }
            } else {
                this.n = j;
            }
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
        LJII();
    }

    @Override // io.reactivex.Observer
    public final void onSubscribe(Disposable disposable) {
        Disposable disposableSchedulePeriodicallyDirect;
        if (DisposableHelper.validate(this.p, disposable)) {
            this.p = disposable;
            Observer<? super V> observer = this.b;
            observer.onSubscribe(this);
            if (this.d) {
                return;
            }
            UnicastSubject<T> unicastSubjectLIZJ = UnicastSubject.LIZJ(this.j);
            this.q = unicastSubjectLIZJ;
            observer.onNext(unicastSubjectLIZJ);
            RunnableC1633720sVT runnableC1633720sVT = new RunnableC1633720sVT(this.o, this);
            if (this.k) {
                AbstractC1633840sVf abstractC1633840sVf = this.f3518m;
                long j = this.g;
                disposableSchedulePeriodicallyDirect = abstractC1633840sVf.LIZLLL(runnableC1633720sVT, j, j, this.h);
            } else {
                Scheduler scheduler = this.i;
                long j2 = this.g;
                disposableSchedulePeriodicallyDirect = scheduler.schedulePeriodicallyDirect(runnableC1633720sVT, j2, j2, this.h);
            }
            DisposableHelper.replace(this.s, disposableSchedulePeriodicallyDirect);
        }
    }

    public C1633590sVG(C1633020sUL c1633020sUL, long j, long j2, TimeUnit timeUnit, Scheduler scheduler, int i, boolean z) {
        super(c1633020sUL, new MpscLinkedQueue());
        this.s = new AtomicReference<>();
        this.g = j;
        this.h = timeUnit;
        this.i = scheduler;
        this.j = i;
        this.l = j2;
        this.k = z;
        if (z) {
            this.f3518m = scheduler.createWorker();
        } else {
            this.f3518m = null;
        }
    }
}
