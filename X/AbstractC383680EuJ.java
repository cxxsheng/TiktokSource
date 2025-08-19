package X;

import com.bytedance.keva.Keva;
import java.util.concurrent.TimeUnit;

/* renamed from: X.0EuJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public abstract class AbstractC383680EuJ {
    public abstract long LIZ();

    public abstract Keva LIZIZ();

    public abstract long LIZJ();

    public final boolean LIZLLL() {
        long j = LIZIZ().getLong("first_start_time", 0L);
        if (j == 0) {
            return false;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        TimeUnit timeUnit = TimeUnit.MINUTES;
        if (jCurrentTimeMillis - j >= timeUnit.toMillis(LIZJ())) {
            if (LIZIZ().getLong("exit_start_time", 0L) == 0) {
                LIZIZ().storeLong("exit_start_time", System.currentTimeMillis());
            }
            long j2 = LIZIZ().getLong("exit_start_time", 0L);
            if (j2 != 0) {
                if (System.currentTimeMillis() - j2 >= timeUnit.toMillis(LIZ())) {
                    LIZIZ().erase("exit_start_time");
                    LIZIZ().erase("first_start_time");
                } else {
                    return true;
                }
            }
        }
        return false;
    }
}
