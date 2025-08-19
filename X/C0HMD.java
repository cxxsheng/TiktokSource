package X;

import O.O;
import android.content.Context;
import android.net.ConnectivityManager;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Method;

/* renamed from: X.0HMD, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HMD {
    public static int LIZ(TelephonyManager telephonyManager) {
        if (HeliosOptimize.shouldSkip(102048, telephonyManager)) {
            return telephonyManager.getSimState();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(102048, telephonyManager, objArr)) {
            return telephonyManager.getSimState();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()I");
        extraInfo.setHashTokenValue(-175466496);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(102048, "android/telephony/TelephonyManager", "getSimState", telephonyManager, objArr, "int", extraInfo);
        return resultPreInvoke.isIntercept() ? ((Integer) resultPreInvoke.getReturnValue()).intValue() : telephonyManager.getSimState();
    }

    public static boolean LIZJ(Context context) {
        try {
            TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
            if (telephonyManager == null) {
                C444500HOj.LIZ("isSimCardReady# sim card error, telephonyManager == null");
                return false;
            }
            if (LIZ(telephonyManager) != 5) {
                return false;
            }
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.sd.mobiledata.ut.NetworkTypeUtils", "isSimCardReady", "java/lang/Exception", ProfileManager.VERSION);
            C444500HOj.LIZ(O.C("isSimCardReady# sim card error:", e.getMessage()));
            return false;
        }
    }

    public static boolean LIZIZ(Context context, ConnectivityManager connectivityManager) throws NoSuchMethodException, SecurityException {
        try {
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.sd.mobiledata.ut.NetworkTypeUtils", "isDataMobileEnabled", "java/lang/Exception", ProfileManager.VERSION);
            C444500HOj.LIZ(O.C("isDataMobileEnabled# sim card error:", e.getMessage()));
        }
        if (!LIZJ(context)) {
            C444500HOj.LIZ("isDataMobileEnabled# sim card not ready!");
            return false;
        }
        Method declaredMethod = connectivityManager.getClass().getDeclaredMethod("getMobileDataEnabled", new Class[0]);
        if (declaredMethod != null) {
            declaredMethod.setAccessible(true);
            return ((Boolean) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod, connectivityManager, new Object[0])).booleanValue();
        }
        return false;
    }

    public static void LIZLLL(String str, String str2, boolean z) {
        C445710HTa.LIZ = z;
        C445710HTa.LIZJ = str;
        if (!TextUtils.isEmpty(str2)) {
            C445710HTa.LIZIZ = str2;
        }
        C445710HTa.onEvent();
    }
}
