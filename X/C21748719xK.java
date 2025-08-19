package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.concurrent.TimeUnit;

/* renamed from: X.19xK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21748719xK {
    public static int LIZLLL;
    public static C21748719xK LJ;
    public final long LIZ;
    public long LIZIZ;
    public int LIZJ;

    public static C21748719xK LIZIZ() {
        C21748719xK c21748719xK = new C21748719xK(System.nanoTime());
        LJ = c21748719xK;
        return c21748719xK;
    }

    public C21748719xK(long j) {
        this.LIZ = j;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TimeWatch");
        int i = LIZLLL;
        LIZLLL = i + 1;
        sb.append(i);
        StringBuilderCache.release(sb);
    }

    public final void LIZ(int i) {
        long jNanoTime = System.nanoTime();
        int i2 = (i * 2) + 2;
        int i3 = this.LIZJ;
        if (i2 > i3) {
            this.LIZJ = i3 + 1;
        }
        long j = this.LIZIZ;
        if (j == 0) {
            TimeUnit.NANOSECONDS.toMillis(jNanoTime - this.LIZ);
        } else {
            TimeUnit timeUnit = TimeUnit.NANOSECONDS;
            timeUnit.toMillis(jNanoTime - j);
            timeUnit.toMillis(jNanoTime - this.LIZ);
        }
        this.LIZIZ = jNanoTime;
    }
}
