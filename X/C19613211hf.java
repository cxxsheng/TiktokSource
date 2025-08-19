package X;

import android.os.SystemClock;
import com.bytedance.android.gamecp.common.monitor_v1.FMPMonitorTracker;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;

/* renamed from: X.11hf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19613211hf {
    public final ConcurrentHashMap<String, Pair<Long, Long>> LIZ = new ConcurrentHashMap<>();

    public final void LIZ(String str, String str2, boolean z) {
        if (str2 == null) {
            return;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (str != null && str.length() != 0) {
            FMPMonitorTracker.LJIIIZ(jElapsedRealtime, str, "custom_lynx_preload_begin", "custom_lynx_preload_duration", true);
        } else {
            if (z) {
                return;
            }
            this.LIZ.put(str2, new Pair<>(Long.valueOf(jElapsedRealtime), 0L));
        }
    }

    public final void LIZIZ(String str, String str2, boolean z) {
        Pair<Long, Long> pairRemove;
        if (str2 == null) {
            return;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (str != null && str.length() != 0) {
            FMPMonitorTracker.LJII(jElapsedRealtime, str, "custom_lynx_preload_begin");
        } else {
            if (z || (pairRemove = this.LIZ.remove(str2)) == null) {
                return;
            }
            this.LIZ.put(str2, new Pair<>(pairRemove.getFirst(), Long.valueOf(jElapsedRealtime)));
        }
    }
}
