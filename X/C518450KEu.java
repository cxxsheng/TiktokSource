package X;

import com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.service.JSEventDelegate;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0KEu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C518450KEu extends AbstractC518430KEs implements StatefulMethod {
    public IBDXBridgeContext d;

    @Override // com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod
    public final void release() {
        String containerID;
        IBDXBridgeContext iBDXBridgeContext = this.d;
        if (iBDXBridgeContext != null && (containerID = iBDXBridgeContext.getContainerID()) != null && containerID.length() != 0) {
            C518470KEw.LIZ(containerID, null, null);
        }
    }

    @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
    public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
        InterfaceC518440KEt params = (InterfaceC518440KEt) xBaseParamModel;
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        JSEventDelegate jsEventDelegate = bridgeContext.getJsEventDelegate();
        this.d = bridgeContext;
        String containerID = params.getContainerID();
        if (containerID == null) {
            containerID = bridgeContext.getContainerID();
        }
        if (containerID.length() == 0) {
            CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "ContainerID not provided in host", null, 4, null);
        } else {
            C518470KEw.LIZ(containerID, params.getSocketTaskID(), new C518460KEv(callback, this, jsEventDelegate, params));
        }
    }
}
