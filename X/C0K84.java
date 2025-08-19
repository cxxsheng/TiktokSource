package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.search.ecommerce.api.IECSearchGrowMarketingService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0K84, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0K84 extends C0K80 implements StatefulMethod {
    @Override // com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod
    public final void release() {
    }

    @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
    public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
        C0K82 params = (C0K82) xBaseParamModel;
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        try {
            IECSearchGrowMarketingService.LIZ.getClass();
            IECSearchGrowMarketingService iECSearchGrowMarketingService = (IECSearchGrowMarketingService) ServiceManagerExt.getOrNull(IECSearchGrowMarketingService.class);
            if (iECSearchGrowMarketingService != null) {
                iECSearchGrowMarketingService.LIZ(params.getSceneType());
            }
            C0K81 c0k81 = (C0K81) XBridgeKTXKt.createXModel(C0K81.class);
            c0k81.setCode(1);
            callback.onSuccess(c0k81, "success");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.com.br.ecu6", "h", "java/lang/Exception", ProfileManager.VERSION);
            String message = e.getMessage();
            if (message == null) {
                message = "";
            }
            CompletionBlock.DefaultImpls.onFailure$default(callback, 0, message, null, 4, null);
        }
    }
}
