package X;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0H7E, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0H7E {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(Context context, String str) {
        if (context != null && str != null) {
            try {
                PackageInfo packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(context.getPackageManager(), str, 0);
                if (packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo != null) {
                    boolean z = packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo.applicationInfo.enabled;
                    if (!z) {
                        if (!TextUtils.isEmpty(packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo.versionName)) {
                            return true;
                        }
                    }
                    return z;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.ta.activation.ut.AppInstallUtils", "isins3app", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return false;
    }
}
