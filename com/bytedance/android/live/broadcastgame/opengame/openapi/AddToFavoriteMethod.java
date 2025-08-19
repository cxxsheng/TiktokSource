package com.bytedance.android.live.broadcastgame.opengame.openapi;

import X.C1431060nEb;
import X.C1458540nwv;
import Y.AConsumerS117S0100000_30;
import com.bytedance.android.live.broadcastgame.opengame.network.AudienceGameNetApi;
import com.bytedance.android.live.broadcastgame.opengame.network.LiveOpenGameClient;
import com.bytedance.android.live.broadcastgame.opengame.runtime.PluginContext;
import com.bytedance.ies.web.jsbridge2.CallContext;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.Queue;
import kotlin.Lazy;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class AddToFavoriteMethod extends BaseOpenMethod<Object> {
    public final String h;

    @Override // com.bytedance.android.live.broadcastgame.opengame.openapi.BaseOpenMethod
    public final String getMethodName() {
        return "addToFavorites";
    }

    @Override // com.bytedance.android.live.broadcastgame.opengame.openapi.BaseOpenMethod
    public final void LJIIIZ(Object params, CallContext context) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        Lazy<LiveOpenGameClient> lazy = LiveOpenGameClient.LIZLLL;
        Disposable disposableSubscribe = ((AudienceGameNetApi) C1458540nwv.LIZ().LIZ(AudienceGameNetApi.class)).addToFavorite(this.h).compose(new C1431060nEb(this.b, "/webcast/openapi/user/collect_app/", null)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 546), 250), new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 547), 250));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        LJIIIIZZ(disposableSubscribe);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AddToFavoriteMethod(PluginContext pluginContext, String appId, Queue<Long> queue) {
        super(pluginContext, queue);
        Intrinsics.checkNotNullParameter(pluginContext, "pluginContext");
        Intrinsics.checkNotNullParameter(appId, "appId");
        this.h = appId;
    }
}
