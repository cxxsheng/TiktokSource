package cn.com.chinatelecom.account.api.e;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import androidx.core.view.MotionEventCompat;
import cn.com.chinatelecom.account.api.CtAuth;
import com.GlobalProxyLancet;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.mark.proxy.DeviceInfoProxy;
import java.lang.reflect.Method;

/* loaded from: classes3.dex */
public class g {
    public static String a = null;
    public static String b = null;
    public static String c = null;
    public static String d = "0";
    public static final String[] e = {"46000", "46002", "46004", "46007", "46008"};
    public static final String[] f = {"46003", "46005", "46011"};
    public static final String[] g = {"46001", "46006", "46009"};

    public static int a(int i) {
        int i2 = -101;
        if (i != -101) {
            i2 = -1;
            if (i != -1) {
                switch (i) {
                    case 1:
                    case 2:
                    case 4:
                    case 7:
                    case 11:
                    case 16:
                        return 1;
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
                        return 2;
                    case 13:
                    case 18:
                    case 19:
                        return 3;
                    case 20:
                        return 4;
                    default:
                        return i;
                }
            }
        }
        return i2;
    }

    public static NetworkInfo a(Context context) {
        if (context == null) {
            return null;
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo((ConnectivityManager) context.getSystemService("connectivity"));
    }

    public static String a() {
        return a;
    }

    public static String a(Context context, boolean z) {
        String strH = h(context);
        if (strH != null) {
            for (String str : f) {
                if (strH.equals(str)) {
                    return z ? ProfileManager.VERSION : "CT";
                }
            }
            for (String str2 : e) {
                if (strH.equals(str2)) {
                    return z ? "2" : "CM";
                }
            }
            for (String str3 : g) {
                if (strH.equals(str3)) {
                    return z ? "3" : "CU";
                }
            }
        }
        return z ? "0" : "UN";
    }

    public static String b() {
        return b != null ? "https://open.e.189.cn/openapi/special/getTimeStamp.do".replace(cn.com.chinatelecom.account.api.a.d.a(b.g), b) : "https://open.e.189.cn/openapi/special/getTimeStamp.do";
    }

    public static boolean b(Context context) {
        NetworkInfo networkInfoA = a(context);
        return networkInfoA != null && networkInfoA.isAvailable();
    }

    public static String c() {
        String str = c;
        return str != null ? "https://api-e189.21cn.com/gw/client/accountMsg.do".replace("e189.21cn.com", str) : "https://api-e189.21cn.com/gw/client/accountMsg.do";
    }

    public static boolean c(Context context) {
        NetworkInfo networkInfoA = a(context);
        return networkInfoA != null && networkInfoA.getType() == 0;
    }

    public static boolean d(Context context) {
        if (context == null) {
            return true;
        }
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getApplicationContext().getSystemService("connectivity");
            Method declaredMethod = ConnectivityManager.class.getDeclaredMethod("getMobileDataEnabled", new Class[0]);
            declaredMethod.setAccessible(true);
            return ((Boolean) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod, connectivityManager, new Object[0])).booleanValue();
        } catch (Throwable th) {
            CtAuth.warn("NetUtil", "isMobileEnable error ", th);
            return true;
        }
    }

    public static String e(Context context) {
        int iJ = j(context);
        return iJ != -101 ? (iJ == -1 || iJ == 0) ? "null" : iJ != 1 ? iJ != 2 ? iJ != 3 ? iJ != 4 ? Integer.toString(iJ) : "5G" : "4G" : "3G" : "2G" : "WIFI";
    }

    public static String f(Context context) {
        String strE = e(context);
        return (strE != null && strE.equals("WIFI") && d(context)) ? "BOTH" : strE;
    }

    public static String g(Context context) {
        String strF = f(context);
        if (!TextUtils.isEmpty(strF) && !strF.equals("null")) {
            if (strF.equals("2G")) {
                return "10";
            }
            if (strF.equals("3G")) {
                return "11";
            }
            if (strF.equals("4G")) {
                return "12";
            }
            if (strF.equals("5G")) {
                return "16";
            }
            if (strF.equals("WIFI")) {
                return "13";
            }
            if (strF.equals("BOTH")) {
                return "14";
            }
        }
        return "15";
    }

    public static String h(Context context) {
        try {
            String simOperator = DeviceInfoProxy.getSimOperator((TelephonyManager) context.getSystemService("phone"), TokenCert.with("bpea-auto_create_cn_com_chinatelecom_account_api_e_g_h_android_telephony_TelephonyManager_getSimOperator"));
            return !TextUtils.isEmpty(simOperator) ? simOperator : "00000";
        } catch (Throwable th) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return "00000";
        }
    }

    public static String i(Context context) {
        return a(context, true);
    }

    public static int j(Context context) {
        int subtype = 0;
        try {
            NetworkInfo networkInfoA = a(context);
            if (networkInfoA != null && networkInfoA.isAvailable() && networkInfoA.isConnected()) {
                int type = networkInfoA.getType();
                if (type == 1) {
                    subtype = -101;
                } else if (type == 0) {
                    try {
                        subtype = DeviceInfoProxy.getNetworkType((TelephonyManager) context.getSystemService("phone"), TokenCert.with("bpea-auto_create_cn_com_chinatelecom_account_api_e_g_j_android_telephony_TelephonyManager_getNetworkType")).intValue();
                    } catch (Exception e2) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                    }
                    if (subtype == 0) {
                        subtype = networkInfoA.getSubtype();
                    }
                }
            } else {
                subtype = -1;
            }
        } catch (NullPointerException | Exception e3) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
        }
        return a(subtype);
    }
}
