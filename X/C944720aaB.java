package X;

import android.text.TextUtils;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.LiveMonitor;
import com.bytedance.android.live.core.monitor.LiveTracingMonitor;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0aaB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public class C944720aaB {
    public final String LIZ;
    public final LiveTracingMonitor.EventModule LIZIZ;
    public JSONObject LIZJ;
    public JSONObject LIZLLL;
    public JSONObject LJ;
    public boolean LJFF;
    public boolean LJI;
    public boolean LJII;
    public boolean LJIIIIZZ;

    public LiveMonitor LIZ() {
        LiveMonitor liveMonitor = new LiveMonitor();
        liveMonitor.LIZLLL = this.LIZJ;
        liveMonitor.LIZIZ = this.LIZIZ;
        liveMonitor.LIZ = this.LIZ;
        liveMonitor.LIZJ = this.LJ;
        liveMonitor.LJ = this.LIZLLL;
        liveMonitor.LJFF = this.LJFF;
        liveMonitor.LJI = this.LJII;
        liveMonitor.LJII = this.LJIIIIZZ;
        return liveMonitor;
    }

    public C944720aaB(String str) {
        this.LJI = true;
        this.LIZ = str;
        this.LIZIZ = LiveTracingMonitor.EventModule.common;
    }

    public final void LIZJ(String str) {
        if (this.LIZJ == null) {
            this.LIZJ = new JSONObject();
        }
        LJIIL(this.LIZJ, "category_1", str);
    }

    public final void LIZLLL(String str) throws JSONException {
        if (this.LIZJ == null) {
            this.LIZJ = new JSONObject();
        }
        LJIIL(this.LIZJ, "category_2", str);
    }

    public final void LJII(long j) throws JSONException {
        if (this.LIZLLL == null) {
            this.LIZLLL = new JSONObject();
        }
        LJIIJJI(this.LIZLLL, "duration", j);
    }

    public final void LJIIIZ(long j) {
        if (this.LIZLLL == null) {
            this.LIZLLL = new JSONObject();
        }
        LJIIJJI(this.LIZLLL, "latency", j);
    }

    public final void LJIILIIL(int i) {
        if (this.LIZJ == null) {
            this.LIZJ = new JSONObject();
        }
        LJIIJJI(this.LIZJ, "status_code", i);
    }

    public final void LJIILJJIL(String str) {
        if (this.LIZJ == null) {
            this.LIZJ = new JSONObject();
        }
        LJIIL(this.LIZJ, "status_msg", str);
    }

    public final void LIZIZ(JSONObject jSONObject) throws JSONException {
        if (this.LIZJ != null) {
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                if (!TextUtils.isEmpty(next)) {
                    try {
                        this.LIZJ.put(next, jSONObject.opt(next));
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.l.co.mon.liv78", "cat", "org/json/JSONException", ProfileManager.VERSION);
                        ALogger.w("LiveMonitor", e.getMessage());
                    }
                }
            }
            return;
        }
        this.LIZJ = jSONObject;
    }

    public final void LJIIJ(JSONObject jSONObject) throws JSONException {
        if (jSONObject == null) {
            return;
        }
        if (this.LIZLLL != null) {
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                if (!TextUtils.isEmpty(next)) {
                    try {
                        this.LIZLLL.put(next, jSONObject.opt(next));
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.l.co.mon.liv78", "met3", "org/json/JSONException", ProfileManager.VERSION);
                        ALogger.w("LiveMonitor", e.getMessage());
                    }
                }
            }
            return;
        }
        this.LIZLLL = jSONObject;
    }

    public C944720aaB(String str, LiveTracingMonitor.EventModule eventModule) {
        this.LJI = true;
        this.LIZ = str;
        this.LIZIZ = eventModule;
    }

    public final void LJ(String str, String str2) {
        if (this.LIZJ == null) {
            this.LIZJ = new JSONObject();
        }
        LJIIL(this.LIZJ, str, str2);
    }

    public final void LJI(long j, String str) throws JSONException {
        if (this.LIZLLL == null) {
            this.LIZLLL = new JSONObject();
        }
        LJIIJJI(this.LIZLLL, str, j);
    }

    public final void LJIIIIZZ(Object obj, String str) {
        if (this.LJ == null) {
            this.LJ = new JSONObject();
        }
        try {
            this.LJ.put(str, obj);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.co.mon.liv78", "safpu", "org/json/JSONException", ProfileManager.VERSION);
        }
    }

    public final void LJFF(float f, String str) throws JSONException {
        if (this.LIZLLL == null) {
            this.LIZLLL = new JSONObject();
        }
        try {
            this.LIZLLL.put(str, Float.valueOf(f));
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.co.mon.liv78", "safpu", "org/json/JSONException", ProfileManager.VERSION);
        }
    }

    public static void LJIIJJI(JSONObject jSONObject, String str, long j) throws JSONException {
        try {
            jSONObject.put(str, j);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.co.mon.liv78", "safpu", "org/json/JSONException", ProfileManager.VERSION);
        }
    }

    public static void LJIIL(JSONObject jSONObject, String str, String str2) throws JSONException {
        try {
            jSONObject.put(str, str2);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.co.mon.liv78", "safpu", "org/json/JSONException", ProfileManager.VERSION);
        }
    }
}
