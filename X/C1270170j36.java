package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0j36, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1270170j36 {
    public final String LIZ;
    public final String LIZIZ;
    public final double LIZJ;
    public final long LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1270170j36)) {
            return false;
        }
        C1270170j36 c1270170j36 = (C1270170j36) obj;
        return Intrinsics.areEqual(this.LIZ, c1270170j36.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1270170j36.LIZIZ) && Double.compare(this.LIZJ, c1270170j36.LIZJ) == 0 && this.LIZLLL == c1270170j36.LIZLLL;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.LIZIZ.hashCode()) * 31;
        long jDoubleToLongBits = Double.doubleToLongBits(this.LIZJ);
        int i = (iHashCode + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)))) * 31;
        long j = this.LIZLLL;
        return i + ((int) (j ^ (j >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Triplet(activityName=");
        sb.append(this.LIZ);
        sb.append(", dropTime=");
        sb.append(this.LIZIZ);
        sb.append(", frameEndTime=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1270170j36(String str, String state, double d, long j) {
        Intrinsics.checkNotNullParameter(state, "state");
        this.LIZ = str;
        this.LIZIZ = state;
        this.LIZJ = d;
        this.LIZLLL = j;
    }
}
