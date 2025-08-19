package X;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0HUE, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HUE {
    public static final /* synthetic */ int LIZ = 0;

    public static PackageInfo LIZ(Context context, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (str != null) {
            try {
                PackageInfo packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(context.getPackageManager(), str, 0);
                if (packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo != null) {
                    return packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo;
                }
            } catch (PackageManager.NameNotFoundException e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.u.ah.uti.ap.pac1", "gpaci", "android/content/pm/PackageManager$NameNotFoundException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        return null;
    }
}
