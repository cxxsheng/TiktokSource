package com.bytedance.android.annie.lynx.service.latch;

import X.C1429820nCb;
import X.C1482800oa3;
import X.InterfaceC1458630nx4;
import X.InterfaceC1537310pzy;
import com.bytedance.android.annie.ng.AnnieBizConfig;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS329S0000000_31;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class LatchMonitorImpl implements InterfaceC1537310pzy {
    public static final LatchMonitorImpl LIZ = new LatchMonitorImpl();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(34));

    @Override // X.InterfaceC1537310pzy
    public final void LIZ(int i, long j, String pageUrl) throws JSONException {
        String str;
        C1429820nCb c1429820nCb;
        String str2;
        C1429820nCb c1429820nCb2;
        C1429820nCb c1429820nCb3;
        String str3;
        Intrinsics.checkNotNullParameter(pageUrl, "pageUrl");
        String str4 = "88888";
        if (i < 4) {
            InterfaceC1458630nx4 interfaceC1458630nx4 = (InterfaceC1458630nx4) LIZIZ.getValue();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("stage", i);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("duration", j);
            JSONObject jSONObject3 = new JSONObject();
            AnnieBizConfig annieBizConfig = C1482800oa3.LIZJ.get("host");
            if (annieBizConfig != null && (c1429820nCb3 = annieBizConfig.LIZIZ) != null && (str3 = c1429820nCb3.LIZ) != null) {
                str4 = str3;
            }
            jSONObject3.put("virtual_aid", str4);
            interfaceC1458630nx4.LIZIZ(null, "latch_ng_duration", pageUrl, jSONObject, jSONObject2, null, jSONObject3, 0, null);
            return;
        }
        if (i != 5) {
            return;
        }
        Lazy lazy = LIZIZ;
        InterfaceC1458630nx4 interfaceC1458630nx42 = (InterfaceC1458630nx4) lazy.getValue();
        JSONObject jSONObject4 = new JSONObject();
        jSONObject4.put("optimize_type", 1);
        JSONObject jSONObject5 = new JSONObject();
        jSONObject5.put("duration", j);
        JSONObject jSONObject6 = new JSONObject();
        ConcurrentHashMap<String, AnnieBizConfig> concurrentHashMap = C1482800oa3.LIZJ;
        AnnieBizConfig annieBizConfig2 = concurrentHashMap.get("host");
        if (annieBizConfig2 == null || (c1429820nCb2 = annieBizConfig2.LIZIZ) == null || (str = c1429820nCb2.LIZ) == null) {
            str = "88888";
        }
        jSONObject6.put("virtual_aid", str);
        interfaceC1458630nx42.LIZIZ(null, "latch_ng_callback", pageUrl, jSONObject4, jSONObject5, null, jSONObject6, 0, null);
        InterfaceC1458630nx4 interfaceC1458630nx43 = (InterfaceC1458630nx4) lazy.getValue();
        JSONObject jSONObject7 = new JSONObject();
        JSONObject jSONObject8 = new JSONObject();
        JSONObject jSONObject9 = new JSONObject();
        AnnieBizConfig annieBizConfig3 = concurrentHashMap.get("host");
        if (annieBizConfig3 != null && (c1429820nCb = annieBizConfig3.LIZIZ) != null && (str2 = c1429820nCb.LIZ) != null) {
            str4 = str2;
        }
        jSONObject9.put("virtual_aid", str4);
        interfaceC1458630nx43.LIZIZ(null, "latch_ng_success", pageUrl, jSONObject7, jSONObject8, null, jSONObject9, 0, null);
    }

    @Override // X.InterfaceC1537310pzy
    public final void LIZIZ(int i, String pageUrl, String message, Map extra) throws JSONException {
        String str;
        C1429820nCb c1429820nCb;
        Intrinsics.checkNotNullParameter(pageUrl, "pageUrl");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(extra, "extra");
        InterfaceC1458630nx4 interfaceC1458630nx4 = (InterfaceC1458630nx4) LIZIZ.getValue();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("stage", i);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("message", message);
        jSONObject2.put(MiPushMessage.KEY_EXTRA, new JSONObject(extra));
        JSONObject jSONObject3 = new JSONObject();
        AnnieBizConfig annieBizConfig = C1482800oa3.LIZJ.get("host");
        if (annieBizConfig == null || (c1429820nCb = annieBizConfig.LIZIZ) == null || (str = c1429820nCb.LIZ) == null) {
            str = "88888";
        }
        jSONObject3.put("virtual_aid", str);
        interfaceC1458630nx4.LIZIZ(null, "latch_ng_error", pageUrl, jSONObject, null, jSONObject2, jSONObject3, 0, null);
    }
}
