package X;

import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.Scheduler;
import io.reactivex.internal.operators.observable.AbstractObservableWithUpstream;
import java.util.Collection;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;

/* renamed from: X.0sUC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1632930sUC<T, U extends Collection<? super T>> extends AbstractObservableWithUpstream<T, U> {
    public final long a;
    public final long b;
    public final TimeUnit c;
    public final Scheduler d;
    public final Callable<U> e;
    public final int f;
    public final boolean g;

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super U> observer) {
        long j = this.a;
        if (j == this.b && this.f == Integer.MAX_VALUE) {
            this.source.subscribe(new RunnableC1633600sVH(new C1633020sUL(observer), this.e, j, this.c, this.d));
            return;
        }
        AbstractC1633840sVf abstractC1633840sVfCreateWorker = this.d.createWorker();
        long j2 = this.a;
        long j3 = this.b;
        if (j2 == j3) {
            this.source.subscribe(new RunnableC1633640sVL(new C1633020sUL(observer), this.e, j2, this.c, this.f, this.g, abstractC1633840sVfCreateWorker));
        } else {
            this.source.subscribe(new RunnableC1633610sVI(new C1633020sUL(observer), this.e, j2, j3, this.c, abstractC1633840sVfCreateWorker));
        }
    }

    public C1632930sUC(ObservableSource<T> observableSource, long j, long j2, TimeUnit timeUnit, Scheduler scheduler, Callable<U> callable, int i, boolean z) {
        super(observableSource);
        this.a = j;
        this.b = j2;
        this.c = timeUnit;
        this.d = scheduler;
        this.e = callable;
        this.f = i;
        this.g = z;
    }
}
