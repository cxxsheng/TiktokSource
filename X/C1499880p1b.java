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

/* renamed from: X.0p1b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1499880p1b extends AbstractC1499890p1c {
    @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
    public final void handle(XBaseParamModel xBaseParamModel, final CompletionBlock callback, XBridgePlatformType type) {
        XBaseRuntime instance;
        IHostOpenDepend iHostOpenDepend;
        XBaseRuntime xBaseRuntime;
        InterfaceC1499910p1e params = (InterfaceC1499910p1e) xBaseParamModel;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(type, "type");
        String channel = params.getChannel();
        String accessKey = params.getAccessKey();
        XContextProviderFactory contextProviderFactory = getContextProviderFactory();
        if (((contextProviderFactory == null || (xBaseRuntime = (XBaseRuntime) contextProviderFactory.provideInstance(XBaseRuntime.class)) == null || (iHostOpenDepend = xBaseRuntime.LIZLLL) == null) && ((instance = XBaseRuntime.Companion.getINSTANCE()) == null || (iHostOpenDepend = instance.LIZLLL) == null)) || iHostOpenDepend.getGeckoInfo(accessKey, channel, new InterfaceC1499850p1Y() { // from class: X.0p1a
            @Override // X.InterfaceC1499850p1Y
            public final void LIZ(C1499840p1X result) {
                Intrinsics.checkNotNullParameter(result, "result");
                CompletionBlock<InterfaceC1499900p1d> completionBlock = callback;
                XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(InterfaceC1499900p1d.class));
                InterfaceC1499900p1d interfaceC1499900p1d = (InterfaceC1499900p1d) xBaseModelCreateXModel;
                interfaceC1499900p1d.setNeedUpdate(Boolean.valueOf(result.LIZ));
                Long l = result.LIZIZ;
                if (l != null) {
                    interfaceC1499900p1d.setTotalSize(Long.valueOf(l.longValue()));
                }
                String str = result.LIZJ;
                if (str != null) {
                    interfaceC1499900p1d.setVersion(str);
                }
                CompletionBlock.DefaultImpls.onSuccess$default(completionBlock, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
            }
        }) == null) {
            CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "getGeckoInfo ability is not implemented", null, 4, null);
        }
    }
}
