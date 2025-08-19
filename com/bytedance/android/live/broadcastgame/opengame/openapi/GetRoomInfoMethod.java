package com.bytedance.android.live.broadcastgame.opengame.openapi;

import X.C1431050nEa;
import X.C1458540nwv;
import Y.AConsumerS117S0100000_30;
import com.bytedance.android.live.broadcastgame.opengame.network.LiveOpenGameClient;
import com.bytedance.android.live.broadcastgame.opengame.network.OpenGameApi;
import com.bytedance.android.live.broadcastgame.opengame.runtime.PluginContext;
import com.bytedance.ies.web.jsbridge2.CallContext;
import io.reactivex.disposables.Disposable;
import java.util.Queue;
import kotlin.Lazy;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class GetRoomInfoMethod extends BaseOpenMethod<Object> {
    public final String h;
    public final long i;

    @Override // com.bytedance.android.live.broadcastgame.opengame.openapi.BaseOpenMethod
    public final String getMethodName() {
        return "getRoomInfo";
    }

    @Override // com.bytedance.android.live.broadcastgame.opengame.openapi.BaseOpenMethod
    public final void LJIIIZ(Object params, CallContext context) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        Lazy<LiveOpenGameClient> lazy = LiveOpenGameClient.LIZLLL;
        Disposable disposableSubscribe = ((OpenGameApi) C1458540nwv.LIZ().LIZ(OpenGameApi.class)).getRoomInfo(this.h, this.i).compose(new C1431050nEa(this.b, "/webcast/openapi/room/info/")).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 565), 257), new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 566), 257));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        LJIIIIZZ(disposableSubscribe);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GetRoomInfoMethod(PluginContext pluginContext, String appId, long j, Queue<Long> queue) {
        super(pluginContext, queue);
        Intrinsics.checkNotNullParameter(pluginContext, "pluginContext");
        Intrinsics.checkNotNullParameter(appId, "appId");
        this.h = appId;
        this.i = j;
    }
}
