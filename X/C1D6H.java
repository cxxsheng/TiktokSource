package X;

import com.bytedance.ies.beat.api.BeatTimeUnit;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Calendar;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1D6H, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1D6H {
    public static long LIZ = Long.MIN_VALUE;
    public static final /* synthetic */ int LIZIZ = 0;

    public static void LJ() {
        C1D6Q c1d6qLIZ = C1D6N.LIZJ.LIZ();
        Intrinsics.checkNotNull(c1d6qLIZ);
        c1d6qLIZ.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis > LIZ) {
            LIZ = jCurrentTimeMillis;
            C20466914w4.LIZ("beat_kit_global_storage").LIZIZ("max_time", LIZ);
        }
    }

    public static long LIZIZ() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        C1D6Q c1d6qLIZ = C1D6N.LIZJ.LIZ();
        Intrinsics.checkNotNull(c1d6qLIZ);
        c1d6qLIZ.getClass();
        if (LIZ == Long.MIN_VALUE) {
            LIZ = C20466914w4.LIZ("beat_kit_global_storage").getLong("max_time");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("load max time, ");
            sb.append(LIZ);
            C1D6J.LIZLLL(StringBuilderCache.release(sb));
        }
        if (jCurrentTimeMillis - LIZ > TimeUnit.SECONDS.toMillis(10L)) {
            LJ();
        }
        return Math.max(LIZ, jCurrentTimeMillis);
    }

    public static TimeUnit LIZLLL(BeatTimeUnit beatTimeUnit) {
        int i = C1D66.LIZ[beatTimeUnit.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    return TimeUnit.SECONDS;
                }
                return TimeUnit.SECONDS;
            }
            return TimeUnit.HOURS;
        }
        return TimeUnit.DAYS;
    }

    public static long LIZJ(long j) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(j);
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        return calendar.getTimeInMillis();
    }

    public static long LIZ(long j, long j2, BeatTimeUnit unit) {
        Intrinsics.checkNotNullParameter(unit, "unit");
        if (unit.isTimeDiff$beat_release()) {
            return j + LIZLLL(unit).toMillis(j2);
        }
        return LIZJ(j + TimeUnit.DAYS.toMillis(j2));
    }
}
