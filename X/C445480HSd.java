package X;

import android.telephony.TelephonyManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;

/* renamed from: X.0HSd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C445480HSd {
    public static final /* synthetic */ int LIZ = 0;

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
        extraInfo.setHashTokenValue(-224257733);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(102048, "android/telephony/TelephonyManager", "getSimState", telephonyManager, objArr, "int", extraInfo);
        return resultPreInvoke.isIntercept() ? ((Integer) resultPreInvoke.getReturnValue()).intValue() : telephonyManager.getSimState();
    }

    public static void LIZIZ(TelephonyManager telephonyManager, C445470HSc c445470HSc) {
        if (HeliosOptimize.shouldSkip(100913, telephonyManager)) {
            telephonyManager.listen(c445470HSc, 256);
            return;
        }
        Object[] objArr = {c445470HSc, 256};
        if (HeliosOptimize.shouldSkip(100913, telephonyManager, objArr)) {
            telephonyManager.listen(c445470HSc, 256);
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/telephony/PhoneStateListener;I)V");
        extraInfo.setHashTokenValue(1496042350);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(100913, "android/telephony/TelephonyManager", "listen", telephonyManager, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        telephonyManager.listen(c445470HSc, 256);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0020  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0068  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int LIZJ(android.content.Context r6) {
        /*
            r5 = 0
            r1 = 0
            if (r6 == 0) goto La
            java.lang.String r0 = "connectivity"
            java.lang.Object r1 = r6.getSystemService(r0)     // Catch: java.lang.Throwable -> L29
        La:
            boolean r0 = r1 instanceof android.net.ConnectivityManager     // Catch: java.lang.Throwable -> L29
            if (r0 == 0) goto L20
            android.net.ConnectivityManager r1 = (android.net.ConnectivityManager) r1     // Catch: java.lang.Throwable -> L29
            r6 = 1
            if (r1 == 0) goto L20
            android.net.NetworkInfo r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getNetworkInfo(r1, r6)     // Catch: java.lang.Throwable -> L29
            if (r0 == 0) goto L20
            boolean r0 = r0.isConnected()     // Catch: java.lang.Throwable -> L29
            if (r0 != r6) goto L20
            goto L21
        L20:
            r6 = 0
        L21:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L27
            kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> L27
            goto L3d
        L27:
            r4 = move-exception
            goto L2b
        L29:
            r4 = move-exception
            r6 = 0
        L2b:
            java.lang.String r3 = "c.b.g.cl.ut.net20"
            java.lang.String r2 = "iswifcon42"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r0)
        L3d:
            java.lang.Throwable r1 = kotlin.Result.m1869exceptionOrNullimpl(r0)
            java.lang.String r3 = "isWifiConnected "
            java.lang.String r2 = "NetworkUtil"
            if (r1 == 0) goto L68
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>(r3)
            r0.append(r1)
            java.lang.String r1 = r0.toString()
            r0 = 6
            X.C1EWE.LIZIZ(r0, r2, r1)
        L57:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>(r3)
            r0.append(r5)
            java.lang.String r1 = r0.toString()
            r0 = 4
            X.C1EWE.LIZIZ(r0, r2, r1)
            return r5
        L68:
            r5 = r6
            goto L57
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C445480HSd.LIZJ(android.content.Context):int");
    }
}
