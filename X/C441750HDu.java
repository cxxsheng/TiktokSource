package X;

import android.content.pm.PackageInfo;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.compliance_protection_business.teen_mode.service.TeenModeBusinessServiceImpl;
import com.ss.android.ugc.aweme.utils.PrivacyPolicyAgreementUtils;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0HDu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C441750HDu {
    public static final C441750HDu LIZ = new C441750HDu();

    public static boolean LIZ(String packageName) {
        PackageInfo packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo;
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        boolean zIsUserAgreePrivacyPolicy = PrivacyPolicyAgreementUtils.isUserAgreePrivacyPolicy();
        boolean zIsGuestMode = ComplianceServiceProvider.businessService().isGuestMode();
        boolean zIsTeenModeOn = TeenModeBusinessServiceImpl.LIZLLL().isTeenModeOn();
        if (zIsUserAgreePrivacyPolicy && !zIsGuestMode && !zIsTeenModeOn) {
            try {
                packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(AppContextManager.INSTANCE.getApplicationContext().getPackageManager(), packageName, 0);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.ug.leg.api.des.ut.min163", "chapkdow4", "java/lang/Exception", ProfileManager.VERSION);
                packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo = null;
            }
            if (packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo == null) {
                ALog.i("DesktopAppUtils", "package " + packageName + " is not installed");
                return false;
            }
            ALog.i("DesktopAppUtils", "package " + packageName + " has installed");
            return true;
        }
        ALog.i("DesktopAppUtils", "isUserAgreePrivacyPolicy:" + zIsUserAgreePrivacyPolicy + " isGuestMode:" + zIsGuestMode + "  isTeenModeOn:" + zIsTeenModeOn);
        return false;
    }
}
