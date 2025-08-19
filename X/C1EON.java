package X;

import android.view.Choreographer;
import com.bytedance.android.live.core.monitor.BaseMonitor;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Logger;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1EON, reason: invalid class name */
/* loaded from: classes46.dex */
public final class C1EON {
    public static final boolean LJI = Logger.debug();
    public long LIZ;
    public long LIZIZ;
    public long LIZJ;
    public boolean LIZLLL;
    public int LJ;
    public final C1EOO LJFF = new Choreographer.FrameCallback() { // from class: X.1EOO
        @Override // android.view.Choreographer.FrameCallback
        public final void doFrame(long j) {
            C1EON c1eon = this.a;
            if (!c1eon.LIZLLL) {
                return;
            }
            if (c1eon.LIZIZ <= 0) {
                c1eon.LIZIZ = j;
            } else {
                c1eon.LIZJ++;
            }
            c1eon.LIZ = j;
            try {
                Choreographer.getInstance().postFrameCallback(this);
                if (C1EON.LJI) {
                    this.a.LIZ(true);
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.li.f.mon.FPSMonitor$1", "doFrame", "java/lang/Throwable", ProfileManager.VERSION);
                this.a.LIZLLL = false;
            }
        }
    };

    public final void LIZIZ() {
        try {
            Choreographer.getInstance().removeFrameCallback(this.LJFF);
            if (this.LIZLLL) {
                LIZ(false);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.f.mon.fps2", "sto", "java/lang/Throwable", ProfileManager.VERSION);
        }
        this.LIZLLL = false;
        this.LIZIZ = 0L;
        this.LIZ = 0L;
        this.LIZJ = 0L;
    }

    public final void LIZ(boolean z) throws JSONException {
        int i;
        if (z) {
            i = 1;
        } else {
            i = 30;
        }
        long j = this.LIZJ;
        if (j >= i) {
            if (this.LIZ > this.LIZIZ) {
                float f = (j * 1.0E9f) / (r4 - r2);
                if (!z) {
                    String str = C286270B3u.LIZLLL;
                    JSONObject jSONObject = new JSONObject();
                    BaseMonitor.LJIIJJI(jSONObject, "feed_fps", f);
                    C936910aNa.LJIIJJI("ttlive_feed_list_fps_all", 0, null, jSONObject);
                    this.LJ++;
                }
            }
        }
    }

    public final void LIZJ(int i) {
        if (i == 0) {
            LIZIZ();
            return;
        }
        if (this.LIZLLL || this.LJ > 10) {
            return;
        }
        try {
            LIZIZ();
            this.LIZLLL = true;
            Choreographer.getInstance().postFrameCallback(this.LJFF);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.f.mon.fps2", "st", "java/lang/Throwable", ProfileManager.VERSION);
            this.LIZLLL = false;
        }
    }
}
