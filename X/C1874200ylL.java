package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ylL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1874200ylL {
    public final String LIZ;
    public final boolean LIZIZ;
    public final Integer LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final Integer LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1874200ylL)) {
            return false;
        }
        C1874200ylL c1874200ylL = (C1874200ylL) obj;
        return Intrinsics.areEqual(this.LIZ, c1874200ylL.LIZ) && this.LIZIZ == c1874200ylL.LIZIZ && Intrinsics.areEqual(this.LIZJ, c1874200ylL.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1874200ylL.LIZLLL) && Intrinsics.areEqual(this.LJ, c1874200ylL.LJ) && Intrinsics.areEqual(this.LJFF, c1874200ylL.LJFF) && Intrinsics.areEqual(this.LJI, c1874200ylL.LJI);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + (this.LIZIZ ? 1231 : 1237)) * 31;
        Integer num = this.LIZJ;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LJ;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJFF;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num2 = this.LJI;
        return iHashCode5 + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TempoImageLoadRequest(url=");
        sb.append(this.LIZ);
        sb.append(", autoPlay=");
        sb.append(this.LIZIZ);
        sb.append(", loopCount=");
        sb.append(this.LIZJ);
        sb.append(", cacheChoice=");
        sb.append(this.LIZLLL);
        sb.append(", fetchPriority=");
        sb.append(this.LJ);
        sb.append(", placeholder=");
        sb.append(this.LJFF);
        sb.append(", blurRadius=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean LIZ(C1874200ylL c1874200ylL) {
        if (c1874200ylL == null || !Intrinsics.areEqual(c1874200ylL.LIZ, this.LIZ) || !Intrinsics.areEqual(this.LIZLLL, c1874200ylL.LIZLLL) || !Intrinsics.areEqual(this.LJ, c1874200ylL.LJ) || !Intrinsics.areEqual(this.LJFF, c1874200ylL.LJFF) || !Intrinsics.areEqual(this.LJI, c1874200ylL.LJI)) {
            return false;
        }
        return true;
    }

    public C1874200ylL(Integer num, Integer num2, String url, String str, String str2, String str3, boolean z) {
        Intrinsics.checkNotNullParameter(url, "url");
        this.LIZ = url;
        this.LIZIZ = z;
        this.LIZJ = num;
        this.LIZLLL = str;
        this.LJ = str2;
        this.LJFF = str3;
        this.LJI = num2;
    }
}
