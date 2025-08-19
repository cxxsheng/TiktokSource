package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.avframework.utils.AVLog;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Oie, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class RunnableC631250Oie implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ long a;
    public final /* synthetic */ int b = 0;
    public final /* synthetic */ String c;
    public final /* synthetic */ C640610Oxk d;

    @Override // java.lang.Runnable
    public final void run() throws JSONException {
        JSONObject jSONObjectLIZ = this.d.LIZ(this.a, "ext_video_frame_changed");
        if (jSONObjectLIZ == null) {
            return;
        }
        try {
            jSONObjectLIZ.put("error_code", this.b).put("message", this.c);
            this.d.LJIIZILJ(jSONObjectLIZ);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.liv6.sta4.InteractLogService$22", "ru", "org/json/JSONException", ProfileManager.VERSION);
            AVLog.ioe("live_client_monitor_log", String.valueOf(e));
        }
    }

    public RunnableC631250Oie(long j, C640610Oxk c640610Oxk, String str) {
        this.d = c640610Oxk;
        this.a = j;
        this.c = str;
    }
}
