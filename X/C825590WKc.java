package X;

import android.app.Activity;
import com.bytedance.bdturing.BdTuringConfig;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WKc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C825590WKc {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Activity activity, StringBuilder queryBuilder) {
        String appId;
        String language;
        String appName;
        String locale;
        String channel;
        String channel2;
        String appKey;
        String installId;
        String appVersion;
        String appVersion2;
        String deviceId;
        String name;
        int i;
        String appVersionCode;
        BdTuringConfig.RegionType regionType;
        Intrinsics.checkNotNullParameter(queryBuilder, "queryBuilder");
        C825670WKk c825670WKk = C0WBQ.LIZ;
        BdTuringConfig bdTuringConfig = c825670WKk.LIZ;
        String appVersion3 = null;
        if (bdTuringConfig != null) {
            appId = bdTuringConfig.getAppId();
        } else {
            appId = null;
        }
        C0WJV.LIZJ(queryBuilder, "aid", appId);
        if (bdTuringConfig != null) {
            language = bdTuringConfig.getLanguage();
        } else {
            language = null;
        }
        C0WJV.LIZJ(queryBuilder, "lang", language);
        if (bdTuringConfig != null) {
            appName = bdTuringConfig.getAppName();
        } else {
            appName = null;
        }
        C0WJV.LIZJ(queryBuilder, "app_name", appName);
        BdTuringConfig bdTuringConfig2 = c825670WKk.LIZ;
        if (bdTuringConfig2 != null) {
            locale = bdTuringConfig2.getLocale();
        } else {
            locale = null;
        }
        C0WJV.LIZJ(queryBuilder, "locale", locale);
        if (bdTuringConfig != null) {
            channel = bdTuringConfig.getChannel();
        } else {
            channel = null;
        }
        C0WJV.LIZJ(queryBuilder, "ch", channel);
        if (bdTuringConfig != null) {
            channel2 = bdTuringConfig.getChannel();
        } else {
            channel2 = null;
        }
        C0WJV.LIZJ(queryBuilder, "channel", channel2);
        if (bdTuringConfig != null) {
            appKey = bdTuringConfig.getAppKey();
        } else {
            appKey = null;
        }
        C0WJV.LIZJ(queryBuilder, "app_key", appKey);
        if (bdTuringConfig != null) {
            installId = bdTuringConfig.getInstallId();
        } else {
            installId = null;
        }
        C0WJV.LIZJ(queryBuilder, "iid", installId);
        if (bdTuringConfig != null) {
            appVersion = bdTuringConfig.getAppVersion();
        } else {
            appVersion = null;
        }
        C0WJV.LIZJ(queryBuilder, "vc", appVersion);
        if (bdTuringConfig != null) {
            appVersion2 = bdTuringConfig.getAppVersion();
        } else {
            appVersion2 = null;
        }
        C0WJV.LIZJ(queryBuilder, "app_verison", appVersion2);
        if (bdTuringConfig != null) {
            deviceId = bdTuringConfig.getDeviceId();
        } else {
            deviceId = null;
        }
        C0WJV.LIZJ(queryBuilder, "did", deviceId);
        if (bdTuringConfig != null && (regionType = bdTuringConfig.getRegionType()) != null) {
            name = regionType.getName();
        } else {
            name = null;
        }
        C0WJV.LIZJ(queryBuilder, "region", name);
        C825650WKi c825650WKi = C825650WKi.LIZ;
        int i2 = 1;
        if (C825650WKi.LJ("common").optInt("use_native_report", 0) == 1) {
            i = 1;
        } else {
            i = 0;
        }
        C0WJV.LIZIZ(queryBuilder, i, "use_native_report");
        if (C825650WKi.LJ("common").optInt("use_jsb_request", 0) != 1) {
            i2 = 0;
        }
        C0WJV.LIZIZ(queryBuilder, i2, "use_jsb_request");
        C0WJV.LIZIZ(queryBuilder, C825650WKi.LJIIIIZZ() ? 1 : 0, "verify_cancellable");
        C0WJV.LIZIZ(queryBuilder, C0WJV.LJII(activity), "orientation");
        C0WJV.LIZJ(queryBuilder, "resolution", C0WJV.LJIIIZ(activity));
        C0WJV.LIZJ(queryBuilder, "sdk_version", "4.0.2.cn");
        C0WJV.LIZJ(queryBuilder, "os_version", C825600WKd.LIZJ);
        C0WJV.LIZJ(queryBuilder, "device_brand", C825600WKd.LIZ);
        String str = C825600WKd.LIZIZ;
        C0WJV.LIZJ(queryBuilder, "device_model", str);
        C0WJV.LIZJ(queryBuilder, "os_name", "android");
        if (bdTuringConfig != null) {
            appVersionCode = bdTuringConfig.getAppVersionCode();
        } else {
            appVersionCode = null;
        }
        C0WJV.LIZJ(queryBuilder, "version_code", appVersionCode);
        if (bdTuringConfig != null) {
            appVersion3 = bdTuringConfig.getAppVersion();
        }
        C0WJV.LIZJ(queryBuilder, "version_name", appVersion3);
        C0WJV.LIZJ(queryBuilder, "device_type", str);
        C0WJV.LIZJ(queryBuilder, "device_platform", "android");
        C0WJV.LIZIZ(queryBuilder, 0, "os_type");
    }
}
