package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.common.applog.TeaAgent;

/* renamed from: X.0Hu1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C459940Hu1 {
    public static String LIZ;

    public static String LIZ() throws Throwable {
        String strLIZIZ;
        if (!TextUtils.isEmpty("https://security.snssdk.com/api/plugin/config/v2/")) {
            try {
                strLIZIZ = LIZIZ();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.plu.uti.soc20", "apsoc2pla1", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                strLIZIZ = "";
            }
            if (TextUtils.isEmpty(strLIZIZ)) {
                return "https://security.snssdk.com/api/plugin/config/v2/";
            }
            StringBuilder sb = new StringBuilder("https://security.snssdk.com/api/plugin/config/v2/");
            sb.append("?");
            sb.append("soc_platform=");
            sb.append(strLIZIZ);
            if (TextUtils.isEmpty(TeaAgent.getServerDeviceId())) {
                C2319721FkN.LJI("execute fetch plugin request, set did=0", true);
                sb.append("&device_id=0");
            }
            return sb.toString();
        }
        throw new IllegalArgumentException("plugin url can not be empty");
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LIZIZ() throws java.lang.Throwable {
        /*
            java.lang.String r0 = X.C459940Hu1.LIZ
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto Lb
            java.lang.String r0 = X.C459940Hu1.LIZ
            return r0
        Lb:
            java.lang.String r5 = ":"
            java.lang.String r0 = X.C459970Hu4.LIZ
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L26
            java.lang.String r4 = X.C459970Hu4.LIZ
        L17:
            X.C459940Hu1.LIZ = r4
            boolean r0 = android.text.TextUtils.isEmpty(r4)
            if (r0 == 0) goto L23
            java.lang.String r0 = android.os.Build.HARDWARE
            X.C459940Hu1.LIZ = r0
        L23:
            java.lang.String r0 = X.C459940Hu1.LIZ
            return r0
        L26:
            r4 = 0
            java.io.FileReader r3 = new java.io.FileReader     // Catch: java.io.IOException -> L6e java.lang.Throwable -> L7a
            java.lang.String r0 = "/proc/cpuinfo"
            r3.<init>(r0)     // Catch: java.io.IOException -> L6e java.lang.Throwable -> L7a
            java.io.BufferedReader r2 = new java.io.BufferedReader     // Catch: java.io.IOException -> L6c java.lang.Throwable -> L7d
            r2.<init>(r3)     // Catch: java.io.IOException -> L6c java.lang.Throwable -> L7d
            java.lang.String r1 = r2.readLine()     // Catch: java.io.IOException -> L70 java.lang.Throwable -> L77
        L37:
            if (r1 == 0) goto L5d
            java.lang.String r0 = "Hardware"
            boolean r0 = r1.startsWith(r0)     // Catch: java.io.IOException -> L70 java.lang.Throwable -> L77
            if (r0 == 0) goto L60
            boolean r0 = r1.contains(r5)     // Catch: java.io.IOException -> L70 java.lang.Throwable -> L77
            if (r0 == 0) goto L60
            int r0 = r1.indexOf(r5)     // Catch: java.io.IOException -> L70 java.lang.Throwable -> L77
            int r0 = r0 + 1
            java.lang.String r1 = r1.substring(r0)     // Catch: java.io.IOException -> L70 java.lang.Throwable -> L77
            boolean r0 = android.text.TextUtils.isEmpty(r1)     // Catch: java.io.IOException -> L70 java.lang.Throwable -> L77
            if (r0 != 0) goto L60
            java.lang.String r0 = r1.trim()     // Catch: java.io.IOException -> L70 java.lang.Throwable -> L77
            X.C459970Hu4.LIZ = r0     // Catch: java.io.IOException -> L70 java.lang.Throwable -> L77
        L5d:
            java.lang.String r4 = X.C459970Hu4.LIZ     // Catch: java.io.IOException -> L70 java.lang.Throwable -> L77
            goto L65
        L60:
            java.lang.String r1 = r2.readLine()     // Catch: java.io.IOException -> L70 java.lang.Throwable -> L77
            goto L37
        L65:
            X.C459970Hu4.LIZ(r2)
            X.C459970Hu4.LIZ(r3)
            goto L17
        L6c:
            r2 = r4
            goto L70
        L6e:
            r3 = r4
            r2 = r4
        L70:
            X.C459970Hu4.LIZ(r2)
            X.C459970Hu4.LIZ(r3)
            goto L17
        L77:
            r0 = move-exception
            r4 = r2
            goto L7e
        L7a:
            r0 = move-exception
            r3 = r4
            goto L7e
        L7d:
            r0 = move-exception
        L7e:
            X.C459970Hu4.LIZ(r4)
            X.C459970Hu4.LIZ(r3)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C459940Hu1.LIZIZ():java.lang.String");
    }
}
