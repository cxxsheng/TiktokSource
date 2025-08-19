package X;

import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.bytedance.sdk.xbridge.cn.runtime.depend.IHostLogDepend;
import com.bytedance.sdk.xbridge.cn.runtime.depend.IReportADLogResultCallback;
import com.bytedance.sdk.xbridge.cn.runtime.depend.XBaseRuntime;
import com.bytedance.sdk.xbridge.cn.runtime.model.XReportADLogParams;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* renamed from: X.0ovz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1496400ovz extends AbstractC1496210ovg {
    @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod, com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod
    public final boolean canRunInBackground() {
        return true;
    }

    @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
    public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, final CompletionBlock callback) {
        String tag;
        InterfaceC1496390ovy params = (InterfaceC1496390ovy) xBaseParamModel;
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        String label = params.getLabel();
        if (label != null && label.length() != 0 && (tag = params.getTag()) != null && tag.length() != 0) {
            XReportADLogParams xReportADLogParams = new XReportADLogParams(params.getLabel(), params.getTag(), params.getRefer(), params.getGroupID(), params.getCreativeID(), params.getLogExtra(), params.getExtraParams());
            XBaseRuntime xBaseRuntime = XBaseRuntime.INSTANCE;
            xBaseRuntime.getClass();
            IHostLogDepend hostLogDepend = XBaseRuntime.LJIL;
            if (hostLogDepend != null || (hostLogDepend = xBaseRuntime.getHostLogDepend()) != null) {
                hostLogDepend.handleReportADLog(bridgeContext, this.a, xReportADLogParams, new IReportADLogResultCallback() { // from class: X.0ovj
                    @Override // com.bytedance.sdk.xbridge.cn.runtime.depend.IReportADLogResultCallback
                    public final void onSuccess(String msg) {
                        Intrinsics.checkNotNullParameter(msg, "msg");
                        CompletionBlock<InterfaceC1496230ovi> completionBlock = callback;
                        XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(InterfaceC1496230ovi.class));
                        InterfaceC1496230ovi interfaceC1496230ovi = (InterfaceC1496230ovi) xBaseModelCreateXModel;
                        interfaceC1496230ovi.setCode(1);
                        interfaceC1496230ovi.setMsg(msg);
                        CompletionBlock.DefaultImpls.onSuccess$default(completionBlock, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
                    }

                    @Override // com.bytedance.sdk.xbridge.cn.runtime.depend.IReportADLogResultCallback
                    public final void onFailure(int i, String msg) {
                        Intrinsics.checkNotNullParameter(msg, "msg");
                        CompletionBlock.DefaultImpls.onFailure$default(callback, i, msg, null, 4, null);
                    }
                });
                return;
            }
            return;
        }
        CompletionBlock.DefaultImpls.onFailure$default(callback, -3, null, null, 6, null);
    }
}
