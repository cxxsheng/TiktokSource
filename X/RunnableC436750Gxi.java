package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.concurrent.ThreadPoolExecutor;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Gxi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class RunnableC436750Gxi implements Runnable {
    public CallbackRunnable _d_p;
    public final Runnable a;
    public final ThreadPoolExecutor b;

    @Override // java.lang.Runnable
    public final void run() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("poolName", ((InterfaceC436770Gxk) this.b).getName());
            jSONObject.put("poolInfo", this.b.toString());
            jSONObject.put("task", this.a.toString());
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.pla.god.thr2.mon.WaitTimeoutTask", "ru", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        TransmitHandler transmitHandler = C435420GvZ.LIZ;
    }

    public RunnableC436750Gxi(Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
        this.a = runnable;
        this.b = threadPoolExecutor;
    }
}
