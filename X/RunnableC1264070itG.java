package X;

import android.os.Process;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.CrashType;
import com.bytedance.crash.config.NetConfig;
import com.bytedance.crash.entity.Header;
import com.bytedance.crash.event.EnsureReportData;
import com.bytedance.crash.jni.NativeBridge;
import com.bytedance.crash.monitor.EventMonitor;
import com.bytedance.crash.upload.CrashUploader;
import com.bytedance.crash.upload.UploaderUrl;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0itG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class RunnableC1264070itG implements Runnable {
    public static int e = 100;
    public static int f = 30;
    public static boolean g;
    public static boolean h;
    public static final CopyOnWriteArrayList<RunnableC1264070itG> i = new CopyOnWriteArrayList<>();
    public static final HashSet<String> j = new HashSet<>();
    public CallbackRunnable _d_p;
    public C1264080itH a;
    public EventMonitor d;
    public final ConcurrentLinkedQueue<EnsureReportData> c = new ConcurrentLinkedQueue<>();
    public final ConcurrentLinkedQueue<EnsureReportData> b = new ConcurrentLinkedQueue<>();

    public final void LIZ() {
        while (!this.b.isEmpty()) {
            EnsureReportData ensureReportDataPoll = this.b.poll();
            if (LIZIZ(ensureReportDataPoll)) {
                this.c.add(ensureReportDataPoll);
            }
        }
    }

    @Override // java.lang.Runnable
    public final void run() throws JSONException {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("run:");
        C1264990iuk.LJ();
        sb.append(C442860HIb.LIZ());
        sb.append(" ");
        sb.append(this.d.getAppId());
        StringBuilderCache.release(sb);
        C1264610iu8.LIZ();
        LIZ();
        LJIIJ();
        HandlerThreadC1252510iac.postDelayed(this, 30000L);
    }

    public final void LJIIJ() throws JSONException {
        Map<String, String> mapLJJII;
        if (this.c.isEmpty()) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            JSONArray jSONArray = new JSONArray();
            if (!C1264590iu6.LJIJ) {
                C1264590iu6 userDataCenter = this.d.getUserDataCenter();
                userDataCenter.getClass();
                if (NativeBridge.LJJIJIIJIL() && userDataCenter.LJIILLIIL) {
                    mapLJJII = NativeBridge.LJJII();
                } else {
                    mapLJJII = userDataCenter.LIZ;
                }
                Map<String, String> map = C1264970iui.LIZ;
                if (map != null) {
                    HashMap map2 = new HashMap();
                    map2.putAll(mapLJJII);
                    map2.putAll(map);
                    mapLJJII = map2;
                }
            } else {
                mapLJJII = null;
            }
            for (int i2 = 0; !this.c.isEmpty() && i2 <= f; i2++) {
                EnsureReportData ensureReportDataPoll = this.c.poll();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("upload:message:");
                sb.append(ensureReportDataPoll.getMessage());
                sb.append(" log_type:");
                sb.append(ensureReportDataPoll.getLogType());
                StringBuilderCache.release(sb);
                jSONArray.put(ensureReportDataPoll.toJsonObject(this.d, mapLJJII));
            }
            jSONObject.put("data", jSONArray);
            int iMyPid = Process.myPid();
            JSONObject json = Header.createEventHeader(this.d, System.currentTimeMillis(), CrashType.ENSURE, iMyPid).getJson();
            jSONObject.put("header", json);
            if (h) {
                return;
            }
            String strAppendUrlParamsByHeader = UploaderUrl.appendUrlParamsByHeader(NetConfig.getExceptionUploadUrl(), json);
            boolean zUploadEvent = CrashUploader.uploadEvent(strAppendUrlParamsByHeader, jSONObject);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("isSuccess:");
            sb2.append(zUploadEvent);
            sb2.append("  upload:");
            sb2.append(strAppendUrlParamsByHeader);
            StringBuilderCache.release(sb2);
            C1260280in9.LIZIZ().LIZLLL();
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.cr.ev.EnsureDeliverer", "up", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public RunnableC1264070itG(EventMonitor eventMonitor) {
        this.d = eventMonitor;
        i.add(this);
    }

    public final void LJ(int i2) {
        if (LIZJ("core_exception_monitor", null)) {
            return;
        }
        Thread threadCurrentThread = ThreadMethodProxy.currentThread();
        LJIIIIZZ(new EnsureReportData(null, threadCurrentThread.getStackTrace(), i2, null, true, null, threadCurrentThread.getName(), "EnsureNotReachHere", "core_exception_monitor", BgAudioManagerClient.API_CALLBACK_EXCEPTION));
    }

    public final void LJIIIIZZ(final EnsureReportData ensureReportData) {
        if (this.a == null) {
            if (this.b.size() >= e) {
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("cache:");
            sb.append(ensureReportData);
            StringBuilderCache.release(sb);
            this.b.add(ensureReportData);
            return;
        }
        HandlerThreadC1252510iac.post(new Runnable() { // from class: X.0itI
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                if (this.b.LIZIZ(ensureReportData)) {
                    this.b.c.add(ensureReportData);
                }
                RunnableC1264070itG runnableC1264070itG = this.b;
                runnableC1264070itG.LIZ();
                if (runnableC1264070itG.c.size() >= RunnableC1264070itG.f) {
                    runnableC1264070itG.LJIIJ();
                }
            }
        });
    }

    public final boolean LIZIZ(EnsureReportData ensureReportData) {
        boolean z;
        String strLIZ;
        boolean zLIZ;
        boolean z2;
        JSONObject jSONObject;
        if (this.a == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("isCanReport:config = null and event type");
            sb.append(ensureReportData.getLogType());
            StringBuilderCache.release(sb);
            return false;
        }
        String logType = ensureReportData.getLogType();
        boolean z3 = true;
        if (g) {
            z = !j.contains(logType);
        } else {
            z = false;
        }
        if (z) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("the log_type = ");
            sb2.append(ensureReportData.getLogType());
            sb2.append(" and message = ");
            sb2.append(ensureReportData.getMessage());
            sb2.append("is discard because the stop upload");
            StringBuilderCache.release(sb2);
            return false;
        }
        if (!this.a.LIZIZ(ensureReportData.getLogType(), ensureReportData.getMessage())) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("the log_type = ");
            sb3.append(ensureReportData.getLogType());
            sb3.append(" and message = ");
            sb3.append(ensureReportData.getMessage());
            sb3.append("is discard because the config");
            sb3.append(this.a.LIZ(ensureReportData.getLogType()));
            sb3.append(" ");
            C1264080itH c1264080itH = this.a;
            String message = ensureReportData.getMessage();
            if (!c1264080itH.LIZLLL && (jSONObject = c1264080itH.LIZJ) != null) {
                if (Math.random() > jSONObject.optDouble(message, 1.0d)) {
                    z3 = false;
                }
            }
            sb3.append(z3);
            StringBuilderCache.release(sb3);
            return false;
        }
        if (TextUtils.isEmpty(ensureReportData.getMessage())) {
            strLIZ = null;
        } else {
            strLIZ = C1264300itd.LIZ(ensureReportData.getMessage());
        }
        String stackMD5 = ensureReportData.getStackMD5();
        C1260280in9 c1260280in9LIZIZ = C1260280in9.LIZIZ();
        boolean zLIZ2 = c1260280in9LIZIZ.LIZ(C1260280in9.LJFF, stackMD5);
        if (strLIZ != null) {
            zLIZ = c1260280in9LIZIZ.LIZ(C1260280in9.LJI, strLIZ);
        } else {
            zLIZ = false;
        }
        boolean zLIZ3 = c1260280in9LIZIZ.LIZ(C1260280in9.LJ, "ensure_all");
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("checkEnsureLimit:");
        sb4.append(stackMD5);
        sb4.append(" ");
        sb4.append(C1260280in9.LJFF);
        sb4.append("=");
        sb4.append(zLIZ2);
        sb4.append(" ");
        sb4.append(strLIZ);
        sb4.append(" ");
        sb4.append(C1260280in9.LJI);
        sb4.append("=");
        sb4.append(zLIZ);
        sb4.append(" totalExceed=");
        sb4.append(zLIZ3);
        StringBuilderCache.release(sb4);
        if (!zLIZ2 && !zLIZ && !zLIZ3) {
            z2 = false;
        } else {
            z2 = true;
            if (!C1260280in9.LIZLLL) {
                C1260280in9.LIZLLL = true;
            }
        }
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("the message ");
        sb5.append(ensureReportData.getMessage());
        sb5.append("  is exceed limit:");
        sb5.append(z2);
        StringBuilderCache.release(sb5);
        if (z2) {
            return false;
        }
        C1260280in9 c1260280in9LIZIZ2 = C1260280in9.LIZIZ();
        if (stackMD5 != null) {
            c1260280in9LIZIZ2.LIZJ(stackMD5);
        }
        if (strLIZ != null) {
            c1260280in9LIZIZ2.LIZJ(strLIZ);
        }
        c1260280in9LIZIZ2.LIZJ("ensure_all");
        return true;
    }

    public final void LJFF(int i2, String str) {
        if (LIZJ("core_exception_monitor", str)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("reportMessage：isDrop:");
            sb.append(str);
            StringBuilderCache.release(sb);
            return;
        }
        Thread threadCurrentThread = ThreadMethodProxy.currentThread();
        LJIIIIZZ(new EnsureReportData(null, threadCurrentThread.getStackTrace(), i2, str, true, null, threadCurrentThread.getName(), "EnsureNotReachHere", "core_exception_monitor", BgAudioManagerClient.API_CALLBACK_EXCEPTION));
    }

    public final boolean LIZJ(String str, String str2) {
        if (g && (!j.contains(str))) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("isStopUpload：the logType = ");
            sb.append(str);
            sb.append(" message:");
            sb.append(str2);
            StringBuilderCache.release(sb);
            return true;
        }
        if (this.a == null && this.b.size() >= e) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("the logType = ");
            sb2.append(str);
            sb2.append("is discarded the cache exceed 100");
            StringBuilderCache.release(sb2);
            return true;
        }
        if (f <= 0) {
            return true;
        }
        if (C1260280in9.LJIIIIZZ && C1260280in9.LIZIZ().LIZ(C1260280in9.LJ, "ensure_all")) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("the logType = ");
            sb3.append(str);
            sb3.append("is discarded beacuse the report is exceed 100");
            StringBuilderCache.release(sb3);
            return true;
        }
        if (this.a == null && this.b.size() >= e) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("the logType = ");
            sb4.append(str);
            sb4.append("is discarded the cache exceed 100");
            StringBuilderCache.release(sb4);
            return true;
        }
        if (this.a == null) {
            return false;
        }
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("the logType = ");
        sb5.append(str);
        sb5.append("message = ");
        sb5.append(str2);
        sb5.append(" isSample = ");
        sb5.append(this.a.LIZIZ(str, str2));
        StringBuilderCache.release(sb5);
        return !this.a.LIZIZ(str, str2);
    }

    public final void LJI(int i2, String str, Map map) {
        if (LIZJ("core_exception_monitor", str)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("reportMessage：isDrop:");
            sb.append(str);
            StringBuilderCache.release(sb);
            return;
        }
        Thread threadCurrentThread = ThreadMethodProxy.currentThread();
        LJIIIIZZ(new EnsureReportData(null, threadCurrentThread.getStackTrace(), i2, str, true, map, threadCurrentThread.getName(), "EnsureNotReachHere", "core_exception_monitor", BgAudioManagerClient.API_CALLBACK_EXCEPTION));
    }

    public final void LJIIIZ(String str, String str2, Throwable th, Map map) {
        LIZLLL(th, str, map, ThreadMethodProxy.currentThread().getName(), "EnsureNotReachHere", str2);
    }

    public final void LJII(String str, String str2, String str3, String str4, String str5, Map map) {
        String str6 = str5;
        if (TextUtils.isEmpty(str6)) {
            str6 = "core_exception_monitor";
        }
        if (LIZJ(str6, str4)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("reportNativeEnsure：isDrop:");
            sb.append(str6);
            sb.append(" ");
            sb.append(str4);
            StringBuilderCache.release(sb);
            return;
        }
        LJIIIIZZ(new EnsureReportData(str2, str, str4, map, str3, str6, "native_exception", Process.myPid()));
    }

    public final void LIZLLL(Throwable th, String str, Map map, String str2, String str3, String str4) {
        String str5 = str4;
        if (TextUtils.isEmpty(str5)) {
            str5 = "core_exception_monitor";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("reportJavaEnsure:message:");
        sb.append(str);
        sb.append(" ");
        sb.append(C442860HIb.LIZJ());
        StringBuilderCache.release(sb);
        C1264610iu8.LIZ();
        if (LIZJ(str5, str)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("reportJavaEnsure：isDrop:");
            sb2.append(str5);
            sb2.append(" ");
            sb2.append(str);
            StringBuilderCache.release(sb2);
            return;
        }
        LJIIIIZZ(new EnsureReportData(th, null, 0, str, true, map, str2, str3, str5, BgAudioManagerClient.API_CALLBACK_EXCEPTION));
    }
}
