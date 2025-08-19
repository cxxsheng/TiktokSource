package X;

import android.os.SystemClock;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.concurrent.atomic.AtomicLong;

/* renamed from: X.12c2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19833112c2 {
    public final AtomicLong LIZ = new AtomicLong(0);
    public final AtomicLong LIZIZ;

    public C19833112c2() {
        AtomicLong atomicLong = new AtomicLong(-1L);
        this.LIZIZ = atomicLong;
        atomicLong.get();
    }

    public static C19833112c2 LIZ() {
        long jUptimeMillis = SystemClock.uptimeMillis();
        C19833112c2 c19833112c2 = new C19833112c2();
        if (c19833112c2.LIZIZ.compareAndSet(-1L, jUptimeMillis)) {
            c19833112c2.LIZ.set(0L);
            c19833112c2.LIZIZ.get();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("start: success ");
            sb.append(c19833112c2.LIZIZ);
            C19836212cX.LIZ("TimeMeter", StringBuilderCache.release(sb));
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("start: fail ");
            sb2.append(c19833112c2.LIZIZ);
            C19836212cX.LIZ("TimeMeter", StringBuilderCache.release(sb2));
        }
        c19833112c2.LIZIZ.get();
        return c19833112c2;
    }

    public static long LIZIZ(C19833112c2 c19833112c2) {
        long jUptimeMillis;
        long j = c19833112c2.LIZIZ.get();
        if (-1 != j) {
            jUptimeMillis = SystemClock.uptimeMillis() - j;
        } else {
            jUptimeMillis = 0;
        }
        if (c19833112c2.LIZ.compareAndSet(0L, jUptimeMillis)) {
            c19833112c2.LIZIZ.set(-1L);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("stop: success ");
            sb.append(c19833112c2.LIZ);
            C19836212cX.LIZ("TimeMeter", StringBuilderCache.release(sb));
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("stop: fail ");
            sb2.append(c19833112c2.LIZ);
            C19836212cX.LIZ("TimeMeter", StringBuilderCache.release(sb2));
        }
        return c19833112c2.LIZ.get();
    }
}
