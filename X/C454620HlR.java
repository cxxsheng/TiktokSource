package X;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.telephony.TelephonyManager;
import androidx.core.view.MotionEventCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0HlR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C454620HlR {
    public static int LIZ;

    public static boolean LJ(int i) {
        return (-1 == i || 6 == i || i == 0) ? false : true;
    }

    public static String LIZLLL(Context context) {
        switch (LIZIZ(context, false)) {
            case 1:
                return "mobile";
            case 2:
                return "2g";
            case 3:
                return "3g";
            case 4:
                return "4g";
            case 5:
                return "5g";
            case 6:
                return "wifi";
            default:
                return null;
        }
    }

    public static int LIZ(Context context) {
        int networkType;
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getApplicationContext().getSystemService("connectivity");
        Network[] allNetworks = connectivityManager.getAllNetworks();
        int length = allNetworks.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            NetworkInfo networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getNetworkInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getNetworkInfo(connectivityManager, allNetworks[i]);
            if (networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getNetworkInfo != null && networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getNetworkInfo.isConnected()) {
                networkType = networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getNetworkInfo.getType();
                if (networkType != 0) {
                }
                return 0;
            }
            i++;
        }
        TelephonyManager telephonyManager = (TelephonyManager) context.getApplicationContext().getSystemService("phone");
        InterfaceC444860HPt interfaceC444860HPtLJ = C1G1S.LJ();
        if (interfaceC444860HPtLJ != null) {
            networkType = interfaceC444860HPtLJ.getNetworkType(telephonyManager);
            switch (networkType) {
                case 0:
                    break;
                case 1:
                case 2:
                case 4:
                case 7:
                case 11:
                case 16:
                    return 2;
                case 3:
                case 5:
                case 6:
                case 8:
                case 9:
                case 10:
                case 12:
                case 14:
                case 15:
                case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                    return 3;
                case 13:
                    return 4;
                default:
                    return 1;
            }
        }
        return 0;
    }

    public static int LIZIZ(Context context, boolean z) {
        int iLIZJ = LIZJ(context, true, z);
        if (C1G1S.LIZ() && C1G1S.LIZ.LIZIZ && C1G1S.LIZ.LIZJ && iLIZJ == 6) {
            return 1;
        }
        return iLIZJ;
    }

    public static int LIZJ(Context context, boolean z, boolean z2) {
        NetworkCapabilities networkCapabilities;
        if (context == null) {
            C444500HOj.LIZ("getNetworkType(Context context, boolean moreInfo):context == null");
            return 0;
        }
        if (!z2) {
            return LIZ;
        }
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getApplicationContext().getSystemService("connectivity");
            Network networkCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetwork = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetwork(connectivityManager);
            if (networkCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetwork != null && (networkCapabilities = connectivityManager.getNetworkCapabilities(networkCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetwork)) != null) {
                if (networkCapabilities.hasTransport(0)) {
                    if (z) {
                        int iLIZ = LIZ(context);
                        LIZ = iLIZ;
                        return iLIZ;
                    }
                    LIZ = 1;
                    return 1;
                }
                if (networkCapabilities.hasTransport(1)) {
                    LIZ = 6;
                    return 6;
                }
            }
            NetworkInfo networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo(connectivityManager);
            if (networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo != null) {
                if (networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo.getType() == 1) {
                    LIZ = 6;
                    return 6;
                }
                if (networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo.getType() == 0) {
                    if (z) {
                        int iLIZ2 = LIZ(context);
                        LIZ = iLIZ2;
                        return iLIZ2;
                    }
                    LIZ = 1;
                    return 1;
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.sd.mobiledata.ut.net4", "gnetty", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        LIZ = -1;
        return -1;
    }
}
