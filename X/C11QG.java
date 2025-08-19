package X;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.socialbase.appdownloader.AppDownloadUtils;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import org.json.JSONObject;

/* renamed from: X.11QG, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C11QG {
    public static boolean LIZ(Context context, JSONObject jSONObject, DownloadInfo downloadInfo) {
        int iOptInt;
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("download_settings");
        if (jSONObjectOptJSONObject != null) {
            if (jSONObjectOptJSONObject.optBoolean("live_download_get_install_status_parse_package_info", false)) {
                return AppDownloadUtils.isApkInstalled(context, downloadInfo);
            }
            if (downloadInfo.getAppVersionCode() <= 0 && (iOptInt = jSONObject.optInt("version_code", 0)) > 0) {
                downloadInfo.setAppVersionCode(iOptInt);
            }
            String packageName = downloadInfo.getPackageName();
            int appVersionCode = downloadInfo.getAppVersionCode();
            try {
                PackageInfo packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(context.getPackageManager(), packageName, 16384);
                if (packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo != null && context != null && !TextUtils.isEmpty(packageName)) {
                    try {
                        PackageManager packageManager = context.getPackageManager();
                        if (packageManager != null) {
                            if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getLaunchIntentForPackage(packageManager, packageName) != null && appVersionCode <= packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo.versionCode) {
                                return true;
                            }
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.gam1.ba.apk2", "isapkins3blauint2", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }
            } catch (PackageManager.NameNotFoundException e2) {
                CatcherTrace.reportThrowable(e2, "c.b.gam1.ba.apk2", "gpaci", "android/content/pm/PackageManager$NameNotFoundException", ProfileManager.VERSION);
                return false;
            }
        }
        return false;
    }
}
