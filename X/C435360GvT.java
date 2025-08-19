package X;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.os.Build;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0GvT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C435360GvT {
    public static boolean LIZ;
    public static ConnectivityManager LIZIZ;
    public static Network LIZJ;

    public static boolean LJI() {
        try {
            if (Build.VERSION.SDK_INT < 24) {
                return false;
            }
            if (LIZIZ == null) {
                return false;
            }
            return true;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.vid8.liv16.n.NetUtils", "preCheck", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return false;
        }
    }

    public static long LIZ() {
        Network network;
        try {
            if (!LJI() || (network = LIZJ) == null) {
                return -1L;
            }
            return LIZIZ(network);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.vid8.liv16.n.NetUtils", "getCellularNetId", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return -1L;
        }
    }

    public static void LJII() {
        try {
            if (!LJI()) {
                return;
            }
            for (Network network : LIZIZ.getAllNetworks()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getNetworkInfo(LIZIZ, network);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.vid8.liv16.n.NetUtils", "printAllNetworks", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    public static String LJ() {
        NetworkCapabilities networkCapabilities;
        try {
            if (!LJI()) {
                return "invalid";
            }
            Network networkCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetwork = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetwork(LIZIZ);
            if (networkCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetwork == null || (networkCapabilities = LIZIZ.getNetworkCapabilities(networkCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetwork)) == null || !networkCapabilities.hasCapability(12)) {
                return "none";
            }
            if (networkCapabilities.hasTransport(0)) {
                return "cellular";
            }
            if (networkCapabilities.hasTransport(1)) {
                return "wifi";
            }
            return "unknown";
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.vid8.liv16.n.NetUtils", "getTransportType", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return "none";
        }
    }

    public static int LIZJ(Context context) {
        try {
            NetworkInfo networkInfoLIZLLL = LIZLLL(context);
            if (networkInfoLIZLLL == null || !networkInfoLIZLLL.isAvailable()) {
                return -1;
            }
            return networkInfoLIZLLL.getType();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.vid8.liv16.n.NetUtils", "getNetType", "java/lang/Throwable", ProfileManager.VERSION);
            return -1;
        }
    }

    public static NetworkInfo LIZLLL(Context context) {
        try {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo((ConnectivityManager) context.getSystemService("connectivity"));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.vid8.liv16.n.NetUtils", "gneti", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }

    public static long LIZIZ(Network network) {
        if (network == null) {
            return 0L;
        }
        try {
            if (Build.VERSION.SDK_INT >= 24) {
                return network.getNetworkHandle();
            }
            return Integer.parseInt(network.toString());
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.vid8.liv16.n.NetUtils", "getNetId", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return 0L;
        }
    }

    public static void LJFF(Context context) {
        if (context == null) {
            return;
        }
        try {
            if (ContextCompat.checkSelfPermission(context, "android.permission.ACCESS_NETWORK_STATE") == 0 && Build.VERSION.SDK_INT >= 24 && LIZIZ == null) {
                LIZIZ = (ConnectivityManager) context.getSystemService("connectivity");
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.vid8.liv16.n.NetUtils", "in", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }
}
