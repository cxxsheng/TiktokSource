package X;

import android.content.Context;
import android.content.pm.PackageManager;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PH5, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PH5 {
    public static final boolean LIZ(Context context, String packageName) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(context.getPackageManager(), packageName, 1);
            return true;
        } catch (PackageManager.NameNotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.bu.do.ai.isi", "isins3", "android/content/pm/PackageManager$NameNotFoundException", ProfileManager.VERSION);
            return false;
        }
    }
}
