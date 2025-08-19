package X;

import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.base.runtime.depend.IHostLogDepend;
import com.bytedance.ies.xbridge.base.runtime.depend.IReportADLogResultCallback;
import com.bytedance.ies.xbridge.base.runtime.depend.XBaseRuntime;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.model.results.XDefaultResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* renamed from: X.0oup, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1495680oup extends AbstractC1495670ouo {
    @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
    public final void handle(XBaseParamModel xBaseParamModel, final CompletionBlock callback, XBridgePlatformType type) {
        String tag;
        XBaseRuntime instance;
        IHostLogDepend iHostLogDepend;
        InterfaceC1495690ouq params = (InterfaceC1495690ouq) xBaseParamModel;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(type, "type");
        String label = params.getLabel();
        if (label != null && label.length() != 0 && (tag = params.getTag()) != null && tag.length() != 0) {
            C1550110qKc c1550110qKc = new C1550110qKc(params.getLabel(), params.getTag(), params.getRefer(), params.getGroupID(), params.getCreativeID(), params.getLogExtra(), null, params.getExtraParams(), 64);
            XBaseRuntime xBaseRuntime = (XBaseRuntime) provideContext(XBaseRuntime.class);
            if ((xBaseRuntime != null && (iHostLogDepend = xBaseRuntime.LIZIZ) != null) || ((instance = XBaseRuntime.Companion.getINSTANCE()) != null && (iHostLogDepend = instance.LIZIZ) != null)) {
                iHostLogDepend.handleReportADLog(getContextProviderFactory(), this.a, c1550110qKc, new IReportADLogResultCallback() { // from class: X.0oul
                    @Override // com.bytedance.ies.xbridge.base.runtime.depend.IReportADLogResultCallback
                    public final void onFailure(int i, String msg) {
                        Intrinsics.checkNotNullParameter(msg, "msg");
                        CompletionBlock.DefaultImpls.onFailure$default(callback, i, msg, null, 4, null);
                    }

                    @Override // com.bytedance.ies.xbridge.base.runtime.depend.IReportADLogResultCallback
                    public final void onSuccess(XDefaultResultModel result, String msg) {
                        Intrinsics.checkNotNullParameter(result, "result");
                        Intrinsics.checkNotNullParameter(msg, "msg");
                        CompletionBlock<InterfaceC1495650oum> completionBlock = callback;
                        XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(InterfaceC1495650oum.class));
                        InterfaceC1495650oum interfaceC1495650oum = (InterfaceC1495650oum) xBaseModelCreateXModel;
                        interfaceC1495650oum.setCode(1);
                        interfaceC1495650oum.setMsg(msg);
                        CompletionBlock.DefaultImpls.onSuccess$default(completionBlock, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
                    }
                }, type);
                return;
            }
            return;
        }
        CompletionBlock.DefaultImpls.onFailure$default(callback, -3, null, null, 6, null);
    }
}
