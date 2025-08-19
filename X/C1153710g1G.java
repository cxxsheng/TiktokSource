package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckydog.api.ab.ABServiceManager;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger;
import com.bytedance.ug.sdk.luckydog.api.settings.ILuckyDogCommonSettingsService;
import com.bytedance.ug.sdk.luckydog.api.settings.commonsettings.api.ILuckyDogSettingsService;
import org.json.JSONObject;

/* renamed from: X.0g1G, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1153710g1G {
    public static JSONObject LIZ(ILuckyDogCommonSettingsService.Channel channel, String str) {
        JSONObject jSONObject;
        ILuckyDogCommonSettingsService iLuckyDogCommonSettingsService = (ILuckyDogCommonSettingsService) ABServiceManager.get(ILuckyDogSettingsService.class);
        if (iLuckyDogCommonSettingsService != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("data.common_info.");
            sb.append(str);
            Object settingsByKey = iLuckyDogCommonSettingsService.getSettingsByKey(channel, StringBuilderCache.release(sb));
            if ((settingsByKey instanceof JSONObject) && (jSONObject = (JSONObject) settingsByKey) != null) {
                return jSONObject;
            }
        }
        return new JSONObject();
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00c3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object LIZIZ(java.lang.String r11, java.lang.String r12) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 314
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1153710g1G.LIZIZ(java.lang.String, java.lang.String):java.lang.Object");
    }

    public static Object LIZJ(String str, String str2, String str3, String str4) {
        if (TextUtils.isEmpty(str2)) {
            return null;
        }
        try {
            Object objLIZIZ = LIZIZ(str, str2);
            LuckyDogLogger.d("ContainerHelper", "keyObject is " + objLIZIZ);
            if (TextUtils.isEmpty(str3)) {
                LuckyDogLogger.i("ContainerHelper", "return key content");
                return objLIZIZ;
            }
            if (TextUtils.isEmpty(objLIZIZ.toString())) {
                return null;
            }
            JSONObject jSONObject = (JSONObject) objLIZIZ;
            if (TextUtils.isEmpty(str4)) {
                LuckyDogLogger.i("ContainerHelper", "return subKey content");
                return jSONObject.opt(str3);
            }
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(str3);
            if (jSONObjectOptJSONObject == null) {
                return null;
            }
            LuckyDogLogger.i("ContainerHelper", "return subSubKey content");
            return jSONObjectOptJSONObject.opt(str4);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.api.js.ContainerHelper", "gset1d", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }
}
