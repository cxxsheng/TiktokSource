package X;

import android.app.Application;
import android.hardware.fingerprint.FingerprintManager;
import android.os.Build;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.android.ttcjpaysdk.base.ktextension.KtSafeMethodExtensionKt;
import com.bytedance.caijing.sdk.infra.base.version.CJVersionKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.deviceregister.DeviceRegisterManager;
import com.xiaomi.mipush.sdk.Constants;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.11Va, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19552711Va {
    public static final /* synthetic */ int LIZ = 0;

    public static String LJ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CJPay-");
        sb.append(CJVersionKt.getCJ_VERSION_NAME());
        sb.append("-Android");
        sb.append(Build.VERSION.RELEASE);
        sb.append('-');
        sb.append(AppContextManager.INSTANCE.getStringAppName());
        sb.append('-');
        sb.append(UIUtils.getScreenHeight(ApplicationHolder.getApplication()));
        sb.append('_');
        sb.append(UIUtils.getScreenWidth(ApplicationHolder.getApplication()));
        sb.append('_');
        sb.append(Build.MODEL);
        return StringBuilderCache.release(sb);
    }

    public static JSONObject LIZIZ(List fields) throws JSONException {
        Intrinsics.checkNotNullParameter(fields, "fields");
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("version", 20);
            jSONObject.put("type1", 2);
            jSONObject.put("type2", 1);
            jSONObject.put("check", 0);
            jSONObject.put("fields", KtSafeMethodExtensionKt.toJsonArray(fields));
            return jSONObject;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.cjp.pre1.cjr", "genc1par", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }

    @JvmStatic
    public static final String LIZJ(String methodName) {
        Intrinsics.checkNotNullParameter(methodName, "methodName");
        if (TextUtils.isEmpty(methodName)) {
            return "https://webcast.amemv.com/gateway-bytepay";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://webcast.amemv.com/gateway-bytepay");
        sb.append('/');
        sb.append(new Regex("\\.").replace(methodName, "/"));
        return StringBuilderCache.release(sb);
    }

    public static String LIZ(NetworkUtils.NetworkType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        switch (C1A2W.LIZ[type.ordinal()]) {
            case 1:
            case 2:
                return "null";
            case 3:
                return "mobile";
            case 4:
                return "2G";
            case 5:
            case 6:
            case 7:
                return "3G";
            case 8:
                return "4G";
            case 9:
                return "5G";
            case 10:
            case 11:
            case 12:
                return "wifi";
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    @JvmStatic
    public static final Map LIZLLL(Map map) throws JSONException {
        String strEncode;
        HashMap map2 = new HashMap();
        String str = "";
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("os", "android");
            boolean z = false;
            jSONObject.put("is_h5", false);
            jSONObject.put("cj_sdk_version", CJVersionKt.getCJ_VERSION_NAME());
            jSONObject.put("aid", String.valueOf(AppContextManager.INSTANCE.getAppId()));
            jSONObject.put("ua", LJ());
            jSONObject.put("lang", "zh-Hans");
            jSONObject.put("device_id", DeviceRegisterManager.getDeviceId());
            Application application = ApplicationHolder.getApplication();
            Intrinsics.checkNotNullExpressionValue(application, "getApplication(...)");
            try {
                FingerprintManager fingerprintManager = (FingerprintManager) application.getSystemService(FingerprintManager.class);
                if (fingerprintManager != null && fingerprintManager.hasEnrolledFingerprints()) {
                    if (fingerprintManager.isHardwareDetected()) {
                        z = true;
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.cjp.pre1.cjr", "issupfin8pri3", "java/lang/Exception", ProfileManager.VERSION);
            }
            if (z) {
                jSONObject.put("bio_type", 1);
            }
            jSONObject.put("os_version", Build.VERSION.SDK_INT);
            jSONObject.put("vendor", Build.MANUFACTURER);
            jSONObject.put("model", Build.MODEL);
            NetworkUtils.NetworkType networkTypeFast = NetworkUtils.getNetworkTypeFast(ApplicationHolder.getApplication());
            Intrinsics.checkNotNullExpressionValue(networkTypeFast, "getNetworkTypeFast(...)");
            jSONObject.put("net_type", LIZ(networkTypeFast));
            AppContextManager appContextManager = AppContextManager.INSTANCE;
            jSONObject.put(Constants.EXTRA_KEY_APP_VERSION, appContextManager.getVersionCode());
            jSONObject.put("app_name", appContextManager.getStringAppName());
            jSONObject.put("app_update_version", String.valueOf(appContextManager.getUpdateVersionCode()));
            jSONObject.put("is_sdk_standard", ProfileManager.VERSION);
            try {
                strEncode = URLEncoder.encode(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject), "UTF-8");
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.cjp.pre1.cjr", "budev1iheap", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                strEncode = "";
            }
            Intrinsics.checkNotNull(strEncode);
            str = strEncode;
        } catch (JSONException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.cjp.pre1.cjr", "budev1iheap", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
        }
        map2.put("devinfo", str);
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                map2.put(entry.getKey(), entry.getValue());
            }
        }
        return map2;
    }
}
