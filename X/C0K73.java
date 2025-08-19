package X;

import com.bytedance.android.live.browser.jsbridge.newmethods.FetchV3Method;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService;
import defpackage.l;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0K73, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0K73 extends l implements StatefulMethod {
    public final String d = FetchV3Method.METHOD_GET;
    public final String e = "delete";
    public final String f = "delete_all";

    @Override // com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod
    public final void release() {
    }

    @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
    public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
        C0K71 params = (C0K71) xBaseParamModel;
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        try {
            EcommerceService.LIZ.getClass();
            EcommerceService ecommerceServiceLIZIZ = C895310Yxa.LIZIZ();
            if (ecommerceServiceLIZIZ != null) {
                ecommerceServiceLIZIZ.LJJJJ();
                C0K75 c0k75 = C0K75.LIZ;
                if (c0k75 != null) {
                    if (Intrinsics.areEqual(params.getSceneType(), this.e) && params.getTargetIndex() == null) {
                        CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "targetIndex cannot be null", null, 4, null);
                        return;
                    }
                    C0K70 c0k70 = (C0K70) XBridgeKTXKt.createXModel(C0K70.class);
                    String sceneType = params.getSceneType();
                    if (Intrinsics.areEqual(sceneType, this.d)) {
                        c0k70.setImagePathList(c0k75.LIZJ());
                    } else if (Intrinsics.areEqual(sceneType, this.e)) {
                        c0k75.LIZIZ(params.getTargetIndex());
                    } else if (Intrinsics.areEqual(sceneType, this.f)) {
                        c0k75.LIZ();
                    }
                    CompletionBlock.DefaultImpls.onSuccess$default(callback, c0k70, null, 2, null);
                    return;
                }
            }
            CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "EcomPhotoSearchHistoryService is null", null, 4, null);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.com.br.EcUpdateECPhotoSearchHistoryMethod", "h", "java/lang/Exception", ProfileManager.VERSION);
            String message = e.getMessage();
            if (message == null) {
                message = "";
            }
            CompletionBlock.DefaultImpls.onFailure$default(callback, 0, message, null, 4, null);
        }
    }
}
