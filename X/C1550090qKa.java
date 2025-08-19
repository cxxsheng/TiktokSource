package X;

import Y.ACallableS125S0200000_31;
import bolts.Task;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.runtime.depend.IHostLogDepend;
import com.ss.android.common.applog.NetUtil;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qKa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public class C1550090qKa implements IHostLogDepend {
    @Override // com.bytedance.sdk.xbridge.cn.runtime.depend.IHostLogDepend
    public final Unit reportJSBFetchError(IBDXBridgeContext iBDXBridgeContext, Map<String, ? extends Object> params) {
        Intrinsics.checkNotNullParameter(params, "params");
        return null;
    }

    @Override // com.bytedance.sdk.xbridge.cn.runtime.depend.IHostLogDepend
    public final void putCommonParams(Map<String, String> params, boolean z) {
        Intrinsics.checkNotNullParameter(params, "params");
        NetUtil.putCommonParams(params, z);
    }

    @Override // com.bytedance.sdk.xbridge.cn.runtime.depend.IHostLogDepend
    public final void onEventV3Map(String eventName, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        TrackerAttributionWrapper.mobClickHelperOnEventV3(eventName, map, "com.ss.android.ugc.aweme.xbridge.depend.runtime.BDXHostLogDependImpl", "com.ss.android.ugc.aweme.xbridge.depend.runtime.BDXHostLogDependImpl", "onEventV3Map", "(Ljava/lang/String;Ljava/util/Map;)V", "0");
    }

    @Override // com.bytedance.sdk.xbridge.cn.runtime.depend.IHostLogDepend
    public final Unit reportJSBError(IBDXBridgeContext iBDXBridgeContext, Map<String, ? extends Object> params) {
        Intrinsics.checkNotNullParameter(params, "params");
        Task.callInBackground(new ACallableS125S0200000_31(iBDXBridgeContext, params, 20));
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0120 A[Catch: Exception -> 0x0126, TRY_LEAVE, TryCatch #0 {Exception -> 0x0126, blocks: (B:18:0x0064, B:20:0x0076, B:21:0x007b, B:24:0x0088, B:26:0x0096, B:27:0x009d, B:28:0x00bc, B:30:0x00c5, B:33:0x00d0, B:35:0x0103, B:37:0x0109, B:39:0x010d, B:40:0x011c, B:41:0x0120), top: B:46:0x0064 }] */
    @Override // com.bytedance.sdk.xbridge.cn.runtime.depend.IHostLogDepend
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void handleReportADLog(com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext r16, java.lang.String r17, com.bytedance.sdk.xbridge.cn.runtime.model.XReportADLogParams r18, com.bytedance.sdk.xbridge.cn.runtime.depend.IReportADLogResultCallback r19) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 323
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1550090qKa.handleReportADLog(com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext, java.lang.String, com.bytedance.sdk.xbridge.cn.runtime.model.XReportADLogParams, com.bytedance.sdk.xbridge.cn.runtime.depend.IReportADLogResultCallback):void");
    }
}
