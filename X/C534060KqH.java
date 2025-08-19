package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.bytedance.sdk.xbridge.cn.runtime.depend.IHostLogDepend;
import com.bytedance.sdk.xbridge.cn.runtime.depend.IHostLogDependV2;
import com.bytedance.sdk.xbridge.cn.runtime.depend.XBaseRuntime;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0KqH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C534060KqH extends AbstractC534020KqD {
    @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod, com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod
    public final boolean canRunInBackground() {
        return true;
    }

    @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
    public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
        Iterator<Map.Entry<String, Object>> it;
        String string;
        InterfaceC534050KqG params = (InterfaceC534050KqG) xBaseParamModel;
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        try {
            String eventName = params.getEventName();
            if (eventName != null && eventName.length() != 0) {
                String eventName2 = params.getEventName();
                Map<String, Object> params2 = params.getParams();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                if (params2 != null && (it = params2.entrySet().iterator()) != null) {
                    while (it.hasNext()) {
                        String key = it.next().getKey();
                        Object obj = params2.get(key);
                        if (obj == null) {
                            string = "";
                        } else if (obj instanceof Map) {
                            string = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject((Map) obj));
                            Intrinsics.checkNotNullExpressionValue(string, "JSONObject(data).toString()");
                        } else if (obj instanceof List) {
                            string = new JSONArray((Collection) obj).toString();
                            Intrinsics.checkNotNullExpressionValue(string, "JSONArray(data).toString()");
                        } else {
                            string = obj.toString();
                        }
                        linkedHashMap.put(key, string);
                    }
                }
                XBaseRuntime xBaseRuntime = XBaseRuntime.INSTANCE;
                xBaseRuntime.getClass();
                IHostLogDepend hostLogDepend = XBaseRuntime.LJIL;
                if (hostLogDepend != null || (hostLogDepend = xBaseRuntime.getHostLogDepend()) != null) {
                    if (hostLogDepend instanceof IHostLogDependV2) {
                        ((IHostLogDependV2) hostLogDepend).onEventV3Map(eventName2, linkedHashMap, bridgeContext);
                    } else {
                        hostLogDepend.onEventV3Map(eventName2, linkedHashMap);
                    }
                }
                CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) XBridgeKTXKt.createXModel(Reflection.getOrCreateKotlinClass(InterfaceC534030KqE.class)), null, 2, null);
                return;
            }
            CompletionBlock.DefaultImpls.onFailure$default(callback, -3, null, null, 6, null);
        } catch (NullPointerException e) {
            CatcherTrace.reportThrowable(e, "c.b.sd.xb.cn.log.XReportAppLogMethod", "h", "java/lang/NullPointerException", ProfileManager.VERSION);
            CompletionBlock.DefaultImpls.onFailure$default(callback, -3, null, null, 6, null);
        }
    }
}
