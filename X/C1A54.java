package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.frameworks.baselib.network.asynctask.NetworkAsyncTaskType;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.client.Request;
import com.bytedance.retrofit2.ttnet.IHttpCallThrottleControl;
import com.bytedance.ttnet.priority.TTHttpCallPriorityControl;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.ScheduledFuture;
import org.json.JSONObject;

/* renamed from: X.1A54, reason: invalid class name */
/* loaded from: classes41.dex */
public abstract class C1A54 implements IHttpCallThrottleControl {
    public final C1A51 LIZ = new C1A51();
    public String LIZIZ = "";
    public int LIZJ = 1000;
    public C2177821A4z LIZLLL = null;

    @Override // com.bytedance.retrofit2.ttnet.IHttpCallThrottleControl
    public /* synthetic */ Request setOriginalRequestProperties(Request request) {
        IHttpCallThrottleControl.CC.$default$setOriginalRequestProperties(this, request);
        return request;
    }

    public TTHttpCallPriorityControl.ModeType LIZLLL() {
        return TTHttpCallPriorityControl.ModeType.NOT_REACHED;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [X.1A4z] */
    public void LIZIZ() {
        final long j = this.LIZJ;
        this.LIZLLL = new C1A5D(j) { // from class: X.1A4z
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                TTHttpCallPriorityControl.LIZ().LJ();
            }
        };
        C1A5C.LIZ(NetworkAsyncTaskType.NETWORK).LIZIZ(this.LIZLLL);
    }

    public void LIZJ() {
        if (this.LIZLLL != null) {
            C1A5C c1a5cLIZ = C1A5C.LIZ(NetworkAsyncTaskType.NETWORK);
            C2177821A4z c2177821A4z = this.LIZLLL;
            c1a5cLIZ.getClass();
            try {
                Runnable runnableRemove = c1a5cLIZ.LIZIZ.remove(c2177821A4z);
                if (runnableRemove != null) {
                    c1a5cLIZ.LIZLLL.remove(runnableRemove);
                }
                ScheduledFuture scheduledFutureRemove = c1a5cLIZ.LIZ.remove(c2177821A4z);
                if (scheduledFutureRemove != null) {
                    scheduledFutureRemove.cancel(true);
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.fr.bas.n.asy19.NetworkAsyncTaskManager", "remta", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }

    @Override // com.bytedance.retrofit2.ttnet.IHttpCallThrottleControl
    public void notifyRequestCompleted(Request request) {
        C1A51 c1a51 = this.LIZ;
        if (request == null) {
            c1a51.getClass();
        } else {
            ((CopyOnWriteArraySet) c1a51.LIZIZ).remove(request);
            ((CopyOnWriteArraySet) c1a51.LJFF).remove(request);
        }
    }

    public boolean LIZ(JSONObject jSONObject) {
        String strOptString = jSONObject.optString("state_name", "");
        this.LIZIZ = strOptString;
        if (TextUtils.isEmpty(strOptString)) {
            return false;
        }
        jSONObject.optInt("state", -1);
        int i = 1000;
        int iOptInt = jSONObject.optInt("delay_disable_time_ms", 1000);
        this.LIZJ = iOptInt;
        if (iOptInt > 0) {
            i = iOptInt;
        }
        this.LIZJ = i;
        return true;
    }
}
