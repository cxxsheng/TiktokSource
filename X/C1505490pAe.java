package X;

import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.base.runtime.depend.IHostContextDepend;
import com.bytedance.ies.xbridge.base.runtime.depend.XBaseRuntime;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* renamed from: X.0pAe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1505490pAe extends AbstractC1505510pAg {
    @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
    public final void handle(XBaseParamModel params, CompletionBlock callback, XBridgePlatformType type) {
        XBaseRuntime instance;
        IHostContextDepend iHostContextDepend;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(type, "type");
        XBaseRuntime xBaseRuntime = (XBaseRuntime) provideContext(XBaseRuntime.class);
        if ((xBaseRuntime == null || (iHostContextDepend = xBaseRuntime.LJ) == null) && ((instance = XBaseRuntime.Companion.getINSTANCE()) == null || (iHostContextDepend = instance.LJ) == null)) {
            CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "hostContextDepend not implemented", null, 4, null);
            return;
        }
        if (iHostContextDepend.isDebuggable()) {
            XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(InterfaceC1505500pAf.class));
            InterfaceC1505500pAf interfaceC1505500pAf = (InterfaceC1505500pAf) xBaseModelCreateXModel;
            interfaceC1505500pAf.setUseBOE(Boolean.valueOf(iHostContextDepend.isBoeEnable()));
            interfaceC1505500pAf.setUsePPE(Boolean.valueOf(iHostContextDepend.isPPEEnable()));
            interfaceC1505500pAf.setBoeChannel(iHostContextDepend.getBoeChannel());
            interfaceC1505500pAf.setPpeChannel(iHostContextDepend.getPPEChannel());
            CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
            return;
        }
        CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "x.getDebugInfo is not allowed in non-debuggable env", null, 4, null);
    }
}
