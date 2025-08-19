package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Objects;

/* renamed from: X.0jN2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1282530jN2 {
    public int LIZ;
    public String LIZIZ;
    public long LIZJ;
    public double LIZLLL;
    public double LJ;
    public String LJFF;
    public long LJI;
    public int LJII;

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.LIZ), this.LIZIZ);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ThreadExceptionItem{threadId=");
        sb.append(this.LIZ);
        sb.append(", threadName='");
        sb.append(this.LIZIZ);
        sb.append('\'');
        sb.append(", threadCpuTime=");
        sb.append(this.LIZJ);
        sb.append(", processCpuTime=");
        sb.append(this.LJI);
        sb.append(", cpuUsage=");
        sb.append(this.LIZLLL);
        sb.append(", weight=");
        sb.append(this.LJ);
        sb.append(", nice=");
        sb.append(this.LJII);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1282530jN2)) {
            return false;
        }
        C1282530jN2 c1282530jN2 = (C1282530jN2) obj;
        String str = this.LIZIZ;
        if (str != null && this.LIZ == c1282530jN2.LIZ && str.equals(c1282530jN2.LIZIZ)) {
            return true;
        }
        return false;
    }
}
