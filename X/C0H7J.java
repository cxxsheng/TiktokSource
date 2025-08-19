package X;

import android.content.Context;
import android.content.pm.PackageManager;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0H7J, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0H7J {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(Context context, String packageName) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        try {
            if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(context.getPackageManager(), packageName, 0) == null) {
                return false;
            }
            return true;
        } catch (PackageManager.NameNotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sha10.ut.pac3", "chins3", "android/content/pm/PackageManager$NameNotFoundException", ProfileManager.VERSION);
            return false;
        }
    }
}
