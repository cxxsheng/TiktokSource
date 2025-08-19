package X;

import android.telephony.TelephonyManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;

/* renamed from: X.0H2u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C438890H2u {
    public static String LIZ(TelephonyManager telephonyManager) {
        if (HeliosOptimize.shouldSkip(102023, telephonyManager)) {
            return telephonyManager.getSimCountryIso();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(102023, telephonyManager, objArr)) {
            return telephonyManager.getSimCountryIso();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/lang/String;");
        extraInfo.setHashTokenValue(862115437);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(102023, "android/telephony/TelephonyManager", "getSimCountryIso", telephonyManager, objArr, "java.lang.String", extraInfo);
        return resultPreInvoke.isIntercept() ? (String) resultPreInvoke.getReturnValue() : telephonyManager.getSimCountryIso();
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0073 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.String LIZIZ() {
        /*
            java.lang.String r5 = "1"
            java.lang.String r4 = "java/lang/Exception"
            r6 = 0
            com.bytedance.ies.ugc.appcontext.AppContextManager r0 = com.bytedance.ies.ugc.appcontext.AppContextManager.INSTANCE     // Catch: java.lang.Exception -> L28
            android.content.Context r0 = r0.getApplicationContext()     // Catch: java.lang.Exception -> L28
            X.0HFs r2 = X.C442250HFs.LIZIZ(r0)     // Catch: java.lang.Exception -> L28
            java.lang.String r1 = "enable_region_swtich"
            r2.getClass()     // Catch: java.lang.Exception -> L28
            boolean r0 = android.text.TextUtils.isEmpty(r1)     // Catch: java.lang.Exception -> L28
            if (r0 != 0) goto L23
            org.json.JSONObject r0 = r2.LIZ     // Catch: java.lang.Exception -> L28
            if (r0 == 0) goto L23
            int r1 = r0.optInt(r1, r6)     // Catch: java.lang.Exception -> L28
            goto L24
        L23:
            r1 = 0
        L24:
            r0 = 1
            if (r1 != r0) goto L30
            goto L31
        L28:
            r2 = move-exception
            java.lang.String r1 = "c.s.a.u.aw.lan7.reg16"
            java.lang.String r0 = "isop"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r2, r1, r0, r4, r5)
        L30:
            r0 = 0
        L31:
            java.lang.String r3 = ""
            if (r0 == 0) goto L73
            com.bytedance.ies.ugc.appcontext.AppContextManager r0 = com.bytedance.ies.ugc.appcontext.AppContextManager.INSTANCE
            android.content.Context r1 = r0.getApplicationContext()
            java.lang.String r0 = "test_setting"
            android.content.SharedPreferences r1 = com.ss.android.ugc.aweme.keva.KevaSpAopHook.getSharedPreferences(r1, r0, r6)
            java.lang.String r0 = "pref_carrier"
            java.lang.String r1 = r1.getString(r0, r3)
            boolean r0 = android.text.TextUtils.isEmpty(r1)
            if (r0 != 0) goto L73
        L4f:
            boolean r0 = android.text.TextUtils.isEmpty(r1)
            if (r0 == 0) goto L67
            java.util.Locale r0 = java.util.Locale.CHINA
            java.lang.String r1 = r0.getCountry()
            boolean r0 = android.text.TextUtils.isEmpty(r1)
            if (r0 == 0) goto L67
            java.util.Locale r0 = java.util.Locale.CHINA
            java.lang.String r1 = r0.getCountry()
        L67:
            boolean r0 = android.text.TextUtils.isEmpty(r1)
            if (r0 != 0) goto L6e
            r3 = r1
        L6e:
            java.lang.String r0 = r3.toUpperCase()
            return r0
        L73:
            com.bytedance.ies.ugc.appcontext.AppContextManager r0 = com.bytedance.ies.ugc.appcontext.AppContextManager.INSTANCE     // Catch: java.lang.Exception -> L87
            android.content.Context r1 = r0.getApplicationContext()     // Catch: java.lang.Exception -> L87
            java.lang.String r0 = "phone"
            java.lang.Object r0 = r1.getSystemService(r0)     // Catch: java.lang.Exception -> L87
            android.telephony.TelephonyManager r0 = (android.telephony.TelephonyManager) r0     // Catch: java.lang.Exception -> L87
            java.lang.String r1 = LIZ(r0)     // Catch: java.lang.Exception -> L87
            goto L93
        L87:
            r2 = move-exception
            java.lang.String r1 = "c.s.a.u.aw.lan7.reg10"
            java.lang.String r0 = "gsim1cou6"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r2, r1, r0, r4, r5)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r2)
            r1 = r3
        L93:
            boolean r0 = android.text.TextUtils.isEmpty(r1)
            if (r0 != 0) goto L4f
            java.lang.String r1 = r1.toUpperCase()
            goto L4f
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C438890H2u.LIZIZ():java.lang.String");
    }
}
