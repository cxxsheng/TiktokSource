package X;

import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.base.runtime.depend.IHostOpenDepend;
import com.bytedance.ies.xbridge.base.runtime.depend.XBaseRuntime;
import com.bytedance.ies.xbridge.model.context.XContextProviderFactory;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* renamed from: X.0otg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1494970otg extends AbstractC1494930otc {
    @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
    public final void handle(XBaseParamModel xBaseParamModel, final CompletionBlock callback, XBridgePlatformType type) {
        XBaseRuntime instance;
        IHostOpenDepend iHostOpenDepend;
        boolean zBooleanValue;
        XBaseRuntime xBaseRuntime;
        InterfaceC1494940otd params = (InterfaceC1494940otd) xBaseParamModel;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(type, "type");
        Boolean cameraOnly = params.getCameraOnly();
        XContextProviderFactory contextProviderFactory = getContextProviderFactory();
        if ((contextProviderFactory != null && (xBaseRuntime = (XBaseRuntime) contextProviderFactory.provideInstance(XBaseRuntime.class)) != null && (iHostOpenDepend = xBaseRuntime.LIZLLL) != null) || ((instance = XBaseRuntime.Companion.getINSTANCE()) != null && (iHostOpenDepend = instance.LIZLLL) != null)) {
            XContextProviderFactory contextProviderFactory2 = getContextProviderFactory();
            if (cameraOnly != null) {
                zBooleanValue = cameraOnly.booleanValue();
            } else {
                zBooleanValue = false;
            }
            iHostOpenDepend.scanCode(contextProviderFactory2, zBooleanValue, new InterfaceC1499570p16() { // from class: X.0otf
                @Override // X.InterfaceC1499570p16
                public final void onFailure() {
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "Context cannot be null", null, 4, null);
                }

                @Override // X.InterfaceC1499570p16
                public final void onSuccess(String result) {
                    Intrinsics.checkNotNullParameter(result, "result");
                    CompletionBlock<InterfaceC1494950ote> completionBlock = callback;
                    XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(InterfaceC1494950ote.class));
                    InterfaceC1494950ote interfaceC1494950ote = (InterfaceC1494950ote) xBaseModelCreateXModel;
                    if (result.length() == 0) {
                        result = "";
                    }
                    interfaceC1494950ote.setResult(result);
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
