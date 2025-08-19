package X;

import android.os.Handler;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.avframework.utils.AVLog;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0OxE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public class C640290OxE {
    public long LIZ;
    public long LIZIZ;
    public boolean LIZJ;
    public final String LIZLLL;
    public boolean LJ;
    public RunnableC640300OxF LJFF;
    public final /* synthetic */ C640280OxD LJI;

    public final synchronized void LIZIZ() {
        this.LJ = false;
        Handler handler = this.LJI.j.LJIIIIZZ;
        if (handler != null) {
            QmiHandler.removeCallbacks2(handler, this.LJFF);
        }
    }

    public final synchronized void LIZ() {
        if (!this.LIZJ) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.LIZIZ = jCurrentTimeMillis;
        long j = jCurrentTimeMillis - this.LIZ;
        if (j > 500) {
            final C640610Oxk c640610Oxk = this.LJI.j.LJ;
            final String str = this.LIZLLL;
            final int i = (int) j;
            c640610Oxk.getClass();
            final long jCurrentTimeMillis2 = System.currentTimeMillis();
            C640690Oxs.LJ(new Runnable() { // from class: X.0Oij
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    JSONObject jSONObjectLIZ = c640610Oxk.LIZ(jCurrentTimeMillis2, "rtc_remote_video_frozen");
                    if (jSONObjectLIZ == null) {
                        return;
                    }
                    try {
                        jSONObjectLIZ.put("remote_rtc_user_id", str).put("elapsed", i);
                        c640610Oxk.LJIIZILJ(jSONObjectLIZ);
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.liv6.sta4.InteractLogService$23", "ru", "org/json/JSONException", ProfileManager.VERSION);
                        AVLog.ioe("live_client_monitor_log", String.valueOf(e));
                    }
                }
            });
        }
        this.LIZ = this.LIZIZ;
    }

    public C640290OxE(C640280OxD c640280OxD, String str) {
        this.LJI = c640280OxD;
        this.LIZLLL = str;
    }
}
