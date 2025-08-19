package X;

import io.reactivex.Completable;
import io.reactivex.CompletableSource;
import io.reactivex.Scheduler;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.0sTd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1632580sTd extends Completable {
    public final CompletableSource a;
    public final long b;
    public final TimeUnit c;
    public final Scheduler d;
    public final CompletableSource e;

    @Override // io.reactivex.Completable
    public final void subscribeActual(final InterfaceC1629260sOH interfaceC1629260sOH) {
        final CompositeDisposable compositeDisposable = new CompositeDisposable();
        interfaceC1629260sOH.onSubscribe(compositeDisposable);
        final AtomicBoolean atomicBoolean = new AtomicBoolean();
        compositeDisposable.add(this.d.scheduleDirect(new RunnableC1632590sTe(this, atomicBoolean, compositeDisposable, interfaceC1629260sOH), this.b, this.c));
        this.a.subscribe(new InterfaceC1629260sOH(interfaceC1629260sOH, compositeDisposable, atomicBoolean) { // from class: X.0sTc
            public final CompositeDisposable a;
            public final AtomicBoolean b;
            public final InterfaceC1629260sOH c;

            @Override // X.InterfaceC1629260sOH
            public final void onComplete() {
                if (this.b.compareAndSet(false, true)) {
                    this.a.dispose();
                    this.c.onComplete();
                }
            }

            @Override // X.InterfaceC1629260sOH
            public final void onSubscribe(Disposable disposable) {
                this.a.add(disposable);
            }

            @Override // X.InterfaceC1629260sOH
            public final void onError(Throwable th) {
                if (this.b.compareAndSet(false, true)) {
                    this.a.dispose();
                    this.c.onError(th);
                } else {
                    RxJavaPlugins.LIZJ(th);
                }
            }

            {
                this.a = compositeDisposable;
                this.b = atomicBoolean;
                this.c = interfaceC1629260sOH;
            }
        });
    }

    public C1632580sTd(CompletableSource completableSource, long j, TimeUnit timeUnit, Scheduler scheduler, CompletableSource completableSource2) {
        this.a = completableSource;
        this.b = j;
        this.c = timeUnit;
        this.d = scheduler;
        this.e = completableSource2;
    }
}
