package X;

import android.os.SystemClock;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import org.json.JSONObject;

/* renamed from: X.0iuC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1264650iuC {
    public static C1264650iuC LIZLLL;
    public final JSONObject LIZ = new JSONObject();
    public final long LIZIZ;
    public long LIZJ;

    public C1264650iuC() {
        long jUptimeMillis = SystemClock.uptimeMillis();
        this.LIZIZ = jUptimeMillis;
        this.LIZJ = jUptimeMillis;
    }

    public static void LIZ() {
        if (LIZLLL == null) {
            return;
        }
        try {
            long jUptimeMillis = SystemClock.uptimeMillis();
            C1264650iuC c1264650iuC = LIZLLL;
            c1264650iuC.LIZ.put("total", jUptimeMillis - c1264650iuC.LIZIZ);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.cr.dia1.InitMonitor", "end", "java/lang/Throwable", ProfileManager.VERSION);
        }
        HandlerThreadC1252510iac.post(new Runnable() { // from class: X.0iuE
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (C1264650iuC.LIZLLL != null) {
                    C1264420itp c1264420itp = new C1264420itp("npthStart");
                    c1264420itp.LIZIZ = C1264650iuC.LIZLLL.LIZ;
                    c1264420itp.LIZ();
                    C1264650iuC.LIZLLL = null;
                }
            }
        });
    }

    public static void LIZIZ(String str) {
        if (LIZLLL == null) {
            return;
        }
        try {
            long jUptimeMillis = SystemClock.uptimeMillis();
            C1264650iuC c1264650iuC = LIZLLL;
            c1264650iuC.LIZ.put(str, jUptimeMillis - c1264650iuC.LIZJ);
            LIZLLL.LIZJ = jUptimeMillis;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.cr.dia1.InitMonitor", "step", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }
}
