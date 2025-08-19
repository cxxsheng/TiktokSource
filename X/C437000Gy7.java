package X;

import android.content.Context;
import android.net.ConnectivityManager;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0Gy7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C437000Gy7 {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(Object obj) {
        if (obj != null && (obj instanceof Context)) {
            try {
                Object systemService = ((Context) obj).getSystemService("connectivity");
                if (systemService != null) {
                    return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo((ConnectivityManager) systemService).isConnected();
                }
                throw new NullPointerException("null cannot be cast to non-null type android.net.ConnectivityManager");
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.u.eff1.uti.NetStatusChecker", "isNetworkConnected", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return false;
    }
}
