package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.utils.PrivacyPolicyAgreementUtils;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0LGh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C544320LGh {
    public static final C544320LGh LIZ = new C544320LGh();
    public static final List<String> LIZIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"android.telephony.TelephonyManager#getLine1Number", "android.net.wifi.WifiInfo#getBSSID", "android.net.wifi.WifiInfo#getMacAddress", "android.telephony.TelephonyManager#getCellLocation", "android.telephony.TelephonyManager#getDeviceId", "android.telephony.TelephonyManager#getImei", "android.telephony.TelephonyManager#getSubscriberId", "android.telephony.TelephonyManager#getSimSerialNumber", "android.content.ClipboardManager#getPrimaryClip", "android.content.pm.PackageManager#getInstalledPackages", "android.content.pm.PackageManager#getInstalledApplications", "android.content.pm.PackageManager#queryIntentActivities"});
    public static final List<String> LIZJ = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"android.telephony.TelephonyManager#getLine1Number", "android.net.wifi.WifiInfo#getBSSID", "android.net.wifi.WifiInfo#getMacAddress", "android.telephony.TelephonyManager#getCellLocation", "android.telephony.TelephonyManager#getDeviceId", "android.telephony.TelephonyManager#getImei", "android.telephony.TelephonyManager#getSubscriberId", "android.telephony.TelephonyManager#getSimSerialNumber", "android.content.ClipboardManager#getPrimaryClip", "android.content.pm.PackageManager#getInstalledPackages", "android.content.pm.PackageManager#getInstalledApplications"});

    private final void getPrivacyApiInfo(String str) {
        try {
            IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).infoService().lancetService().systemApiPrivacyLancetTrace(str);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com6.bu.api.mon.too9", "gpri4apii", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public final void onApiCalledEvent(Map<String, Object> event) {
        String strReplace$default;
        String str = "";
        Intrinsics.checkNotNullParameter(event, "event");
        boolean zIsUserAgreePrivacyPolicy = PrivacyPolicyAgreementUtils.isUserAgreePrivacyPolicy();
        boolean zIsGuestMode = ComplianceServiceProvider.businessService().isGuestMode();
        if ((!zIsGuestMode) & zIsUserAgreePrivacyPolicy) {
            return;
        }
        try {
            Object obj = event.get("isIntercept");
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Boolean");
            if (((Boolean) obj).booleanValue()) {
                try {
                    Object obj2 = event.get("className");
                    Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.String");
                    strReplace$default = StringsKt__StringsJVMKt.replace$default((String) obj2, "/", ".", false, 4, (Object) null);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com6.bu.api.mon.too9", "oapical10e", "java/lang/Exception", ProfileManager.VERSION);
                    strReplace$default = "";
                }
                try {
                    Object obj3 = event.get("memberName");
                    Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type kotlin.String");
                    str = (String) obj3;
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.com6.bu.api.mon.too9", "oapical10e", "java/lang/Exception", ProfileManager.VERSION);
                }
                String str2 = strReplace$default + '#' + str;
                if (!zIsUserAgreePrivacyPolicy && LIZIZ.contains(str2)) {
                    getPrivacyApiInfo(str2);
                } else {
                    if (!zIsGuestMode || !LIZJ.contains(str2)) {
                        return;
                    }
                    getPrivacyApiInfo(str2);
                }
            }
        } catch (Exception e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.com6.bu.api.mon.too9", "oapical10e", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
