package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0bpU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C992650bpU {
    public final long LIZ;
    public String LIZIZ = "";
    public String LIZJ = "";
    public int LIZLLL;
    public long LJ;
    public long LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C992650bpU) && this.LIZ == ((C992650bpU) obj).LIZ;
    }

    public final int hashCode() {
        long j = this.LIZ;
        return (int) (j ^ (j >>> 32));
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SharkPerfData(cardId=");
        sb.append(this.LIZIZ);
        sb.append(", loadType=");
        sb.append(this.LIZJ);
        sb.append(", reuse=");
        sb.append(this.LIZLLL);
        sb.append(", costLoad=");
        sb.append(this.LJFF - this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C992650bpU(long j) {
        this.LIZ = j;
        this.LJ = j;
        this.LJFF = j;
    }
}
