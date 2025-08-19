package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11xs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19713711xs {
    public long LIZ;
    public long LIZIZ;
    public long LIZJ;
    public long LIZLLL;
    public long LJ;
    public long LJFF;
    public Map<String, String> LJI;

    public C19713711xs() {
        this(null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19713711xs)) {
            return false;
        }
        C19713711xs c19713711xs = (C19713711xs) obj;
        return this.LIZ == c19713711xs.LIZ && this.LIZIZ == c19713711xs.LIZIZ && this.LIZJ == c19713711xs.LIZJ && this.LIZLLL == c19713711xs.LIZLLL && this.LJ == c19713711xs.LJ && this.LJFF == c19713711xs.LJFF && Intrinsics.areEqual(this.LJI, c19713711xs.LJI);
    }

    public final int hashCode() {
        long j = this.LIZ;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        long j2 = this.LIZIZ;
        int i2 = (i + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        long j3 = this.LIZJ;
        int i3 = (i2 + ((int) (j3 ^ (j3 >>> 32)))) * 31;
        long j4 = this.LIZLLL;
        int i4 = (i3 + ((int) (j4 ^ (j4 >>> 32)))) * 31;
        long j5 = this.LJ;
        long j6 = this.LJFF;
        int i5 = (((i4 + ((int) (j5 ^ (j5 >>> 32)))) * 31) + ((int) ((j6 >>> 32) ^ j6))) * 31;
        Map<String, String> map = this.LJI;
        return i5 + (map == null ? 0 : map.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DurationTraceNode { start = ");
        sb.append(this.LIZ);
        sb.append("  , networkStart =  ");
        sb.append(this.LIZIZ);
        sb.append("  , networkEnd = ");
        sb.append(this.LIZJ);
        sb.append(" , dataPrepare = ");
        sb.append(this.LIZLLL);
        sb.append(" , endV1 = ");
        sb.append(this.LJ);
        sb.append("  endV3 = ");
        sb.append(this.LJFF);
        sb.append("  strategyParam = ");
        sb.append(this.LJI);
        sb.append("  ,  requestResultParam = ");
        sb.append(this.LJI);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public C19713711xs(Object obj) {
        this.LIZ = 0L;
        this.LIZIZ = 0L;
        this.LIZJ = 0L;
        this.LIZLLL = 0L;
        this.LJ = 0L;
        this.LJFF = 0L;
        this.LJI = null;
    }
}
