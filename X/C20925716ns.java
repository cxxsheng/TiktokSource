package X;

import Y.AConsumerS130S0100000_43;
import Y.AObjectS204S0200000_43;
import io.reactivex.Observable;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16ns, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20925716ns {
    public final InterfaceC20901816k1 LIZ;
    public Disposable LIZIZ;
    public final C20925816nt LIZJ = new C20868316ec() { // from class: X.16nt
        @Override // X.C20868316ec, X.InterfaceC20939616q7
        public final void LIZLLL(int i, List list) {
            Disposable disposable = this.a.LIZIZ;
            if (disposable != null) {
                disposable.dispose();
            }
            if (list != null && !list.isEmpty()) {
                C20925716ns c20925716ns = this.a;
                List recordWaitingList = CollectionsKt___CollectionsKt.toList(list);
                c20925716ns.getClass();
                Intrinsics.checkNotNullParameter(recordWaitingList, "recordWaitingList");
                Disposable disposable2 = c20925716ns.LIZIZ;
                if (disposable2 != null) {
                    disposable2.dispose();
                }
                Scheduler schedulerComputation = Schedulers.computation();
                Intrinsics.checkNotNullExpressionValue(schedulerComputation, "computation()");
                Observable<Long> observableTimer = Observable.timer(30000, TimeUnit.MILLISECONDS, schedulerComputation);
                Intrinsics.checkNotNullExpressionValue(observableTimer, "timer(delay, TimeUnit.MILLISECONDS, scheduler)");
                c20925716ns.LIZIZ = observableTimer.subscribe(new AConsumerS130S0100000_43((Object) new AObjectS204S0200000_43(c20925716ns, recordWaitingList, 104), 977));
            }
        }
    };

    public final InterfaceC20941316qO LIZ() {
        InterfaceC20872216fF interfaceC20872216fFO0;
        InterfaceC20901816k1 interfaceC20901816k1 = this.LIZ;
        if (interfaceC20901816k1 == null || (interfaceC20872216fFO0 = interfaceC20901816k1.O0()) == null) {
            return null;
        }
        return interfaceC20872216fFO0.getLinkUserCenter();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.16nt] */
    public C20925716ns(InterfaceC20901816k1 interfaceC20901816k1) {
        this.LIZ = interfaceC20901816k1;
    }
}
