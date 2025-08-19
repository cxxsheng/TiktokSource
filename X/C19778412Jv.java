package X;

import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.BdpBaseApp;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.bdpbase.util.CharacterUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.12Jv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19778412Jv {
    public static int LIZIZ(String str) {
        String strMd5Hex;
        if (TextUtils.isEmpty(str) || (strMd5Hex = CharacterUtils.md5Hex(str)) == null || TextUtils.isEmpty(strMd5Hex)) {
            return 0;
        }
        return strMd5Hex.hashCode();
    }

    public static boolean LIZJ(int i, String str) {
        PackageInfo packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(BdpBaseApp.getApplication().getPackageManager(), str, 0);
        } catch (PackageManager.NameNotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.app16.bdp86", "isappins3", "android/content/pm/PackageManager$NameNotFoundException", ProfileManager.VERSION);
            packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo = null;
        }
        if (packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo == null) {
            if (DebugUtil.DEBUGLOG) {
                BdpLogger.d("BdpDownloadUtils", "没有安装");
            }
            return false;
        }
        if (i > 0 && packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo.versionCode < i) {
            if (DebugUtil.DEBUGLOG) {
                BdpLogger.d("BdpDownloadUtils", "安装版本不是最新版本");
            }
            return false;
        }
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d("BdpDownloadUtils", "已经安装");
        }
        return true;
    }

    public static String LIZ(int i, String str, String str2, boolean z) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            C12K7 c12k7LIZ = C12K3.LIZ(z);
            if (LIZJ(i, str2)) {
                return "installed";
            }
            if (c12k7LIZ != null && !TextUtils.isEmpty(str)) {
                return c12k7LIZ.getDownloadStatus(str);
            }
        }
        return "unCreate";
    }
}
