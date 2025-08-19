package X;

import android.os.Build;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.Ensure;
import com.bytedance.crash.jni.NativeBridge;
import com.bytedance.crash.protector.CrashProtectorConfig;
import com.bytedance.crash.util.FileUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.File;
import java.io.FileOutputStream;
import java.util.HashSet;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0itt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public class C1264460itt extends C1264310ite {
    public static JSONObject LJFF;
    public static JSONArray LJI;
    public static boolean LJII;
    public static boolean LJIIIIZZ;
    public static boolean LJIIIZ;
    public C1095410eVE LJ;

    public static boolean LJFF() {
        try {
            return "true".equals(FileUtils.LIZIZ(new File(C1264990iuk.LIZLLL(), "anr_profiler.config")));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.cr.mon.AppMonitorConfigService", "disableAnrProfiler", "java/lang/Throwable", ProfileManager.VERSION);
            return false;
        }
    }

    public C1264460itt(C1265510iva c1265510iva) {
        super(c1265510iva);
    }

    public void LJIIIIZZ(JSONObject jSONObject) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SimpleSettings:");
        sb.append(jSONObject);
        StringBuilderCache.release(sb);
        this.LJ = new C1095410eVE(jSONObject.optInt("crash_limit_issue"), jSONObject.optInt("crash_limit_all"), jSONObject.optInt("crash_limit_exception"), jSONObject.optInt("crash_limit_exception_md5"), jSONObject.optInt("crash_limit_exception_stack"));
    }

    public static boolean LJI(JSONArray jSONArray) {
        if (jSONArray == null) {
            return false;
        }
        try {
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.cr.mon.AppMonitorConfigService", "isSupportApiLevel", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        if (jSONArray.toString().contains("none")) {
            return false;
        }
        if (jSONArray.toString().contains("all")) {
            return true;
        }
        if (jSONArray.length() > 0) {
            for (int i = 0; i < jSONArray.length(); i++) {
                if (Build.VERSION.SDK_INT == Integer.parseInt(jSONArray.optString(i))) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // X.C1264310ite, X.InterfaceC1264400itn
    public final void LIZ(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        boolean z10;
        boolean z11;
        JSONObject jSONObjectOptJSONObject3;
        JSONObject jSONObjectOptJSONObject4;
        boolean z12;
        String strOptString;
        JSONArray jSONArrayOptJSONArray;
        super.LIZ(jSONObject);
        JSONObject jSONObjectOptJSONObject5 = jSONObject.optJSONObject("custom_event_settings");
        FileOutputStream fileOutputStream = null;
        if (jSONObjectOptJSONObject5 == null) {
            jSONObjectOptJSONObject = null;
        } else {
            jSONObjectOptJSONObject = jSONObjectOptJSONObject5.optJSONObject("npth_simple_setting");
        }
        JSONObject jSONObjectOptJSONObject6 = jSONObject.optJSONObject("custom_event_settings");
        if (jSONObjectOptJSONObject6 == null) {
            jSONObjectOptJSONObject2 = null;
        } else {
            jSONObjectOptJSONObject2 = jSONObjectOptJSONObject6.optJSONObject("fd_track");
        }
        LJFF = jSONObjectOptJSONObject2;
        LJI = jSONObjectOptJSONObject.optJSONArray("gwp_asan_set_init_param");
        boolean zLJI = true;
        if (!LJII) {
            String[] strArr = {"custom_event_settings", "npth_simple_setting", "crash_upload_domain"};
            JSONObject jSONObjectLJFF = C1265410ivQ.LJFF(jSONObject, strArr);
            if (jSONObjectLJFF == null) {
                strOptString = null;
            } else {
                strOptString = jSONObjectLJFF.optString(strArr[2]);
            }
            String[] strArr2 = {"custom_event_settings", "npth_simple_setting", "crash_upload_domain_list"};
            JSONObject jSONObjectLJFF2 = C1265410ivQ.LJFF(jSONObject, strArr2);
            if (jSONObjectLJFF2 == null) {
                jSONArrayOptJSONArray = null;
            } else {
                jSONArrayOptJSONArray = jSONObjectLJFF2.optJSONArray(strArr2[2]);
            }
            if (!TextUtils.isEmpty(strOptString) && jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() != 0 && !strOptString.equals(C1264580iu5.LIZ)) {
                int i = 0;
                while (true) {
                    if (i >= jSONArrayOptJSONArray.length()) {
                        break;
                    }
                    if (strOptString.equals(jSONArrayOptJSONArray.optString(i))) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("setDomainName begin:");
                        sb.append(strOptString);
                        StringBuilderCache.release(sb);
                        C1264580iu5.LIZ = strOptString;
                        break;
                    }
                    i++;
                }
            }
        }
        JSONObject jSONObjectOptJSONObject7 = jSONObject.optJSONObject("exception_modules");
        if (jSONObjectOptJSONObject7 != null && (jSONObjectOptJSONObject4 = jSONObjectOptJSONObject7.optJSONObject("biz_exception")) != null) {
            int iOptInt = jSONObjectOptJSONObject4.optInt("enable_upload", 0);
            HashSet hashSet = new HashSet();
            JSONObject jSONObjectOptJSONObject8 = jSONObjectOptJSONObject4.optJSONObject("allow_log_type");
            if (jSONObjectOptJSONObject8 != null) {
                Iterator<String> itKeys = jSONObjectOptJSONObject8.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    if (jSONObjectOptJSONObject8.optInt(next) == 1) {
                        hashSet.add(next);
                    }
                }
            }
            RunnableC1264020itB runnableC1264020itB = RunnableC1264020itB.e;
            if (iOptInt == 1) {
                z12 = true;
            } else {
                z12 = false;
            }
            C8363038k c8363038k = new C8363038k(z12, hashSet);
            runnableC1264020itB.getClass();
            if (C1264610iu8.LIZJ) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("setConfig:");
                sb2.append(c8363038k);
                StringBuilderCache.release(sb2);
            }
            System.currentTimeMillis();
            runnableC1264020itB.a = c8363038k;
            if (!z12) {
                synchronized (runnableC1264020itB.b) {
                    runnableC1264020itB.b.clear();
                }
                synchronized (runnableC1264020itB.c) {
                    runnableC1264020itB.c.clear();
                }
                HandlerThreadC1252510iac.removeCallbacks(runnableC1264020itB);
            } else {
                HandlerThreadC1252510iac.removeCallbacks(runnableC1264020itB);
                HandlerThreadC1252510iac.postDelayed(runnableC1264020itB, 30000L);
                runnableC1264020itB.LIZ();
                runnableC1264020itB.LIZJ();
            }
        }
        if (jSONObjectOptJSONObject.optInt("enable_upload_custom_java_crash") == 1) {
            z = true;
        } else {
            z = false;
        }
        Ensure.setUploadCustomJavaCrashEnable(z);
        if (jSONObjectOptJSONObject.optInt("enable_dump_history_message_java") == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        C1265220iv7.LJ = z2;
        if (jSONObjectOptJSONObject.optInt("enable_dump_history_message_native") == 1) {
            z3 = true;
        } else {
            z3 = false;
        }
        C1265000iul.LIZJ = z3;
        if (jSONObjectOptJSONObject.optInt("enable_dump_view_tree_java") == 1) {
            z4 = true;
        } else {
            z4 = false;
        }
        C1265220iv7.LIZLLL = z4;
        if (jSONObjectOptJSONObject.optInt("enable_dump_view_tree_native") == 1) {
            z5 = true;
        } else {
            z5 = false;
        }
        C1265000iul.LIZIZ = z5;
        if (jSONObjectOptJSONObject.optInt("enable_dump_view_tree_anr") == 1) {
            z6 = true;
        } else {
            z6 = false;
        }
        C1265430ivS.LJJIIJZLJL = z6;
        jSONObjectOptJSONObject.optInt("enable_anrinfo_report");
        jSONObjectOptJSONObject.optInt("enable_user_custom_data");
        jSONObjectOptJSONObject.optInt("enable_logcat_report");
        jSONObjectOptJSONObject.optInt("enable_native_info");
        jSONObjectOptJSONObject.optInt("enable_dump_message");
        jSONObjectOptJSONObject.optInt("disable_looper_monitor");
        if (jSONObjectOptJSONObject.optInt("enable_npth_looper_monitor") == 1) {
            z7 = true;
        } else {
            z7 = false;
        }
        if (jSONObjectOptJSONObject.optInt("disable_dump_trace_try_catch") == 1) {
            z8 = true;
        } else {
            z8 = false;
        }
        if (z7) {
            C1268740j0n.LIZJ.LJFF();
        }
        LJII(jSONObjectOptJSONObject);
        if (jSONObject.optInt("enable_upload_bg_anr") == 1) {
            z9 = true;
        } else {
            z9 = false;
        }
        C1265070ius.LJIIJJI = z9;
        if (jSONObjectOptJSONObject.optInt("SLI_exception") == 1) {
            z10 = true;
        } else {
            z10 = false;
        }
        LJIIIIZZ = z10;
        if (jSONObjectOptJSONObject.optInt("scene_exception") == 1) {
            z11 = true;
        } else {
            z11 = false;
        }
        LJIIIZ = z11;
        if (jSONObjectOptJSONObject.optInt("enable_profiler_java_lock_monitor") == 1) {
            HandlerThreadC1252510iac.post(new Runnable() { // from class: X.0its
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    if (C1264460itt.LJFF()) {
                        return;
                    }
                    try {
                        NativeBridge.LJJJLL();
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.cr.anr1.AnrProfiler$2", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                }
            });
        }
        if (jSONObjectOptJSONObject.optInt("disable_anr_profiler") != 1) {
            zLJI = LJI(jSONObjectOptJSONObject.optJSONArray("disable_api_level_profiler"));
        }
        try {
            FileUtils.LJI(new File(C1264990iuk.LIZLLL(), "anr_profiler.config"), String.valueOf(zLJI), false);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.cr.mon.AppMonitorConfigService", "writeAnrProfilerConfig", "java/lang/Throwable", ProfileManager.VERSION);
        }
        if (z8) {
            NativeBridge.LJJJJLL();
        }
        JSONObject jSONObjectOptJSONObject9 = jSONObject.optJSONObject("exception_modules");
        if (jSONObjectOptJSONObject9 == null) {
            jSONObjectOptJSONObject3 = null;
        } else {
            jSONObjectOptJSONObject3 = jSONObjectOptJSONObject9.optJSONObject("protector");
        }
        CrashProtectorConfig crashProtectorConfig = new CrashProtectorConfig(jSONObjectOptJSONObject3);
        byte[] bArr = crashProtectorConfig.LIZJ;
        int i2 = crashProtectorConfig.LIZLLL;
        try {
            File file = new File(C1264990iuk.LIZLLL(), "crash_protector.config");
            if (!C442870HIc.LIZ(bArr, file, i2)) {
                if (file.exists()) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                }
                if (bArr != null && i2 > 0) {
                    File file2 = new File(C1264990iuk.LIZLLL(), "crash_protector.config.tmp");
                    if (!file2.exists() && !file2.createNewFile()) {
                        return;
                    }
                    try {
                        FileOutputStream fileOutputStream2 = new FileOutputStream(file2, false);
                        try {
                            fileOutputStream2.write(bArr, 0, i2);
                            fileOutputStream2.flush();
                            C1265480ivX.LIZ(fileOutputStream2);
                            if (file2.renameTo(file)) {
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            fileOutputStream = fileOutputStream2;
                            C1265480ivX.LIZ(fileOutputStream);
                            throw th;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                    }
                }
            }
        } catch (Throwable th4) {
            CatcherTrace.reportThrowable(th4, "c.b.cr.pro66.CrashProtector", "updateConfigFile", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:79:0x01a5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJII(org.json.JSONObject r14) {
        /*
            Method dump skipped, instructions count: 647
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1264460itt.LJII(org.json.JSONObject):void");
    }
}
