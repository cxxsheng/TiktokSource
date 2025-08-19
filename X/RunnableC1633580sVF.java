package X;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.queue.MpscLinkedQueue;
import io.reactivex.subjects.UnicastSubject;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* renamed from: X.0sVF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class RunnableC1633580sVF<T> extends AbstractC1633650sVM<T, Object, Observable<T>> implements Disposable, Runnable {
    public CallbackRunnable _d_p;
    public final long g;
    public final long h;
    public final TimeUnit i;
    public final AbstractC1633840sVf j;
    public final int k;
    public final List<UnicastSubject<T>> l;

    /* renamed from: m, reason: collision with root package name */
    public Disposable f3517m;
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
        this.b.onComplete();
        this.j.dispose();
    }

    @Override // java.lang.Runnable
    public final void run() {
        C1633770sVY c1633770sVY = new C1633770sVY(UnicastSubject.LIZJ(this.k), true);
        if (!this.d) {
            this.c.offer(c1633770sVY);
        }
        if (LIZIZ()) {
            LJI();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJI() {
        boolean z;
        MpscLinkedQueue mpscLinkedQueue = (MpscLinkedQueue) this.c;
        Observer<? super V> observer = this.b;
        List<UnicastSubject<T>> list = this.l;
        int iLJFF = 1;
        while (!this.n) {
            boolean z2 = this.e;
            Object objPoll = mpscLinkedQueue.poll();
            if (objPoll == null) {
                z = true;
            } else {
                z = false;
            }
            boolean z3 = objPoll instanceof C1633770sVY;
            if (z2) {
                if (z || z3) {
                    mpscLinkedQueue.clear();
                    Throwable th = this.f;
                    if (th != null) {
                        Iterator<UnicastSubject<T>> it = list.iterator();
                        while (it.hasNext()) {
                            it.next().onError(th);
                        }
                    } else {
                        Iterator<UnicastSubject<T>> it2 = list.iterator();
                        while (it2.hasNext()) {
                            it2.next().onComplete();
                        }
                    }
                    this.j.dispose();
                    ((LinkedList) list).clear();
                    return;
                }
            } else if (z) {
                iLJFF = LJFF(-iLJFF);
                if (iLJFF == 0) {
                    return;
                }
            } else if (z3) {
                C1633770sVY c1633770sVY = (C1633770sVY) objPoll;
                if (c1633770sVY.LIZIZ) {
                    if (!this.d) {
                        UnicastSubject unicastSubject = new UnicastSubject(this.k);
                        ((LinkedList) list).add(unicastSubject);
                        observer.onNext(unicastSubject);
                        this.j.LIZJ(new RunnableC1633730sVU(this, unicastSubject), this.g, this.i);
                    }
                } else {
                    LinkedList linkedList = (LinkedList) list;
                    linkedList.remove(c1633770sVY.LIZ);
                    c1633770sVY.LIZ.onComplete();
                    if (linkedList.isEmpty() && this.d) {
                        this.n = true;
                    }
                }
            }
            Iterator<UnicastSubject<T>> it3 = list.iterator();
            while (it3.hasNext()) {
                it3.next().onNext(objPoll);
            }
        }
        this.f3517m.dispose();
        this.j.dispose();
        mpscLinkedQueue.clear();
        ((LinkedList) list).clear();
    }

    @Override // io.reactivex.Observer
    public final void onError(Throwable th) {
        this.f = th;
        this.e = true;
        if (LIZIZ()) {
            LJI();
        }
        this.b.onError(th);
        this.j.dispose();
    }

    @Override // io.reactivex.Observer
    public final void onNext(T t2) {
        if (LIZJ()) {
            Iterator<UnicastSubject<T>> it = this.l.iterator();
            while (it.hasNext()) {
                it.next().onNext(t2);
            }
            if (LJFF(-1) == 0) {
                return;
            }
        } else {
            this.c.offer(t2);
            if (!LIZIZ()) {
                return;
            }
        }
        LJI();
    }

    @Override // io.reactivex.Observer
    public final void onSubscribe(Disposable disposable) {
        if (DisposableHelper.validate(this.f3517m, disposable)) {
            this.f3517m = disposable;
            this.b.onSubscribe(this);
            if (this.d) {
                return;
            }
            UnicastSubject unicastSubjectLIZJ = UnicastSubject.LIZJ(this.k);
            ((LinkedList) this.l).add(unicastSubjectLIZJ);
            this.b.onNext(unicastSubjectLIZJ);
            this.j.LIZJ(new RunnableC1633730sVU(this, unicastSubjectLIZJ), this.g, this.i);
            AbstractC1633840sVf abstractC1633840sVf = this.j;
            long j = this.h;
            abstractC1633840sVf.LIZLLL(this, j, j, this.i);
        }
    }

    public RunnableC1633580sVF(C1633020sUL c1633020sUL, long j, long j2, TimeUnit timeUnit, AbstractC1633840sVf abstractC1633840sVf, int i) {
        super(c1633020sUL, new MpscLinkedQueue());
        this.g = j;
        this.h = j2;
        this.i = timeUnit;
        this.j = abstractC1633840sVf;
        this.k = i;
        this.l = new LinkedList();
    }
}
