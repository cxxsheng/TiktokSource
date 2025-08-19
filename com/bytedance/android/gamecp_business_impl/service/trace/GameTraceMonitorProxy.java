package com.bytedance.android.gamecp_business_impl.service.trace;

import com.bytedance.android.gamecp.host_api.service.ILiveGameTraceMonitor;
import com.ss.android.ugc.aweme.live.gamecp.ILiveGameTraceProxyService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class GameTraceMonitorProxy implements ILiveGameTraceMonitor {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(2));

    @Override // com.bytedance.android.gamecp.host_api.service.ILiveGameTraceMonitor
    public final void reportTraceEvent(String business_type, String event_type, String step, String str, String str2, String str3, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
        Intrinsics.checkNotNullParameter(business_type, "business_type");
        Intrinsics.checkNotNullParameter(event_type, "event_type");
        Intrinsics.checkNotNullParameter(step, "step");
        ILiveGameTraceProxyService iLiveGameTraceProxyService = (ILiveGameTraceProxyService) this.LIZ.getValue();
        if (iLiveGameTraceProxyService != null) {
            iLiveGameTraceProxyService.reportTraceEvent(business_type, event_type, step, str, str2, str3, jSONObject, jSONObject2, jSONObject3);
        }
    }
}
