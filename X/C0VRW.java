package X;

import android.text.TextUtils;
import android.util.Log;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.bytedance.sdk.account.api.call.AbsApiCall;
import com.bytedance.sdk.account.api.call.BaseApiResponse;
import com.ss.android.account.TTAccountInit;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.net.URI;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0VRW, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VRW {
    public static void LIZ(Throwable th) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("exception_stack_trace", Log.getStackTraceString(th));
            jSONObject.put("exception_msg", th.getMessage());
            jSONObject.put("passport-sdk-version", 601138);
            jSONObject.put("sdkVersion", 2);
            C804750Vao.LIZ("passport_common_err", jSONObject);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.sd.ac.mon.AccountMonitorUtil", "commonExceptionEvent", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static void onTokenEvent(String str, JSONObject jSONObject) throws JSONException {
        if (jSONObject == null) {
            try {
                jSONObject = new JSONObject();
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.sd.ac.mon.AccountMonitorUtil", "onTokenEvent", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return;
            }
        }
        jSONObject.put("passport-sdk-version", 601138);
        jSONObject.put("result", 0);
        C804750Vao.LIZ(str, jSONObject);
    }

    public static void LIZJ(String str, String str2) throws JSONException {
        C0VYC.LIZLLL("AccountMonitorUtil", String.format("eventType=%s, errorMessage=%s, extraInfo=%s", str, null, str2));
        C0VRX.LIZ();
        if (!C0VRX.LJIIL) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("event_type", str);
            jSONObject.put("error_code", 0);
            jSONObject.put("error_desc", (Object) null);
            jSONObject.put("extra_info", str2);
            C804750Vao.LIZ("passport_full_path", jSONObject);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.sd.ac.mon.AccountMonitorUtil", "fullLog", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void onGetLoginInfoEvent(String str, BaseApiResponse baseApiResponse, JSONObject jSONObject) throws JSONException {
        if (jSONObject == null) {
            try {
                jSONObject = new JSONObject();
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.sd.ac.mon.AccountMonitorUtil", "onGetLoginInfoEvent", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return;
            }
        }
        if (!baseApiResponse.success) {
            jSONObject.put("result", 0);
            jSONObject.put("errCode", baseApiResponse.error);
            jSONObject.put("errDesc", baseApiResponse.errorMsg);
        } else {
            jSONObject.put("result", 1);
        }
        C804750Vao.LIZ(str, jSONObject);
    }

    public static void onRecentOneLoginEvent(String str, BaseApiResponse baseApiResponse, JSONObject jSONObject) throws JSONException {
        if (jSONObject == null) {
            try {
                jSONObject = new JSONObject();
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.sd.ac.mon.AccountMonitorUtil", "onRecentOneLoginEvent", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return;
            }
        }
        if (!baseApiResponse.success) {
            jSONObject.put("result", 0);
            jSONObject.put("errCode", baseApiResponse.error);
            jSONObject.put("errDesc", baseApiResponse.errorMsg);
        } else {
            jSONObject.put("result", 1);
        }
        C804750Vao.LIZ(str, jSONObject);
    }

    public static void onSessionExpriedEvent(String str, String str2, String str3, String str4) throws JSONException {
        onSessionExpiredEvent(str, str2, str3, str4, C810020VjJ.LJIILJJIL(TTAccountInit.getConfig().getApplicationContext()).isLogin());
    }

    public static void LIZLLL(int i, String str, String str2, Throwable th) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("urlpath", new URI(str).getPath().toLowerCase());
            if (th == null) {
                if (!TextUtils.isEmpty(str2)) {
                    jSONObject.put("exception_msg", str2);
                }
            } else {
                jSONObject.put("exception_class_name", th.getClass().getName());
                jSONObject.put("exception_msg", th.getMessage());
            }
            jSONObject.put("errorCode", i);
            jSONObject.put("passport-sdk-version", 601138);
            jSONObject.put("sdkVersion", 2);
            C804750Vao.LIZ("passport_net_err", jSONObject);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.sd.ac.mon.AccountMonitorUtil", "netExceptionEvent", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static void onEvent(String str, String str2, String str3, BaseApiResponse baseApiResponse, AbsApiCall absApiCall) {
        JSONObject jSONObject;
        if (absApiCall != null) {
            jSONObject = absApiCall.onSendEvent(str);
        } else {
            jSONObject = null;
        }
        if (baseApiResponse != null) {
            String str4 = baseApiResponse.errorMsg;
            if (TextUtils.isEmpty(str4)) {
                str4 = baseApiResponse.mDetailErrorMsg;
            }
            if (jSONObject == null) {
                try {
                    jSONObject = new JSONObject();
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.sd.ac.mon.AccountMonitorUtil", "e", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
            jSONObject.put("logid", baseApiResponse.logId);
            if (baseApiResponse instanceof C798910VFm) {
                String str5 = ((C798910VFm) baseApiResponse).LIZ;
                if (!TextUtils.isEmpty(str5)) {
                    jSONObject.put("logout_from", str5);
                }
            }
            LIZIZ(str, baseApiResponse.mDetailErrorCode, baseApiResponse.mRequestUrl, str2, str3, baseApiResponse.success, str4, jSONObject);
            return;
        }
        LIZIZ(str, -1, null, str2, str3, false, null, jSONObject);
    }

    public static void onSessionExpiredEvent(String str, String str2, String str3, String str4, boolean z) throws JSONException {
        String str5;
        try {
            JSONObject jSONObject = new JSONObject();
            if (!TextUtils.isEmpty(str3)) {
                jSONObject.put("logid", str3);
            }
            if (!TextUtils.isEmpty(str2)) {
                jSONObject.put("urlpath", str2);
            }
            jSONObject.put("sdkVersion", 2);
            if (!TextUtils.isEmpty(str4)) {
                jSONObject.put(MiPushMessage.KEY_EXTRA, str4);
            }
            jSONObject.put("passport-sdk-version", 601138);
            if (z) {
                str5 = ProfileManager.VERSION;
            } else {
                str5 = "0";
            }
            jSONObject.put("user_was_login", str5);
            jSONObject.put("result", 0);
            C804750Vao.LIZ(str, jSONObject);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.sd.ac.mon.AccountMonitorUtil", "onSessionExpiredEvent", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static void onLoginEvent(String str, String str2, String str3, String str4, String str5, JSONObject jSONObject) throws JSONException {
        if (jSONObject == null) {
            try {
                jSONObject = new JSONObject();
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.sd.ac.mon.AccountMonitorUtil", "onLoginEvent", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return;
            }
        }
        jSONObject.put("login_position", str2);
        jSONObject.put("login_page", str3);
        jSONObject.put("login_platform", str5);
        jSONObject.put("login_platform_list", str4);
        jSONObject.put("passport-sdk-version", 601138);
        jSONObject.put("sdkVersion", 2);
        C804750Vao.LIZ(str, jSONObject);
    }

    public static void onSendCodeEvent(String str, String str2, boolean z, int i, String str3, JSONObject jSONObject) throws JSONException {
        if (jSONObject == null) {
            try {
                jSONObject = new JSONObject();
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.sd.ac.mon.AccountMonitorUtil", "onSendCodeEvent", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return;
            }
        }
        jSONObject.put("sendcode_position", str2);
        if (!z) {
            jSONObject.put("result_value", 0);
            jSONObject.put("sendcode_error_code", i);
            jSONObject.put("sendcode_error_msg", str3);
        } else {
            jSONObject.put("result_value", 1);
        }
        jSONObject.put("passport-sdk-version", 601138);
        jSONObject.put("sdkVersion", 2);
        C804750Vao.LIZ(str, jSONObject);
    }

    public static void LIZIZ(String str, int i, String str2, String str3, String str4, boolean z, String str5, JSONObject jSONObject) throws JSONException {
        if (jSONObject == null) {
            try {
                jSONObject = new JSONObject();
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.sd.ac.mon.AccountMonitorUtil", "e", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return;
            }
        }
        jSONObject.put("platform", str3);
        jSONObject.put(Scene.SCENE_SERVICE, str4);
        if (!TextUtils.isEmpty(str2)) {
            jSONObject.put("urlpath", str2);
        }
        if (!z) {
            jSONObject.put("result", 0);
            jSONObject.put("errorCode", i);
            if (str5 != null) {
                jSONObject.put("errDesc", str5);
            }
        } else {
            jSONObject.put("result", 1);
        }
        jSONObject.put("passport-sdk-version", 601138);
        jSONObject.put("sdkVersion", 2);
        C804750Vao.LIZ(str, jSONObject);
    }
}
