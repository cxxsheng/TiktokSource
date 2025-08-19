package X;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0jGy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1278770jGy {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(String str) {
        String str2 = "";
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        String lastPathSegment = Uri.parse(str).getLastPathSegment();
        if (!TextUtils.isEmpty(lastPathSegment)) {
            str2 = lastPathSegment;
        }
        Intrinsics.checkNotNull(str2);
        if (!StringsKt__StringsJVMKt.endsWith$default(str2, ".apk", false, 2, null)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str2);
            sb.append(".apk");
            return StringBuilderCache.release(sb);
        }
        return str2;
    }

    public static boolean LIZJ(Context context, String str) {
        if (str != null && context != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(context.getPackageManager(), str, 1);
                return true;
            } catch (PackageManager.NameNotFoundException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.g.com.ut.DownloadUtils", "isins3", "android/content/pm/PackageManager$NameNotFoundException", ProfileManager.VERSION);
                return false;
            }
        }
        return false;
    }

    public static boolean LIZIZ(int i, Context context, String str) {
        if (str != null && context != null && i > 0) {
            try {
                PackageInfo packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(context.getPackageManager(), str, 1);
                if (packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo != null) {
                    if (i > packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo.versionCode) {
                        return false;
                    }
                    return true;
                }
            } catch (PackageManager.NameNotFoundException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.g.com.ut.DownloadUtils", "isins3", "android/content/pm/PackageManager$NameNotFoundException", ProfileManager.VERSION);
            }
        }
        return false;
    }
}
