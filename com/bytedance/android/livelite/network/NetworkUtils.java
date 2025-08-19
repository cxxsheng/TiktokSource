package com.bytedance.android.livelite.network;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.telephony.TelephonyManager;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class NetworkUtils {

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

    public static NetworkType LIZ(Context context) {
        try {
            NetworkInfo networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo((ConnectivityManager) context.getSystemService("connectivity"));
            if (networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo != null && networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo.isAvailable()) {
                int type = networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo.getType();
                if (1 == type) {
                    return NetworkType.WIFI;
                }
                if (type == 0) {
                    Object systemService = context.getApplicationContext().getSystemService("phone");
                    Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.telephony.TelephonyManager");
                    Integer numValueOf = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_telephony_TelephonyManagerLancet_getNetworkType((TelephonyManager) systemService));
                    if (numValueOf == null) {
                        return NetworkType.MOBILE;
                    }
                    int iIntValue = numValueOf.intValue();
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
            CatcherTrace.reportThrowable(th, "c.b.a.liv12.n.net4", "gnetty", "java/lang/Throwable", ProfileManager.VERSION);
            return NetworkType.MOBILE;
        }
    }
}
