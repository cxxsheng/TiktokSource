package X;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Build;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0H7F, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0H7F {
    public static Map LIZ(Context context, List pkgList) {
        int i;
        Intrinsics.checkNotNullParameter(pkgList, "pkgList");
        Intrinsics.checkNotNullParameter(context, "context");
        Context applicationContext = context.getApplicationContext();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        try {
            Iterator it = pkgList.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                if (!TextUtils.isEmpty(str)) {
                    try {
                        PackageInfo packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(applicationContext.getPackageManager(), str, 0);
                        if (packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo != null) {
                            if (Build.VERSION.SDK_INT >= 28) {
                                linkedHashMap2.put("version_code", String.valueOf(packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo.getLongVersionCode()));
                            } else {
                                linkedHashMap2.put("version_code", String.valueOf(packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo.versionCode));
                            }
                            linkedHashMap2.put("version_name", packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo.versionName);
                            if (packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo.applicationInfo.enabled) {
                                i = 1;
                            } else {
                                i = 0;
                            }
                            linkedHashMap2.put("is_install", Integer.valueOf(i));
                        } else {
                            linkedHashMap2.put("is_install", 0);
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ut.SearchApkTools", "checkAppsInfo", "java/lang/Exception", ProfileManager.VERSION);
                        linkedHashMap2.put("is_install", 0);
                    }
                }
                linkedHashMap.put(str, linkedHashMap2);
            }
            return linkedHashMap;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ut.SearchApkTools", "checkAppsInfo", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }
}
