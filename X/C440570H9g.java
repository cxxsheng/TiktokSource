package X;

import android.content.pm.PackageInfo;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;

/* renamed from: X.0H9g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C440570H9g {
    public static long LIZ;

    public static long LIZ(PackageInfo packageInfo) {
        if (HeliosOptimize.shouldSkip(101325, packageInfo)) {
            return packageInfo.firstInstallTime;
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(101325, packageInfo, objArr)) {
            return packageInfo.firstInstallTime;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "J");
        extraInfo.setHashTokenValue(1453795075);
        extraInfo.psm = 1;
        Result resultPreInvoke = heliosApiHook.preInvoke(101325, "android/content/pm/PackageInfo", "firstInstallTime", packageInfo, objArr, "long", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(101325, "android/content/pm/PackageInfo", "firstInstallTime", packageInfo, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return ((Long) resultPreInvoke.getReturnValue()).longValue();
        }
        long j = packageInfo.firstInstallTime;
        heliosApiHook.postInvoke(101325, "android/content/pm/PackageInfo", "firstInstallTime", packageInfo, objArr, Long.valueOf(j), extraInfo, true);
        return j;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0025  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean LIZIZ(long r9) {
        /*
            com.bytedance.ies.abmock.ABManager r2 = com.bytedance.ies.abmock.ABManager.getInstance()
            java.lang.String r1 = "gecko_opt_download_enable"
            r0 = 31744(0x7c00, float:4.4483E-41)
            r5 = 1
            int r0 = r2.getIntValue(r5, r1, r0, r5)
            r8 = 0
            if (r0 != r5) goto L6c
            long r6 = java.lang.System.currentTimeMillis()
            long r3 = X.C440570H9g.LIZ
            r1 = 0
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 != 0) goto L50
            com.bytedance.ies.ugc.appcontext.AppContextManager r0 = com.bytedance.ies.ugc.appcontext.AppContextManager.INSTANCE
            android.content.Context r0 = r0.getApplicationContext()
            if (r0 == 0) goto L25
            goto L28
        L25:
            r3 = 0
            goto L3c
        L28:
            android.content.pm.PackageManager r1 = r0.getPackageManager()     // Catch: java.lang.Exception -> L3f
            if (r1 == 0) goto L25
            java.lang.String r0 = r0.getPackageName()     // Catch: java.lang.Exception -> L3f
            android.content.pm.PackageInfo r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(r1, r0, r8)     // Catch: java.lang.Exception -> L3f
            if (r0 == 0) goto L25
            long r3 = LIZ(r0)     // Catch: java.lang.Exception -> L3f
        L3c:
            X.C440570H9g.LIZ = r3     // Catch: java.lang.Exception -> L3f
            goto L50
        L3f:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.ex.gec26"
            java.lang.String r2 = "firins2ti"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r4)
            r3 = 0
        L50:
            long r6 = r6 - r3
            java.util.concurrent.TimeUnit r0 = java.util.concurrent.TimeUnit.DAYS
            long r1 = r0.toMillis(r9)
            int r0 = (r6 > r1 ? 1 : (r6 == r1 ? 0 : -1))
            if (r0 > 0) goto L6a
            r1 = 1
        L5c:
            java.lang.Boolean r0 = com.ss.android.ugc.aweme.feed.Feed0VVManagerUtils.isFirstInstallAndFirstLaunch()
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto L69
            if (r1 != 0) goto L69
            r5 = 0
        L69:
            return r5
        L6a:
            r1 = 0
            goto L5c
        L6c:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C440570H9g.LIZIZ(long):boolean");
    }
}
