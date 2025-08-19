package X;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;

/* renamed from: X.0HAM, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HAM {
    public static boolean LIZLLL() {
        if (Build.VERSION.SDK_INT >= C00EV.LIZ) {
            return true;
        }
        return false;
    }

    public static int LIZJ() {
        String strLIZIZ;
        if (!Build.MANUFACTURER.equals("vivo") || (strLIZIZ = LIZIZ("ro.vivo.os.version")) == null) {
            return 0;
        }
        return Integer.parseInt(strLIZIZ.split("\\.")[0]);
    }

    public static Intent LIZ(Context context) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("package:");
        sb.append(context.getPackageName());
        return new Intent("android.settings.APPLICATION_DETAILS_SETTINGS", Uri.parse(StringBuilderCache.release(sb)));
    }

    public static boolean LJ(Activity activity) {
        Intent intent = new Intent("android.settings.SETTINGS");
        String str = Build.MANUFACTURER;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Try to open ");
        sb.append(str);
        sb.append(" setting");
        return LJI(activity, intent, StringBuilderCache.release(sb));
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0050 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LIZIZ(java.lang.String r8) throws java.lang.Throwable {
        /*
            java.lang.String r6 = "1"
            java.lang.String r5 = "java/io/IOException"
            java.lang.String r4 = "gsyspro1"
            java.lang.String r3 = "c.s.a.u.aw.ut.per.fac2"
            r7 = 0
            java.lang.Runtime r2 = java.lang.Runtime.getRuntime()     // Catch: java.lang.Throwable -> L44 java.io.IOException -> L46
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> L44 java.io.IOException -> L46
            java.lang.String r0 = "getprop "
            r1.append(r0)     // Catch: java.lang.Throwable -> L44 java.io.IOException -> L46
            r1.append(r8)     // Catch: java.lang.Throwable -> L44 java.io.IOException -> L46
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Throwable -> L44 java.io.IOException -> L46
            java.lang.Process r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ExecLancet_exec(r2, r0)     // Catch: java.lang.Throwable -> L44 java.io.IOException -> L46
            java.io.BufferedReader r2 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> L44 java.io.IOException -> L46
            java.io.InputStreamReader r1 = new java.io.InputStreamReader     // Catch: java.lang.Throwable -> L44 java.io.IOException -> L46
            java.io.InputStream r0 = r0.getInputStream()     // Catch: java.lang.Throwable -> L44 java.io.IOException -> L46
            r1.<init>(r0)     // Catch: java.lang.Throwable -> L44 java.io.IOException -> L46
            r0 = 1024(0x400, float:1.435E-42)
            r2.<init>(r1, r0)     // Catch: java.lang.Throwable -> L44 java.io.IOException -> L46
            java.lang.String r1 = r2.readLine()     // Catch: java.io.IOException -> L42 java.lang.Throwable -> L4c
            r2.close()     // Catch: java.io.IOException -> L42 java.lang.Throwable -> L4c
            r2.close()     // Catch: java.io.IOException -> L3c
            goto L41
        L3c:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r3, r4, r5, r6)
            return r1
        L41:
            return r1
        L42:
            r0 = move-exception
            goto L48
        L44:
            r1 = move-exception
            goto L4e
        L46:
            r0 = move-exception
            r2 = r7
        L48:
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r3, r4, r5, r6)     // Catch: java.lang.Throwable -> L4c
            goto L59
        L4c:
            r1 = move-exception
            r7 = r2
        L4e:
            if (r7 == 0) goto L58
            r7.close()     // Catch: java.io.IOException -> L54
            throw r1
        L54:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r3, r4, r5, r6)
        L58:
            throw r1
        L59:
            if (r2 == 0) goto L63
            r2.close()     // Catch: java.io.IOException -> L5f
            return r7
        L5f:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r3, r4, r5, r6)
        L63:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0HAM.LIZIZ(java.lang.String):java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00e6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LJFF(android.app.Activity r16) {
        /*
            Method dump skipped, instructions count: 439
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0HAM.LJFF(android.app.Activity):boolean");
    }

    public static boolean LJI(Activity activity, Intent intent, String str) {
        if (intent != null) {
            CrashlyticsWrapper.log(3, "FactoryPermissionUtils", str);
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activity, intent);
                return true;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ut.per.fac2", "stac", "java/lang/Exception", ProfileManager.VERSION);
                CrashlyticsWrapper.catchException(e);
            }
        }
        return false;
    }
}
