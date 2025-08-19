package com.bytedance.android.gamecp.common.utils;

import X.C19601911fq;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.telephony.TelephonyManager;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.bpea.basics.Cert;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.bpea.entry.api.device.info.TelephonyManagerEntry;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class NetworkUtils {
    public static final TokenCert LIZ = TokenCert.with("bpea-live_networkutils_get_network_type");

    public enum NetworkType {
        NONE(0),
        MOBILE(1),
        MOBILE_2G(2),
        MOBILE_3G(3),
        WIFI(4),
        MOBILE_4G(5),
        MOBILE_5G(6);

        public final int nativeInt;

        public int getValue() {
            return this.nativeInt;
        }

        NetworkType(int i) {
            this.nativeInt = i;
        }
    }

    static {
        TokenCert.with("bpea-live_networkutils_get_network_operator");
    }

    public static boolean LIZJ(Context context) {
        NetworkType networkTypeLIZIZ = LIZIZ(context, LIZ);
        if (NetworkType.MOBILE_2G != networkTypeLIZIZ && NetworkType.MOBILE_3G != networkTypeLIZIZ && NetworkType.MOBILE_4G != networkTypeLIZIZ && NetworkType.MOBILE_5G != networkTypeLIZIZ && NetworkType.MOBILE != networkTypeLIZIZ) {
            return false;
        }
        return true;
    }

    public static String LIZ(NetworkType networkType) {
        try {
            switch (C19601911fq.LIZ[networkType.ordinal()]) {
            }
            return "";
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.com.ut.net4", "gnetacc2ty", "java/lang/Exception", ProfileManager.VERSION);
            return "";
        }
    }

    public static boolean LJ(Context context) {
        try {
            NetworkInfo networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo((ConnectivityManager) context.getSystemService("connectivity"));
            if (networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo == null) {
                return false;
            }
            if (!networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo.isAvailable()) {
                return false;
            }
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.com.ut.net4", "isnetava", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    public static boolean LJFF(Context context) {
        try {
            NetworkInfo networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo((ConnectivityManager) context.getSystemService("connectivity"));
            if (networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo == null || !networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo.isAvailable()) {
                return false;
            }
            if (1 != networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo.getType()) {
                return false;
            }
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.com.ut.net4", "iswif", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    public static boolean LIZLLL(Context context, TokenCert tokenCert) {
        NetworkType networkTypeLIZIZ = LIZIZ(context, tokenCert);
        if (NetworkType.MOBILE_2G != networkTypeLIZIZ && NetworkType.MOBILE_3G != networkTypeLIZIZ && NetworkType.MOBILE_4G != networkTypeLIZIZ && NetworkType.MOBILE_5G != networkTypeLIZIZ && NetworkType.MOBILE != networkTypeLIZIZ) {
            return false;
        }
        return true;
    }

    public static NetworkType LIZIZ(Context context, Cert cert) {
        try {
            NetworkInfo networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo((ConnectivityManager) context.getSystemService("connectivity"));
            if (networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo != null && networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo.isAvailable()) {
                int type = networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo.getType();
                if (1 == type) {
                    return NetworkType.WIFI;
                }
                if (type == 0) {
                    Object systemService = HostProxy.getHostService().getHostContext().getAppContext().getSystemService("phone");
                    Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.telephony.TelephonyManager");
                    Integer networkType = TelephonyManagerEntry.Companion.getNetworkType((TelephonyManager) systemService, cert);
                    if (networkType == null) {
                        return NetworkType.MOBILE;
                    }
                    int iIntValue = networkType.intValue();
                    if (iIntValue != 20) {
                        switch (iIntValue) {
                            case 1:
                            case 2:
                            case 4:
                            case 7:
                            case 11:
                                return NetworkType.MOBILE_2G;
                            case 3:
                            case 5:
                            case 6:
                            case 8:
                            case 9:
                            case 10:
                            case 12:
                            case 14:
                            case 15:
                                return NetworkType.MOBILE_3G;
                            case 13:
                                return NetworkType.MOBILE_4G;
                            default:
                                return NetworkType.MOBILE;
                        }
                    }
                    return NetworkType.MOBILE_5G;
                }
                return NetworkType.MOBILE;
            }
            return NetworkType.NONE;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.g.com.ut.net4", "gnetty", "java/lang/Throwable", ProfileManager.VERSION);
            return NetworkType.MOBILE;
        }
    }
}
