package X;

import Y.ARunnableS36S1200000_10;
import android.app.Application;
import android.content.Intent;
import android.os.Build;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.model.PushCommonConfiguration;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.push.ThreadPlus;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.common.util.ToolUtils;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;

/* renamed from: X.0Hai, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C447970Hai {
    public static Map LIZIZ() {
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        C441120HBj.LIZIZ().LIZJ(map2);
        HashMap map3 = new HashMap();
        map3.putAll(map);
        map3.put("push_sdk_version", String.valueOf(30917));
        map3.put("push_sdk_version_name", "3.9.17-rc.0-bugfix");
        String str = (String) map2.get("install_id");
        if (!TextUtils.isEmpty(str)) {
            map3.put("iid", str);
        }
        String str2 = (String) map2.get("device_id");
        if (!TextUtils.isEmpty(str2)) {
            map3.put("device_id", str2);
        }
        String str3 = (String) map2.get(MiPushMessage.KEY_ALIAS);
        if (!TextUtils.isEmpty(str3)) {
            map3.put(MiPushMessage.KEY_ALIAS, str3);
        }
        C448060Har c448060Har = new C448060Har();
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        c448060Har.LIZ = appContextManager.getAppId();
        c448060Har.LJFF = appContextManager.getAppName();
        c448060Har.LJ = appContextManager.getChannel();
        c448060Har.LIZLLL = (int) appContextManager.getUpdateVersionCode();
        c448060Har.LIZIZ = (int) appContextManager.getVersionCode();
        c448060Har.LIZJ = appContextManager.getVersionName();
        C447950Hag c447950Hag = new C447950Hag((Application) appContextManager.getApplicationContext(), c448060Har);
        c447950Hag.LJJ = true;
        c447950Hag.LJJI = "push_sdk";
        c447950Hag.LJIIIIZZ = false;
        c447950Hag.LJIJ = 42000L;
        c447950Hag.LJIIZILJ = true;
        c447950Hag.LIZLLL = ToolUtils.getCurProcessName(appContextManager.getApplicationContext());
        String upperCase = "";
        c447950Hag.LJ = new C0HZU("");
        PushCommonConfiguration pushCommonConfigurationLIZ = c447950Hag.LIZ().LIZ();
        String networkAccessType = NetworkUtils.getNetworkAccessType(pushCommonConfigurationLIZ.mApplication);
        if (!TextUtils.isEmpty(networkAccessType)) {
            map3.put("ac", networkAccessType);
        }
        String str4 = pushCommonConfigurationLIZ.mChannel;
        if (str4 != null) {
            map3.put("channel", str4);
        }
        map3.put("aid", String.valueOf(pushCommonConfigurationLIZ.mAid));
        String str5 = pushCommonConfigurationLIZ.mAppName;
        if (str5 != null) {
            map3.put("app_name", str5);
        }
        map3.put("version_code", String.valueOf(pushCommonConfigurationLIZ.mVersionCode));
        map3.put("version_name", pushCommonConfigurationLIZ.mVersionName);
        map3.put("update_version_code", String.valueOf(pushCommonConfigurationLIZ.mUpdateVersionCode));
        map3.put("device_type", Build.MODEL);
        map3.put("device_brand", Build.BRAND);
        map3.put("device_manufacturer", Build.MANUFACTURER);
        map3.put("language", Locale.getDefault().getLanguage());
        map3.put("os_api", String.valueOf(Build.VERSION.SDK_INT));
        try {
            String strSubstring = Build.VERSION.RELEASE;
            if (strSubstring != null && strSubstring.length() > 10) {
                strSubstring = strSubstring.substring(0, 10);
            }
            map3.put("os_version", strSubstring);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.awe.int1.PushClickCallback", "getHttpCommonParams", "java/lang/Exception", ProfileManager.VERSION);
        }
        int dpi = UIUtils.getDpi(pushCommonConfigurationLIZ.mApplication);
        if (dpi > 0) {
            map3.put("dpi", String.valueOf(dpi));
        }
        map3.put("rom", com.ss.android.message.util.ToolUtils.LJIILL());
        String str6 = "android";
        map3.put("os", "android");
        map3.put("package", pushCommonConfigurationLIZ.mApplication.getPackageName());
        TimeZone timeZone = Calendar.getInstance().getTimeZone();
        if (timeZone != null) {
            map3.put("tz_offset", String.valueOf(timeZone.getOffset(com.ss.android.message.util.ToolUtils.LJFF()) / 1000));
            map3.put("tz_name", timeZone.getID());
        }
        String language = Locale.getDefault().getLanguage();
        if (!StringUtils.isEmpty(language)) {
            map3.put("language", language);
        }
        String country = Locale.getDefault().getCountry();
        if (!StringUtils.isEmpty(country)) {
            map3.put("region", country.toLowerCase());
        }
        try {
            String country2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getConfiguration().locale.getCountry();
            if (!TextUtils.isEmpty(country2)) {
                upperCase = country2.toUpperCase();
            }
            map3.put("country", upperCase);
            InterfaceC448890HcC interfaceC448890HcC = pushCommonConfigurationLIZ.mExtraParams;
            if (interfaceC448890HcC != null) {
                map3.putAll(((C448000Hal) interfaceC448890HcC).LIZ());
            }
            map3.put("rom_version", C0HI4.LIZJ);
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.awe.int1.PushClickCallback", "getHttpCommonParams", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (C0HI4.LJIIIIZZ()) {
            str6 = "harmony";
        }
        map3.put("os_detail_type", str6);
        String strLIZ = C0HI4.LIZ();
        if (!TextUtils.isEmpty(strLIZ)) {
            map3.put("extra_rom_version", strLIZ);
        }
        if (pushCommonConfigurationLIZ.mIsThroughMsgEncrypt) {
            map3.put("through_msg_encrypt", ProfileManager.VERSION);
        }
        return map3;
    }

    public final void LIZ(Intent intent) {
        CrashlyticsWrapper.log(4, "PushClickTrack", "callbackPushClick start");
        String stringExtra = intent.getStringExtra("push_body");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("message_body = ");
        sb.append(stringExtra);
        CrashlyticsWrapper.log(4, "PushClickTrack", StringBuilderCache.release(sb));
        ThreadPlus.runOnChildThread(new ARunnableS36S1200000_10(this, intent, stringExtra, 1));
    }
}
