package com.bytedance.android.live.room.discovery.stable;

import X.C04YG;
import X.C1454490nqO;
import X.InterfaceC1162204Zt;
import com.bytedance.android.live.broadcast.api.stable.AbsAnchorFactor;
import com.bytedance.android.live.broadcast.api.stable.AnchorStrategy;
import com.bytedance.android.live.broadcast.api.stable.AnchorStrategyConfig;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.ies.sdk.widgets.DataCenter;
import io.reactivex.Observable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS346S0300000_30;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class AnchorStableModeConfig {
    public static final /* synthetic */ int LIZ = 0;

    public static AnchorStrategyConfig LIZ(DataCenter dataCenter, Function1 onLevelChange) {
        Observable<Boolean> observableOnValueChanged;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtVn1;
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(onLevelChange, "onLevelChange");
        AnchorStrategyConfig anchorStrategyConfig = new AnchorStrategyConfig(AnchorStrategy.StableMode);
        anchorStrategyConfig.LIZLLL = new ALambdaS886S0100000_2(dataCenter, 55);
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, dataCenter, 0L, 2);
        if (roomContextLIZLLL != null && (interfaceC1162204ZtVn1 = roomContextLIZLLL.vn1()) != null) {
            observableOnValueChanged = interfaceC1162204ZtVn1.onValueChanged();
        } else {
            observableOnValueChanged = null;
        }
        anchorStrategyConfig.LJ = observableOnValueChanged;
        anchorStrategyConfig.LJFF = new ALambdaS346S0300000_30(anchorStrategyConfig, (AnchorStrategyConfig) dataCenter, (DataCenter) onLevelChange, (Function1<? super Integer, Unit>) 1);
        anchorStrategyConfig.LIZIZ = C1454490nqO.LIZ.getValue().getTempNetInterval();
        anchorStrategyConfig.LJI.add(new AbsAnchorFactor[]{new AnchorStreamFPSLevelFactor(dataCenter)}[0]);
        return anchorStrategyConfig;
    }
}
