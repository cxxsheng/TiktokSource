package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Mmw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C582950Mmw {
    public final String LIZ;
    public final Long LIZIZ;
    public Long LIZJ = null;
    public Long LIZLLL = null;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C582950Mmw)) {
            return false;
        }
        C582950Mmw c582950Mmw = (C582950Mmw) obj;
        return Intrinsics.areEqual(this.LIZ, c582950Mmw.LIZ) && Intrinsics.areEqual(this.LIZIZ, c582950Mmw.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c582950Mmw.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c582950Mmw.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Long l = this.LIZIZ;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (l2 == null ? 0 : l2.hashCode())) * 31;
        Long l3 = this.LIZLLL;
        return iHashCode3 + (l3 != null ? l3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MallRebuildTime(enterFrom=");
        sb.append(this.LIZ);
        sb.append(", rebuildTime=");
        sb.append(this.LIZIZ);
        sb.append(", rebuildStraightOut=");
        sb.append(this.LIZJ);
        sb.append(", rebuildFirstScreen=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C582950Mmw(String str, Long l) {
        this.LIZ = str;
        this.LIZIZ = l;
    }
}
