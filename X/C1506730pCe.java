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
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0pCe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1506730pCe extends AbstractC1506710pCc {
    @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
    public final void handle(XBaseParamModel xBaseParamModel, CompletionBlock callback, XBridgePlatformType type) {
        String strProvideContainerID;
        JSONObject jSONObjectLIZLLL;
        JSONArray jSONArrayLIZJ;
        InterfaceC1506740pCf params = (InterfaceC1506740pCf) xBaseParamModel;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(type, "type");
        Context context = (Context) provideContext(Context.class);
        if (context == null) {
            CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "Context not provided in host", null, 4, null);
            return;
        }
        IContainerIDProvider iContainerIDProvider = (IContainerIDProvider) provideContext(IContainerIDProvider.class);
        if (iContainerIDProvider != null && (strProvideContainerID = iContainerIDProvider.provideContainerID()) != null && strProvideContainerID.length() != 0) {
            final IDLXBridgeMethod.JSEventDelegate jSEventDelegate = (IDLXBridgeMethod.JSEventDelegate) provideContext(IDLXBridgeMethod.JSEventDelegate.class);
            if (jSEventDelegate == null) {
                CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "JsEventDelegate not provided in host", null, 4, null);
                return;
            }
            String url = params.getUrl();
            Map<String, Object> header = params.getHeader();
            if (header != null) {
                jSONObjectLIZLLL = C600502Fs.LIZLLL(header);
            } else {
                jSONObjectLIZLLL = null;
            }
            List<String> protocols = params.getProtocols();
            if (protocols != null) {
                jSONArrayLIZJ = C600502Fs.LIZJ(protocols);
            } else {
                jSONArrayLIZJ = null;
            }
            String strLIZ = C1507030pD8.LIZ(context, strProvideContainerID, new C970780bGD(jSONObjectLIZLLL, url, jSONArrayLIZJ), new InterfaceC1506940pCz() { // from class: X.0pCx
                /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
                @Override // X.InterfaceC1506940pCz
                public final void LIZ(C1506930pCy requestState) {
                    Intrinsics.checkNotNullParameter(requestState, "requestState");
                    String str = requestState.LIZ;
                    switch (str.hashCode()) {
                        case -1987107780:
                            if (str.equals("onMessaged")) {
                                HashMap map = new HashMap();
                                map.put("socketTaskID", requestState.LIZIZ);
                                String str2 = requestState.LIZLLL;
                                if (str2 != null) {
                                    map.put("data", str2);
                                }
                                String str3 = requestState.LJ;
                                if (str3 != null) {
                                    map.put("dataType", str3);
                                }
                                jSEventDelegate.sendJSEvent("x.socketDataReceived", map);
                                break;
                            }
                            break;
                        case -1357520532:
                            if (str.equals("closed")) {
                                HashMap map2 = new HashMap();
                                map2.put("status", "closed");
                                map2.put("socketTaskID", requestState.LIZIZ);
                                jSEventDelegate.sendJSEvent("x.socketStatusChanged", map2);
                                break;
                            }
                            break;
                        case -1281977283:
                            if (str.equals("failed")) {
                                HashMap map3 = new HashMap();
                                map3.put("status", "failed");
                                map3.put("message", requestState.LIZJ);
                                map3.put("socketTaskID", requestState.LIZIZ);
                                jSEventDelegate.sendJSEvent("x.socketStatusChanged", map3);
                                break;
                            }
                            break;
                        case -579210487:
                            if (str.equals("connected")) {
                                HashMap map4 = new HashMap();
                                map4.put("status", "connected");
                                map4.put("socketTaskID", requestState.LIZIZ);
                                jSEventDelegate.sendJSEvent("x.socketStatusChanged", map4);
                                break;
                            }
                            break;
                    }
                }
            });
            if (strLIZ != null) {
                XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(InterfaceC1506720pCd.class));
                ((InterfaceC1506720pCd) xBaseModelCreateXModel).setSocketTaskID(strLIZ);
                CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
                if (Unit.INSTANCE != null) {
                    return;
                }
            }
            CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "can not get the socketTaskID", null, 4, null);
            return;
        }
        CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "ContainerID not provided in host", null, 4, null);
    }
}
