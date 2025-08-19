package X;

import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.Scheduler;
import io.reactivex.internal.operators.observable.AbstractObservableWithUpstream;
import java.util.concurrent.TimeUnit;

/* renamed from: X.0sUD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1632940sUD<T> extends AbstractObservableWithUpstream<T, Observable<T>> {
    public final long a;
    public final long b;
    public final TimeUnit c;
    public final Scheduler d;
    public final long e;
    public final int f;
    public final boolean g;

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super Observable<T>> observer) {
        C1633020sUL c1633020sUL = new C1633020sUL(observer);
        long j = this.a;
        long j2 = this.b;
        if (j == j2) {
            long j3 = this.e;
            if (j3 == Long.MAX_VALUE) {
                this.source.subscribe(new RunnableC1633560sVD(c1633020sUL, this.a, this.c, this.d, this.f));
                return;
            } else {
                this.source.subscribe(new C1633590sVG(c1633020sUL, j, j3, this.c, this.d, this.f, this.g));
                return;
            }
        }
        this.source.subscribe(new RunnableC1633580sVF(c1633020sUL, j, j2, this.c, this.d.createWorker(), this.f));
    }

    public C1632940sUD(ObservableSource<T> observableSource, long j, long j2, TimeUnit timeUnit, Scheduler scheduler, long j3, int i, boolean z) {
        super(observableSource);
        this.a = j;
        this.b = j2;
        this.c = timeUnit;
        this.d = scheduler;
        this.e = j3;
        this.f = i;
        this.g = z;
    }
}
