package com.bytedance.android.live.core.utils.rxutils;

import X.C19882812k3;
import X.InterfaceC1629260sOH;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import io.reactivex.Completable;
import io.reactivex.CompletableSource;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes27.dex */
public final class CompletableMergeIterable extends Completable {
    public final Iterable<? extends CompletableSource> a;

    public static final class MergeCompletableObserver extends AtomicBoolean implements InterfaceC1629260sOH {
        public static final long serialVersionUID = -7730517613164279224L;
        public final InterfaceC1629260sOH downstream;
        public final CompositeDisposable set;
        public final AtomicInteger wip;

        @Override // X.InterfaceC1629260sOH
        public void onComplete() {
            if (this.wip.decrementAndGet() == 0 && compareAndSet(false, true)) {
                this.downstream.onComplete();
            }
        }

        @Override // X.InterfaceC1629260sOH
        public void onSubscribe(Disposable disposable) {
            this.set.add(disposable);
        }

        @Override // X.InterfaceC1629260sOH
        public void onError(Throwable th) {
            this.set.dispose();
            if (compareAndSet(false, true)) {
                this.downstream.onError(th);
            } else {
                RxJavaPlugins.LIZJ(th);
            }
        }

        public MergeCompletableObserver(InterfaceC1629260sOH interfaceC1629260sOH, CompositeDisposable compositeDisposable, AtomicInteger atomicInteger) {
            this.downstream = interfaceC1629260sOH;
            this.set = compositeDisposable;
            this.wip = atomicInteger;
        }
    }

    public CompletableMergeIterable(Iterable<? extends CompletableSource> iterable) {
        this.a = iterable;
    }

    @Override // io.reactivex.Completable
    public final void subscribeActual(InterfaceC1629260sOH interfaceC1629260sOH) throws Throwable {
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        interfaceC1629260sOH.onSubscribe(compositeDisposable);
        try {
            Iterator<? extends CompletableSource> it = this.a.iterator();
            ObjectHelper.requireNonNull(it, "The source iterator returned is null");
            Iterator<? extends CompletableSource> it2 = it;
            AtomicInteger atomicInteger = new AtomicInteger(1);
            MergeCompletableObserver mergeCompletableObserver = new MergeCompletableObserver(interfaceC1629260sOH, compositeDisposable, atomicInteger);
            while (!compositeDisposable.isDisposed()) {
                try {
                    if (it2.hasNext()) {
                        if (compositeDisposable.isDisposed()) {
                            return;
                        }
                        try {
                            CompletableSource next = it2.next();
                            ObjectHelper.requireNonNull(next, "The iterator returned a null CompletableSource");
                            CompletableSource completableSource = next;
                            if (compositeDisposable.isDisposed()) {
                                return;
                            }
                            atomicInteger.getAndIncrement();
                            completableSource.subscribe(mergeCompletableObserver);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.a.l.co.ut.rx.com96", "sub1act3", "java/lang/Throwable", ProfileManager.VERSION);
                            C19882812k3.LIZ(th);
                            compositeDisposable.dispose();
                            mergeCompletableObserver.onError(th);
                            return;
                        }
                    } else {
                        mergeCompletableObserver.onComplete();
                        return;
                    }
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.b.a.l.co.ut.rx.com96", "sub1act3", "java/lang/Throwable", ProfileManager.VERSION);
                    C19882812k3.LIZ(th2);
                    compositeDisposable.dispose();
                    mergeCompletableObserver.onError(th2);
                    return;
                }
            }
        } catch (Throwable th3) {
            CatcherTrace.reportThrowable(th3, "c.b.a.l.co.ut.rx.com96", "sub1act3", "java/lang/Throwable", ProfileManager.VERSION);
            C19882812k3.LIZ(th3);
            interfaceC1629260sOH.onError(th3);
        }
    }
}
