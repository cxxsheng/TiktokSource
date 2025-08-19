package com.bytedance.android.live.broadcastgame.opengame.openapi;

import X.C1431050nEa;
import X.C1458540nwv;
import X.C1474650oMu;
import Y.AConsumerS117S0100000_30;
import com.bytedance.android.live.broadcastgame.opengame.network.AnchorGameNetApi;
import com.bytedance.android.live.broadcastgame.opengame.network.LiveOpenGameClient;
import com.bytedance.android.live.broadcastgame.opengame.runtime.PluginContext;
import com.bytedance.ies.web.jsbridge2.CallContext;
import io.reactivex.disposables.Disposable;
import java.util.Queue;
import kotlin.Lazy;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class UnSubscribeSpecifiedContentCommentMethod extends BaseOpenMethod<Object> {
    public final C1474650oMu h;

    @Override // com.bytedance.android.live.broadcastgame.opengame.openapi.BaseOpenMethod
    public final String getMethodName() {
        return "unsubscribeAllSpecifiedContentComment";
    }

    @Override // com.bytedance.android.live.broadcastgame.opengame.openapi.BaseOpenMethod
    public final void LJIIIZ(Object params, CallContext context) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        Lazy<LiveOpenGameClient> lazy = LiveOpenGameClient.LIZLLL;
        AnchorGameNetApi anchorGameNetApi = (AnchorGameNetApi) C1458540nwv.LIZ().LIZ(AnchorGameNetApi.class);
        C1474650oMu c1474650oMu = this.h;
        Disposable disposableSubscribe = anchorGameNetApi.unSubscribeAllSpecifiedContentComment(c1474650oMu.LIZ, c1474650oMu.LIZIZ).compose(new C1431050nEa(this.b, "/webcast/openapi/comment/unsubscribe/keyword/")).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 595), 280), new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 596), 280));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        LJIIIIZZ(disposableSubscribe);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UnSubscribeSpecifiedContentCommentMethod(PluginContext pluginContext, C1474650oMu param, Queue<Long> queue) {
        super(pluginContext, queue);
        Intrinsics.checkNotNullParameter(pluginContext, "pluginContext");
        Intrinsics.checkNotNullParameter(param, "param");
        this.h = param;
    }
}
