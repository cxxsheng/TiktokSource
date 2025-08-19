package X;

import android.telephony.TelephonyManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;

/* renamed from: X.0HEl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C441920HEl {
    public static volatile String LIZ = "";
    public static volatile int LIZIZ;
    public static TelephonyManager LIZJ;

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
        extraInfo.setHashTokenValue(373085770);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(102048, "android/telephony/TelephonyManager", "getSimState", telephonyManager, objArr, "int", extraInfo);
        return resultPreInvoke.isIntercept() ? ((Integer) resultPreInvoke.getReturnValue()).intValue() : telephonyManager.getSimState();
    }

    public static String LIZIZ(int i) {
        return i != -1 ? i != 0 ? i != 1 ? i != 2 ? i != 3 ? "" : "cellular&wifi" : "wifi" : "cellular" : "no_network" : "error";
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZLLL(android.content.Context r6) {
        /*
            int r0 = X.C441920HEl.LIZIZ
            r5 = 0
            if (r0 != 0) goto L33
            if (r6 == 0) goto L2e
            android.telephony.TelephonyManager r0 = X.C441920HEl.LIZJ     // Catch: java.lang.Exception -> L22
            if (r0 != 0) goto L16
            java.lang.String r0 = "phone"
            java.lang.Object r0 = r6.getSystemService(r0)     // Catch: java.lang.Exception -> L22
            android.telephony.TelephonyManager r0 = (android.telephony.TelephonyManager) r0     // Catch: java.lang.Exception -> L22
            X.C441920HEl.LIZJ = r0     // Catch: java.lang.Exception -> L22
        L16:
            android.telephony.TelephonyManager r0 = X.C441920HEl.LIZJ     // Catch: java.lang.Exception -> L22
            if (r0 == 0) goto L2e
            int r1 = LIZ(r0)     // Catch: java.lang.Exception -> L22
            r0 = 5
            if (r1 == r0) goto L2e
            goto L30
        L22:
            r4 = move-exception
            java.lang.String r3 = "c.b.sd.ac.pla.onekey.CommonUtils"
            java.lang.String r2 = "isSimCardReadyInner"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
        L2e:
            r0 = 1
            goto L31
        L30:
            r0 = -1
        L31:
            X.C441920HEl.LIZIZ = r0
        L33:
            int r0 = X.C441920HEl.LIZIZ
            if (r0 <= 0) goto L38
            r5 = 1
        L38:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C441920HEl.LIZLLL(android.content.Context):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0061  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZJ(android.content.Context r12) {
        /*
            r3 = 0
            r9 = r12
            if (r9 == 0) goto L60
            java.lang.String r4 = "android.permission.READ_PHONE_STATE"
            boolean r0 = android.text.TextUtils.isEmpty(r4)
            if (r0 != 0) goto L60
            r2 = 102608(0x190d0, float:1.43784E-40)
            boolean r1 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r2, r9)
            r0 = 1
            if (r1 != 0) goto L61
            java.lang.Object[] r10 = new java.lang.Object[r0]
            r10[r3] = r4
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r2, r9, r10)
            if (r0 != 0) goto L61
            com.bytedance.helios.statichook.api.HeliosApiHook r5 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r5.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r12 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r0 = "(Ljava/lang/String;)I"
            r12.<init>(r3, r0)
            r2 = 1321680653(0x4ec73f0d, float:1.67139904E9)
            java.lang.String r1 = java.lang.String.valueOf(r2)
            java.lang.String r0 = "auto_cert_"
            java.lang.String r0 = r0.concat(r1)
            r12.proxyCallerToken = r0
            r12.setHashTokenValue(r2)
            r12.psm = r3
            r6 = 102608(0x190d0, float:1.43784E-40)
            java.lang.String r7 = "android/content/Context"
            java.lang.String r8 = "checkSelfPermission"
            java.lang.String r11 = "int"
            com.bytedance.helios.statichook.api.Result r1 = r5.preInvoke(r6, r7, r8, r9, r10, r11, r12)
            boolean r0 = r1.isIntercept()
            if (r0 == 0) goto L61
            java.lang.Object r0 = r1.getReturnValue()
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
        L5d:
            if (r0 != 0) goto L60
            r3 = 1
        L60:
            return r3
        L61:
            int r0 = r9.checkSelfPermission(r4)
            goto L5d
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C441920HEl.LIZJ(android.content.Context):boolean");
    }
}
