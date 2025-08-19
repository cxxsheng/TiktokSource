package X;

import com.bytedance.revenue.platform.api.core.JsonOrBytesJvm;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0skK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1642930skK implements InterfaceC1643150skg, InterfaceC1642850skC, C07VH {
    public final InterfaceC1417320msR a;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    public C1642930skK(InterfaceC1417320msR traceService) {
        Intrinsics.checkNotNullParameter(traceService, "traceService");
        this.a = traceService;
    }

    @Override // X.InterfaceC1643150skg
    public final void monitor(InterfaceC1643070skY request) throws JSONException {
        boolean z;
        Intrinsics.checkNotNullParameter(request, "request");
        InterfaceC1643050skW meta = request.getMeta();
        if (meta != null) {
            String eventName = meta.getEventName();
            if (eventName == null) {
                eventName = "";
            }
            String businessType = meta.getBusinessType();
            if (businessType == null) {
                businessType = "revenue";
            }
            C1642910skI c1642910skI = new C1642910skI(eventName, businessType);
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            JSONObject jSONObject3 = new JSONObject();
            C1642840skB c1642840skB = new C1642840skB(c1642910skI, jSONObject2, jSONObject3, jSONObject);
            C1642910skI c1642910skI2 = c1642840skB.LIZ;
            String traceId = meta.getTraceId();
            if (traceId != null) {
                c1642910skI2.LJFF(traceId);
            }
            String logId = meta.getLogId();
            if (logId != null) {
                c1642910skI2.LIZIZ(logId);
            }
            String productId = meta.getProductId();
            if (productId != null) {
                c1642910skI2.getClass();
                c1642910skI2.LIZ.LJ = productId;
            }
            String step = meta.getStep();
            if (step != null) {
                c1642910skI2.LJ(step);
            }
            String roomId = meta.getRoomId();
            if (roomId != null) {
                c1642910skI2.LIZLLL(roomId);
            }
            String anchorId = meta.getAnchorId();
            if (anchorId != null) {
                c1642910skI2.LIZ(anchorId);
            }
            String userId = meta.getUserId();
            if (userId != null) {
                c1642910skI2.LJI(userId);
            }
            c1642910skI2.LIZ.LJIIIZ = Integer.valueOf(meta.getStatusCode());
            String statusMessage = meta.getStatusMessage();
            if (statusMessage != null) {
                c1642910skI2.LIZ.LJIIJ = statusMessage;
            }
            for (Map.Entry<String, String> entry : meta.getIndex().entrySet()) {
                String key = entry.getKey();
                String value = entry.getValue();
                Intrinsics.checkNotNullParameter(key, "key");
                C1642920skJ c1642920skJ = c1642910skI2.LIZ;
                if (c1642920skJ.LJIIJJI == null) {
                    c1642920skJ.LJIIJJI = new LinkedHashMap();
                }
                Map<String, Object> map = c1642910skI2.LIZ.LJIIJJI;
                if (map != null) {
                    map.put(key, value);
                }
            }
            JsonOrBytesJvm category = request.getCategory();
            if (category != null && category.LIZ()) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                category = null;
            }
            if (category != null) {
                C1642880skF c1642880skF = new C1642880skF(c1642840skB.LIZIZ);
                JsonObject asJsonObject = category.LIZIZ().getAsJsonObject();
                Intrinsics.checkNotNullExpressionValue(asJsonObject, "getAsJsonObject(...)");
                LIZ(c1642880skF, asJsonObject);
            }
            JsonOrBytesJvm metric = request.getMetric();
            if (metric != null && metric.LIZ()) {
                C1642880skF c1642880skF2 = new C1642880skF(c1642840skB.LIZJ);
                JsonObject asJsonObject2 = metric.LIZIZ().getAsJsonObject();
                Intrinsics.checkNotNullExpressionValue(asJsonObject2, "getAsJsonObject(...)");
                LIZ(c1642880skF2, asJsonObject2);
            }
            JsonOrBytesJvm extra = request.getExtra();
            if (extra != null && extra.LIZ() && extra != null) {
                C1642880skF c1642880skF3 = new C1642880skF(c1642840skB.LIZLLL);
                JsonObject asJsonObject3 = extra.LIZIZ().getAsJsonObject();
                Intrinsics.checkNotNullExpressionValue(asJsonObject3, "getAsJsonObject(...)");
                LIZ(c1642880skF3, asJsonObject3);
            }
            ((InterfaceC1642850skC) C1486800ogV.LIZ(InterfaceC1642850skC.class)).T0(c1642910skI.LIZ, jSONObject2, jSONObject3, jSONObject);
            return;
        }
        "meta is null".toString();
        throw new IllegalStateException("meta is null");
    }

    public static void LIZ(C1642880skF c1642880skF, JsonObject jsonObject) throws JSONException {
        Set<String> setKeySet = jsonObject.keySet();
        Intrinsics.checkNotNullExpressionValue(setKeySet, "keySet(...)");
        for (String str : setKeySet) {
            Intrinsics.checkNotNull(str);
            JsonElement jsonElement = jsonObject.get(str);
            Intrinsics.checkNotNullExpressionValue(jsonElement, "get(...)");
            c1642880skF.LIZ(str, jsonElement);
        }
    }

    @Override // X.InterfaceC1642850skC
    public final void T0(C1642920skJ traceMeta, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
        Intrinsics.checkNotNullParameter(traceMeta, "traceMeta");
        C929660aBt c929660aBtLIZ = C929670aBu.LIZ(traceMeta.LIZ, traceMeta.LIZIZ);
        String str = traceMeta.LIZJ;
        if (str != null) {
            c929660aBtLIZ.LIZJ = str;
        }
        String str2 = traceMeta.LIZLLL;
        if (str2 != null) {
            c929660aBtLIZ.LIZLLL = str2;
        }
        String str3 = traceMeta.LJ;
        if (str3 != null) {
            c929660aBtLIZ.LJ = str3;
        }
        String str4 = traceMeta.LJFF;
        if (str4 != null) {
            c929660aBtLIZ.LJFF = str4;
        }
        String str5 = traceMeta.LJI;
        if (str5 != null) {
            c929660aBtLIZ.LJI = str5;
        }
        String str6 = traceMeta.LJII;
        if (str6 != null) {
            c929660aBtLIZ.LJII = str6;
        }
        String str7 = traceMeta.LJIIIIZZ;
        if (str7 != null) {
            c929660aBtLIZ.LJIIIIZZ = str7;
        }
        Integer num = traceMeta.LJIIIZ;
        if (num != null) {
            c929660aBtLIZ.LJIIIZ = num;
        }
        String str8 = traceMeta.LJIIJ;
        if (str8 != null) {
            c929660aBtLIZ.LJIIJ = str8;
        }
        Map<String, Object> map = traceMeta.LJIIJJI;
        if (map != null) {
            for (Map.Entry<String, Object> entry : map.entrySet()) {
                c929660aBtLIZ.LIZIZ(entry.getValue(), entry.getKey());
            }
        }
        this.a.cm(c929660aBtLIZ.LIZ(), jSONObject, jSONObject2, jSONObject3);
    }
}
