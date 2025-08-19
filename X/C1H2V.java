package X;

import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.thread.ThreadPoolOptions;
import com.ss.android.ugc.aweme.thread.ThreadPoolType;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantLock;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1H2V, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1H2V {
    public static ExecutorService LIZLLL;
    public final Object LIZ = new Object();
    public final ReentrantLock LIZJ = new ReentrantLock();
    public final Map<C1H2W, Object> LIZIZ = new WeakHashMap();

    public C1H2V() {
        ThreadPoolOptions.Builder builderNewBuilder = ThreadPoolOptions.newBuilder(ThreadPoolType.SCHEDULED);
        builderNewBuilder.nThread(1);
        builderNewBuilder.LIZIZ = "TaskMonitor";
        ExecutorService executorServiceCreateExecutor = ThreadPoolHelper.createExecutor(builderNewBuilder.build());
        LIZLLL = executorServiceCreateExecutor;
        ((ScheduledExecutorService) executorServiceCreateExecutor).scheduleAtFixedRate(new Runnable() { // from class: X.1H2U
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                if (!ThreadPoolHelper.getThreadPoolMonitor().LJI()) {
                    return;
                }
                long jUptimeMillis = SystemClock.uptimeMillis();
                ArrayList arrayList = new ArrayList();
                this.a.LIZJ.lock();
                try {
                    try {
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.thr2.TaskMonitor$TaskBlockedMonitorWorker", "ru", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                    if (((WeakHashMap) this.a.LIZIZ).size() <= 0) {
                        return;
                    }
                    Iterator it = ((WeakHashMap) this.a.LIZIZ).entrySet().iterator();
                    while (it.hasNext()) {
                        C1H2W c1h2w = (C1H2W) ((Map.Entry) it.next()).getKey();
                        if (jUptimeMillis - c1h2w.c >= ThreadPoolHelper.getConfig().LJFF) {
                            arrayList.add(c1h2w);
                            it.remove();
                        }
                    }
                    this.a.LIZJ.unlock();
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        C1H2W c1h2w2 = (C1H2W) it2.next();
                        JSONObject jSONObject = new JSONObject();
                        try {
                            String strLIZJ = C1278500jGX.LIZJ(c1h2w2.a);
                            if (!ThreadPoolHelper.hitMonitorWhiteList(strLIZJ)) {
                                jSONObject.put("task_name", strLIZJ);
                                jSONObject.put("pool_type", c1h2w2.b.c.name());
                                jSONObject.put("pool_size", c1h2w2.b.getPoolSize());
                                jSONObject.put("queue_size", c1h2w2.b.getQueue().size());
                                jSONObject.put("duration", jUptimeMillis - c1h2w2.c);
                                Thread thread = c1h2w2.d;
                                if (thread != null) {
                                    jSONObject.put("task_stack", C1278500jGX.LIZIZ(thread.getStackTrace()));
                                }
                                ThreadPoolHelper.getThreadPoolMonitor().LJFF(jSONObject);
                            }
                        } catch (Exception e2) {
                            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.thr2.TaskMonitor$TaskBlockedMonitorWorker", "ru", "java/lang/Exception", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                        }
                    }
                    arrayList.clear();
                } finally {
                    this.a.LIZJ.unlock();
                }
            }
        }, ThreadPoolHelper.getConfig().LJFF, ThreadPoolHelper.getConfig().LJFF, TimeUnit.MILLISECONDS);
    }

    public final void LIZIZ(C1H2W c1h2w) {
        if (!ThreadPoolHelper.getThreadPoolMonitor().LJI()) {
            return;
        }
        this.LIZJ.lock();
        try {
            ((WeakHashMap) this.LIZIZ).remove(c1h2w);
        } finally {
            this.LIZJ.unlock();
        }
    }

    public static JSONObject LIZ(WeakReference<Object> weakReference, String str, int i, int i2, long j) throws JSONException {
        Object obj = weakReference.get();
        if (obj == null) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            String strLIZJ = C1278500jGX.LIZJ(obj);
            if (ThreadPoolHelper.hitMonitorWhiteList(strLIZJ)) {
                return null;
            }
            jSONObject.put("task_name", strLIZJ);
            jSONObject.put("pool_type", str);
            jSONObject.put("pool_size", i);
            jSONObject.put("queue_size", i2);
            jSONObject.put("duration", j);
            return jSONObject;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.thr2.TaskMonitor", "buildTaskTimeOutInfo", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return jSONObject;
        }
    }
}
