package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.minigame.merge.miniapp.business.rank.RelationType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0x4A, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1808990x4A {
    public final C1808920x43 LIZ;
    public final C1808920x43 LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final int LJFF;
    public final RelationType LJI;
    public final C1808980x49 LJII;
    public final String LJIIIIZZ;
    public final String LJIIIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1808990x4A)) {
            return false;
        }
        C1808990x4A c1808990x4A = (C1808990x4A) obj;
        return Intrinsics.areEqual(this.LIZ, c1808990x4A.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1808990x4A.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1808990x4A.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1808990x4A.LIZLLL) && Intrinsics.areEqual(this.LJ, c1808990x4A.LJ) && this.LJFF == c1808990x4A.LJFF && this.LJI == c1808990x4A.LJI && Intrinsics.areEqual(this.LJII, c1808990x4A.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1808990x4A.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c1808990x4A.LJIIIZ);
    }

    public final int hashCode() {
        C1808920x43 c1808920x43 = this.LIZ;
        int iHashCode = (c1808920x43 == null ? 0 : c1808920x43.hashCode()) * 31;
        C1808920x43 c1808920x432 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c1808920x432 == null ? 0 : c1808920x432.hashCode())) * 31;
        String str = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZLLL;
        int iHashCode4 = (((((((((((iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.LJ.hashCode()) * 31) + this.LJFF) * 31) + this.LJI.hashCode()) * 31) + this.LJII.hashCode()) * 31) + this.LJIIIIZZ.hashCode()) * 31;
        String str3 = this.LJIIIZ;
        return iHashCode4 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RankListContent(friendDataContent=");
        sb.append(this.LIZ);
        sb.append(", generalDataContent=");
        sb.append(this.LIZIZ);
        sb.append(", suffix=");
        sb.append(this.LIZJ);
        sb.append(", rankTitle=");
        sb.append(this.LIZLLL);
        sb.append(", rankType=");
        sb.append(this.LJ);
        sb.append(", dataType=");
        sb.append(this.LJFF);
        sb.append(", relationType=");
        sb.append(this.LJI);
        sb.append(", userInfo=");
        sb.append(this.LJII);
        sb.append(", defaultTab=");
        sb.append(this.LJIIIIZZ);
        sb.append(", zoneId=");
        sb.append(this.LJIIIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1808990x4A(C1808920x43 c1808920x43, C1808920x43 c1808920x432, String str, String str2, String rankType, int i, RelationType relationType, C1808980x49 userInfo, String defaultTab, String str3) {
        Intrinsics.checkNotNullParameter(rankType, "rankType");
        Intrinsics.checkNotNullParameter(relationType, "relationType");
        Intrinsics.checkNotNullParameter(userInfo, "userInfo");
        Intrinsics.checkNotNullParameter(defaultTab, "defaultTab");
        this.LIZ = c1808920x43;
        this.LIZIZ = c1808920x432;
        this.LIZJ = str;
        this.LIZLLL = str2;
        this.LJ = rankType;
        this.LJFF = i;
        this.LJI = relationType;
        this.LJII = userInfo;
        this.LJIIIIZZ = defaultTab;
        this.LJIIIZ = str3;
    }
}
