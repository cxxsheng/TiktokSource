package X;

import android.content.pm.PackageManager;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.11Sc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19545111Sc {
    public static final float LIZ() {
        return C826900WPd.LJII() * 0.73f;
    }

    public static final boolean LIZIZ(String str) {
        boolean z = false;
        if (str == null) {
            return false;
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(HostProxy.getHostService().getHostContext().getAppContext().getPackageManager(), str, 1);
            z = true;
            return true;
        } catch (PackageManager.NameNotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.bu.gam2.gam166", "isins3", "android/content/pm/PackageManager$NameNotFoundException", ProfileManager.VERSION);
            return z;
        }
    }
}
