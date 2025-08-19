package X;

import android.content.Context;
import android.os.Build;
import android.telephony.SubscriptionManager;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0HPq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C444830HPq {
    public static String LIZ;

    public static int LIZ() {
        try {
            int i = Build.VERSION.SDK_INT;
            if (i >= 24) {
                int defaultDataSubscriptionId = SubscriptionManager.getDefaultDataSubscriptionId();
                int iLIZ = C438920H2x.LIZ(defaultDataSubscriptionId);
                C0HQY.LIZLLL("[worker] ", "默认数据网络的ID=" + defaultDataSubscriptionId + ", 物理卡槽slotIndex=" + iLIZ);
                return iLIZ;
            }
            C0HQY.LJFF("[worker] ", "当前Android版本过低，无法获取,版本=" + i);
            return InterfaceC444840HPr.LIZJ.intValue();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.kite_device.uti.SimUtils", "getSimCardSlotId", "java/lang/Exception", ProfileManager.VERSION);
            C0HQY.LIZJ("[worker] ", e);
            return InterfaceC444840HPr.LIZIZ.intValue();
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    public static int LIZIZ(Context context) {
        InterfaceC438900H2v interfaceC438900H2v;
        String str = "";
        if (context == null) {
            C0HQY.LIZIZ("[init] ", "getSimOperator(Context context):context == null");
        } else if (!TextUtils.isEmpty(LIZ)) {
            str = LIZ;
        } else {
            try {
                TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
                if (telephonyManager != null && (interfaceC438900H2v = C0I50.LIZ().LJIIIZ) != null) {
                    String strLIZJ = interfaceC438900H2v.LIZJ(telephonyManager);
                    LIZ = strLIZJ;
                    str = strLIZJ;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.kite_device.uti.SimUtils", "getSimOperator", "java/lang/Exception", ProfileManager.VERSION);
                C0HQY.LIZJ("[init] ", e);
            }
        }
        if (!TextUtils.isEmpty(str)) {
            str.getClass();
            switch (str.hashCode()) {
                case 49679470:
                    if (!str.equals("46000")) {
                        return 0;
                    }
                    return 1;
                case 49679471:
                    if (!str.equals("46001")) {
                        return 0;
                    }
                    return 3;
                case 49679472:
                    if (!str.equals("46002")) {
                        return 0;
                    }
                    return 1;
                case 49679473:
                    if (!str.equals("46003")) {
                        return 0;
                    }
                    return 2;
                case 49679474:
                    if (!str.equals("46004")) {
                        return 0;
                    }
                    return 1;
                case 49679475:
                    if (!str.equals("46005")) {
                        return 0;
                    }
                    return 2;
                case 49679476:
                    if (!str.equals("46006")) {
                        return 0;
                    }
                    return 3;
                case 49679477:
                    if (!str.equals("46007")) {
                        return 0;
                    }
                    return 1;
                case 49679478:
                    if (!str.equals("46008")) {
                        return 0;
                    }
                    return 1;
                case 49679479:
                    if (!str.equals("46009")) {
                        return 0;
                    }
                    return 3;
                case 49679502:
                    if (!str.equals("46011")) {
                        return 0;
                    }
                    return 2;
            }
        }
        return 0;
    }
}
