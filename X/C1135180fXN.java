package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fXN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1135180fXN {
    public String LIZ;
    public final long LIZIZ;
    public long LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1135180fXN)) {
            return false;
        }
        C1135180fXN c1135180fXN = (C1135180fXN) obj;
        return Intrinsics.areEqual(this.LIZ, c1135180fXN.LIZ) && this.LIZIZ == c1135180fXN.LIZIZ && this.LIZJ == c1135180fXN.LIZJ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = str == null ? 0 : str.hashCode();
        long j = this.LIZIZ;
        int i = ((iHashCode * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.LIZJ;
        return i + ((int) (j2 ^ (j2 >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VideoTask(nextToken=");
        sb.append(this.LIZ);
        sb.append(", nodeId=");
        sb.append(this.LIZIZ);
        sb.append(", leftFinishTime=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1135180fXN() {
        this(null, 0L, 0L);
    }

    public C1135180fXN(String str, long j, long j2) {
        this.LIZ = str;
        this.LIZIZ = j;
        this.LIZJ = j2;
    }
}
