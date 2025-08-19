package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThreadPoolExecutor;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.videoarch.liveplayer.log.MyLog;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0GvA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C435170GvA {
    public static volatile TransmitThreadPoolExecutor LIZ;
    public static volatile TransmitThreadPoolExecutor LIZIZ;
    public static volatile boolean LIZJ;
    public static C435200GvD LIZLLL;
    public static C435200GvD LJ;

    public static void LIZIZ(JSONObject jSONObject, C435200GvD c435200GvD) {
        if (jSONObject != null && c435200GvD != null) {
            if (jSONObject.has("priority")) {
                c435200GvD.LIZ = jSONObject.optInt("priority");
            }
            if (jSONObject.has("core_size")) {
                c435200GvD.LIZIZ = jSONObject.optInt("core_size");
            }
            if (jSONObject.has("max_size")) {
                c435200GvD.LIZJ = jSONObject.optInt("max_size");
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ThreadPoolConfig, priority:");
            sb.append(c435200GvD.LIZ);
            sb.append(", core:");
            sb.append(c435200GvD.LIZIZ);
            sb.append(", max:");
            sb.append(c435200GvD.LIZJ);
            MyLog.d("GlobalLiveThreadPool", StringBuilderCache.release(sb));
        }
    }

    public static void LIZ(String str, int i) {
        if (LIZJ) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.has("live_sdk_use_global_threadpool")) {
                if (jSONObject.optInt("live_sdk_use_global_threadpool") != 0) {
                    synchronized (C435170GvA.class) {
                        if (!LIZJ) {
                            C435200GvD c435200GvD = new C435200GvD();
                            c435200GvD.LIZ = 5;
                            c435200GvD.LIZIZ = 1;
                            c435200GvD.LIZJ = 2;
                            LIZLLL = c435200GvD;
                            C435200GvD c435200GvD2 = new C435200GvD();
                            c435200GvD2.LIZ = 4;
                            c435200GvD2.LIZIZ = 2;
                            c435200GvD2.LIZJ = 4;
                            LJ = c435200GvD2;
                            LIZIZ(jSONObject.optJSONObject("high"), LIZLLL);
                            LIZIZ(jSONObject.optJSONObject("low"), LJ);
                            if (i > 0) {
                                int iMin = Math.min(10, Math.max(1, i));
                                C435200GvD c435200GvD3 = LIZLLL;
                                c435200GvD3.LIZ = Math.min(c435200GvD3.LIZ, iMin);
                                C435200GvD c435200GvD4 = LJ;
                                c435200GvD4.LIZ = Math.min(c435200GvD4.LIZ, iMin);
                            }
                            C435200GvD c435200GvD5 = LIZLLL;
                            int i2 = c435200GvD5.LIZIZ;
                            int i3 = c435200GvD5.LIZJ;
                            TimeUnit timeUnit = TimeUnit.SECONDS;
                            LIZ = new TransmitThreadPoolExecutor(i2, i3, 60L, timeUnit, new LinkedBlockingQueue(), new ThreadFactory() { // from class: X.0GvB
                                @Override // java.util.concurrent.ThreadFactory
                                public final Thread newThread(Runnable runnable) {
                                    TransmitThread transmitThread = new TransmitThread(runnable, "VideoLiveManager-H");
                                    ThreadMethodProxy.setPriority(transmitThread, C435170GvA.LIZLLL.LIZ);
                                    return transmitThread;
                                }
                            });
                            C435200GvD c435200GvD6 = LJ;
                            LIZIZ = new TransmitThreadPoolExecutor(c435200GvD6.LIZIZ, c435200GvD6.LIZJ, 60L, timeUnit, new LinkedBlockingQueue(), new ThreadFactory() { // from class: X.0GvC
                                @Override // java.util.concurrent.ThreadFactory
                                public final Thread newThread(Runnable runnable) {
                                    TransmitThread transmitThread = new TransmitThread(runnable, "VideoLiveManager-L");
                                    ThreadMethodProxy.setPriority(transmitThread, C435170GvA.LJ.LIZ);
                                    return transmitThread;
                                }
                            });
                            LIZJ = true;
                        }
                    }
                    return;
                }
            }
            MyLog.i("GlobalLiveThreadPool", "Not enable threadpool");
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.vid8.liv16.ut.GlobalLiveThreadPool", "in", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            MyLog.e("GlobalLiveThreadPool", "init fail, input config is not valid json.");
        }
    }
}
