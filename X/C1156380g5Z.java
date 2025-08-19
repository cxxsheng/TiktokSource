package X;

import android.net.Uri;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ttnet.TTNetInit;
import com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatConfigManager;
import com.bytedance.ug.sdk.luckydog.service.ILuckyDogEventSampleService;
import com.bytedance.ug.sdk.luckydog.service.ILuckyDogService;
import com.bytedance.ug.sdk.service.UgServiceMgr;
import com.bytedance.ug.sdk.tools.lifecycle.LifecycleSDK;
import com.tt.miniapphost.AppbrandHostConstants;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.io.File;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0g5Z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1156380g5Z {
    public static void LJIIL() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("recognize_type", "cutting");
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.im.mo.LuckyCatEvent", "sendReconizeInviteCodeEvent", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        onAppLogEvent("recognize_invite_code", jSONObject);
        onAppLogEvent("ug_sdk_luckycat_recognize_invite_code", jSONObject);
    }

    public static void LJIILL() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("recognize_type", "cutting");
            jSONObject.put("is_succ", "succ");
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.im.mo.LuckyCatEvent", "sendUploadInviteSuccessEvent", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        onAppLogEvent("ug_sdk_luckycat_invite_code_submit", jSONObject);
    }

    public static void LJIIIZ(String str) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("key", str);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.im.mo.LuckyCatEvent", "sendOtherDialogClickEvent", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        onAppLogEvent("ug_sdk_luckycat_other_dialog_click", jSONObject);
    }

    public static void LJIIJ(String str) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("key", str);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.im.mo.LuckyCatEvent", "sendOtherDialogCloseEvent", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        onAppLogEvent("ug_sdk_luckycat_other_dialog_close", jSONObject);
    }

    public static void LJIIJJI(String str) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("key", str);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.im.mo.LuckyCatEvent", "sendOtherDialogShowEvent", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        onAppLogEvent("ug_sdk_luckycat_other_dialog_show", jSONObject);
    }

    public static void LJFF(boolean z) throws JSONException {
        String str;
        JSONObject jSONObject = new JSONObject();
        if (z) {
            str = "succ";
        } else {
            str = "fail";
        }
        try {
            jSONObject.put("is_succ", str);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.im.mo.LuckyCatEvent", "sendInitJsBridgeEvent", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        onAppLogEvent("ug_sdk_luckcyat_init_jsbrdige", jSONObject);
    }

    public static void onAppLogEvent(String str, JSONObject jSONObject) {
        onAppLogEvent(str, jSONObject, true);
    }

    public static void LIZLLL(String str, String str2) {
        String.format("reportLuckServiceUsed call, type: %s, schema: %s", str, str2);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("type", str);
            onAppLogEvent("luckydog_service_rate", jSONObject);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.im.mo.LuckyCatEvent", "rluc2seruse2", "java/lang/Throwable", ProfileManager.VERSION);
            th.getLocalizedMessage();
        }
    }

    public static void LJIILIIL(String str, String str2) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("from", str);
            jSONObject.put("error", str2);
            jSONObject.put("red_packet_position", str);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.im.mo.LuckyCatEvent", "sendShowRedPacketError", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        onAppLogEvent("ug_sdk_luckycat_big_red_packet_show_error", jSONObject);
    }

    public static void LJIILJJIL(int i, boolean z) throws JSONException {
        String strValueOf;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("recognize_type", "cutting");
            jSONObject.put("enter_from", "auto");
            if (z) {
                strValueOf = "succ";
            } else {
                strValueOf = String.valueOf(i);
            }
            jSONObject.put("is_succ", strValueOf);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.im.mo.LuckyCatEvent", "sendUploadInviteCodeEvent", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        onAppLogEvent("invite_code_submit", jSONObject);
    }

    public static void LIZ(JSONObject jSONObject, C1156400g5b c1156400g5b) {
        if (c1156400g5b == null) {
            try {
                jSONObject.put("template_from", "error_template_info_null");
                jSONObject.put("template_size", -1);
                return;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.im.mo.LuckyCatEvent", "appendTemplateResourceInfo", "java/lang/Throwable", ProfileManager.VERSION);
                return;
            }
        }
        try {
            String str = c1156400g5b.LIZIZ;
            if (TextUtils.isEmpty(str)) {
                jSONObject.put("template_from", "error_template_from_null");
            } else {
                jSONObject.put("template_from", str);
            }
            String str2 = c1156400g5b.LIZ;
            if (!TextUtils.isEmpty(str2)) {
                File file = new File(str2);
                if (file.exists() && file.canRead()) {
                    jSONObject.put("template_size", file.length());
                } else {
                    jSONObject.put("template_size", -3);
                }
            } else {
                jSONObject.put("template_size", -2);
            }
            long j = c1156400g5b.LIZJ;
            if (j > 0) {
                jSONObject.put("template_version", j);
            }
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.ug.sd.lu.im.mo.LuckyCatEvent", "appendTemplateResourceInfo", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public static void LIZIZ(String str, boolean z) {
        try {
            String strLJFF = C1155470g46.LJFF(str);
            if (TextUtils.isEmpty(strLJFF)) {
                return;
            }
            String path = Uri.parse(strLJFF).getPath();
            if (TextUtils.isEmpty(path)) {
                return;
            }
            JSONObject jSONObject = new JSONObject();
            String str2 = "luckycat";
            if (z) {
                str2 = "ug";
            }
            jSONObject.put("container_name", str2);
            jSONObject.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, path);
            jSONObject.put("params_for_special", "luckydog_sdk");
            onAppLogEvent("luckydog_load_lynx_container", jSONObject);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.im.mo.LuckyCatEvent", "onContainerOpen", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public static void LJII(String str, boolean z) throws JSONException {
        int i;
        JSONObject jSONObject = new JSONObject();
        try {
            int i2 = 1;
            if (LuckyCatConfigManager.getInstance().isLogin()) {
                i = 1;
            } else {
                i = 0;
            }
            jSONObject.put("is_login", i);
            jSONObject.put("is_succ", "succ");
            if (!z) {
                i2 = 0;
            }
            jSONObject.put("is_show", i2);
            jSONObject.put("from", str);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.im.mo.LuckyCatEvent", "sendLuckydrawRequestSuccessEvent", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        onAppLogEvent("ug_sdk_luckycat_big_red_packet_request", jSONObject);
    }

    public static void LIZJ(String str, String str2, boolean z) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(Constants.PACKAGE_NAME, str);
            jSONObject.put("is_installed", z);
            if (TextUtils.isEmpty(str2)) {
                str2 = "unknown";
            }
            jSONObject.put(MiPushCommandMessage.KEY_REASON, str2);
            onAppLogEvent("ug_sdk_luckycat_app_install_status", jSONObject);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.im.mo.LuckyCatEvent", "reportAppInstallStatus", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public static void LJ(boolean z, int i, JSONObject jSONObject) throws JSONException {
        String str;
        if (jSONObject == null) {
            try {
                jSONObject = new JSONObject();
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.im.mo.LuckyCatEvent", "sendExcitingVideoAdRusult", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        if (z) {
            str = "succ";
        } else {
            str = "fail";
        }
        jSONObject.put("luckycat_sdk_is_succ", str);
        jSONObject.put("luckycat_sdk_error_code", i);
        onAppLogEvent("ug_sdk_luckycat_exciting_video_ad_result", jSONObject);
    }

    public static void LJI(int i, String str, String str2) throws JSONException {
        int i2;
        JSONObject jSONObject = new JSONObject();
        try {
            if (LuckyCatConfigManager.getInstance().isLogin()) {
                i2 = 1;
            } else {
                i2 = 0;
            }
            jSONObject.put("is_login", i2);
            jSONObject.put("is_succ", "fail");
            jSONObject.put("error_code", i);
            jSONObject.put("error_msg", str);
            jSONObject.put("from", str2);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.im.mo.LuckyCatEvent", "sendLuckydrawRequestErrorEvent", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        onAppLogEvent("ug_sdk_luckycat_big_red_packet_request", jSONObject);
    }

    public static void onAppLogEvent(String str, JSONObject jSONObject, boolean z) throws JSONException {
        JSONObject jSONObject2;
        Object obj;
        ILuckyDogEventSampleService iLuckyDogEventSampleService = (ILuckyDogEventSampleService) UgServiceMgr.get(ILuckyDogEventSampleService.class);
        if (iLuckyDogEventSampleService == null || iLuckyDogEventSampleService.allowReport(str)) {
            InterfaceC1159290gAG eventConfig = LuckyCatConfigManager.getInstance().getEventConfig();
            if (eventConfig != null) {
                if (jSONObject == null) {
                    jSONObject2 = new JSONObject();
                } else {
                    jSONObject2 = jSONObject;
                }
                if (z) {
                    try {
                        jSONObject2.put("params_for_special", "luckydog_sdk");
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.im.mo.LuckyCatEvent", "onAppLogEventReal", "org/json/JSONException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }
                ILuckyDogService iLuckyDogService = (ILuckyDogService) UgServiceMgr.get(ILuckyDogService.class);
                if (iLuckyDogService != null) {
                    jSONObject2.put("static_settings_version", iLuckyDogService.getStaticSettingVersionCode());
                    jSONObject2.put("dynamic_settings_version", iLuckyDogService.getDynamicSettingVersionCode());
                    jSONObject2.put("poll_settings_version", iLuckyDogService.getPollSettingVersionCode());
                }
                if (C1155490g48.LIZ().contains(str)) {
                    String str2 = "0";
                    if (!C1156290g5Q.LIZ()) {
                        obj = "0";
                    } else {
                        obj = ProfileManager.VERSION;
                    }
                    jSONObject2.put("first_open_app", obj);
                    if (!LifecycleSDK.LIZ()) {
                        str2 = ProfileManager.VERSION;
                    }
                    jSONObject2.put("startup_type", str2);
                    jSONObject2.put("device_score", C1156390g5a.LIZ());
                    jSONObject2.put("network_quality_info", TTNetInit.getEffectiveConnectionType());
                    jSONObject2.put("lucky_session_id", C1154970g3I.LIZJ());
                    jSONObject2.put("lucky_session_id_time", C1154970g3I.LIZLLL());
                }
                eventConfig.onAppLogEvent(str, jSONObject2);
            }
            try {
                if (LuckyCatConfigManager.getInstance().isDebug() && str != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.im.mo.LuckyCatEvent", "printAppLogEvent", "java/lang/Throwable", ProfileManager.VERSION);
                th.getMessage();
            }
        }
    }

    public static void LJIIIIZZ(int i, int i2, String str, String str2, String str3, String str4) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("task_key", str);
            jSONObject.put("ad_rit", str2);
            jSONObject.put("ad_alias_position", str3);
            jSONObject.put("index", i);
            jSONObject.put("error_code", i2);
            jSONObject.put("error_msg", str4);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.im.mo.LuckyCatEvent", "sendOneMoreExcitingVideoAd", "org/json/JSONException", ProfileManager.VERSION);
            e.getMessage();
        }
        onAppLogEvent("ug_sdk_luckydog_ad_done_data", jSONObject);
    }
}
