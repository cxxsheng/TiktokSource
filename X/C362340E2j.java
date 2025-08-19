package X;

import android.os.SystemClock;
import com.bytedance.android.ec.core.monitor.IDurationCalculator;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0E2j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C362340E2j {
    public final String LIZ;
    public final IDurationCalculator LIZIZ;
    public final Map<String, Long> LIZJ;
    public final Map<String, Long> LIZLLL;
    public final Map<String, String> LJ;
    public final Map<String, String> LJFF;

    public final void LIZ(String metricName) {
        Intrinsics.checkNotNullParameter(metricName, "metricName");
        Long l = (Long) ((HashMap) this.LIZJ).get(metricName);
        if (l != null) {
            long jElapsedRealtime = SystemClock.elapsedRealtime() - l.longValue();
            if (jElapsedRealtime > 0) {
                ((HashMap) this.LIZLLL).put(metricName, Long.valueOf(jElapsedRealtime));
            }
        }
    }

    public C362340E2j(String scene, IDurationCalculator iDurationCalculator) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.LIZ = scene;
        this.LIZIZ = iDurationCalculator;
        this.LIZJ = new HashMap();
        this.LIZLLL = new HashMap();
        this.LJ = new HashMap();
        this.LJFF = new HashMap();
    }
}
