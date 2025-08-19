package X;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.framwork.core.sdkmonitor.SDKMonitor;
import com.bytedance.framwork.core.sdkmonitor.SDKMonitorUtils;
import com.bytedance.grecorder.base.GRecorderSDK;
import com.bytedance.grecorder.base.log.RecorderLog;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0wp2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1799610wp2 {
    public static final SDKMonitor LIZ = SDKMonitorUtils.getInstance("3060");
    public static String LIZIZ;

    public static void onResumeEvent(int i, String str, String str2, String str3) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("track_id", str2);
            if (!TextUtils.isEmpty(str)) {
                jSONObject.put("message", str);
            }
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("type", str3);
            jSONObject2.put("status", i);
            LIZ("grecorder_graphics_resume", jSONObject2, null, jSONObject);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.gre3.ba.mon.Monitor", "onResumeEvent", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static void onStartEvent(int i, String str, String str2, String str3) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("track_id", str2);
            if (!TextUtils.isEmpty(str)) {
                jSONObject.put("message", str);
            }
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("type", str3);
            jSONObject2.put("status", i);
            LIZ("grecorder_graphics_start", jSONObject2, null, jSONObject);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.gre3.ba.mon.Monitor", "onStartEvent", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static void onStopEvent(int i, String str, String str2, String str3) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("track_id", str2);
            if (!TextUtils.isEmpty(str)) {
                jSONObject.put("message", str);
            }
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("type", str3);
            jSONObject2.put("status", i);
            LIZ("grecorder_graphics_stop", jSONObject2, null, jSONObject);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.gre3.ba.mon.Monitor", "onStopEvent", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static void onUnityStartEvent(int i, String str, String str2, String str3) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("track_id", str3);
            if (!TextUtils.isEmpty(str2)) {
                jSONObject.put("message", str2);
            }
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("type", str);
            jSONObject2.put("status", i);
            LIZ("unity_recorder_start", jSONObject2, null, jSONObject);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.gre3.ba.mon.Monitor", "onUnityStartEvent", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static void onUnityStopEvent(int i, String str, String str2, String str3) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("track_id", str3);
            if (!TextUtils.isEmpty(str2)) {
                jSONObject.put("message", str2);
            }
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("type", str);
            jSONObject2.put("status", i);
            LIZ("unity_recorder_stop", jSONObject2, null, jSONObject);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.gre3.ba.mon.Monitor", "onUnityStopEvent", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static void LIZ(String str, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
        String str2;
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        try {
            Context context = GRecorderSDK.LIZ;
            if (context != null) {
                if (LIZIZ == null) {
                    try {
                        PackageManager packageManager = context.getPackageManager();
                        str2 = (String) packageManager.getApplicationLabel(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo(packageManager, context.getPackageName(), 0));
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.gre3.ba.mon.Monitor", "gapp2na", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        str2 = null;
                    }
                    LIZIZ = str2;
                }
                jSONObject.put(Constants.PACKAGE_NAME, GRecorderSDK.LIZ.getPackageName());
                jSONObject.put("app_name", LIZIZ);
                jSONObject.put("game_name", GRecorderSDK.LIZJ);
                jSONObject.put("manufacturer", Build.MANUFACTURER);
                jSONObject.put("model", Build.MODEL);
                jSONObject.put("sdk_version_name", "0.1.28-rc.4-sc-bugfix-2");
            }
        } catch (JSONException e2) {
            CatcherTrace.reportThrowable(e2, "c.b.gre3.ba.mon.Monitor", "moe", "org/json/JSONException", ProfileManager.VERSION);
        }
        if (C1799990wpe.LIZ()) {
            try {
                JSONObject jSONObject4 = new JSONObject();
                jSONObject4.put("event_name", str);
                jSONObject4.put("category", jSONObject);
                jSONObject4.put("metric", jSONObject2);
                jSONObject4.put(MiPushMessage.KEY_EXTRA, jSONObject3);
                if (RecorderLog.LIZJ()) {
                    RecorderLog.LIZ("MonitorLog", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject4));
                }
            } catch (JSONException e3) {
                CatcherTrace.reportThrowable(e3, "c.b.gre3.ba.mon.Monitor", "l", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
        LIZ.monitorEvent(str, jSONObject, jSONObject2, jSONObject3);
    }
}
