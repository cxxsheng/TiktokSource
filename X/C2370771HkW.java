package X;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.safemode.SmartProtected.state.ExceptionManager;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import java.io.File;
import java.io.IOException;
import java.nio.charset.Charset;
import org.apache.commons.io.FileUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1HkW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2370771HkW {
    public static final Gson LIZ = new Gson();

    public static void LIZLLL(String str) throws JSONException {
        Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("safe_mode_v2_event", 1);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("cf_names", str);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.sa.saf", "rmaksnfa", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        LIZJ(kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo, "safemode_make_snapshot_fail", jSONObject);
    }

    public static void LJ(String str) throws JSONException {
        Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("safe_mode_v2_event", 1);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("cf_names", str);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.sa.saf", "rrolbacfa", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        LIZJ(kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo, "safemode_roll_back_fail", jSONObject);
    }

    public static void LIZIZ(C1302040jsV c1302040jsV, int i) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("reachType", i);
            jSONObject.put("crash", c1302040jsV.LIZLLL());
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.sa.saf", "rhexcer", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        LIZJ(null, "safemode_handle_exception_error", jSONObject);
        C2370841Hkd.LIZ(String.format("reportHandleExceptionError reachType:%d", Integer.valueOf(i)));
    }

    public static void LJFF(C1302040jsV c1302040jsV, int i) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("reachType", i);
            jSONObject.put("crash", c1302040jsV.LIZLLL());
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.sa.saf", "rtrihexc", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        LIZJ(null, "safemode_trigger_handle_exception", jSONObject);
        C2370841Hkd.LIZ(String.format("reportTriggerHandleException reachType:%d", Integer.valueOf(i)));
    }

    public static void LIZ(Context context, JSONObject jSONObject) throws JSONException {
        ExceptionManager.ExceptionRecord exceptionRecordLIZJ = ExceptionManager.LIZIZ(context).LIZJ();
        if (exceptionRecordLIZJ != null) {
            try {
                jSONObject.put("rType", exceptionRecordLIZJ.getCrashCode());
                jSONObject.put("rStack", exceptionRecordLIZJ.getCrashReason());
                C2370841Hkd.LJ("SafeModeReporter", "addEnterRollBackStack rType " + exceptionRecordLIZJ.getCrashCode());
                C2370841Hkd.LJ("SafeModeReporter", "addEnterRollBackStack rStack " + exceptionRecordLIZJ.getCrashReason());
                return;
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.sa.saf", "aenrolbacsta4", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return;
            }
        }
        C2370841Hkd.LIZLLL("SafeModeReporter", "can't find last enter roll back stack");
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJI(java.lang.String r6, com.bytedance.ies.safemode.SmartProtected.state.ExceptionManager.ExceptionRecord r7, java.lang.String r8) {
        /*
            int r1 = r8.hashCode()     // Catch: java.lang.Exception -> L69
            r0 = -1097757094(0xffffffffbe918e5a, float:-0.28428918)
            r5 = 0
            r4 = 2
            r3 = 1
            if (r1 == r0) goto L22
            r0 = -906531337(0xffffffffc9f76df7, float:-2026942.9)
            if (r1 == r0) goto L17
            r0 = 61279884(0x3a70e8c, float:9.818718E-37)
            if (r1 != r0) goto L2d
            goto L30
        L17:
            java.lang.String r0 = "LOG_TYPE_SMART_PROTECTOR_SUCCESSFUL_EXCEPTION"
            boolean r0 = r8.equals(r0)     // Catch: java.lang.Exception -> L69
            if (r0 == 0) goto L2d
            java.lang.String r2 = "SUCCESSFUL"
            goto L3a
        L22:
            java.lang.String r0 = "LOG_TYPE_SMART_PROTECTOR_FAILED_EXCEPTION"
            boolean r0 = r8.equals(r0)     // Catch: java.lang.Exception -> L69
            if (r0 == 0) goto L2d
            java.lang.String r2 = "FAILED"
            goto L3a
        L2d:
            java.lang.String r2 = "default"
            goto L3a
        L30:
            java.lang.String r0 = "LOG_TYPE_PROTECTOR_REACH_EXCEPTION"
            boolean r0 = r8.equals(r0)     // Catch: java.lang.Exception -> L69
            if (r0 == 0) goto L2d
            java.lang.String r2 = "REACH"
        L3a:
            java.lang.String r1 = "%s PROTECTOR %s"
            java.lang.Object[] r0 = new java.lang.Object[r4]     // Catch: java.lang.Exception -> L69
            r0[r5] = r2     // Catch: java.lang.Exception -> L69
            r0[r3] = r6     // Catch: java.lang.Exception -> L69
            java.lang.String r1 = java.lang.String.format(r1, r0)     // Catch: java.lang.Exception -> L69
            java.lang.String r0 = "safe_mode_exception_repo"
            com.bytedance.keva.Keva r2 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo(r0, r3)     // Catch: java.lang.Exception -> L69
            java.lang.String r0 = "log_tye"
            r2.storeString(r0, r8)     // Catch: java.lang.Exception -> L69
            java.lang.String r0 = "exception_msg"
            r2.storeString(r0, r1)     // Catch: java.lang.Exception -> L69
            java.lang.String r1 = "exception_type"
            java.lang.String r0 = r7.getCrashType()     // Catch: java.lang.Exception -> L69
            r2.storeString(r1, r0)     // Catch: java.lang.Exception -> L69
            java.lang.String r1 = "exception_stack"
            java.lang.String r0 = r7.getCrashReason()     // Catch: java.lang.Exception -> L69
            r2.storeString(r1, r0)     // Catch: java.lang.Exception -> L69
            return
        L69:
            r4 = move-exception
            java.lang.String r3 = "c.b.ie.sa.saf"
            java.lang.String r2 = "sarsta4"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2370771HkW.LJI(java.lang.String, com.bytedance.ies.safemode.SmartProtected.state.ExceptionManager$ExceptionRecord, java.lang.String):void");
    }

    public static void LIZJ(Keva keva, String str, JSONObject jSONObject) throws JSONException {
        try {
            jSONObject.put("recordTime", System.currentTimeMillis());
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.sa.saf", "rinn", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        if (keva != null) {
            keva.storeBoolean(str, true);
            keva.storeString(String.format("%s_params", str), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            return;
        }
        Context context = C2370751HkU.LIZIZ().LJFF;
        if (context == null) {
            return;
        }
        File file = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context).getAbsolutePath(), "SafeModeReporter");
        File file2 = new File(file, str);
        try {
            FileUtils.forceMkdir(file);
            FileUtils.forceMkdir(file2);
            FileUtils.writeStringToFile(new File(file2, String.format("%d.json", Long.valueOf(System.currentTimeMillis()))), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject), Charset.forName("UTF-8"));
        } catch (IOException e2) {
            CatcherTrace.reportThrowable(e2, "c.b.ie.sa.saf", "sto1infi", "java/io/IOException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
        }
    }
}
