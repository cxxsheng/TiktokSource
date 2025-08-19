package X;

import android.telephony.TelephonyManager;
import com.GlobalProxyLancet;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.bpea.entry.api.device.info.TelephonyManagerEntry;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0Hjw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C453690Hjw {
    public static String LIZ(TelephonyManager telephonyManager) {
        if (HeliosOptimize.shouldSkip(102021, telephonyManager)) {
            return telephonyManager.getSimOperator();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(102021, telephonyManager, objArr)) {
            return telephonyManager.getSimOperator();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/lang/String;");
        extraInfo.setHashTokenValue(-349362592);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(102021, "android/telephony/TelephonyManager", "getSimOperator", telephonyManager, objArr, "java.lang.String", extraInfo);
        return resultPreInvoke.isIntercept() ? (String) resultPreInvoke.getReturnValue() : telephonyManager.getSimOperator();
    }

    public static String LIZLLL(TokenCert tokenCert) {
        String networkOperator = "";
        try {
            TelephonyManager telephonyManager = (TelephonyManager) C840820Wrt.LIZJ().getSystemService("phone");
            if (telephonyManager == null) {
                return "";
            }
            networkOperator = TelephonyManagerEntry.Companion.getNetworkOperator(telephonyManager, tokenCert);
            return networkOperator;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ba.ut.tel", "get52mn", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return networkOperator;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int LIZIZ(android.content.Context r4) {
        /*
            if (r4 == 0) goto L21
            java.lang.String r0 = "phone"
            java.lang.Object r0 = r4.getSystemService(r0)     // Catch: java.lang.Exception -> L12
            android.telephony.TelephonyManager r0 = (android.telephony.TelephonyManager) r0     // Catch: java.lang.Exception -> L12
            if (r0 == 0) goto L21
            java.lang.String r1 = LIZ(r0)     // Catch: java.lang.Exception -> L12
            goto L23
        L12:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.ba.ut.tel"
            java.lang.String r0 = "gsim1ope1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r4)
        L21:
            java.lang.String r1 = "-1"
        L23:
            java.lang.String r0 = "46000"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L71
            java.lang.String r0 = "46002"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L71
            java.lang.String r0 = "46007"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L71
            java.lang.String r0 = "46001"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L6f
            java.lang.String r0 = "46006"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L6f
            java.lang.String r0 = "46009"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L6f
            java.lang.String r0 = "46003"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L6d
            java.lang.String r0 = "46005"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L6d
            java.lang.String r0 = "46011"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L6d
            r0 = 0
            return r0
        L6d:
            r0 = 1
            return r0
        L6f:
            r0 = 2
            return r0
        L71:
            r0 = 3
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C453690Hjw.LIZIZ(android.content.Context):int");
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int LIZJ(android.content.Context r3, com.bytedance.bpea.cert.token.TokenCert r4) {
        /*
            if (r3 == 0) goto L23
            java.lang.String r0 = "phone"
            java.lang.Object r1 = r3.getSystemService(r0)     // Catch: java.lang.Exception -> L14
            android.telephony.TelephonyManager r1 = (android.telephony.TelephonyManager) r1     // Catch: java.lang.Exception -> L14
            if (r1 == 0) goto L23
            com.bytedance.bpea.entry.api.device.info.TelephonyManagerEntry$Companion r0 = com.bytedance.bpea.entry.api.device.info.TelephonyManagerEntry.Companion     // Catch: java.lang.Exception -> L14
            java.lang.String r1 = r0.getSimOperator(r1, r4)     // Catch: java.lang.Exception -> L14
            goto L25
        L14:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.ba.ut.tel"
            java.lang.String r2 = "gsim1ope1"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r4)
        L23:
            java.lang.String r1 = "-1"
        L25:
            java.lang.String r0 = "46000"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L73
            java.lang.String r0 = "46002"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L73
            java.lang.String r0 = "46007"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L73
            java.lang.String r0 = "46001"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L71
            java.lang.String r0 = "46006"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L71
            java.lang.String r0 = "46009"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L71
            java.lang.String r0 = "46003"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L6f
            java.lang.String r0 = "46005"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L6f
            java.lang.String r0 = "46011"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L6f
            r0 = 0
            return r0
        L6f:
            r0 = 1
            return r0
        L71:
            r0 = 2
            return r0
        L73:
            r0 = 3
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C453690Hjw.LIZJ(android.content.Context, com.bytedance.bpea.cert.token.TokenCert):int");
    }
}
