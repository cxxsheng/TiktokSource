package X;

import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.029W, reason: invalid class name */
/* loaded from: classes.dex */
public final class C029W extends C029X {
    public static void LIZ(CompletionBlock completionBlock, String str) {
        XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((Class<XBaseModel>) C029Z.class);
        ((C029Z) xBaseModelCreateXModel).setCacheData(str);
        CompletionBlock.DefaultImpls.onSuccess$default(completionBlock, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
    }

    @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
    public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
        C029Y params = (C029Y) xBaseParamModel;
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Number action = params.getAction();
        InterfaceC5831029a interfaceC5831029aLLIILII = C2401111IsM.LIZIZ.LLIILII();
        if (Intrinsics.areEqual((Object) action, (Object) 1)) {
            String cacheData = params.getCacheData();
            if (cacheData != null && cacheData.length() != 0) {
                interfaceC5831029aLLIILII.LIZLLL(params.getSchema(), cacheData, params.getCheckParams(), new C029T(this, callback));
                return;
            } else {
                CompletionBlock.DefaultImpls.onFailure$default(callback, -100, "cacheData is null", null, 4, null);
                return;
            }
        }
        if (Intrinsics.areEqual((Object) action, (Object) 2)) {
            LIZ(callback, interfaceC5831029aLLIILII.LIZJ(params.getSchema()));
        } else {
            if (!Intrinsics.areEqual((Object) action, (Object) (-1))) {
                return;
            }
            interfaceC5831029aLLIILII.LJ(params.getSchema(), new C029U(this, callback));
        }
    }
}
