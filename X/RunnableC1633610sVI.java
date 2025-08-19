package X;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.queue.MpscLinkedQueue;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;

/* renamed from: X.0sVI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class RunnableC1633610sVI<T, U extends Collection<? super T>> extends AbstractC1633650sVM<T, U, U> implements Runnable, Disposable {
    public CallbackRunnable _d_p;
    public final Callable<U> g;
    public final long h;
    public final long i;
    public final TimeUnit j;
    public final AbstractC1633840sVf k;
    public final List<U> l;

    /* renamed from: m, reason: collision with root package name */
    public Disposable f3520m;

    @Override // io.reactivex.disposables.Disposable
    public final boolean isDisposed() {
        return this.d;
    }

    @Override // io.reactivex.disposables.Disposable
    public final void dispose() {
        if (!this.d) {
            this.d = true;
            synchronized (this) {
                ((LinkedList) this.l).clear();
            }
            this.f3520m.dispose();
            this.k.dispose();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.reactivex.Observer
    public final void onComplete() {
        ArrayList arrayList;
        synchronized (this) {
            arrayList = new ArrayList(this.l);
            ((LinkedList) this.l).clear();
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            this.c.offer(it.next());
        }
        this.e = true;
        if (LIZIZ()) {
            C1633510sV8.LIZIZ(this.c, this.b, this.k, this);
        }
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        if (this.d) {
            return;
        }
        try {
            U uCall = this.g.call();
            ObjectHelper.requireNonNull(uCall, "The bufferSupplier returned a null buffer");
            final U u = uCall;
            synchronized (this) {
                if (this.d) {
                    return;
                }
                ((LinkedList) this.l).add(u);
                this.k.LIZJ(new Runnable(u) { // from class: X.0sVV
                    public CallbackRunnable _d_p;

                    /* JADX INFO: Incorrect field signature: TU; */
                    public final Collection a;

                    @Override // java.lang.Runnable
                    public final void run() {
                        synchronized (this.b) {
                            ((LinkedList) this.b.l).remove(this.a);
                        }
                        RunnableC1633610sVI runnableC1633610sVI = this.b;
                        runnableC1633610sVI.LJ(this.a, runnableC1633610sVI.k);
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        this.a = u;
                    }
                }, this.h, this.j);
            }
        } catch (Throwable th) {
            C19882812k3.LIZ(th);
            this.b.onError(th);
            dispose();
        }
    }

    @Override // io.reactivex.Observer
    public final void onError(Throwable th) {
        this.e = true;
        synchronized (this) {
            ((LinkedList) this.l).clear();
        }
        this.b.onError(th);
        this.k.dispose();
    }

    @Override // io.reactivex.Observer
    public final void onNext(T t2) {
        synchronized (this) {
            Iterator<U> it = this.l.iterator();
            while (it.hasNext()) {
                it.next().add(t2);
            }
        }
    }

    @Override // io.reactivex.Observer
    public final void onSubscribe(Disposable disposable) throws Throwable {
        if (DisposableHelper.validate(this.f3520m, disposable)) {
            this.f3520m = disposable;
            try {
                U uCall = this.g.call();
                ObjectHelper.requireNonNull(uCall, "The buffer supplied is null");
                final U u = uCall;
                ((LinkedList) this.l).add(u);
                this.b.onSubscribe(this);
                AbstractC1633840sVf abstractC1633840sVf = this.k;
                long j = this.i;
                abstractC1633840sVf.LIZLLL(this, j, j, this.j);
                this.k.LIZJ(new Runnable(u) { // from class: X.0sVW
                    public CallbackRunnable _d_p;

                    /* JADX INFO: Incorrect field signature: TU; */
                    public final Collection a;

                    @Override // java.lang.Runnable
                    public final void run() {
                        synchronized (this.b) {
                            ((LinkedList) this.b.l).remove(this.a);
                        }
                        RunnableC1633610sVI runnableC1633610sVI = this.b;
                        runnableC1633610sVI.LJ(this.a, runnableC1633610sVI.k);
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        this.a = u;
                    }
                }, this.h, this.j);
            } catch (Throwable th) {
                C19882812k3.LIZ(th);
                disposable.dispose();
                EmptyDisposable.error(th, this.b);
                this.k.dispose();
            }
        }
    }

    @Override // X.AbstractC1633650sVM, X.InterfaceC1633520sV9
    public final void LIZ(Observer observer, Object obj) {
        observer.onNext(obj);
    }

    public RunnableC1633610sVI(C1633020sUL c1633020sUL, Callable callable, long j, long j2, TimeUnit timeUnit, AbstractC1633840sVf abstractC1633840sVf) {
        super(c1633020sUL, new MpscLinkedQueue());
        this.g = callable;
        this.h = j;
        this.i = j2;
        this.j = timeUnit;
        this.k = abstractC1633840sVf;
        this.l = new LinkedList();
    }
}
