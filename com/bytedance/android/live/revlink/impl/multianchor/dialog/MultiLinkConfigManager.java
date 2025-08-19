package com.bytedance.android.live.revlink.impl.multianchor.dialog;

import X.C0QCL;
import X.C17G4;
import X.C20880316gY;
import X.C20903816kL;
import X.C2482709hO;
import X.C2482809hP;
import X.InterfaceC1487320ohL;
import X.InterfaceC1641590siA;
import X.InterfaceC20901816k1;
import X.InterfaceC20981816wv;
import Y.AConsumerS130S0100000_43;
import Y.AObjectS0S0220100_43;
import com.bytedance.android.live.base.model.Extra;
import com.bytedance.android.live.network.response.ExtraResponse;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomBase;
import com.bytedance.revenue.platform.api.core.rx.DisposableKt;
import io.reactivex.Observable;
import io.reactivex.Scheduler;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class MultiLinkConfigManager {
    public final InterfaceC1487320ohL LIZ;
    public final InterfaceC20901816k1 LIZIZ;
    public final CompositeDisposable LIZJ = new CompositeDisposable();
    public InterfaceC1641590siA LIZLLL;
    public C0QCL LJ;

    public MultiLinkConfigManager(InterfaceC20901816k1 interfaceC20901816k1, InterfaceC1487320ohL interfaceC1487320ohL) {
        this.LIZ = interfaceC1487320ohL;
        this.LIZIZ = interfaceC20901816k1;
    }

    public final void LIZ(InterfaceC1641590siA interfaceC1641590siA, C0QCL kmpWidget) {
        Observable observableI91;
        Disposable disposableSubscribe;
        Intrinsics.checkNotNullParameter(kmpWidget, "kmpWidget");
        this.LIZLLL = interfaceC1641590siA;
        this.LJ = kmpWidget;
        if (interfaceC1641590siA != null && (observableI91 = interfaceC1641590siA.i91(C2482809hP.LIZ(C2482709hO.LJFF), false, null)) != null && (disposableSubscribe = observableI91.subscribe(new AConsumerS130S0100000_43((Function1) new MultiLinkConfigManager$attach$1(this), 49))) != null) {
            DisposableKt.bind(disposableSubscribe, this.LIZJ);
        }
    }

    public final void LIZIZ(MultiLinkConfig multiLinkConfig, boolean z, boolean z2) {
        InterfaceC20981816wv interfaceC20981816wvLLZ;
        long jLIZJ;
        long jLIZ;
        Disposable disposableSubscribe;
        C17G4 roomContext;
        IRoomBase iRoomBaseSF0;
        C20903816kL c20903816kLN;
        long jCurrentTimeMillis = System.currentTimeMillis();
        InterfaceC20901816k1 interfaceC20901816k1 = this.LIZIZ;
        if (interfaceC20901816k1 != null && (interfaceC20981816wvLLZ = interfaceC20901816k1.LLZ()) != null) {
            InterfaceC20901816k1 interfaceC20901816k12 = this.LIZIZ;
            if (interfaceC20901816k12 != null && (c20903816kLN = interfaceC20901816k12.N()) != null) {
                jLIZJ = c20903816kLN.LIZJ();
            } else {
                jLIZJ = 0;
            }
            InterfaceC1487320ohL interfaceC1487320ohL = this.LIZ;
            if (interfaceC1487320ohL != null && (roomContext = interfaceC1487320ohL.getRoomContext()) != null && (iRoomBaseSF0 = roomContext.sF0()) != null) {
                jLIZ = C20880316gY.LIZ(iRoomBaseSF0);
            } else {
                jLIZ = 0;
            }
            Intrinsics.checkNotNullParameter(multiLinkConfig, "<this>");
            Observable<ExtraResponse<Object, Extra>> observableUpdateLinkMicConfig = interfaceC20981816wvLLZ.updateLinkMicConfig(jLIZJ, jLIZ, String.valueOf(multiLinkConfig.ordinal()), z2, z);
            if (observableUpdateLinkMicConfig != null) {
                Scheduler schedulerIo = Schedulers.io();
                Intrinsics.checkNotNullExpressionValue(schedulerIo, "io()");
                Observable<ExtraResponse<Object, Extra>> observableSubscribeOn = observableUpdateLinkMicConfig.subscribeOn(schedulerIo);
                if (observableSubscribeOn != null) {
                    Scheduler schedulerMainThread = AndroidSchedulers.mainThread();
                    Intrinsics.checkNotNullExpressionValue(schedulerMainThread, "mainThread()");
                    Observable<ExtraResponse<Object, Extra>> observableObserveOn = observableSubscribeOn.observeOn(schedulerMainThread);
                    if (observableObserveOn != null && (disposableSubscribe = observableObserveOn.subscribe(new AConsumerS130S0100000_43((Object) new AObjectS0S0220100_43(this, multiLinkConfig, z, z2, jCurrentTimeMillis, 0), 50), new AConsumerS130S0100000_43((Object) new AObjectS0S0220100_43(this, multiLinkConfig, z, z2, jCurrentTimeMillis, 1), 51))) != null) {
                        DisposableKt.bind(disposableSubscribe, this.LIZJ);
                    }
                }
            }
        }
    }
}
