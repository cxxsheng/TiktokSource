package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1CiZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2242161CiZ {
    public final Integer LIZ;
    public Double LIZIZ;
    public C960950b0M LIZJ;

    public C2242161CiZ() {
        this(null, null, 7);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2242161CiZ)) {
            return false;
        }
        C2242161CiZ c2242161CiZ = (C2242161CiZ) obj;
        return Intrinsics.areEqual(this.LIZ, c2242161CiZ.LIZ) && Intrinsics.areEqual((Object) this.LIZIZ, (Object) c2242161CiZ.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2242161CiZ.LIZJ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Double d = this.LIZIZ;
        int iHashCode2 = (iHashCode + (d == null ? 0 : d.hashCode())) * 31;
        C960950b0M c960950b0M = this.LIZJ;
        return iHashCode2 + (c960950b0M != null ? c960950b0M.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BackgroundConfig(color=");
        sb.append(this.LIZ);
        sb.append(", radius=");
        sb.append(this.LIZIZ);
        sb.append(", strokeConfig=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2242161CiZ(Integer num, Double d, int i) {
        num = (i & 1) != 0 ? null : num;
        d = (i & 2) != 0 ? null : d;
        this.LIZ = num;
        this.LIZIZ = d;
        this.LIZJ = null;
    }
}
