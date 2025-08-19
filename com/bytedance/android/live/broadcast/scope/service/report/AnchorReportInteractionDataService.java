package com.bytedance.android.live.broadcast.scope.service.report;

import X.C066Q;
import X.C066R;
import X.C066S;
import X.C07VH;
import X.C0BVS;
import X.C12M5;
import X.C1637570sbg;
import X.C916080Zpz;
import X.C945080aal;
import X.InterfaceC1449930nj2;
import X.InterfaceC15853062m;
import Y.AConsumerS117S0100000_30;
import com.bytedance.android.live.broadcast.api.AnchorInteractionData;
import com.bytedance.android.live.broadcast.api.scope.service.IAnchorInteractionReportApi;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ttm.player.MediaPlayer;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.HashSet;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS388S0000000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class AnchorReportInteractionDataService implements InterfaceC15853062m, C07VH {
    public final InterfaceC1449930nj2 a;
    public final HashSet<AnchorInteractionData> b;
    public final CompositeDisposable c;

    @Override // X.C07VH
    public final void onStart() {
        LIZIZ();
    }

    @Override // X.C07VH
    public final void onStop() {
        this.c.clear();
    }

    public final void LIZIZ() {
        Long lValueOf;
        Observable<C12M5<C0BVS>> observableReportRunAppNew;
        Disposable disposableSubscribe;
        Room room = this.a.getRoom();
        if (room != null && (lValueOf = Long.valueOf(room.getRoomId())) != null) {
            String strLIZIZ = C916080Zpz.LIZIZ(this.b);
            if (strLIZIZ == null) {
                strLIZIZ = "[]";
            }
            IAnchorInteractionReportApi iAnchorInteractionReportApi = (IAnchorInteractionReportApi) LiveClient.get().getService(IAnchorInteractionReportApi.class);
            if (iAnchorInteractionReportApi != null && (observableReportRunAppNew = iAnchorInteractionReportApi.reportRunAppNew(lValueOf.longValue(), strLIZIZ, System.currentTimeMillis())) != null) {
                C1637570sbg c1637570sbg = RxUtil.LIZ;
                Observable<R> observableCompose = observableReportRunAppNew.compose(new C945080aal());
                if (observableCompose != 0 && (disposableSubscribe = observableCompose.subscribe(new AConsumerS117S0100000_30((Function1) AFLambdaS388S0000000_30.get$arr$(63), MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO), new AConsumerS117S0100000_30((Function1) AFLambdaS388S0000000_30.get$arr$(64), MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO))) != null) {
                    RxUtilKt.LIZIZ(disposableSubscribe, this.c);
                    return;
                }
                return;
            }
            return;
        }
        ALogger.e("AnchorInterDataService", "room id id null.");
    }

    public AnchorReportInteractionDataService(InterfaceC1449930nj2 roomStatusService) {
        Intrinsics.checkNotNullParameter(roomStatusService, "roomStatusService");
        this.a = roomStatusService;
        this.b = new HashSet<>();
        this.c = new CompositeDisposable();
    }

    @Override // X.InterfaceC15853062m
    public final void LIZ(AnchorInteractionData interactionData, C066R operation) {
        Intrinsics.checkNotNullParameter(interactionData, "interactionData");
        Intrinsics.checkNotNullParameter(operation, "operation");
        if (Intrinsics.areEqual(operation, C066Q.LIZ)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("add ");
            sb.append(interactionData.getAppType());
            sb.append(' ');
            sb.append(interactionData.getAppId());
            ALogger.i("AnchorInterDataService", StringBuilderCache.release(sb));
            this.b.add(interactionData);
        } else if (Intrinsics.areEqual(operation, C066S.LIZ)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("remove ");
            sb2.append(interactionData.getAppType());
            sb2.append(' ');
            sb2.append(interactionData.getAppId());
            ALogger.i("AnchorInterDataService", StringBuilderCache.release(sb2));
            this.b.remove(interactionData);
        } else {
            throw new NoWhenBranchMatchedException();
        }
        LIZIZ();
    }
}
