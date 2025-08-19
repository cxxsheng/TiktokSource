package X;

import com.GlobalProxyLancet;
import com.android.ttcjpaysdk.ttcjpayapi.TTCJPayUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.google.gson.internal.LinkedTreeMap;
import com.ss.android.agilelogger.ALog;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.16VK, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16VK {
    public static final ConcurrentHashMap<String, C16Q6> LIZ = new ConcurrentHashMap<>();
    public static final ConcurrentHashMap<String, LinkedTreeMap<String, Object>> LIZIZ = new ConcurrentHashMap<>();

    public static JSONObject LIZIZ(String traceSessionId) {
        JSONObject jSONObjectOptJSONObject;
        Integer numValueOf;
        String strOptString;
        JSONObject jSONObjectOptJSONObject2;
        Intrinsics.checkNotNullParameter(traceSessionId, "traceSessionId");
        HashMap<String, String> map = new HashMap<>();
        map.put(Scene.SCENE_SERVICE, "life_service");
        JSONObject cJPayInfo = TTCJPayUtils.Companion.getInstance().getCJPayInfo(map);
        LinkedTreeMap<String, Object> linkedTreeMap = new LinkedTreeMap<>();
        String strOptString2 = null;
        if (cJPayInfo != null && (jSONObjectOptJSONObject2 = cJPayInfo.optJSONObject("risk_info")) != null) {
            jSONObjectOptJSONObject = jSONObjectOptJSONObject2.optJSONObject("risk_str");
        } else {
            jSONObjectOptJSONObject = null;
        }
        if (cJPayInfo != null) {
            numValueOf = Integer.valueOf(cJPayInfo.optInt("bio_type"));
        } else {
            numValueOf = null;
        }
        if (jSONObjectOptJSONObject != null) {
            strOptString = jSONObjectOptJSONObject.optString("biometric_params");
        } else {
            strOptString = null;
        }
        if (jSONObjectOptJSONObject != null) {
            strOptString2 = jSONObjectOptJSONObject.optString("is_jailbreak");
        }
        linkedTreeMap.put("bio_type", numValueOf);
        linkedTreeMap.put("biometric_params", strOptString);
        linkedTreeMap.put("is_jailbreak", strOptString2);
        LIZIZ.put(traceSessionId, linkedTreeMap);
        return cJPayInfo;
    }

    public static void LIZ(String traceSessionId, Map params) {
        String message;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        JSONObject jSONObject;
        Intrinsics.checkNotNullParameter(traceSessionId, "traceSessionId");
        Intrinsics.checkNotNullParameter(params, "params");
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            JSONObject jSONObjectLIZIZ = LIZIZ(traceSessionId);
            if (jSONObjectLIZIZ != null && (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLIZIZ)) != null && strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString.length() != 0) {
                String str = (String) ((LinkedHashMap) params).get("prepare_page_init_request");
                if (str != null && str.length() != 0) {
                    jSONObject = new JSONObject(str);
                } else {
                    jSONObject = new JSONObject();
                }
                jSONObject.put("payment_cj_shark_info", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                params.put("prepare_page_init_request", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                message = "";
            } else {
                message = "cjInfo empty";
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.tra16.goo.biz.com.ord.con80", "asha11p", "java/lang/Exception", ProfileManager.VERSION);
            message = e.getMessage();
            if (message == null) {
                message = "no message";
            }
            ALog.e("ConfirmOrderManager", "create cj_info error", e);
        }
        String strValueOf = String.valueOf(System.currentTimeMillis() - jCurrentTimeMillis);
        LIZ.put(traceSessionId, new C16Q6(message, strValueOf));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("addSharkParams duration=");
        sb.append(strValueOf);
        sb.append(", error=");
        sb.append(message);
        ALog.d("ConfirmOrderManager", StringBuilderCache.release(sb));
    }
}
