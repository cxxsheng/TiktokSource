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
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* renamed from: X.0p1z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1500120p1z extends AbstractC1500100p1x {
    @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
    public final void handle(XBaseParamModel xBaseParamModel, final CompletionBlock callback, XBridgePlatformType type) {
        XBaseRuntime instance;
        IHostOpenDepend iHostOpenDepend;
        XBaseRuntime xBaseRuntime;
        InterfaceC1500130p20 params = (InterfaceC1500130p20) xBaseParamModel;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(type, "type");
        String channel = params.getChannel();
        String accessKey = params.getAccessKey();
        boolean enableDownloadAutoRetry = params.getEnableDownloadAutoRetry();
        XContextProviderFactory contextProviderFactory = getContextProviderFactory();
        if (((contextProviderFactory == null || (xBaseRuntime = (XBaseRuntime) contextProviderFactory.provideInstance(XBaseRuntime.class)) == null || (iHostOpenDepend = xBaseRuntime.LIZLLL) == null) && ((instance = XBaseRuntime.Companion.getINSTANCE()) == null || (iHostOpenDepend = instance.LIZLLL) == null)) || iHostOpenDepend.updateGecko(accessKey, channel, new InterfaceC1019140cWD() { // from class: X.0p1y
            @Override // X.InterfaceC1019140cWD
            public final void LIZ() {
                CompletionBlock<InterfaceC1500140p21> completionBlock = callback;
                XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(InterfaceC1500140p21.class));
                ((InterfaceC1500140p21) xBaseModelCreateXModel).setStatusCode(0);
                completionBlock.onSuccess((XBaseResultModel) xBaseModelCreateXModel, "skipUpdate for local version is already up-to-date");
            }

            @Override // X.InterfaceC1019140cWD
            public final void LIZIZ() {
                CompletionBlock<InterfaceC1500140p21> completionBlock = callback;
                XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(InterfaceC1500140p21.class));
                ((InterfaceC1500140p21) xBaseModelCreateXModel).setStatusCode(2);
                completionBlock.onSuccess((XBaseResultModel) xBaseModelCreateXModel, "abortUpdate for requested channel is not in lazy channels or doesn't exist with host accesskey");
            }

            @Override // X.InterfaceC1019140cWD
            public final void LIZJ() {
                CompletionBlock<InterfaceC1500140p21> completionBlock = callback;
                XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(InterfaceC1500140p21.class));
                ((InterfaceC1500140p21) xBaseModelCreateXModel).setStatusCode(1);
                completionBlock.onSuccess((XBaseResultModel) xBaseModelCreateXModel, "needUpdate");
            }
        }, enableDownloadAutoRetry) == null) {
            CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "updateGecko ability is not implemented", null, 4, null);
        }
    }
}
