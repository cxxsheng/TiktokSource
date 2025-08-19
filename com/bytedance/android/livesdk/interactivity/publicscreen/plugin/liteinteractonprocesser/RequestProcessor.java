package com.bytedance.android.livesdk.interactivity.publicscreen.plugin.liteinteractonprocesser;

import X.AbstractC19783912Ly;
import X.AbstractC269400AaN;
import X.C2494609jJ;
import X.C269410AaO;
import Y.AConsumerS93S0100000_5;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.livesdk.interactivity.publicscreen.plugin.liteinteractonprocesser.api.LiteInteractionApi;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.DataCenter;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS354S0000000_2;
import kotlin.jvm.internal.AFLambdaS357S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class RequestProcessor extends AbstractC269400AaN {
    public final DataCenter LIZIZ;

    @Override // X.AbstractC269400AaN
    public final String LIZ() {
        return "RequestProcessor";
    }

    @Override // X.AbstractC269400AaN
    public final boolean LIZIZ(long j) {
        return j == 2;
    }

    public RequestProcessor(DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.LIZIZ = dataCenter;
    }

    @Override // X.AbstractC269400AaN
    public final void LIZJ(C269410AaO event, C2494609jJ actions, CompositeDisposable cd) {
        Observable<AbstractC19783912Ly> observableSubscribeOn;
        Observable<AbstractC19783912Ly> observableObserveOn;
        Disposable disposableSubscribe;
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(actions, "actions");
        Intrinsics.checkNotNullParameter(cd, "cd");
        Room room = DataCenterExtensionsKt.room(this.LIZIZ);
        LiteInteractionApi liteInteractionApi = (LiteInteractionApi) LiveClient.get().getService(LiteInteractionApi.class);
        if (liteInteractionApi != null) {
            long roomId = room.getRoomId();
            String anchorId = room.getAnchorId();
            Intrinsics.checkNotNullExpressionValue(anchorId, "getAnchorId(...)");
            Observable<AbstractC19783912Ly> observableQueryLiteInteraction = liteInteractionApi.queryLiteInteraction(roomId, anchorId, actions.d);
            if (observableQueryLiteInteraction != null && (observableSubscribeOn = observableQueryLiteInteraction.subscribeOn(Schedulers.io())) != null && (observableObserveOn = observableSubscribeOn.observeOn(AndroidSchedulers.mainThread())) != null && (disposableSubscribe = observableObserveOn.subscribe(new AConsumerS93S0100000_5((Function1) AFLambdaS357S0000000_5.get$arr$(62), 24), new AConsumerS93S0100000_5((Function1) AFLambdaS354S0000000_2.get$arr$(70), 24))) != null) {
                RxUtilKt.LIZIZ(disposableSubscribe, cd);
            }
        }
    }
}
