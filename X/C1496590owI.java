package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.bytedance.sdk.xbridge.cn.runtime.depend.IHostOpenDepend;
import com.bytedance.sdk.xbridge.cn.runtime.depend.XBaseRuntime;
import com.bytedance.sdk.xbridge.cn.utils.XBridgeInjectLogger;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* renamed from: X.0owI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1496590owI extends AbstractC1496550owE {
    public final String d = "x.scanCode";

    @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
    public final void handle(final IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, final CompletionBlock callback) {
        Object obj;
        InterfaceC1496580owH params = (InterfaceC1496580owH) xBaseParamModel;
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        boolean cameraOnly = params.getCameraOnly();
        Boolean autoJump = params.getAutoJump();
        String str = this.d;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cameraOnly:");
        sb.append(Boolean.valueOf(cameraOnly));
        sb.append("|autoJump:");
        if (autoJump == null) {
            obj = "null";
        } else {
            obj = autoJump;
        }
        sb.append(obj);
        XBridgeInjectLogger.i(str, StringBuilderCache.release(sb), "BridgeParam", bridgeContext.getContainerID());
        XBaseRuntime.INSTANCE.getClass();
        IHostOpenDepend iHostOpenDepend = XBaseRuntime.LJ;
        if (iHostOpenDepend != null) {
            iHostOpenDepend.scanCode(bridgeContext, cameraOnly, autoJump, new IHostOpenDepend.IScanResultCallback() { // from class: X.0owJ
                @Override // com.bytedance.sdk.xbridge.cn.runtime.depend.IHostOpenDepend.IScanResultCallback
                public final void onFailure(String msg) {
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    XBridgeInjectLogger.i(this.d, "success:false", "BridgeResult", bridgeContext.getContainerID());
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, msg, null, 4, null);
                }

                @Override // com.bytedance.sdk.xbridge.cn.runtime.depend.IHostOpenDepend.IScanResultCallback
                public final void onSuccess(String result) {
                    Intrinsics.checkNotNullParameter(result, "result");
                    CompletionBlock<InterfaceC1496560owF> completionBlock = callback;
                    XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(InterfaceC1496560owF.class));
                    C1496590owI c1496590owI = this;
                    IBDXBridgeContext iBDXBridgeContext = bridgeContext;
                    InterfaceC1496560owF interfaceC1496560owF = (InterfaceC1496560owF) xBaseModelCreateXModel;
                    String str2 = c1496590owI.d;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("success:true|result:");
                    sb2.append(result);
                    XBridgeInjectLogger.i(str2, StringBuilderCache.release(sb2), "BridgeResult", iBDXBridgeContext.getContainerID());
                    if (result.length() == 0) {
                        result = "";
                    }
                    interfaceC1496560owF.setResult(result);
                    CompletionBlock.DefaultImpls.onSuccess$default(completionBlock, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
                }
            });
            if (Unit.INSTANCE != null) {
                return;
            }
        }
        CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "openDepend not implemented in host", null, 4, null);
    }
}
