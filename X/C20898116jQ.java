package X;

import Y.AConsumerS130S0100000_43;
import Y.AObjectS180S0100000_43;
import Y.AObjectS332S0100000_43;
import androidx.lifecycle.MediatorLiveData;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.Observable;
import io.reactivex.Scheduler;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16jQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20898116jQ {
    public final InterfaceC20901816k1 LIZ;
    public final InterfaceC20897816jN LIZIZ;
    public final int LIZJ;
    public Disposable LJ;
    public AbstractC20930516oe LJII;
    public AbstractC20930616of LJIIIIZZ;
    public final AObjectS180S0100000_43 LJIIIZ;
    public final AObjectS180S0100000_43 LJIIJ;
    public final boolean LIZLLL = C671080QDv.LIZ.LIZ();
    public final CompositeDisposable LJFF = new CompositeDisposable();
    public final NextLiveData<Long> LJI = new NextLiveData<>();

    public final void LIZIZ(String reqSrc) {
        Intrinsics.checkNotNullParameter(reqSrc, "reqSrc");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("stopTimeRecord: ");
        sb.append(reqSrc);
        sb.append(" time=INVALID_TIME serverTime=");
        sb.append(C946800adX.LIZIZ());
        C21223317um.LJ("ttlive_anchor_link_timer", StringBuilderCache.release(sb), null);
        this.LJI.setValue(-1L);
        Disposable disposable = this.LJ;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    public final void LIZ(String reqSrc) {
        C20875616fn c20875616fnI2;
        boolean z;
        InterfaceC20901816k1 interfaceC20901816k1;
        C20900116jk c20900116jkI;
        C20900116jk c20900116jkI2;
        Intrinsics.checkNotNullParameter(reqSrc, "reqSrc");
        InterfaceC20901816k1 interfaceC20901816k12 = this.LIZ;
        if (interfaceC20901816k12 != null) {
            c20875616fnI2 = interfaceC20901816k12.i2();
        } else {
            c20875616fnI2 = null;
        }
        if (c20875616fnI2 != null && c20875616fnI2.il1()) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("intercept startTimeRecord ");
            sb.append(reqSrc);
            sb.append(", interactionDataContext not initialized");
            C21223317um.LIZJ(4, "ttlive_anchor_link_timer", StringBuilderCache.release(sb), null);
            return;
        }
        InterfaceC20901816k1 interfaceC20901816k13 = this.LIZ;
        if (((interfaceC20901816k13 != null && (c20900116jkI2 = interfaceC20901816k13.i()) != null && c20900116jkI2.LJI()) || ((interfaceC20901816k1 = this.LIZ) != null && (c20900116jkI = interfaceC20901816k1.i()) != null && c20900116jkI.LJ())) && this.LIZLLL) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("intercept startTimeRecord ");
            sb2.append(reqSrc);
            sb2.append(", in pk state");
            C21223317um.LIZJ(4, "ttlive_anchor_link_timer", StringBuilderCache.release(sb2), null);
            return;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("startTimeRecord time=");
        sb3.append(this.LJI.getValue());
        sb3.append("s ");
        sb3.append(reqSrc);
        sb3.append("  serverTime=");
        sb3.append(C946800adX.LIZIZ());
        C21223317um.LJ("ttlive_anchor_link_timer", StringBuilderCache.release(sb3), null);
        Disposable disposable = this.LJ;
        if (disposable != null) {
            disposable.dispose();
        }
        Scheduler schedulerComputation = Schedulers.computation();
        Intrinsics.checkNotNullExpressionValue(schedulerComputation, "computation()");
        Observable<Long> observableInterval = Observable.interval(1000L, 1000L, TimeUnit.MILLISECONDS, schedulerComputation);
        Intrinsics.checkNotNullExpressionValue(observableInterval, "interval(startDelayMilli….MILLISECONDS, scheduler)");
        Scheduler schedulerMainThread = AndroidSchedulers.mainThread();
        Intrinsics.checkNotNullExpressionValue(schedulerMainThread, "mainThread()");
        this.LJ = observableInterval.observeOn(schedulerMainThread).subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(this, 28), 52));
    }

    public C20898116jQ(InterfaceC20901816k1 interfaceC20901816k1, InterfaceC20897816jN interfaceC20897816jN, int i) {
        AbstractC20930516oe abstractC20930516oeLJ;
        C20905416kb c20905416kbH;
        C20898916jY c20898916jYP2;
        this.LIZ = interfaceC20901816k1;
        this.LIZIZ = interfaceC20897816jN;
        this.LIZJ = i;
        AbstractC20930616of abstractC20930616ofLIZ = null;
        if (interfaceC20901816k1 != null && (c20898916jYP2 = interfaceC20901816k1.p2()) != null) {
            abstractC20930516oeLJ = c20898916jYP2.LJ();
        } else {
            abstractC20930516oeLJ = null;
        }
        this.LJII = abstractC20930516oeLJ;
        if (interfaceC20901816k1 != null && (c20905416kbH = interfaceC20901816k1.h()) != null) {
            abstractC20930616ofLIZ = c20905416kbH.LIZ();
        }
        this.LJIIIIZZ = abstractC20930616ofLIZ;
        this.LJIIIZ = new AObjectS180S0100000_43(this, (MediatorLiveData<Integer>) 1);
        this.LJIIJ = new AObjectS180S0100000_43(this, (MediatorLiveData<Integer>) 0);
    }
}
