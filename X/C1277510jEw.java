package X;

import android.os.SystemClock;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.LinkedList;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* renamed from: X.0jEw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1277510jEw {
    public static final ReentrantReadWriteLock LJ = new ReentrantReadWriteLock();
    public static final LinkedList<C1277510jEw> LJFF = new LinkedList<>();
    public final double LIZ;
    public final double LIZIZ;
    public final long LIZJ;
    public final long LIZLLL = SystemClock.elapsedRealtime();

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Speed(speedInBps:");
        sb.append(this.LIZ);
        sb.append(", downloadBytes:");
        sb.append(this.LIZIZ);
        sb.append(", costTime:");
        sb.append(this.LIZJ);
        sb.append(", currentTimeMs:");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1277510jEw(double d, double d2, long j) {
        double d3 = 1000;
        this.LIZ = ((long) (d * d3)) / 1000.0f;
        this.LIZIZ = ((long) (d2 * d3)) / 1000.0f;
        this.LIZJ = j;
    }
}
