package X;

import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.base.runtime.depend.IHostRouterDepend;
import com.bytedance.ies.xbridge.base.runtime.depend.XBaseRuntime;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0Kh4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C528350Kh4 extends AbstractC528370Kh6 {
    @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
    public final void handle(XBaseParamModel xBaseParamModel, CompletionBlock callback, XBridgePlatformType type) {
        XBaseRuntime instance;
        IHostRouterDepend iHostRouterDepend;
        XBaseRuntime instance2;
        IHostRouterDepend iHostRouterDepend2;
        InterfaceC528360Kh5 params = (InterfaceC528360Kh5) xBaseParamModel;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(type, "type");
        String containerID = params.getContainerID();
        List<String> containerIDs = params.getContainerIDs();
        boolean animated = params.getAnimated();
        if (containerIDs != null && (!containerIDs.isEmpty())) {
            for (String str : containerIDs) {
                XBaseRuntime xBaseRuntime = (XBaseRuntime) provideContext(XBaseRuntime.class);
                if ((xBaseRuntime != null && (iHostRouterDepend2 = xBaseRuntime.LJI) != null) || ((instance2 = XBaseRuntime.Companion.getINSTANCE()) != null && (iHostRouterDepend2 = instance2.LJI) != null)) {
                    iHostRouterDepend2.closeView(getContextProviderFactory(), type, str, animated);
                }
            }
        } else {
            XBaseRuntime xBaseRuntime2 = (XBaseRuntime) provideContext(XBaseRuntime.class);
            if ((xBaseRuntime2 != null && (iHostRouterDepend = xBaseRuntime2.LJI) != null) || ((instance = XBaseRuntime.Companion.getINSTANCE()) != null && (iHostRouterDepend = instance.LJI) != null)) {
                iHostRouterDepend.closeView(getContextProviderFactory(), type, containerID, animated);
            }
        }
        CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) XBridgeKTXKt.createXModel(Reflection.getOrCreateKotlinClass(InterfaceC528380Kh7.class)), null, 2, null);
    }
}
