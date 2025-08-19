package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;

/* renamed from: X.0NPj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C597640NPj {
    public final long LIZ;
    public final boolean LIZJ;
    public final Integer LJ;
    public boolean LJFF;
    public long LJI;
    public final Integer LJII;
    public long LIZIZ = -1;
    public Map<String, String> LIZLLL = null;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PerfData(start=");
        sb.append(this.LIZ);
        sb.append(", end=");
        sb.append(this.LIZIZ);
        sb.append(", isLynx=");
        sb.append(this.LIZJ);
        sb.append(", extraParams=");
        sb.append(this.LIZLLL);
        sb.append(", position=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C597640NPj(long j, boolean z, Integer num, boolean z2, long j2, Integer num2) {
        this.LIZ = j;
        this.LIZJ = z;
        this.LJ = num;
        this.LJFF = z2;
        this.LJI = j2;
        this.LJII = num2;
    }
}
