package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.avframework.utils.AVLog;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Oig, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class RunnableC631270Oig implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ long a;
    public final /* synthetic */ String b;
    public final /* synthetic */ C640610Oxk c;

    @Override // java.lang.Runnable
    public final void run() throws JSONException {
        JSONObject jSONObjectLIZ = this.c.LIZ(this.a, "rtc_handle_phone_call");
        if (jSONObjectLIZ == null) {
            return;
        }
        try {
            jSONObjectLIZ.put("message", this.b);
            this.c.LJIIZILJ(jSONObjectLIZ);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.liv6.sta4.InteractLogService$33", "ru", "org/json/JSONException", ProfileManager.VERSION);
            AVLog.ioe("live_client_monitor_log", String.valueOf(e));
        }
    }

    public RunnableC631270Oig(C640610Oxk c640610Oxk, long j, String str) {
        this.c = c640610Oxk;
        this.a = j;
        this.b = str;
    }
}
