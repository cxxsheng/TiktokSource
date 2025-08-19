package X;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.telephony.TelephonyManager;
import com.GlobalProxyLancet;
import com.bytedance.bpea.basics.BPEAException;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.bpea.entry.api.device.info.TelephonyManagerEntry;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Hjt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C453660Hjt {
    @JvmStatic
    public static final int LIZ(Context context, String bpeaCert) {
        NetworkInfo.State state;
        NetworkInfo.State state2;
        TelephonyManager telephonyManager;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bpeaCert, "bpeaCert");
        Object systemService = context.getSystemService("connectivity");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
        NetworkInfo networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getNetworkInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getNetworkInfo((ConnectivityManager) systemService, 1);
        if (networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getNetworkInfo != null) {
            state = networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getNetworkInfo.getState();
        } else {
            state = null;
        }
        if (state != NetworkInfo.State.CONNECTED) {
            if (networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getNetworkInfo != null) {
                state2 = networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getNetworkInfo.getState();
            } else {
                state2 = null;
            }
            if (state2 != NetworkInfo.State.CONNECTING) {
                Object systemService2 = context.getSystemService("phone");
                if (systemService2 instanceof TelephonyManager) {
                    telephonyManager = (TelephonyManager) systemService2;
                } else {
                    telephonyManager = null;
                }
                if (telephonyManager == null) {
                    return 0;
                }
                try {
                    Integer dataNetworkTypeUnsafe = TelephonyManagerEntry.Companion.getDataNetworkTypeUnsafe(telephonyManager, TokenCert.Companion.with(bpeaCert));
                    int i = 2;
                    if (dataNetworkTypeUnsafe == null) {
                        return 0;
                    }
                    if (dataNetworkTypeUnsafe.intValue() != 1) {
                        if (dataNetworkTypeUnsafe == null) {
                            return 0;
                        }
                        if (dataNetworkTypeUnsafe.intValue() != 4 && dataNetworkTypeUnsafe.intValue() != 2 && dataNetworkTypeUnsafe.intValue() != 7 && dataNetworkTypeUnsafe.intValue() != 11) {
                            i = 3;
                            if (dataNetworkTypeUnsafe == null) {
                                return 0;
                            }
                            if (dataNetworkTypeUnsafe.intValue() != 6 && dataNetworkTypeUnsafe.intValue() != 3 && dataNetworkTypeUnsafe.intValue() != 5 && dataNetworkTypeUnsafe.intValue() != 8 && dataNetworkTypeUnsafe.intValue() != 9 && dataNetworkTypeUnsafe.intValue() != 10 && dataNetworkTypeUnsafe.intValue() != 12 && dataNetworkTypeUnsafe.intValue() != 14 && dataNetworkTypeUnsafe.intValue() != 15) {
                                if (dataNetworkTypeUnsafe.intValue() != 13) {
                                    return 0;
                                }
                                return 4;
                            }
                        }
                    }
                    return i;
                } catch (BPEAException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.ut.net4", "gnetty", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
                    return 0;
                }
            }
        }
        return 1;
    }
}
