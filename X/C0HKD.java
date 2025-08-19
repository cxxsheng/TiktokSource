package X;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0HKD, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HKD {
    public static final String[] LIZ = {"unknown", "wifi", "mobile", "2g", "3g", "4g", "5g"};

    public static boolean LIZ() {
        NetworkInfo networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo;
        Context contextLJ = C1264990iuk.LJ();
        if (contextLJ == null) {
            return false;
        }
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) contextLJ.getSystemService("connectivity");
            if (connectivityManager == null || (networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo(connectivityManager)) == null) {
                return false;
            }
            if (!networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo.isAvailable()) {
                return false;
            }
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.cr.uti.Net", "isnetava", "java/lang/Exception", ProfileManager.VERSION);
            C1263980it7.LIZLLL(e);
        }
        return false;
    }
}
