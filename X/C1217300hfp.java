package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hfp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1217300hfp {
    public final String LIZ;
    public final int LIZIZ;
    public final String LIZJ;
    public final int LIZLLL;
    public final int LJ;
    public final String LJFF;
    public final SearchResultParam LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1217300hfp)) {
            return false;
        }
        C1217300hfp c1217300hfp = (C1217300hfp) obj;
        return Intrinsics.areEqual(this.LIZ, c1217300hfp.LIZ) && this.LIZIZ == c1217300hfp.LIZIZ && Intrinsics.areEqual(this.LIZJ, c1217300hfp.LIZJ) && this.LIZLLL == c1217300hfp.LIZLLL && this.LJ == c1217300hfp.LJ && Intrinsics.areEqual(this.LJFF, c1217300hfp.LJFF) && Intrinsics.areEqual(this.LJI, c1217300hfp.LJI);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ) * 31;
        String str = this.LIZJ;
        int iHashCode2 = (((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.LIZLLL) * 31) + this.LJ) * 31;
        String str2 = this.LJFF;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        SearchResultParam searchResultParam = this.LJI;
        return iHashCode3 + (searchResultParam != null ? searchResultParam.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SearchRequestParam(keyword=");
        sb.append(this.LIZ);
        sb.append(", refreshType=");
        sb.append(this.LIZIZ);
        sb.append(", searchSource=");
        sb.append(this.LIZJ);
        sb.append(", hotSearch=");
        sb.append(this.LIZLLL);
        sb.append(", correctType=");
        sb.append(this.LJ);
        sb.append(", searchId=");
        sb.append(this.LJFF);
        sb.append(", searchParam=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1217300hfp(String keyword, int i, int i2) {
        i = (i2 & 2) != 0 ? 0 : i;
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        this.LIZ = keyword;
        this.LIZIZ = i;
        this.LIZJ = null;
        this.LIZLLL = 0;
        this.LJ = 0;
        this.LJFF = null;
        this.LJI = null;
    }
}
