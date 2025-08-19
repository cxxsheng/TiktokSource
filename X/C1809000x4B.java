package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0x4B, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1809000x4B {
    public static final /* synthetic */ int LJIIIIZZ = 0;
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final int LJ;
    public final int LJFF;
    public final int LJI;
    public final String LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1809000x4B)) {
            return false;
        }
        C1809000x4B c1809000x4B = (C1809000x4B) obj;
        return Intrinsics.areEqual(this.LIZ, c1809000x4B.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1809000x4B.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1809000x4B.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1809000x4B.LIZLLL) && this.LJ == c1809000x4B.LJ && this.LJFF == c1809000x4B.LJFF && this.LJI == c1809000x4B.LJI && Intrinsics.areEqual(this.LJII, c1809000x4B.LJII);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZLLL;
        int iHashCode4 = (((((((iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.LJ) * 31) + this.LJFF) * 31) + this.LJI) * 31;
        String str4 = this.LJII;
        return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GetRankListDataRequest(rankType=");
        sb.append(this.LIZ);
        sb.append(", relationType=");
        sb.append(this.LIZIZ);
        sb.append(", suffix=");
        sb.append(this.LIZJ);
        sb.append(", rankTitle=");
        sb.append(this.LIZLLL);
        sb.append(", dataType=");
        sb.append(this.LJ);
        sb.append(", pageNum=");
        sb.append(this.LJFF);
        sb.append(", pageSize=");
        sb.append(this.LJI);
        sb.append(", zoneId=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public static C1809000x4B LIZ(C1809000x4B c1809000x4B, String str, int i, int i2) {
        String rankType;
        String str2;
        String str3;
        int i3;
        int i4;
        int i5 = i;
        String str4 = str;
        String str5 = null;
        if ((i2 & 1) != 0) {
            rankType = c1809000x4B.LIZ;
        } else {
            rankType = null;
        }
        if ((i2 & 2) != 0) {
            str4 = c1809000x4B.LIZIZ;
        }
        if ((i2 & 4) != 0) {
            str2 = c1809000x4B.LIZJ;
        } else {
            str2 = null;
        }
        if ((i2 & 8) != 0) {
            str3 = c1809000x4B.LIZLLL;
        } else {
            str3 = null;
        }
        if ((i2 & 16) != 0) {
            i3 = c1809000x4B.LJ;
        } else {
            i3 = 0;
        }
        if ((i2 & 32) != 0) {
            i5 = c1809000x4B.LJFF;
        }
        if ((i2 & 64) != 0) {
            i4 = c1809000x4B.LJI;
        } else {
            i4 = 0;
        }
        if ((i2 & 128) != 0) {
            str5 = c1809000x4B.LJII;
        }
        c1809000x4B.getClass();
        Intrinsics.checkNotNullParameter(rankType, "rankType");
        return new C1809000x4B(i3, i5, rankType, str4, str2, str3, i4, str5);
    }

    public C1809000x4B(int i, int i2, String rankType, String str, String str2, String str3, int i3, String str4) {
        Intrinsics.checkNotNullParameter(rankType, "rankType");
        this.LIZ = rankType;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJ = i;
        this.LJFF = i2;
        this.LJI = i3;
        this.LJII = str4;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C1809000x4B(String str, int i, String str2, String str3, int i2, int i3, String str4, String str5, int i4) {
        int i5 = i3;
        int i6 = i2;
        int i7 = i;
        String str6 = str4;
        String str7 = str3;
        this((i4 & 16) != 0 ? -1 : i7, (i4 & 32) != 0 ? 0 : i6, str, (i4 & 2) != 0 ? null : str2, (i4 & 4) != 0 ? null : str7, (i4 & 8) != 0 ? null : str6, (i4 & 64) != 0 ? C1808940x45.LIZ() : i5, (i4 & 128) == 0 ? str5 : null);
    }
}
