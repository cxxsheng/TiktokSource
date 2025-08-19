package X;

import android.os.SystemClock;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.17OQ, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17OQ {
    public long LIZ = -1;
    public long LIZIZ = -1;
    public long LIZJ = -1;

    public final boolean LIZIZ() {
        if (this.LIZ != -1 && this.LIZJ != -1) {
            return true;
        }
        return false;
    }

    public final long LIZ() {
        if (!LIZIZ()) {
            return -1L;
        }
        long j = this.LIZIZ;
        if (j == -1) {
            return RangesKt___RangesKt.coerceAtLeast(this.LIZJ - SystemClock.uptimeMillis(), 0L);
        }
        return RangesKt___RangesKt.coerceAtLeast(this.LIZJ - j, 0L);
    }

    public final String toString() {
        long jCoerceAtLeast;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VoteClock(start=");
        sb.append(this.LIZ);
        sb.append(", pause=");
        sb.append(this.LIZIZ);
        sb.append(", finish=");
        sb.append(this.LIZJ);
        sb.append(", total=");
        if (LIZIZ()) {
            jCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(this.LIZJ - this.LIZ, 0L);
        } else {
            jCoerceAtLeast = -1;
        }
        sb.append(jCoerceAtLeast);
        sb.append(", remain=");
        sb.append(LIZ());
        sb.append(')');
        return StringBuilderCache.release(sb);
    }
}
