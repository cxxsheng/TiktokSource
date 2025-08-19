package X;

import Y.ACallableS406S0100000_19;
import Y.ARunnableS362S0100000_26;
import android.os.SystemClock;
import bolts.Task;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.feed.detail_page_panel.config.SCFpsDropFrameSettings;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.0hz0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1229190hz0 {
    public final Map<String, Long> LIZ = new ConcurrentHashMap();
    public final Map<String, Object> LIZIZ = new ConcurrentHashMap();
    public boolean LIZJ = false;
    public boolean LIZLLL = false;
    public final ARunnableS362S0100000_26 LJ = new ARunnableS362S0100000_26(this, 11);

    public final void LJ() {
        if (this.LIZJ) {
            return;
        }
        this.LIZJ = true;
        Task.callInBackground(new ACallableS406S0100000_19(new HashMap(this.LIZIZ), 55));
    }

    public final void LIZIZ(String str) {
        long jUptimeMillis = SystemClock.uptimeMillis();
        if (!this.LIZJ && ((ConcurrentHashMap) this.LIZ).get(str) == null) {
            ((ConcurrentHashMap) this.LIZ).put(str, Long.valueOf(jUptimeMillis));
        }
    }

    public final void LIZLLL(boolean z) {
        long jLIZIZ;
        if (this.LIZLLL) {
            if (z) {
                LIZ("sc_api_status", 0);
                long jUptimeMillis = SystemClock.uptimeMillis();
                LIZJ(jUptimeMillis, "sc_api_to_data");
                if (!this.LIZJ && ((ConcurrentHashMap) this.LIZ).get("sc_data_to_cover") == null) {
                    ((ConcurrentHashMap) this.LIZ).put("sc_data_to_cover", Long.valueOf(jUptimeMillis));
                }
                ARunnableS362S0100000_26 aRunnableS362S0100000_26 = this.LJ;
                C962120b2F c962120b2F = (C962120b2F) SCFpsDropFrameSettings.LIZIZ.getValue();
                if (c962120b2F != null) {
                    jLIZIZ = c962120b2F.LIZIZ();
                } else {
                    jLIZIZ = 30000;
                }
                ThreadUtils.LIZJ(jLIZIZ, aRunnableS362S0100000_26);
            } else {
                LIZ("sc_api_status", -1);
                LIZJ(SystemClock.uptimeMillis(), "sc_api_to_data");
                LIZJ(SystemClock.uptimeMillis(), "sc_first_video_show_total");
                LJ();
            }
        }
        this.LIZLLL = false;
    }

    public final void LIZ(String str, Object obj) {
        if (obj != null) {
            ((ConcurrentHashMap) this.LIZIZ).put(str, obj);
        }
    }

    public final void LIZJ(long j, String str) {
        Long l;
        if (!this.LIZJ && (l = (Long) ((ConcurrentHashMap) this.LIZ).get(str)) != null && ((ConcurrentHashMap) this.LIZIZ).get(str) == null) {
            ((ConcurrentHashMap) this.LIZIZ).put(str, Long.valueOf(j - l.longValue()));
        }
    }
}
