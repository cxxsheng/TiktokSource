package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hN3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1205660hN3 {
    public final Long LIZ;
    public final Long LIZIZ;
    public final Long LIZJ;
    public final Boolean LIZLLL;
    public final Boolean LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1205660hN3)) {
            return false;
        }
        C1205660hN3 c1205660hN3 = (C1205660hN3) obj;
        return Intrinsics.areEqual(this.LIZ, c1205660hN3.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1205660hN3.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1205660hN3.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1205660hN3.LIZLLL) && Intrinsics.areEqual(this.LJ, c1205660hN3.LJ);
    }

    public final int hashCode() {
        Long l = this.LIZ;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        Long l2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (l2 == null ? 0 : l2.hashCode())) * 31;
        Long l3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (l3 == null ? 0 : l3.hashCode())) * 31;
        Boolean bool = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.LJ;
        return iHashCode4 + (bool2 != null ? bool2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AiPerformanceData(ts_card_create=");
        sb.append(this.LIZ);
        sb.append(", ts_card_create_done=");
        sb.append(this.LIZIZ);
        sb.append(", ts_card_bind=");
        sb.append(this.LIZJ);
        sb.append(", has_default_content=");
        sb.append(this.LIZLLL);
        sb.append(", card_is_reuse=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1205660hN3(Long l, Long l2, Long l3, Boolean bool, Boolean bool2) {
        this.LIZ = l;
        this.LIZIZ = l2;
        this.LIZJ = l3;
        this.LIZLLL = bool;
        this.LJ = bool2;
    }
}
