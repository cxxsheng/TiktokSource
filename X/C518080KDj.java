package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService;
import defpackage.k;
import java.util.Collection;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0KDj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C518080KDj extends k implements StatefulMethod {
    @Override // com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod
    public final void release() {
    }

    @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
    public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
        InterfaceC518070KDi params = (InterfaceC518070KDi) xBaseParamModel;
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        try {
            EcommerceService.LIZ.getClass();
            EcommerceService ecommerceServiceLIZIZ = C895310Yxa.LIZIZ();
            if (ecommerceServiceLIZIZ != null) {
                ecommerceServiceLIZIZ.LJJZZIII();
                C1171150gTO c1171150gTO = C1171150gTO.LIZ;
                if (c1171150gTO != null) {
                    InterfaceC518050KDg interfaceC518050KDg = (InterfaceC518050KDg) XBridgeKTXKt.createXModel(InterfaceC518050KDg.class);
                    interfaceC518050KDg.setCode(1);
                    c1171150gTO.LIZIZ(params.getScene(), CollectionsKt___CollectionsKt.toMutableList((Collection) params.getReportTypeList()), CollectionsKt___CollectionsKt.toMutableList((Collection) params.getWords()));
                    callback.onSuccess(interfaceC518050KDg, "success");
                    return;
                }
            }
            CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "EcommerceService is null", null, 4, null);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.com.br.ecl19", "h", "java/lang/Exception", ProfileManager.VERSION);
            String message = e.getMessage();
            if (message == null) {
                message = "";
            }
            CompletionBlock.DefaultImpls.onFailure$default(callback, 0, message, null, 4, null);
        }
    }
}
