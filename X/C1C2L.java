package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1C2L, reason: invalid class name */
/* loaded from: classes43.dex */
public final class C1C2L {
    public final String LIZ;
    public final int LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1C2L)) {
            return false;
        }
        C1C2L c1c2l = (C1C2L) obj;
        return Intrinsics.areEqual(this.LIZ, c1c2l.LIZ) && this.LIZIZ == c1c2l.LIZIZ && Intrinsics.areEqual(this.LIZJ, c1c2l.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1c2l.LIZLLL) && Intrinsics.areEqual(this.LJ, c1c2l.LJ) && Intrinsics.areEqual(this.LJFF, c1c2l.LJFF);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ) * 31;
        String str = this.LIZJ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJ;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJFF;
        return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GetRankListEntity(rankType=");
        sb.append(this.LIZ);
        sb.append(", dataType=");
        sb.append(this.LIZIZ);
        sb.append(", relationType=");
        sb.append(this.LIZJ);
        sb.append(", suffix=");
        sb.append(this.LIZLLL);
        sb.append(", rankTitle=");
        sb.append(this.LJ);
        sb.append(", zoneId=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1C2L(String rankType, int i, String str, String str2, String str3, String str4) {
        Intrinsics.checkNotNullParameter(rankType, "rankType");
        this.LIZ = rankType;
        this.LIZIZ = i;
        this.LIZJ = str;
        this.LIZLLL = str2;
        this.LJ = str3;
        this.LJFF = str4;
    }
}
