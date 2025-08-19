package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0djz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1066120djz {
    public final Long LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final String LIZLLL;
    public final Long LJ;
    public final Boolean LJFF;
    public final boolean LJI;
    public final String LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1066120djz)) {
            return false;
        }
        C1066120djz c1066120djz = (C1066120djz) obj;
        return Intrinsics.areEqual(this.LIZ, c1066120djz.LIZ) && this.LIZIZ == c1066120djz.LIZIZ && this.LIZJ == c1066120djz.LIZJ && Intrinsics.areEqual(this.LIZLLL, c1066120djz.LIZLLL) && Intrinsics.areEqual(this.LJ, c1066120djz.LJ) && Intrinsics.areEqual(this.LJFF, c1066120djz.LJFF) && this.LJI == c1066120djz.LJI && Intrinsics.areEqual(this.LJII, c1066120djz.LJII);
    }

    public final int hashCode() {
        Long l = this.LIZ;
        int iHashCode = (((((l == null ? 0 : l.hashCode()) * 31) + this.LIZIZ) * 31) + this.LIZJ) * 31;
        String str = this.LIZLLL;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Long l2 = this.LJ;
        int iHashCode3 = (iHashCode2 + (l2 == null ? 0 : l2.hashCode())) * 31;
        Boolean bool = this.LJFF;
        int iHashCode4 = (((iHashCode3 + (bool == null ? 0 : bool.hashCode())) * 31) + (this.LJI ? 1231 : 1237)) * 31;
        String str2 = this.LJII;
        return iHashCode4 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AdCommentRequestParams(creativeId=");
        sb.append(this.LIZ);
        sb.append(", pageNum=");
        sb.append(this.LIZIZ);
        sb.append(", pageSize=");
        sb.append(this.LIZJ);
        sb.append(", feedbackTag=");
        sb.append(this.LIZLLL);
        sb.append(", pinnedIds=");
        sb.append(this.LJ);
        sb.append(", showAdInfo=");
        sb.append(this.LJFF);
        sb.append(", isSoftAd=");
        sb.append(this.LJI);
        sb.append(", itemId=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1066120djz(Long l, int i, int i2, String str, Long l2, Boolean bool, boolean z, String str2, int i3) {
        l = (i3 & 1) != 0 ? null : l;
        str = (i3 & 8) != 0 ? null : str;
        l2 = (i3 & 16) != 0 ? null : l2;
        bool = (i3 & 32) != 0 ? null : bool;
        z = (i3 & 64) != 0 ? false : z;
        str2 = (i3 & 128) != 0 ? null : str2;
        this.LIZ = l;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = str;
        this.LJ = l2;
        this.LJFF = bool;
        this.LJI = z;
        this.LJII = str2;
    }
}
