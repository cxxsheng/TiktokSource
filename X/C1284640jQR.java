package X;

import android.app.ActivityManager;
import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.apm.ApmContext;
import com.bytedance.apm.MonitorCoreExceptionManager;
import com.bytedance.apm.PerfConfig;
import com.bytedance.apm.core.ActivityLifeObserver;
import com.bytedance.apm.data.type.ExceptionLogData;
import com.bytedance.apm.thread.AsyncEventManager;
import com.bytedance.apm.thread.ThreadWithHandler;
import com.bytedance.apm.trace.fps.FpsTracer;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.util.JellyBeanV16Compat;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.monitor.collector.PerfMonitorManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.coremedia.iso.boxes.UserBox;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.xiaomi.mipush.sdk.Constants;
import java.util.LinkedList;
import java.util.concurrent.TimeoutException;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0jQR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1284640jQR {
    public static volatile C1284640jQR LJIIL;
    public ThreadWithHandler LIZ;
    public volatile boolean LIZIZ;
    public final String LJ;
    public C1284850jQm LJI;
    public long LIZJ = 2500;
    public long LIZLLL = 5000;
    public final StringBuilder LJFF = new StringBuilder(1200);
    public C1284850jQm LJII = null;
    public volatile boolean LJIIIIZZ = false;
    public volatile boolean LJIIIZ = false;
    public boolean LJIIJ = true;
    public final LinkedList<ExceptionLogData> LJIIJJI = new LinkedList<>();

    public static C1284640jQR LIZJ() {
        if (LJIIL == null) {
            synchronized (C1284640jQR.class) {
                if (LJIIL == null) {
                    LJIIL = new C1284640jQR();
                }
            }
        }
        return LJIIL;
    }

    public C1284640jQR() {
        new Runnable() { // from class: X.0jQV
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1284850jQm c1284850jQm = this.a.LJI;
                if (c1284850jQm == null) {
                    return;
                }
                try {
                    c1284850jQm.LIZ();
                    StackTraceElement[] stackTrace = ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()).getStackTrace();
                    if (stackTrace[0].getClassName().startsWith(this.a.LJ)) {
                        return;
                    }
                    C1284850jQm c1284850jQm2 = this.a.LJI;
                    System.currentTimeMillis();
                    c1284850jQm2.getClass();
                    this.a.LJI.LJIIL = stackTrace;
                    if (ApmContext.isDebugMode()) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("main thread task execute more than ");
                        sb.append(this.a.LIZJ);
                        sb.append("ms");
                        new TimeoutException(StringBuilderCache.release(sb)).setStackTrace(stackTrace);
                    }
                    this.a.LJFF.setLength(0);
                    for (StackTraceElement stackTraceElement : stackTrace) {
                        StringBuilder sb2 = this.a.LJFF;
                        sb2.append("\tat " + stackTraceElement.getClassName());
                        sb2.append(".");
                        sb2.append(stackTraceElement.getMethodName());
                        sb2.append("(");
                        sb2.append(stackTraceElement.getFileName());
                        sb2.append(Constants.COLON_SEPARATOR);
                        sb2.append(stackTraceElement.getLineNumber());
                        sb2.append(")\n");
                    }
                    C1284640jQR c1284640jQR = this.a;
                    c1284640jQR.LJI.LJIILJJIL = c1284640jQR.LJFF.toString();
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.apm.blo.StackThread$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                    MonitorCoreExceptionManager.getInstance().ensureNotReachHere(th, "block_deal_exception");
                }
            }
        };
        new Runnable() { // from class: X.0jQQ
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    if (this.a.LJI == null) {
                        return;
                    }
                    StackTraceElement[] stackTrace = ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()).getStackTrace();
                    if (stackTrace[0].getClassName().startsWith(this.a.LJ)) {
                        return;
                    }
                    C1284850jQm c1284850jQm = this.a.LJI;
                    System.currentTimeMillis();
                    c1284850jQm.getClass();
                    this.a.LJI.LJIILIIL = stackTrace;
                    if (C1282670jNG.LIZ == null) {
                        synchronized (C1282670jNG.class) {
                            if (C1282670jNG.LIZ == null) {
                                C1282670jNG.LIZ = new C1282670jNG();
                            }
                        }
                    }
                    C1282670jNG.LIZ.getClass();
                    C1282670jNG.LIZ();
                    C1284850jQm c1284850jQm2 = this.a.LJI;
                    try {
                        JSONObject jSONObject = new JSONObject();
                        Context context = ApmContext.getContext();
                        if (context != null) {
                            ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
                            ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
                            activityManager.getMemoryInfo(memoryInfo);
                            jSONObject.put("availMem", memoryInfo.availMem);
                            jSONObject.put("lowMemory", memoryInfo.lowMemory);
                            jSONObject.put("threshold", memoryInfo.threshold);
                            jSONObject.put("totalMem", JellyBeanV16Compat.getTotalMem(memoryInfo));
                        }
                        Runtime runtime = Runtime.getRuntime();
                        jSONObject.put("max_memory", runtime.maxMemory());
                        jSONObject.put("free_memory", runtime.freeMemory());
                        jSONObject.put("total_memory", runtime.totalMemory());
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.apm.blo.StackThread", "gmem2i", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    c1284850jQm2.getClass();
                    this.a.LJI.LJIIIZ = true;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.apm.blo.StackThread$2", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                    MonitorCoreExceptionManager.getInstance().ensureNotReachHere(th, "serious_block_deal_exception");
                }
            }
        };
        this.LJ = C1284640jQR.class.getName();
    }

    public static JSONObject LIZLLL(C1284850jQm c1284850jQm) throws JSONException {
        long j = c1284850jQm.LJII - c1284850jQm.LJI;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("timestamp", c1284850jQm.LJIIIIZZ);
            jSONObject.put("crash_time", c1284850jQm.LJIIIIZZ);
            jSONObject.put("is_main_process", ApmContext.isMainProcess());
            jSONObject.put("process_name", ApmContext.getCurrentProcessName());
            jSONObject.put("block_duration", j);
            jSONObject.put("last_scene", c1284850jQm.LJIILLIIL);
            return jSONObject;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.apm.blo.StackThread", "packRecord", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return jSONObject;
        }
    }

    public final void LIZ(ExceptionLogData exceptionLogData) {
        while (this.LJIIJJI.size() != 0) {
            if (exceptionLogData.LIZLLL - this.LJIIJJI.getFirst().LIZLLL >= 0 && exceptionLogData.LIZLLL - this.LJIIJJI.getFirst().LIZLLL <= 60000) {
                if (this.LJIIJJI.size() <= 60) {
                    break;
                } else {
                    this.LJIIJJI.removeFirst();
                }
            } else {
                this.LJIIJJI.removeFirst();
            }
        }
        this.LJIIJJI.addLast(exceptionLogData);
    }

    public final void LJ(boolean z) {
        boolean z2;
        StackTraceElement[] stackTraceElementArr;
        try {
            if (this.LIZ.isReady()) {
                final C1284850jQm c1284850jQm = this.LJII;
                if (c1284850jQm != null) {
                    if (z) {
                        c1284850jQm.LJFF = true;
                    }
                    AsyncEventManager.getInstance().post(new Runnable() { // from class: X.0jQa
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            C1284850jQm c1284850jQm2 = c1284850jQm;
                            if (c1284850jQm2.LJII - c1284850jQm2.LJI > this.b.LIZLLL && C1285970jSa.LIZJ("serious_block_monitor")) {
                                C1284850jQm c1284850jQm3 = this.b.LJI;
                                PerfMonitorManager perfMonitorManager = PerfMonitorManager.getInstance();
                                C1284850jQm c1284850jQm4 = c1284850jQm;
                                perfMonitorManager.dumpInfos(c1284850jQm4.LJI, c1284850jQm4.LJII);
                                c1284850jQm3.getClass();
                            }
                            c1284850jQm.getClass();
                            C1284850jQm c1284850jQm5 = c1284850jQm;
                            if (c1284850jQm5.LJIILJJIL == null || c1284850jQm5.LJIIJJI) {
                                c1284850jQm5.LJIILJJIL = "Invalid Stack\n";
                            }
                            try {
                                String strLIZ = C1276860jDt.LIZ(c1284850jQm5.LIZIZ);
                                C1284640jQR c1284640jQR = this.b;
                                C1284850jQm c1284850jQm6 = c1284850jQm;
                                c1284640jQR.LJFF(c1284850jQm6, strLIZ, c1284850jQm6.LIZLLL);
                                if (c1284850jQm.LJIIIZ && this.b.LIZIZ) {
                                    this.b.getClass();
                                }
                                C1284640jQR c1284640jQR2 = this.b;
                                C1284850jQm c1284850jQm7 = c1284850jQm;
                                c1284640jQR2.getClass();
                                C1284640jQR.LJI(c1284850jQm7, strLIZ);
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.b.apm.blo.StackThread$3", "ru", "java/lang/Exception", ProfileManager.VERSION);
                            }
                        }
                    });
                    this.LJII = null;
                }
                C1284850jQm c1284850jQm2 = this.LJI;
                if (c1284850jQm2 != null) {
                    long j = c1284850jQm2.LJI;
                    if (j >= 0 && c1284850jQm2.LJII == -1) {
                        long j2 = AbstractC1285950jSY.LIZIZ;
                        c1284850jQm2.LJII = j2;
                        if (j2 - j > this.LIZJ) {
                            String injectScene = FpsTracer.getInjectScene();
                            if (TextUtils.isEmpty(injectScene)) {
                                c1284850jQm2.LJIILLIIL = ActivityLifeObserver.getInstance().getTopActivityClassName();
                            } else {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append(injectScene);
                                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                                sb.append(ActivityLifeObserver.getInstance().getTopActivityClassName());
                                c1284850jQm2.LJIILLIIL = StringBuilderCache.release(sb);
                            }
                            this.LJI.LJIIIIZZ = System.currentTimeMillis();
                            C1284850jQm c1284850jQm3 = this.LJI;
                            c1284850jQm3.LJIIJJI = true;
                            c1284850jQm3.LIZLLL = z;
                            c1284850jQm3.LIZJ = this.LJIIIIZZ;
                            C1284850jQm c1284850jQm4 = this.LJI;
                            c1284850jQm4.getClass();
                            final C1284850jQm c1284850jQm5 = new C1284850jQm(c1284850jQm4.LJI, c1284850jQm4.LIZIZ);
                            c1284850jQm5.LJII = c1284850jQm4.LJII;
                            boolean z3 = c1284850jQm4.LIZ;
                            c1284850jQm5.LIZ = z3;
                            c1284850jQm5.LIZJ = c1284850jQm4.LIZJ;
                            c1284850jQm5.LIZLLL = c1284850jQm4.LIZLLL;
                            c1284850jQm5.LJ = c1284850jQm4.LJ;
                            c1284850jQm5.LJFF = c1284850jQm4.LJFF;
                            c1284850jQm5.LJIIIIZZ = c1284850jQm4.LJIIIIZZ;
                            c1284850jQm5.LJIIIZ = c1284850jQm4.LJIIIZ;
                            c1284850jQm5.LJIIJ = c1284850jQm4.LJIIJ;
                            c1284850jQm5.LJIIL = c1284850jQm4.LJIIL;
                            c1284850jQm5.LJIILIIL = c1284850jQm4.LJIILIIL;
                            c1284850jQm5.LJIILJJIL = c1284850jQm4.LJIILJJIL;
                            c1284850jQm5.LJIILL = c1284850jQm4.LJIILL;
                            c1284850jQm5.LJIILLIIL = c1284850jQm4.LJIILLIIL;
                            c1284850jQm5.LJIIJJI = c1284850jQm4.LJIIJJI;
                            if (!z3) {
                                c1284850jQm5.LIZ();
                            }
                            if (c1284850jQm5.LJII - c1284850jQm5.LJI >= this.LIZLLL) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            c1284850jQm5.LJIIIZ = z2;
                            C1284820jQj lastMessageItem = PerfMonitorManager.getInstance().getLastMessageItem();
                            if (lastMessageItem != null) {
                                StackTraceElement[] stackTraceElementArr2 = c1284850jQm5.LJIIL;
                                if (stackTraceElementArr2 == null) {
                                    stackTraceElementArr2 = new StackTraceElement[]{new StackTraceElement("Invalid Stack\n", "a", "a.java", 1)};
                                }
                                if (c1284850jQm5.LJIIIZ) {
                                    stackTraceElementArr = c1284850jQm5.LJIILIIL;
                                    if (stackTraceElementArr == null) {
                                        stackTraceElementArr = new StackTraceElement[]{new StackTraceElement("Invalid Stack\n", "a", "a.java", 1)};
                                    }
                                } else {
                                    stackTraceElementArr = null;
                                }
                                if (!TextUtils.isEmpty(UserBox.TYPE)) {
                                    lastMessageItem.LJIIL = UserBox.TYPE;
                                }
                                lastMessageItem.LJIIIZ = stackTraceElementArr2;
                                if (stackTraceElementArr != null) {
                                    lastMessageItem.LJIIJ = stackTraceElementArr;
                                }
                                if (!TextUtils.isEmpty(null)) {
                                    lastMessageItem.LJIIJJI = null;
                                }
                            }
                            if (c1284850jQm5.LJIIJ) {
                                AsyncEventManager.getInstance().post(new Runnable() { // from class: X.0jQa
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        C1284850jQm c1284850jQm22 = c1284850jQm5;
                                        if (c1284850jQm22.LJII - c1284850jQm22.LJI > this.b.LIZLLL && C1285970jSa.LIZJ("serious_block_monitor")) {
                                            C1284850jQm c1284850jQm32 = this.b.LJI;
                                            PerfMonitorManager perfMonitorManager = PerfMonitorManager.getInstance();
                                            C1284850jQm c1284850jQm42 = c1284850jQm5;
                                            perfMonitorManager.dumpInfos(c1284850jQm42.LJI, c1284850jQm42.LJII);
                                            c1284850jQm32.getClass();
                                        }
                                        c1284850jQm5.getClass();
                                        C1284850jQm c1284850jQm52 = c1284850jQm5;
                                        if (c1284850jQm52.LJIILJJIL == null || c1284850jQm52.LJIIJJI) {
                                            c1284850jQm52.LJIILJJIL = "Invalid Stack\n";
                                        }
                                        try {
                                            String strLIZ = C1276860jDt.LIZ(c1284850jQm52.LIZIZ);
                                            C1284640jQR c1284640jQR = this.b;
                                            C1284850jQm c1284850jQm6 = c1284850jQm5;
                                            c1284640jQR.LJFF(c1284850jQm6, strLIZ, c1284850jQm6.LIZLLL);
                                            if (c1284850jQm5.LJIIIZ && this.b.LIZIZ) {
                                                this.b.getClass();
                                            }
                                            C1284640jQR c1284640jQR2 = this.b;
                                            C1284850jQm c1284850jQm7 = c1284850jQm5;
                                            c1284640jQR2.getClass();
                                            C1284640jQR.LJI(c1284850jQm7, strLIZ);
                                        } catch (Exception e) {
                                            CatcherTrace.reportThrowable(e, "c.b.apm.blo.StackThread$3", "ru", "java/lang/Exception", ProfileManager.VERSION);
                                        }
                                    }
                                });
                            } else {
                                this.LJII = c1284850jQm5;
                            }
                            C1284850jQm c1284850jQm6 = this.LJI;
                            if (c1284850jQm6.LJII - c1284850jQm6.LJI > this.LIZLLL && z && this.LJIIIZ) {
                                C658102am.LIZ();
                            }
                        }
                    }
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.apm.blo.StackThread", "printEnd", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LJI(C1284850jQm c1284850jQm, String str) throws JSONException {
        if (PerfConfig.LIZ) {
            JSONObject jSONObjectLIZLLL = LIZLLL(c1284850jQm);
            JSONObject jSONObjectLIZJ = C0HTA.LIZ().LIZJ(true);
            jSONObjectLIZJ.put("crash_section", ApmContext.getTimeRange(c1284850jQm.LJIIIIZZ));
            jSONObjectLIZJ.put("belong_frame", String.valueOf(c1284850jQm.LIZLLL));
            jSONObjectLIZJ.put("belong_dump", String.valueOf(c1284850jQm.LIZJ));
            jSONObjectLIZJ.put("block_stack_type", "messageKey");
            jSONObjectLIZLLL.put("filters", jSONObjectLIZJ);
            jSONObjectLIZLLL.put("event_type", "lag");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("at ");
            sb.append(str);
            sb.append(".*(a.java:-1)");
            jSONObjectLIZLLL.put("stack", StringBuilderCache.release(sb));
            ExceptionLogData exceptionLogData = new ExceptionLogData("block_monitor", jSONObjectLIZLLL);
            exceptionLogData.LIZJ = true;
            C1284700jQX.LJI().LIZIZ(exceptionLogData);
        }
    }

    public static JSONObject LIZIZ(C1284850jQm c1284850jQm, String str, boolean z) throws JSONException {
        JSONObject jSONObjectLIZJ = C0HTA.LIZ().LIZJ(true);
        jSONObjectLIZJ.put("crash_section", ApmContext.getTimeRange(c1284850jQm.LJIIIIZZ));
        jSONObjectLIZJ.put("belong_frame", String.valueOf(z));
        jSONObjectLIZJ.put("belong_dump", String.valueOf(c1284850jQm.LIZJ));
        jSONObjectLIZJ.put("block_input", String.valueOf(c1284850jQm.LJ));
        jSONObjectLIZJ.put("block_frame", String.valueOf(c1284850jQm.LJFF));
        jSONObjectLIZJ.put("block_message", str);
        jSONObjectLIZJ.put("block_stack_type", "stack");
        jSONObjectLIZJ.put("buuid", c1284850jQm.LJIILL);
        jSONObjectLIZJ.put("belong_poll_once", String.valueOf(c1284850jQm.LJIIJ));
        return jSONObjectLIZJ;
    }

    public final void LJFF(C1284850jQm c1284850jQm, String str, boolean z) throws JSONException {
        if (!this.LJIIJ) {
            return;
        }
        JSONObject jSONObjectLIZLLL = LIZLLL(c1284850jQm);
        jSONObjectLIZLLL.put("stack", c1284850jQm.LJIILJJIL);
        jSONObjectLIZLLL.put("message", str);
        jSONObjectLIZLLL.put("ignore_stack", this.LJI.LJIIJJI);
        jSONObjectLIZLLL.put("event_type", "lag");
        jSONObjectLIZLLL.put("filters", LIZIZ(c1284850jQm, str, z));
        ExceptionLogData exceptionLogData = new ExceptionLogData("block_monitor", jSONObjectLIZLLL, c1284850jQm.LJI);
        LIZ(exceptionLogData);
        C1284700jQX.LJI().LIZIZ(exceptionLogData);
    }
}
