package X;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import org.json.JSONObject;

/* renamed from: X.14bt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20341814bt {
    public static volatile SharedPreferences LIZ;
    public static volatile JSONObject LIZIZ;

    public static SharedPreferences LIZ(Context context) {
        if (LIZ == null) {
            synchronized (C20341814bt.class) {
                if (LIZ == null && context != null) {
                    try {
                        LIZ = KevaSpAopHook.getSharedPreferences(context, "deep_link_settings_id", 0);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.ug.sd.dee.set1.ZlinkSettingsCacheHelper", "gins1", "java/lang/Throwable", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                    }
                }
            }
        }
        return LIZ;
    }

    public static JSONObject LIZIZ(Context context) {
        if (LIZIZ != null) {
            return LIZIZ;
        }
        SharedPreferences sharedPreferencesLIZ = LIZ(context);
        if (sharedPreferencesLIZ != null) {
            try {
                String string = sharedPreferencesLIZ.getString("deeplink_setting_data", "");
                if (!TextUtils.isEmpty(string)) {
                    LIZIZ = new JSONObject(string);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ug.sd.dee.set1.ZlinkSettingsCacheHelper", "getSettingsDataCache", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        if (LIZIZ == null) {
            LIZIZ = new JSONObject();
        }
        return LIZIZ;
    }
}
