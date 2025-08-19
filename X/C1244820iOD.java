package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.sdk.utils.GsonUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timonbase.TMEnv;

/* renamed from: X.0iOD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1244820iOD {
    public static final InterfaceC832770Weu LIZ = C1243490iM4.LIZJ().LIZ(1, TMEnv.LJ, "PermissionAppLog");
    public static C1244800iOB LIZIZ;
    public static boolean LIZJ;

    public static C1244800iOB LIZIZ() {
        String str = "";
        String string = LIZ.getString("api_report_data_local_key", "");
        if (string != null) {
            str = string;
        }
        try {
            C1244810iOC c1244810iOC = (C1244810iOC) GsonUtils.LIZ(str, C1244810iOC.class);
            if (c1244810iOC != null) {
                return c1244810iOC.LIZ();
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.timon_monitor_impl.uti.PermissionAppLogHelper", "getReportDataFromKeva", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0074  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int LIZ(android.content.Context r13, java.lang.String r14) {
        /*
            boolean r0 = android.text.TextUtils.isEmpty(r14)
            r2 = 0
            if (r0 == 0) goto L8
            return r2
        L8:
            int r4 = android.os.Process.myPid()
            int r3 = android.os.Process.myUid()
            r5 = 102607(0x190cf, float:1.43783E-40)
            r10 = r13
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r5, r10)
            if (r0 != 0) goto L74
            r0 = 3
            java.lang.Object[] r11 = new java.lang.Object[r0]
            r11[r2] = r14
            r1 = 1
            java.lang.Integer r0 = java.lang.Integer.valueOf(r4)
            r11[r1] = r0
            r1 = 2
            java.lang.Integer r0 = java.lang.Integer.valueOf(r3)
            r11[r1] = r0
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r5, r10, r11)
            if (r0 != 0) goto L74
            com.bytedance.helios.statichook.api.HeliosApiHook r6 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r6.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r13 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r0 = "(Ljava/lang/String;II)I"
            r13.<init>(r2, r0)
            r5 = -1697793328(0xffffffff9acdbad0, float:-8.5087825E-23)
            java.lang.String r1 = java.lang.String.valueOf(r5)
            java.lang.String r0 = "auto_cert_"
            java.lang.String r0 = r0.concat(r1)
            r13.proxyCallerToken = r0
            r13.setHashTokenValue(r5)
            r13.psm = r2
            r7 = 102607(0x190cf, float:1.43783E-40)
            java.lang.String r8 = "android/content/Context"
            java.lang.String r9 = "checkPermission"
            java.lang.String r12 = "int"
            com.bytedance.helios.statichook.api.Result r1 = r6.preInvoke(r7, r8, r9, r10, r11, r12, r13)
            boolean r0 = r1.isIntercept()
            if (r0 == 0) goto L74
            java.lang.Object r0 = r1.getReturnValue()
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r1 = r0.intValue()
        L70:
            r0 = -1
            if (r1 != r0) goto L79
            return r0
        L74:
            int r1 = r10.checkPermission(r14, r4, r3)
            goto L70
        L79:
            java.lang.String r4 = X.C0HKI.LIZLLL(r14)
            if (r4 == 0) goto Lac
            int r1 = android.os.Build.VERSION.SDK_INT
            java.lang.String r0 = "appops"
            java.lang.Object r3 = r10.getSystemService(r0)
            android.app.AppOpsManager r3 = (android.app.AppOpsManager) r3
            if (r3 == 0) goto Lac
            r0 = 29
            if (r1 < r0) goto L9f
            int r1 = android.os.Process.myUid()
            java.lang.String r0 = r10.getPackageName()
            int r0 = r3.unsafeCheckOpNoThrow(r4, r1, r0)
        L9b:
            if (r0 == 0) goto Lac
            r0 = -2
            return r0
        L9f:
            int r1 = android.os.Process.myUid()
            java.lang.String r0 = r10.getPackageName()
            int r0 = r3.checkOpNoThrow(r4, r1, r0)
            goto L9b
        Lac:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1244820iOD.LIZ(android.content.Context, java.lang.String):int");
    }
}
