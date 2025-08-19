package X;

import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicLong;

/* renamed from: X.0sTL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1632400sTL {
    public static long LIZIZ(long j, long j2) {
        long j3 = j + j2;
        if (j3 < 0) {
            return Long.MAX_VALUE;
        }
        return j3;
    }

    public static long LIZ(AtomicLong atomicLong, long j) {
        long j2;
        do {
            j2 = atomicLong.get();
            if (j2 == Long.MAX_VALUE) {
                return Long.MAX_VALUE;
            }
        } while (!atomicLong.compareAndSet(j2, LIZIZ(j2, j)));
        return j2;
    }

    public static long LIZJ(long j, long j2) {
        long j3 = j * j2;
        if (((j | j2) >>> 31) != 0 && j3 / j != j2) {
            return Long.MAX_VALUE;
        }
        return j3;
    }

    public static void LIZLLL(AtomicLong atomicLong, long j) {
        long j2;
        long j3;
        do {
            j2 = atomicLong.get();
            if (j2 == Long.MAX_VALUE) {
                return;
            }
            j3 = j2 - j;
            if (j3 < 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("More produced than requested: ");
                sb.append(j3);
                RxJavaPlugins.LIZJ(new IllegalStateException(StringBuilderCache.release(sb)));
                j3 = 0;
            }
        } while (!atomicLong.compareAndSet(j2, j3));
    }
}
