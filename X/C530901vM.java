package X;

import com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import defpackage.j;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01vM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C530901vM extends j implements StatefulMethod {
    @Override // com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod
    public final void release() {
    }

    @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
    public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel params, CompletionBlock callback) {
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        String strLIZ = C21689519nm.LIZ.LIZ();
        InterfaceC530801vL interfaceC530801vL = (InterfaceC530801vL) XBridgeKTXKt.createXModel(InterfaceC530801vL.class);
        interfaceC530801vL.setCode(1);
        interfaceC530801vL.setSessionId(strLIZ);
        callback.onSuccess(interfaceC530801vL, "success");
    }
}
