package X;

import android.os.Debug;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0jND, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1282640jND {
    public long LIZ;
    public long LIZIZ;
    public long LIZJ;
    public long LIZLLL;

    public final long LIZ() throws NumberFormatException {
        long j = Long.parseLong(Debug.getRuntimeStat("art.gc.blocking-gc-count"));
        long j2 = j - this.LIZJ;
        this.LIZJ = j;
        if (C1284350jPy.LIZ()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("blockingGcCount:");
            sb.append(this.LIZJ);
            C1284320jPv.LIZ("APM-Memory", StringBuilderCache.release(sb));
        }
        return j2;
    }

    public final long LIZIZ() throws NumberFormatException {
        long j = Long.parseLong(Debug.getRuntimeStat("art.gc.blocking-gc-time"));
        long j2 = j - this.LIZLLL;
        this.LIZLLL = j;
        if (C1284350jPy.LIZ()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("blockingGcTime:");
            sb.append(this.LIZLLL);
            C1284320jPv.LIZ("APM-Memory", StringBuilderCache.release(sb));
        }
        return j2;
    }

    public final long LIZJ() throws NumberFormatException {
        long j = Long.parseLong(Debug.getRuntimeStat("art.gc.gc-count"));
        long j2 = j - this.LIZ;
        this.LIZ = j;
        if (C1284350jPy.LIZ()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("gcCount:");
            sb.append(j);
            C1284320jPv.LIZ("APM-Memory", StringBuilderCache.release(sb));
        }
        return j2;
    }

    public final long LIZLLL() throws NumberFormatException {
        long j = Long.parseLong(Debug.getRuntimeStat("art.gc.gc-time"));
        long j2 = j - this.LIZIZ;
        this.LIZIZ = j;
        if (C1284350jPy.LIZ()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("gcTime:");
            sb.append(this.LIZIZ);
            C1284320jPv.LIZ("APM-Memory", StringBuilderCache.release(sb));
        }
        return j2;
    }
}
