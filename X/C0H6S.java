package X;

import android.telephony.TelephonyManager;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0H6S, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0H6S {
    public static C0H6T LIZ;

    public static String LIZ(TelephonyManager telephonyManager) {
        if (HeliosOptimize.shouldSkip(102047, telephonyManager)) {
            return telephonyManager.getNetworkOperatorName();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(102047, telephonyManager, objArr)) {
            return telephonyManager.getNetworkOperatorName();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/lang/String;");
        extraInfo.setHashTokenValue(-815087862);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(102047, "android/telephony/TelephonyManager", "getNetworkOperatorName", telephonyManager, objArr, "java.lang.String", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(102047, "android/telephony/TelephonyManager", "getNetworkOperatorName", telephonyManager, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return (String) resultPreInvoke.getReturnValue();
        }
        String networkOperatorName = telephonyManager.getNetworkOperatorName();
        heliosApiHook.postInvoke(102047, "android/telephony/TelephonyManager", "getNetworkOperatorName", telephonyManager, objArr, networkOperatorName, extraInfo, true);
        return networkOperatorName;
    }

    public static String LIZIZ(TelephonyManager telephonyManager) {
        if (HeliosOptimize.shouldSkip(102021, telephonyManager)) {
            return telephonyManager.getSimOperator();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(102021, telephonyManager, objArr)) {
            return telephonyManager.getSimOperator();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/lang/String;");
        extraInfo.setHashTokenValue(-815087862);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(102021, "android/telephony/TelephonyManager", "getSimOperator", telephonyManager, objArr, "java.lang.String", extraInfo);
        return resultPreInvoke.isIntercept() ? (String) resultPreInvoke.getReturnValue() : telephonyManager.getSimOperator();
    }

    public static C0H6T LIZJ() {
        if (LIZ == null) {
            synchronized (C0H6S.class) {
                if (LIZ == null) {
                    try {
                        LIZ = (C0H6T) GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.sdk.account.adapter.bpea.OnekeyBpeaAdapter").newInstance();
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.sd.ac.pla.onekey.bp.BpeaManager", "gins1", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }
            }
        }
        return LIZ;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00b0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object LIZLLL(android.content.Context r9, java.lang.String r10, java.lang.String r11, java.lang.Object... r12) {
        /*
            Method dump skipped, instructions count: 221
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0H6S.LIZLLL(android.content.Context, java.lang.String, java.lang.String, java.lang.Object[]):java.lang.Object");
    }
}
