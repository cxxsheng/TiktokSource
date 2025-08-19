package X;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashSet;
import java.util.Set;

/* renamed from: X.0H9Z, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0H9Z {
    public static volatile boolean LIZ;
    public static final Set<String> LIZIZ = new HashSet();

    public static void LIZ(Context context) {
        ServiceInfo[] serviceInfoArr;
        try {
            PackageInfo packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(context.getPackageManager(), context.getPackageName(), 4);
            if (packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo != null && (serviceInfoArr = packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo.services) != null) {
                C0H7U.LIZIZ(context);
                String str = C0H7U.LIZ;
                C0H7U.LIZIZ(context);
                String str2 = C0H7U.LIZIZ;
                for (ServiceInfo serviceInfo : serviceInfoArr) {
                    if (serviceInfo != null && (TextUtils.equals(str, serviceInfo.processName) || TextUtils.equals(str2, serviceInfo.processName))) {
                        ((HashSet) LIZIZ).add(serviceInfo.name);
                    }
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.im.dow5.pus25", "inpuspro49com26loc4", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public static boolean LIZIZ(Context context, Intent intent) {
        ServiceInfo serviceInfo;
        if (context != null && intent != null) {
            try {
                ResolveInfo resolveInfoResolveService = context.getPackageManager().resolveService(intent, 0);
                if (resolveInfoResolveService == null || (serviceInfo = resolveInfoResolveService.serviceInfo) == null) {
                    return false;
                }
                String str = serviceInfo.processName;
                C0H7U.LIZIZ(context);
                if (!TextUtils.equals(C0H7U.LIZ, str)) {
                    C0H7U.LIZIZ(context);
                    if (!TextUtils.equals(C0H7U.LIZIZ, str)) {
                        return false;
                    }
                }
                return true;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.im.dow5.pus25", "res5puscom2", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        return false;
    }
}
