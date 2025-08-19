package X;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.framwork.core.sdkmonitor.SDKMonitor;
import com.bytedance.framwork.core.sdkmonitor.SDKMonitorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0w4M, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1770670w4M {
    public static SDKMonitor LIZ() {
        try {
            return SDKMonitorUtils.getInstance("1357");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.ttve.mon.ColCompat", "gmo", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }

    public static void LIZJ(int i, String str, JSONObject jSONObject) {
        if (jSONObject == null) {
            try {
                jSONObject = new JSONObject();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.ttve.mon.ColCompat", "mostaanddu", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        if (LIZ() != null) {
            LIZ().monitorStatusAndDuration(str, i, jSONObject, null);
        }
    }

    public static void LIZIZ(Context context, String str, String str2, String str3) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("device_id", str);
            try {
                jSONObject.put(Constants.EXTRA_KEY_APP_VERSION, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(context.getPackageManager(), context.getPackageName(), 128).versionName);
            } catch (PackageManager.NameNotFoundException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.ttve.mon.mon12", "generateHeaderInfo", "android/content/pm/PackageManager$NameNotFoundException", ProfileManager.VERSION);
                jSONObject.put(Constants.EXTRA_KEY_APP_VERSION, "vesdk:19.6.0.282");
            }
            jSONObject.put("ve_version", "19.6.0.282");
            jSONObject.put("effect_version", "1960282_sourcecode_9d7a0ae8c6d");
            jSONObject.put("model", Build.MODEL);
            jSONObject.put("channel", "19.6.0.282-d");
            jSONObject.put(Constants.PACKAGE_NAME, context.getPackageName());
            jSONObject.put("user_id", str2);
            jSONObject.put("version_code", str3);
        } catch (JSONException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.ttve.mon.mon12", "generateHeaderInfo", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
        }
        SDKMonitorUtils.initMonitor(context, "1357", jSONObject, new SDKMonitor.IGetExtendParams() { // from class: X.0w4N
            @Override // com.bytedance.framwork.core.sdkmonitor.SDKMonitor.IGetExtendParams
            public final String getSessionId() {
                return null;
            }

            @Override // com.bytedance.framwork.core.sdkmonitor.SDKMonitor.IGetExtendParams
            public final Map<String, String> getCommonParams() {
                HashMap map = new HashMap();
                map.put("effect_version", "1960282_sourcecode_9d7a0ae8c6d");
                return map;
            }
        });
    }
}
