package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.internal.LinkedTreeMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.16VJ, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16VJ {
    public static final ConcurrentHashMap<String, C16Q5> LIZ = new ConcurrentHashMap<>();
    public static final ConcurrentHashMap<String, LinkedTreeMap<String, Object>> LIZIZ = new ConcurrentHashMap<>();

    public static JSONObject LIZIZ(String traceSessionId) {
        JSONObject jSONObjectOptJSONObject;
        Integer numValueOf;
        String strOptString;
        JSONObject jSONObjectOptJSONObject2;
        Intrinsics.checkNotNullParameter(traceSessionId, "traceSessionId");
        JSONObject jSONObjectLIZ = HostServiceUtilsKt.LJJJJZI().LIZ();
        LinkedTreeMap<String, Object> linkedTreeMap = new LinkedTreeMap<>();
        String strOptString2 = null;
        if (jSONObjectLIZ != null && (jSONObjectOptJSONObject2 = jSONObjectLIZ.optJSONObject("risk_info")) != null) {
            jSONObjectOptJSONObject = jSONObjectOptJSONObject2.optJSONObject("risk_str");
        } else {
            jSONObjectOptJSONObject = null;
        }
        if (jSONObjectLIZ != null) {
            numValueOf = Integer.valueOf(jSONObjectLIZ.optInt("bio_type"));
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
        return jSONObjectLIZ;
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
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2, "jsonObject.toString()");
                params.put("prepare_page_init_request", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2);
                message = "";
            } else {
                message = "cjInfo empty";
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.lo.pd.biz.com.ord.con80", "asha11p", "java/lang/Exception", ProfileManager.VERSION);
            message = e.getMessage();
            if (message == null) {
                message = "no message";
            }
            InterfaceC1912620zlJ interfaceC1912620zlJLJIIIIZZ = HostServiceUtilsKt.LJIIIIZZ();
            if (interfaceC1912620zlJLJIIIIZZ != null) {
                interfaceC1912620zlJLJIIIIZZ.e("ConfirmOrderManager", "create cj_info error", e);
            }
        }
        String strValueOf = String.valueOf(System.currentTimeMillis() - jCurrentTimeMillis);
        LIZ.put(traceSessionId, new C16Q5(message, strValueOf));
        InterfaceC1912620zlJ interfaceC1912620zlJLJIIIIZZ2 = HostServiceUtilsKt.LJIIIIZZ();
        if (interfaceC1912620zlJLJIIIIZZ2 != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("addSharkParams duration=");
            sb.append(strValueOf);
            sb.append(", error=");
            sb.append(message);
            interfaceC1912620zlJLJIIIIZZ2.d("ConfirmOrderManager", StringBuilderCache.release(sb));
        }
    }
}
