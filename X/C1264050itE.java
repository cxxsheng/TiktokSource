package X;

import android.os.Process;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.CrashType;
import com.bytedance.crash.dumper.Scraps;
import com.bytedance.crash.entity.Header;
import com.bytedance.crash.monitor.MonitorManager;
import com.bytedance.crash.upload.CrashUploader;
import com.bytedance.crash.upload.UploaderUrl;
import com.bytedance.crash.util.FileUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0itE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1264050itE {
    public static boolean LIZJ;
    public final File LIZ;
    public volatile int LIZIZ;

    public C1264050itE(File file) {
        this.LIZ = file;
    }

    public static void LIZIZ(JSONObject jSONObject) {
        try {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("filters");
            if (jSONObjectOptJSONObject == null) {
                jSONObjectOptJSONObject = new JSONObject();
                jSONObject.put("filters", jSONObjectOptJSONObject);
            }
            jSONObjectOptJSONObject.put("from_custom", ProfileManager.VERSION);
            jSONObjectOptJSONObject.put("storage_free_range", C0HTF.LJ(C0HTF.LJFF()));
            jSONObjectOptJSONObject.put("alog_inited", C1264940iuf.LIZJ());
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.cr.cr.CustomJavaHandler", "appendFilters", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public static void LIZ(JSONObject jSONObject) {
        try {
            C1265600ivj appMonitor = MonitorManager.getAppMonitor();
            JSONObject jSONObject2 = new JSONObject();
            if (appMonitor != null) {
                for (Map.Entry entry : ((HashMap) appMonitor.getUserDataCenter().LJ(CrashType.JAVA)).entrySet()) {
                    jSONObject2.put((String) entry.getKey(), entry.getValue());
                }
            }
            if (!C1265410ivQ.LJII(jSONObject2)) {
                jSONObject.put("custom", jSONObject2);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.cr.cr.CustomJavaHandler", "appendCustomData", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final void LIZLLL(final Thread thread, final Throwable th) {
        if (!LIZJ && MonitorManager.getAppMonitor() != null && this.LIZIZ <= 3) {
            this.LIZIZ++;
            HandlerThreadC1252510iac.post(new Runnable() { // from class: X.0itF
                public CallbackRunnable _d_p;
                public final /* synthetic */ boolean c = false;

                @Override // java.lang.Runnable
                public final void run() {
                    File file;
                    try {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        JSONObject jSONObjectLJ = C1264050itE.LJ(thread, th);
                        C1265600ivj appMonitor = MonitorManager.getAppMonitor();
                        CrashType crashType = CrashType.JAVA;
                        Header headerCreateEventHeader = Header.createEventHeader(appMonitor, jCurrentTimeMillis, crashType, Process.myPid());
                        if (this.c && (file = this.d.LIZ) != null) {
                            File fileLIZIZ = C1265480ivX.LIZIZ(file, "custom_crash");
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(Process.myPid());
                            sb.append("_");
                            sb.append(jCurrentTimeMillis);
                            File file2 = new File(fileLIZIZ, StringBuilderCache.release(sb));
                            C1265480ivX.LIZJ(file2);
                            C1264050itE.LIZJ(file2, jSONObjectLJ);
                            FileUtils.deleteFile(file2);
                        }
                        C1265410ivQ.LJIIIZ(jSONObjectLJ, "header", headerCreateEventHeader.getJson());
                        String urlByCrashTypeAndHeader = UploaderUrl.getUrlByCrashTypeAndHeader(crashType, headerCreateEventHeader.getJson());
                        CrashUploader.uploadCrashLogWithAttachment(crashType.toString(), urlByCrashTypeAndHeader, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLJ), new ArrayList());
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("upload:");
                        sb2.append(urlByCrashTypeAndHeader);
                        StringBuilderCache.release(sb2);
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.cr.cr.CustomJavaHandler$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                }
            });
        }
    }

    public static void LIZJ(File file, JSONObject jSONObject) {
        try {
            C1252350iaM.LJ(file, true);
            if (C1252350iaM.LIZLLL(file)) {
                String strLIZIZ = FileUtils.LIZIZ(new File(file, "logcat.txt"));
                JSONArray jSONArray = new JSONArray();
                jSONArray.put(strLIZIZ);
                jSONObject.put("logcat", jSONArray);
                if (!strLIZIZ.isEmpty() && strLIZIZ.length() > 10) {
                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("filters");
                    if (jSONObjectOptJSONObject == null) {
                        jSONObjectOptJSONObject = new JSONObject();
                        jSONObject.put("filters", jSONObjectOptJSONObject);
                    }
                    C1265410ivQ.LJIIIZ(jSONObjectOptJSONObject, "has_logcat", "true");
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.cr.cr.CustomJavaHandler", "dumpLogcat", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public static JSONObject LJ(Thread thread, Throwable th) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            StackTraceElement[] stackTrace = th.getStackTrace();
            if (stackTrace.length == 0) {
                return jSONObject;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            StringBuilder sb = new StringBuilder();
            for (StackTraceElement stackTraceElement : stackTrace) {
                C1278270jGA.LIZJ(stackTraceElement, sb);
            }
            String string = sb.toString();
            C1265410ivQ.LJIIIZ(jSONObject, "data", string);
            jSONObject.put("crash_time", jCurrentTimeMillis);
            jSONObject.put("crash_thread_name", thread.getName());
            jSONObject.put("crash_md5", C1264300itd.LIZ(string));
            jSONObject.put("process_name", C442860HIb.LIZJ());
            jSONObject.put("app_start_time", C1264990iuk.LIZIZ());
            jSONObject.put("pid", Process.myPid());
            jSONObject.put("isJava", 1);
            jSONObject.put("isOOM", false);
            String str = C1264990iuk.LJII;
            if (str != null) {
                jSONObject.put("business", str);
            }
            LIZ(jSONObject);
            LIZIZ(jSONObject);
            Scraps.pushTo(jSONObject);
            C1265400ivP.LIZIZ(jSONObject);
            jSONObject.put("is_background", C1265440ivT.LIZLLL());
            C1265440ivT.LJII(jSONObject);
            C1265440ivT.LJIIIIZZ(jSONObject);
            return jSONObject;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.cr.cr.CustomJavaHandler", "tjob", "java/lang/Exception", ProfileManager.VERSION);
            return jSONObject;
        }
    }
}
