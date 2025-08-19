package X;

import android.content.Context;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.api.IContainerIDProvider;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* renamed from: X.0KMJ, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0KMJ extends C0KMH {
    @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod, com.bytedance.ies.xbridge.IDLXBridgeMethod, com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod
    public final void release() {
        IContainerIDProvider iContainerIDProvider;
        String strProvideContainerID;
        super.release();
        Context context = (Context) provideContext(Context.class);
        if (context != null && (iContainerIDProvider = (IContainerIDProvider) provideContext(IContainerIDProvider.class)) != null && (strProvideContainerID = iContainerIDProvider.provideContainerID()) != null && strProvideContainerID.length() != 0) {
            C1507030pD8.LIZIZ(context, strProvideContainerID, null, null);
        }
    }

    @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
    public final void handle(XBaseParamModel xBaseParamModel, final CompletionBlock callback, XBridgePlatformType type) {
        IContainerIDProvider iContainerIDProvider;
        final C0KML params = (C0KML) xBaseParamModel;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(type, "type");
        final IDLXBridgeMethod.JSEventDelegate jSEventDelegate = (IDLXBridgeMethod.JSEventDelegate) provideContext(IDLXBridgeMethod.JSEventDelegate.class);
        if (jSEventDelegate == null) {
            CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "JsEventDelegate not provided in host", null, 4, null);
            return;
        }
        Context context = (Context) provideContext(Context.class);
        if (context == null) {
            CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "Context not provided in host", null, 4, null);
            return;
        }
        String containerID = params.getContainerID();
        if ((containerID != null || ((iContainerIDProvider = (IContainerIDProvider) provideContext(IContainerIDProvider.class)) != null && (containerID = iContainerIDProvider.provideContainerID()) != null)) && containerID.length() != 0) {
            C1507030pD8.LIZIZ(context, containerID, params.getSocketTaskID(), new InterfaceC1507050pDA() { // from class: X.0KMI
                @Override // X.InterfaceC1507050pDA
                public final void onOperateSuccess() {
                    CompletionBlock<C0KMK> completionBlock = callback;
                    XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(C0KMK.class));
                    ((C0KMK) xBaseModelCreateXModel).setCode(1);
                    CompletionBlock.DefaultImpls.onSuccess$default(completionBlock, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
                    C0KMJ c0kmj = this;
                    IDLXBridgeMethod.JSEventDelegate jSEventDelegate2 = jSEventDelegate;
                    String socketTaskID = params.getSocketTaskID();
                    c0kmj.getClass();
                    HashMap map = new HashMap();
                    map.put("status", "closed");
                    if (socketTaskID != null) {
                        map.put("socketTaskID", socketTaskID);
                    }
                    if (jSEventDelegate2 != null) {
                        jSEventDelegate2.sendJSEvent("x.socketStatusChanged", map);
                    }
                }

                @Override // X.InterfaceC1507050pDA
                public final void LIZ(String reason) {
                    Intrinsics.checkNotNullParameter(reason, "reason");
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, reason, null, 4, null);
                }
            });
        } else {
            CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "ContainerID not provided in host", null, 4, null);
        }
    }
}
