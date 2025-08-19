package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.concurrent.ThreadPoolExecutor;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Gxj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class RunnableC436760Gxj implements Runnable {
    public CallbackRunnable _d_p;
    public final Thread a;
    public final Runnable b;
    public final ThreadPoolExecutor c;

    @Override // java.lang.Runnable
    public final void run() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("poolName", ((InterfaceC436770Gxk) this.c).getName());
            jSONObject.put("poolInfo", this.c.toString());
            jSONObject.put("threadName", this.a.getName());
            StackTraceElement[] stackTrace = this.a.getStackTrace();
            TransmitHandler transmitHandler = C435420GvZ.LIZ;
            String strRelease = "";
            if (stackTrace != null) {
                for (StackTraceElement stackTraceElement : stackTrace) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(strRelease);
                    sb.append(stackTraceElement.toString());
                    sb.append("\n");
                    strRelease = StringBuilderCache.release(sb);
                }
            }
            jSONObject.put("stack", strRelease);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.pla.god.thr2.mon.ExecuteTimeoutTask", "ru", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        TransmitHandler transmitHandler2 = C435420GvZ.LIZ;
    }

    public RunnableC436760Gxj(ThreadPoolExecutor threadPoolExecutor, Thread thread, Runnable runnable) {
        this.c = threadPoolExecutor;
        this.a = thread;
        this.b = runnable;
    }
}
