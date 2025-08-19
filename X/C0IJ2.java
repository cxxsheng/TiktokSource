package X;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.telephony.TelephonyManager;
import android.util.Base64;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.bpea.entry.api.device.info.TelephonyManagerEntry;

/* renamed from: X.0IJ2, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0IJ2 {
    public static String LIZ() {
        ConnectivityManager connectivityManager;
        Integer networkType;
        TokenCert tokenCertWith = TokenCert.with("bpea-bytebench_network_state");
        Context context = C2268001Dj9.LJIJI.LIZ;
        if (context != null && (connectivityManager = (ConnectivityManager) context.getSystemService("connectivity")) != null) {
            NetworkInfo networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo(connectivityManager);
            if (networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo != null && networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo.getType() == 1) {
                return "wifi";
            }
            TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
            if (telephonyManager != null) {
                try {
                    String str = new String(Base64.decode("YW5kcm9pZC5wZXJtaXNzaW9uLlJFQURfUEhPTkVfU1RBVEU=", 0));
                    C1784050wPw.LIZ("hasBase64Permission");
                    if (ContextCompat.checkSelfPermission(context, str) != 0 || (networkType = TelephonyManagerEntry.getNetworkType(telephonyManager, tokenCertWith)) == null) {
                        return "unknown";
                    }
                    switch (networkType.intValue()) {
                        case 1:
                        case 2:
                        case 4:
                        case 7:
                        case 11:
                            return "2G";
                        case 3:
                        case 5:
                        case 6:
                        case 8:
                        case 9:
                        case 10:
                        case 12:
                        case 14:
                        case 15:
                            return "3G";
                        case 13:
                            return "4G";
                        default:
                            return "unknown";
                    }
                } catch (Exception unused) {
                    return "unknown";
                }
            }
            return "unknown";
        }
        return "unknown";
    }
}
