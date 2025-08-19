package X;

import android.content.Context;
import android.os.Build;
import android.telephony.SubscriptionInfo;
import android.telephony.SubscriptionManager;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.List;

/* renamed from: X.0HPs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C444850HPs {
    public static String LIZ;

    public static int LIZ(SubscriptionInfo subscriptionInfo) {
        if (HeliosOptimize.shouldSkip(102134, subscriptionInfo)) {
            return subscriptionInfo.getSubscriptionId();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(102134, subscriptionInfo, objArr)) {
            return subscriptionInfo.getSubscriptionId();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()I");
        extraInfo.setHashTokenValue(-744353052);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(102134, "android/telephony/SubscriptionInfo", "getSubscriptionId", subscriptionInfo, objArr, "int", extraInfo);
        return resultPreInvoke.isIntercept() ? ((Integer) resultPreInvoke.getReturnValue()).intValue() : subscriptionInfo.getSubscriptionId();
    }

    public static String LIZLLL(Context context) {
        int iLJ = LJ(context, false);
        if (iLJ != 1) {
            if (iLJ != 2) {
                if (iLJ != 3) {
                    return null;
                }
                return "中国联通";
            }
            return "中国电信";
        }
        return "中国移动";
    }

    public static String LIZIZ(Context context) {
        InterfaceC444860HPt interfaceC444860HPtLJ;
        SubscriptionManager subscriptionManager;
        try {
            if (!C441910HEk.LIZIZ(context) || (interfaceC444860HPtLJ = C1G1S.LJ()) == null) {
                return "";
            }
            if (Build.VERSION.SDK_INT >= 24 && (subscriptionManager = (SubscriptionManager) context.getApplicationContext().getSystemService("telephony_subscription_service")) != null) {
                int defaultDataSubscriptionId = SubscriptionManager.getDefaultDataSubscriptionId();
                List<SubscriptionInfo> listLIZIZ = interfaceC444860HPtLJ.LIZIZ(subscriptionManager);
                if (listLIZIZ != null && listLIZIZ.size() > 0) {
                    for (SubscriptionInfo subscriptionInfo : listLIZIZ) {
                        if (subscriptionInfo != null && LIZ(subscriptionInfo) == defaultDataSubscriptionId) {
                            return interfaceC444860HPtLJ.LIZ(subscriptionInfo);
                        }
                    }
                }
            }
            return interfaceC444860HPtLJ.LIZLLL((TelephonyManager) context.getApplicationContext().getSystemService("phone"));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.sd.mobiledata.ut.SimUtils", "getSimIccId", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return "";
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    public static int LJFF(String str) {
        if (TextUtils.isEmpty(str)) {
            return 0;
        }
        str.getClass();
        switch (str.hashCode()) {
            case 49679470:
                if (!str.equals("46000")) {
                }
                break;
            case 49679471:
                if (!str.equals("46001")) {
                }
                break;
            case 49679472:
                if (!str.equals("46002")) {
                }
                break;
            case 49679473:
                if (!str.equals("46003")) {
                }
                break;
            case 49679474:
                if (!str.equals("46004")) {
                }
                break;
            case 49679475:
                if (!str.equals("46005")) {
                }
                break;
            case 49679476:
                if (!str.equals("46006")) {
                }
                break;
            case 49679477:
                if (!str.equals("46007")) {
                }
                break;
            case 49679478:
                if (!str.equals("46008")) {
                }
                break;
            case 49679479:
                if (!str.equals("46009")) {
                }
                break;
            case 49679502:
                if (!str.equals("46011")) {
                }
                break;
        }
        return 0;
    }

    public static int LJ(Context context, boolean z) {
        return LJFF(LIZJ(context, z));
    }

    public static String LIZJ(Context context, boolean z) {
        InterfaceC444860HPt interfaceC444860HPtLJ;
        if (context == null) {
            C444500HOj.LIZ("getSimOperator(Context context):context == null");
            return "";
        }
        if (!z && !TextUtils.isEmpty(LIZ)) {
            return LIZ;
        }
        try {
            TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
            if (telephonyManager == null || (interfaceC444860HPtLJ = C1G1S.LJ()) == null) {
                return "";
            }
            String strLIZJ = interfaceC444860HPtLJ.LIZJ(telephonyManager);
            LIZ = strLIZJ;
            return strLIZJ;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.sd.mobiledata.ut.SimUtils", "getSimOperator", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        return "";
    }
}
