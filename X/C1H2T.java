package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.concurrent.ThreadPoolExecutor;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1H2T, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1H2T implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ Runnable a;
    public final /* synthetic */ ThreadPoolExecutor b;
    public final /* synthetic */ Exception c;

    @Override // java.lang.Runnable
    public final void run() throws JSONException {
        String string;
        JSONObject jSONObject = new JSONObject();
        try {
            Runnable runnable = this.a;
            if (!(runnable instanceof C1H2W)) {
                jSONObject.put("task_name", runnable);
            } else {
                jSONObject.put("task_name", ((C1H2W) runnable).a);
            }
            ThreadPoolExecutor threadPoolExecutor = this.b;
            if (threadPoolExecutor instanceof C1892840zFP) {
                jSONObject.put("pool_type", ((C1892840zFP) threadPoolExecutor).c.name());
                jSONObject.put("pool_size", this.b.getPoolSize());
                Exception exc = this.c;
                if (exc != null) {
                    StringWriter stringWriter = new StringWriter();
                    PrintWriter printWriter = new PrintWriter(stringWriter);
                    try {
                        exc.printStackTrace(printWriter);
                        string = stringWriter.toString();
                    } finally {
                        printWriter.close();
                    }
                } else {
                    string = "";
                }
                jSONObject.put("task_stack", string);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.thr2.TaskMonitor$3", "ru", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        ThreadPoolHelper.getThreadPoolMonitor().LIZIZ(jSONObject);
    }

    public C1H2T(Runnable runnable, ThreadPoolExecutor threadPoolExecutor, Exception exc) {
        this.a = runnable;
        this.b = threadPoolExecutor;
        this.c = exc;
    }
}
