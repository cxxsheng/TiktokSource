package com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.watchlater;

import X.C0AR0;
import X.C1637570sbg;
import X.C1713006gX;
import X.C266820AQz;
import X.C945080aal;
import Y.AConsumerS93S0100000_5;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.livesdk.dislike.preload.loader.watchlater.LongPanelControlApi;
import com.bytedance.android.livesdk.dislike.preload.loader.watchlater.LongPanelResponse;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS889S0100000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class LiveWatchLaterRequestUtilsKt {
    public static final void LIZ(C0AR0 params) {
        Observable<AddWatchLaterResponse> observableAddWatchLater;
        Observable<AddWatchLaterResponse> observableTimeout;
        Disposable disposableSubscribe;
        Intrinsics.checkNotNullParameter(params, "params");
        C1713006gX.LIZLLL().getClass();
        LiveWatchLaterApi liveWatchLaterApi = (LiveWatchLaterApi) LiveClient.get().getService(LiveWatchLaterApi.class);
        if (liveWatchLaterApi != null && (observableAddWatchLater = liveWatchLaterApi.addWatchLater(params.LIZ, params.LIZIZ)) != null && (observableTimeout = observableAddWatchLater.timeout(5L, TimeUnit.SECONDS)) != null) {
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            Observable<R> observableCompose = observableTimeout.compose(new C945080aal());
            if (observableCompose != 0 && (disposableSubscribe = observableCompose.subscribe(new AConsumerS93S0100000_5((Function1) new ALambdaS889S0100000_5(params, 103), 20), new AConsumerS93S0100000_5((Function1) new ALambdaS889S0100000_5(params, 104), 20))) != null) {
                RxUtilKt.LIZIZ(disposableSubscribe, params.LIZLLL);
            }
        }
    }

    public static final void LIZIZ(C0AR0 params) {
        Observable<CancelWatchLaterResponse> observableCancelWatchLater;
        Observable<CancelWatchLaterResponse> observableTimeout;
        Disposable disposableSubscribe;
        Intrinsics.checkNotNullParameter(params, "params");
        C1713006gX.LIZLLL().getClass();
        LiveWatchLaterApi liveWatchLaterApi = (LiveWatchLaterApi) LiveClient.get().getService(LiveWatchLaterApi.class);
        if (liveWatchLaterApi != null && (observableCancelWatchLater = liveWatchLaterApi.cancelWatchLater(params.LIZ, params.LIZIZ)) != null && (observableTimeout = observableCancelWatchLater.timeout(5L, TimeUnit.SECONDS)) != null) {
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            Observable<R> observableCompose = observableTimeout.compose(new C945080aal());
            if (observableCompose != 0 && (disposableSubscribe = observableCompose.subscribe(new AConsumerS93S0100000_5((Function1) new ALambdaS889S0100000_5(params, 105), 20), new AConsumerS93S0100000_5((Function1) new ALambdaS889S0100000_5(params, 106), 20))) != null) {
                RxUtilKt.LIZIZ(disposableSubscribe, params.LIZLLL);
            }
        }
    }

    public static final void LIZJ(C266820AQz params) {
        Observable<LongPanelResponse> observableRequestLongPanelData;
        Observable<LongPanelResponse> observableTimeout;
        Disposable disposableSubscribe;
        Intrinsics.checkNotNullParameter(params, "params");
        C1713006gX.LIZLLL().getClass();
        LongPanelControlApi longPanelControlApi = (LongPanelControlApi) LiveClient.get().getService(LongPanelControlApi.class);
        if (longPanelControlApi != null && (observableRequestLongPanelData = longPanelControlApi.requestLongPanelData(params.LIZ)) != null && (observableTimeout = observableRequestLongPanelData.timeout(5L, TimeUnit.SECONDS)) != null) {
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            Observable<R> observableCompose = observableTimeout.compose(new C945080aal());
            if (observableCompose != 0 && (disposableSubscribe = observableCompose.subscribe(new AConsumerS93S0100000_5((Function1) new ALambdaS889S0100000_5(params, 107), 20), new AConsumerS93S0100000_5((Function1) new ALambdaS889S0100000_5(params, 108), 20))) != null) {
                RxUtilKt.LIZIZ(disposableSubscribe, params.LIZJ);
            }
        }
    }
}
