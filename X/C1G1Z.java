package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1G1Z, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1G1Z {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0079  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static org.json.JSONObject LIZ() throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 240
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1G1Z.LIZ():org.json.JSONObject");
    }

    public static void LIZIZ(String str, JSONObject jSONObject) throws JSONException {
        if (C1G1S.LJIIIZ()) {
            C444500HOj.LIZIZ("event:" + str + "; content:" + jSONObject);
        }
        try {
            jSONObject.putOpt("params_for_special", "uc_login");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.sd.mobiledata.log.StatisticsUpload", "oe", "java/lang/Exception", ProfileManager.VERSION);
        }
        InterfaceC445720HTb interfaceC445720HTbLJII = C1G1S.LJII();
        if (interfaceC445720HTbLJII != null) {
            interfaceC445720HTbLJII.onEvent(str, jSONObject);
        }
    }

    public static void LIZJ(int i, String str, boolean z) throws JSONException {
        JSONObject jSONObjectLIZ = LIZ();
        try {
            jSONObjectLIZ.put("flow_reason", i);
            if (!z) {
                jSONObjectLIZ.put("is_ID_success", 0);
            } else {
                jSONObjectLIZ.put("is_ID_success", 1);
            }
            jSONObjectLIZ.put("carrier_ID", str);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.sd.mobiledata.log.StatisticsUpload", "queryTokenResultEvent", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        LIZIZ("Query_ID_result", jSONObjectLIZ);
    }

    public static void LIZLLL(int i, String str, String str2, String str3) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("os_type", "android");
            if (i != 2) {
                if (i == 1) {
                    jSONObject.put("carrier", "mobile");
                } else if (i == 3) {
                    jSONObject.put("carrier", "unicom");
                } else {
                    jSONObject.put("carrier", "unknown");
                }
            } else {
                jSONObject.put("carrier", "telecom");
            }
            jSONObject.put("operation", str);
            jSONObject.put("err_code", str2);
            jSONObject.put("msg", str3);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.sd.mobiledata.log.StatisticsUpload", "sdkRequestFailEvent", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        LIZIZ("flow_sdk_request_fail", jSONObject);
    }
}
