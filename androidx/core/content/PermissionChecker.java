package androidx.core.content;

import android.content.Context;
import android.os.Process;

/* loaded from: classes3.dex */
public final class PermissionChecker {
    public static int LIZIZ(Context context, String str) {
        return LIZ(context, Process.myPid(), Process.myUid(), str, context.getPackageName());
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0067  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int LIZ(android.content.Context r12, int r13, int r14, java.lang.String r15, java.lang.String r16) {
        /*
            r2 = r16
            r4 = 102607(0x190cf, float:1.43783E-40)
            r9 = r12
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r4, r9)
            r3 = 1
            r1 = 0
            if (r0 != 0) goto L67
            r0 = 3
            java.lang.Object[] r10 = new java.lang.Object[r0]
            r10[r1] = r15
            java.lang.Integer r0 = java.lang.Integer.valueOf(r13)
            r10[r3] = r0
            r3 = 2
            java.lang.Integer r0 = java.lang.Integer.valueOf(r14)
            r10[r3] = r0
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r4, r9, r10)
            if (r0 != 0) goto L67
            com.bytedance.helios.statichook.api.HeliosApiHook r5 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r5.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r12 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r0 = "(Ljava/lang/String;II)I"
            r12.<init>(r1, r0)
            r4 = -1934020937(0xffffffff8cb92eb7, float:-2.8531879E-31)
            java.lang.String r3 = java.lang.String.valueOf(r4)
            java.lang.String r0 = "auto_cert_"
            java.lang.String r0 = r0.concat(r3)
            r12.proxyCallerToken = r0
            r12.setHashTokenValue(r4)
            r12.psm = r1
            r6 = 102607(0x190cf, float:1.43783E-40)
            java.lang.String r7 = "android/content/Context"
            java.lang.String r8 = "checkPermission"
            java.lang.String r11 = "int"
            com.bytedance.helios.statichook.api.Result r3 = r5.preInvoke(r6, r7, r8, r9, r10, r11, r12)
            boolean r0 = r3.isIntercept()
            if (r0 == 0) goto L67
            java.lang.Object r0 = r3.getReturnValue()
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
        L63:
            r3 = -1
            if (r0 != r3) goto L6c
            return r3
        L67:
            int r0 = r9.checkPermission(r15, r13, r14)
            goto L63
        L6c:
            java.lang.String r4 = X.C0HKI.LIZLLL(r15)
            if (r4 != 0) goto L73
            return r1
        L73:
            if (r2 != 0) goto L84
            android.content.pm.PackageManager r0 = r9.getPackageManager()
            java.lang.String[] r2 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getPackagesForUid(r0, r14)
            if (r2 == 0) goto Lcf
            int r0 = r2.length
            if (r0 <= 0) goto Lcf
            r2 = r2[r1]
        L84:
            int r3 = android.os.Process.myUid()
            java.lang.String r0 = r9.getPackageName()
            if (r3 != r14) goto Lc0
            boolean r0 = X.C0HKO.LIZ(r0, r2)
            if (r0 == 0) goto Lc0
            int r3 = android.os.Build.VERSION.SDK_INT
            r0 = 29
            if (r3 < r0) goto Lb3
            android.app.AppOpsManager r3 = X.C0HKL.LIZJ(r9)
            int r0 = android.os.Binder.getCallingUid()
            int r0 = X.C0HKL.LIZ(r3, r4, r0, r2)
            if (r0 != 0) goto Lcd
            java.lang.String r0 = X.C0HKL.LIZIZ(r9)
            int r0 = X.C0HKL.LIZ(r3, r4, r14, r0)
        Lb0:
            if (r0 != 0) goto Lcd
            return r1
        Lb3:
            java.lang.Class<android.app.AppOpsManager> r0 = android.app.AppOpsManager.class
            java.lang.Object r0 = X.C0HKI.LIZ(r9, r0)
            android.app.AppOpsManager r0 = (android.app.AppOpsManager) r0
            int r0 = X.C0HKI.LIZJ(r0, r4, r2)
            goto Lb0
        Lc0:
            java.lang.Class<android.app.AppOpsManager> r0 = android.app.AppOpsManager.class
            java.lang.Object r0 = X.C0HKI.LIZ(r9, r0)
            android.app.AppOpsManager r0 = (android.app.AppOpsManager) r0
            int r0 = X.C0HKI.LIZJ(r0, r4, r2)
            goto Lb0
        Lcd:
            r1 = -2
            return r1
        Lcf:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.content.PermissionChecker.LIZ(android.content.Context, int, int, java.lang.String, java.lang.String):int");
    }
}
