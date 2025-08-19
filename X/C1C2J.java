package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1C2J, reason: invalid class name */
/* loaded from: classes43.dex */
public final class C1C2J {
    public final String LIZ;
    public final int LIZIZ;
    public final String LIZJ;
    public final int LIZLLL;
    public final int LJ;
    public final String LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1C2J)) {
            return false;
        }
        C1C2J c1c2j = (C1C2J) obj;
        return Intrinsics.areEqual(this.LIZ, c1c2j.LIZ) && this.LIZIZ == c1c2j.LIZIZ && Intrinsics.areEqual(this.LIZJ, c1c2j.LIZJ) && this.LIZLLL == c1c2j.LIZLLL && this.LJ == c1c2j.LJ && Intrinsics.areEqual(this.LJFF, c1c2j.LJFF);
    }

    public final int hashCode() {
        int iHashCode = ((((((((this.LIZ.hashCode() * 31) + this.LIZIZ) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL) * 31) + this.LJ) * 31;
        String str = this.LJFF;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GetRankDataEntity(relationType=");
        sb.append(this.LIZ);
        sb.append(", dataType=");
        sb.append(this.LIZIZ);
        sb.append(", rankType=");
        sb.append(this.LIZJ);
        sb.append(", pageNum=");
        sb.append(this.LIZLLL);
        sb.append(", pageSize=");
        sb.append(this.LJ);
        sb.append(", zoneId=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1C2J(String relationType, int i, String rankType, int i2, int i3, String str) {
        Intrinsics.checkNotNullParameter(relationType, "relationType");
        Intrinsics.checkNotNullParameter(rankType, "rankType");
        this.LIZ = relationType;
        this.LIZIZ = i;
        this.LIZJ = rankType;
        this.LIZLLL = i2;
        this.LJ = i3;
        this.LJFF = str;
    }
}
