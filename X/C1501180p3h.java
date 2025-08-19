package X;

import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.model.collections.defaultimpl.DefaultXReadableMapImpl;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.business.chat.feature.aistream.SSERequestManager;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0p3h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1501180p3h extends AbstractC1501150p3e {
    public static Map LIZIZ(Map map) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : map.entrySet()) {
            linkedHashMap.put(entry.getKey(), entry.getValue().toString());
        }
        return linkedHashMap;
    }

    @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
    public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
        InterfaceC1501170p3g params = (InterfaceC1501170p3g) xBaseParamModel;
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        IMModuleTag iMModuleTag = IMModuleTag.PETAI;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("im.openSSE call,handle uniqueId = ");
        sb.append(params.getUniqueId());
        Map mapLIZIZ = null;
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        if (params.getPath().length() != 0 && params.getUniqueId().length() != 0) {
            PlatformAbility platformAbility = PlatformAbility.LIZIZ;
            if (!platformAbility.getNetwork().LJIIJJI(platformAbility.getApplication().getApplication())) {
                CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "network not available", null, 4, null);
                return;
            }
            String host = params.getHost();
            if (host == null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("https://");
                sb2.append(platformAbility.getApplication().LJIIIZ());
                host = StringBuilderCache.release(sb2);
            }
            String notifyEventName = params.getNotifyEventName();
            SSERequestManager sSERequestManager = SSERequestManager.LIZ;
            String uniqueId = params.getUniqueId();
            String path = params.getPath();
            Map mapLIZIZ2 = LIZIZ(params.getParams());
            Map<String, Object> headers = params.getHeaders();
            if (headers != null) {
                mapLIZIZ = LIZIZ(headers);
            }
            sSERequestManager.LIZ(uniqueId, host, path, mapLIZIZ2, mapLIZIZ, new C1501130p3c(callback, this, notifyEventName, params));
            return;
        }
        CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "input params is empty", null, 4, null);
    }

    public static void LIZ(String str, String str2, String str3, String str4, List list, Integer num) {
        Integer numValueOf;
        IMModuleTag iMModuleTag = IMModuleTag.PETAI;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("openSSE,sendJsEvent,");
        sb.append(str);
        sb.append(", event=");
        sb.append(str4);
        sb.append(", dataList.size=");
        if (list != null) {
            numValueOf = Integer.valueOf(list.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(", errorCode=");
        sb.append(num);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("uniqueId", str2);
        jSONObject.put("requestId", str3);
        jSONObject.put("event", str4);
        if (list != null) {
            jSONObject.put("data", new JSONArray((Collection) list));
        }
        jSONObject.put("errorCode", num);
        EventCenter.enqueueEvent(new Event(str, System.currentTimeMillis(), new DefaultXReadableMapImpl(jSONObject)));
    }
}
