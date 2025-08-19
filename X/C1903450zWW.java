package X;

import com.bytedance.frameworks.baselib.network.http.BaseHttpRequestInfo;
import com.bytedance.locallife.biz.fmp.PoiChainDurationMonitor;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Request;
import com.bytedance.retrofit2.client.Response;
import com.google.gson.JsonObject;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zWW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1903450zWW implements InterfaceC1903050zVs {
    @Override // X.InterfaceC1903050zVs
    public final boolean LIZIZ(Request request, SsResponse<Object> ssResponse) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(ssResponse, "ssResponse");
        return true;
    }

    @Override // X.InterfaceC1903050zVs
    public final void LIZ(C1014760cP9 poiDurationMonitor, Request request, SsResponse<Object> ssResponse) {
        JsonObject jsonObject;
        int asInt;
        Object extraInfo;
        BaseHttpRequestInfo baseHttpRequestInfo;
        Intrinsics.checkNotNullParameter(poiDurationMonitor, "poiDurationMonitor");
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(ssResponse, "ssResponse");
        HashMap<String, String> map = new HashMap<>();
        Object objBody = ssResponse.body();
        if ((objBody instanceof JsonObject) && (jsonObject = (JsonObject) objBody) != null) {
            if (jsonObject.has("total_cost")) {
                asInt = jsonObject.get("total_cost").getAsInt();
            } else {
                asInt = 0;
            }
            map.put("server_task_duration", String.valueOf(asInt));
            Response responseRaw = ssResponse.raw();
            if (responseRaw != null && (extraInfo = responseRaw.getExtraInfo()) != null && (extraInfo instanceof BaseHttpRequestInfo) && (baseHttpRequestInfo = (BaseHttpRequestInfo) extraInfo) != null) {
                long j = baseHttpRequestInfo.totalTime;
                map.put("total_request_duration", String.valueOf(j));
                map.put("network_duration", String.valueOf(j - asInt));
                map.put("network_total_received_bytes", String.valueOf(baseHttpRequestInfo.receivedByteCount));
            }
        }
        synchronized (C1903440zWV.LIZ) {
            String strLIZIZ = C1903440zWV.LIZIZ();
            if (strLIZIZ == null) {
                return;
            }
            C1903440zWV.LJ.put(strLIZIZ, map);
            Map<String, PoiChainDurationMonitor> map2 = C1903440zWV.LIZJ;
            if (map2.containsKey(strLIZIZ)) {
                PoiChainDurationMonitor poiChainDurationMonitor = (PoiChainDurationMonitor) ((LinkedHashMap) map2).get(strLIZIZ);
                if (poiChainDurationMonitor != null) {
                    C1903440zWV.LIZJ(poiChainDurationMonitor, poiDurationMonitor);
                }
            } else {
                C1903440zWV.LIZLLL.put(strLIZIZ, poiDurationMonitor);
            }
        }
    }
}
