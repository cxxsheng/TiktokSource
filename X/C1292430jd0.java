package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jd0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1292430jd0 {
    public C1292440jd1 LIZ;
    public C1292470jd4 LIZIZ;
    public long LIZJ;

    public C1292430jd0() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1292430jd0)) {
            return false;
        }
        C1292430jd0 c1292430jd0 = (C1292430jd0) obj;
        return Intrinsics.areEqual(this.LIZ, c1292430jd0.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1292430jd0.LIZIZ) && this.LIZJ == c1292430jd0.LIZJ;
    }

    public final int hashCode() {
        C1292440jd1 c1292440jd1 = this.LIZ;
        int iHashCode = (c1292440jd1 == null ? 0 : c1292440jd1.hashCode()) * 31;
        C1292470jd4 c1292470jd4 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c1292470jd4 != null ? c1292470jd4.hashCode() : 0)) * 31;
        long j = this.LIZJ;
        return iHashCode2 + ((int) (j ^ (j >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PriorityState(state=");
        sb.append(this.LIZ);
        sb.append(", event=");
        sb.append(this.LIZIZ);
        sb.append(", startTime=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1292430jd0(int i) {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = 0L;
    }
}
