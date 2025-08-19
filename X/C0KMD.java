package X;

import android.content.Context;
import android.util.Base64;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.api.IContainerIDProvider;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0KMD, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0KMD extends C0KM8 {
    @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
    public final void handle(XBaseParamModel xBaseParamModel, final CompletionBlock callback, XBridgePlatformType type) {
        String strProvideContainerID;
        String string;
        final C0KMB params = (C0KMB) xBaseParamModel;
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
        IContainerIDProvider iContainerIDProvider = (IContainerIDProvider) provideContext(IContainerIDProvider.class);
        byte[] bArrDecode = null;
        if (iContainerIDProvider != null) {
            strProvideContainerID = iContainerIDProvider.provideContainerID();
        } else {
            strProvideContainerID = null;
        }
        if (strProvideContainerID != null && strProvideContainerID.length() != 0) {
            String dataType = params.getDataType();
            if (Intrinsics.areEqual(dataType, "string")) {
                string = params.getData().toString();
            } else if (Intrinsics.areEqual(dataType, "base64")) {
                string = null;
                bArrDecode = Base64.decode(params.getData().toString(), 0);
            } else {
                string = null;
            }
            C1507030pD8.LIZJ(context, strProvideContainerID, params.getSocketTaskID(), string, bArrDecode, new InterfaceC1507050pDA() { // from class: X.0KMC
                @Override // X.InterfaceC1507050pDA
                public final void onOperateSuccess() {
                    callback.onSuccess((XBaseResultModel) XBridgeKTXKt.createXModel(Reflection.getOrCreateKotlinClass(C0KM9.class)), "");
                }

                @Override // X.InterfaceC1507050pDA
                public final void LIZ(String reason) {
                    Intrinsics.checkNotNullParameter(reason, "reason");
                    C0KMD c0kmd = this;
                    IDLXBridgeMethod.JSEventDelegate jSEventDelegate2 = jSEventDelegate;
                    String socketTaskID = params.getSocketTaskID();
                    c0kmd.getClass();
                    HashMap map = new HashMap();
                    map.put("status", "failed");
                    map.put("message", reason);
                    if (socketTaskID != null) {
                        map.put("socketTaskID", socketTaskID);
                    }
                    if (jSEventDelegate2 != null) {
                        jSEventDelegate2.sendJSEvent("x.socketStatusChanged", map);
                    }
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, reason, null, 4, null);
                }
            });
            return;
        }
        CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "ContainerID not provided in host", null, 4, null);
    }
}
