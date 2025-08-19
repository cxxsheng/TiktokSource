package X;

import com.GlobalProxyLancet;
import com.bytedance.apm.ApmContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.LinkedList;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0jIp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class RunnableC1279920jIp implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C1279930jIq a;

    @Override // java.lang.Runnable
    public final void run() {
        try {
            LinkedList linkedList = new LinkedList();
            synchronized (C1279930jIq.i) {
                linkedList.addAll(this.a.f);
                this.a.f.clear();
                this.a.b = 0;
            }
            if (linkedList.isEmpty()) {
                return;
            }
            JSONObject jSONObject = new JSONObject();
            JSONArray jSONArray = new JSONArray();
            while (!linkedList.isEmpty()) {
                C1279960jIt c1279960jIt = (C1279960jIt) linkedList.poll();
                if (c1279960jIt != null) {
                    jSONArray.put(new JSONObject(c1279960jIt.LIZIZ));
                }
            }
            jSONObject.put("data", jSONArray);
            if (this.a.e == null) {
                this.a.e = ApmContext.getHeader();
            }
            jSONObject.put("header", this.a.e);
            this.a.LIZJ(C1279930jIq.h, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.art1.com.mon.stack.ExceptionMonitorManager$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    public RunnableC1279920jIp(C1279930jIq c1279930jIq) {
        this.a = c1279930jIq;
    }
}
