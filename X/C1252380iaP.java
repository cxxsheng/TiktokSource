package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.concurrent.TimeUnit;

/* renamed from: X.0iaP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1252380iaP {
    public final C328500CnV LIZ = AbstractC328510CnW.LIZ;
    public boolean LIZIZ;
    public long LIZJ;
    public long LIZLLL;

    public final String toString() {
        long jNanoTime;
        String str;
        if (this.LIZIZ) {
            getClass();
            jNanoTime = (System.nanoTime() - this.LIZLLL) + this.LIZJ;
        } else {
            jNanoTime = this.LIZJ;
        }
        TimeUnit timeUnit = TimeUnit.DAYS;
        TimeUnit timeUnit2 = TimeUnit.NANOSECONDS;
        if (timeUnit.convert(jNanoTime, timeUnit2) <= 0) {
            timeUnit = TimeUnit.HOURS;
            if (timeUnit.convert(jNanoTime, timeUnit2) <= 0) {
                timeUnit = TimeUnit.MINUTES;
                if (timeUnit.convert(jNanoTime, timeUnit2) <= 0) {
                    timeUnit = TimeUnit.SECONDS;
                    if (timeUnit.convert(jNanoTime, timeUnit2) <= 0) {
                        timeUnit = TimeUnit.MILLISECONDS;
                        if (timeUnit.convert(jNanoTime, timeUnit2) <= 0) {
                            timeUnit = TimeUnit.MICROSECONDS;
                            if (timeUnit.convert(jNanoTime, timeUnit2) <= 0) {
                                timeUnit = timeUnit2;
                            }
                        }
                    }
                }
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(jNanoTime / timeUnit2.convert(1L, timeUnit));
        sb.append(" ");
        switch (C1252160ia3.LIZ[timeUnit.ordinal()]) {
            case 1:
                str = "ns";
                break;
            case 2:
                str = "μs";
                break;
            case 3:
                str = "ms";
                break;
            case 4:
                str = "s";
                break;
            case 5:
                str = "min";
                break;
            case 6:
                str = "h";
                break;
            case 7:
                str = "d";
                break;
            default:
                throw new AssertionError();
        }
        sb.append(str);
        return StringBuilderCache.release(sb);
    }
}
