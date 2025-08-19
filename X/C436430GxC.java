package X;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.Logger;

/* renamed from: X.0GxC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C436430GxC {
    public static boolean LIZ(Context context) {
        if (context == null) {
            return false;
        }
        try {
            NetworkInfo networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo((ConnectivityManager) context.getSystemService("connectivity"));
            if (networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo == null) {
                return false;
            }
            if (!networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo.isAvailable()) {
                return false;
            }
            return true;
        } catch (Exception unused) {
            Logger.debug();
            return false;
        }
    }
}
