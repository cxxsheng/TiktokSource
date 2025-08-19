package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0byE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C998070byE {
    public final Long LIZ;
    public final Long LIZIZ;
    public final long LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C998070byE)) {
            return false;
        }
        C998070byE c998070byE = (C998070byE) obj;
        return Intrinsics.areEqual(this.LIZ, c998070byE.LIZ) && Intrinsics.areEqual(this.LIZIZ, c998070byE.LIZIZ) && this.LIZJ == c998070byE.LIZJ;
    }

    public final int hashCode() {
        Long l = this.LIZ;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        Long l2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (l2 != null ? l2.hashCode() : 0)) * 31;
        long j = this.LIZJ;
        return iHashCode2 + ((int) (j ^ (j >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ContainerTimingInfo(containerInitStartTime=");
        sb.append(this.LIZ);
        sb.append(", containerInitEndTime=");
        sb.append(this.LIZIZ);
        sb.append(", containerOpenTime=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C998070byE(long j, Long l, Long l2) {
        this.LIZ = l;
        this.LIZIZ = l2;
        this.LIZJ = j;
    }
}
