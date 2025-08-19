package X;

import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.defaults.event.BdpEventService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.19HS, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C19HS {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZJ(String str, Map map) throws JSONException {
        map.put("_param_for_special", "micro_app");
        map.put("onecard_sdk_version", "1.2.0");
        map.put("region", "cn");
        JSONObject jSONObject = new JSONObject();
        try {
            for (Map.Entry entry : map.entrySet()) {
                jSONObject.put((String) entry.getKey(), entry.getValue());
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.ap.one1.rep1.OneCardEventReporter", "matj", "org/json/JSONException", ProfileManager.VERSION);
        }
        ((BdpEventService) BdpManager.getInst().getService(BdpEventService.class)).sendEventV3(str, jSONObject);
    }

    public static void LIZIZ(long j, String str, String str2, String str3, String str4) throws JSONException {
        LIZJ("oc_api_verifyreq_success", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("group_id", str), TuplesKt.to("card_id", str2), TuplesKt.to("verify_url", str3), TuplesKt.to("source_url", str4), TuplesKt.to("duration", Long.valueOf(j))));
    }

    public static void LIZ(int i, String str, String str2, String str3, String str4, String str5) throws JSONException {
        LIZJ("oc_api_verifyreq_fail", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("group_id", str), TuplesKt.to("card_id", str2), TuplesKt.to("verify_url", str3), TuplesKt.to("source_url", str4), TuplesKt.to(MiPushCommandMessage.KEY_REASON, str5), TuplesKt.to("err_no", Integer.valueOf(i))));
    }
}
