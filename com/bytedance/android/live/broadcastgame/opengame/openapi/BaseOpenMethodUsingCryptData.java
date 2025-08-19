package com.bytedance.android.live.broadcastgame.opengame.openapi;

import X.C1458540nwv;
import X.C1465560o8F;
import Y.AConsumerS117S0100000_30;
import com.bytedance.android.live.broadcastgame.opengame.network.LiveOpenGameClient;
import com.bytedance.android.live.broadcastgame.opengame.network.OpenGameApi;
import com.bytedance.android.live.broadcastgame.opengame.runtime.BootInfoService;
import com.bytedance.android.live.broadcastgame.opengame.runtime.PluginContext;
import com.bytedance.android.live.broadcastgame.opengame.service.OpenPlatformMonitorService;
import com.bytedance.android.live.core.monitor.LiveTracingMonitor;
import com.bytedance.ies.web.jsbridge2.CallContext;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.Queue;
import kotlin.Lazy;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS253S0300000_30;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public abstract class BaseOpenMethodUsingCryptData<P> extends BaseOpenMethod<P> {
    public final String h;
    public final long i;

    @Override // com.bytedance.android.live.broadcastgame.opengame.openapi.BaseOpenMethod, com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(P params, CallContext context) {
        String str;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        OpenPlatformMonitorService openPlatformMonitorService = (OpenPlatformMonitorService) this.b.getService(OpenPlatformMonitorService.class);
        String method = getMethodName();
        openPlatformMonitorService.getClass();
        Intrinsics.checkNotNullParameter(method, "method");
        openPlatformMonitorService.LJIIL(method, "ttlive_open_platform_openapi_call", LiveTracingMonitor.EventType.BUSSINESS_API_CALL, 0, null, null).LIZLLL();
        if (LJIIJ(getMethodName())) {
            ((OpenPlatformMonitorService) this.b.getService(OpenPlatformMonitorService.class)).LJII(0, null, getMethodName(), null);
            if (this.f.length() == 0) {
                String url = context.getUrl();
                if (url == null) {
                    url = "";
                }
                this.f = url;
            }
            C1465560o8F c1465560o8FLIZJ = ((BootInfoService) this.b.getService(BootInfoService.class)).LIZJ();
            if (c1465560o8FLIZJ != null && (str = c1465560o8FLIZJ.LIZ) != null && str.length() != 0) {
                LJIIIZ(params, context);
                return;
            }
            Lazy<LiveOpenGameClient> lazy = LiveOpenGameClient.LIZLLL;
            Disposable disposableSubscribe = ((OpenGameApi) C1458540nwv.LIZ().LIZ(OpenGameApi.class)).getCrypt(this.h, this.i).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS253S0300000_30((BaseOpenMethodUsingCryptData) this, (BaseOpenMethodUsingCryptData<CallContext>) params, context, (CallContext) 20), 253), new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30((BaseOpenMethodUsingCryptData) this, 554), 253));
            Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
            LJIIIIZZ(disposableSubscribe);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseOpenMethodUsingCryptData(PluginContext pluginContext, String appId, long j, Queue<Long> queue) {
        super(pluginContext, queue);
        Intrinsics.checkNotNullParameter(pluginContext, "pluginContext");
        Intrinsics.checkNotNullParameter(appId, "appId");
        this.h = appId;
        this.i = j;
    }
}
