package X;

import Y.AConsumerS130S0100000_43;
import Y.AObjectS332S0100000_43;
import Y.AObjectS521S0100000_43;
import com.bytedance.android.live.revenue.model.extension.IMainRoom;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import io.reactivex.Observable;
import io.reactivex.Scheduler;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16hV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20886216hV {
    public final InterfaceC20901816k1 LIZ;
    public final long LIZIZ;
    public final Function0<Integer> LIZJ;
    public String LIZLLL;
    public Disposable LJ;
    public final InterfaceC20886416hX LJFF;

    public final void LIZ() {
        InterfaceC20886316hW interfaceC20886316hW = (InterfaceC20886316hW) C658270Pl8.LIZ(InterfaceC20886316hW.class);
        String currentResolution = interfaceC20886316hW.getCurrentResolution();
        String str = this.LIZLLL;
        if (str != null && str.length() > 0 && !Intrinsics.areEqual(this.LIZLLL, currentResolution)) {
            String str2 = this.LIZLLL;
            if (str2 == null) {
                str2 = "";
            }
            interfaceC20886316hW.qg1(str2);
        }
    }

    public final void LIZIZ() {
        long webcastSdkVersion;
        C20880916ge c20880916geLLLLZLL;
        IRoom iRoomLIZ;
        IMainRoom iMainRoom;
        InterfaceC20901816k1 interfaceC20901816k1 = this.LIZ;
        if (interfaceC20901816k1 != null && (c20880916geLLLLZLL = interfaceC20901816k1.LLLLZLL()) != null && (iRoomLIZ = c20880916geLLLLZLL.LIZ()) != null && (iMainRoom = (IMainRoom) iRoomLIZ.castTo(IMainRoom.class)) != null) {
            webcastSdkVersion = iMainRoom.getWebcastSdkVersion();
        } else {
            webcastSdkVersion = 0;
        }
        if (webcastSdkVersion > this.LJFF.getAnchorVersion()) {
            Observable observableJust = Observable.just(0);
            Intrinsics.checkNotNullExpressionValue(observableJust, "just(t)");
            long delay = this.LJFF.getDelay() * 1000;
            Scheduler schedulerComputation = Schedulers.computation();
            Intrinsics.checkNotNullExpressionValue(schedulerComputation, "computation()");
            Observable observableDelay = observableJust.delay(delay, TimeUnit.MILLISECONDS, schedulerComputation, false);
            Intrinsics.checkNotNullExpressionValue(observableDelay, "delay(delayMillis, TimeU…S, scheduler, delayError)");
            Scheduler schedulerMainThread = AndroidSchedulers.mainThread();
            Intrinsics.checkNotNullExpressionValue(schedulerMainThread, "mainThread()");
            this.LJ = observableDelay.observeOn(schedulerMainThread).subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(this, 226), 459));
        }
    }

    public C20886216hV(InterfaceC20901816k1 interfaceC20901816k1, long j, AObjectS521S0100000_43 sceneFn) {
        Intrinsics.checkNotNullParameter(sceneFn, "sceneFn");
        this.LIZ = interfaceC20901816k1;
        this.LIZIZ = j;
        this.LIZJ = sceneFn;
        C21000716zy c21000716zy = C21000716zy.LIZ;
        c21000716zy.getClass();
        this.LJFF = (InterfaceC20886416hX) C21000716zy.LJIJJLI.getValue(c21000716zy, C21000716zy.LIZIZ[19]);
    }
}
