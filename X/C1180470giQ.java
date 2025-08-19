package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;

/* renamed from: X.0giQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1180470giQ {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final String LJI;
    public final JSONArray LJII;
    public final String LJIIIIZZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1180470giQ)) {
            return false;
        }
        C1180470giQ c1180470giQ = (C1180470giQ) obj;
        return Intrinsics.areEqual(this.LIZ, c1180470giQ.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1180470giQ.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1180470giQ.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1180470giQ.LIZLLL) && Intrinsics.areEqual(this.LJ, c1180470giQ.LJ) && Intrinsics.areEqual(this.LJFF, c1180470giQ.LJFF) && Intrinsics.areEqual(this.LJI, c1180470giQ.LJI) && Intrinsics.areEqual(this.LJII, c1180470giQ.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1180470giQ.LJIIIIZZ);
    }

    public final int hashCode() {
        int iHashCode = ((((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31;
        String str = this.LJ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LJFF;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJI;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        JSONArray jSONArray = this.LJII;
        int iHashCode5 = (iHashCode4 + (jSONArray == null ? 0 : jSONArray.hashCode())) * 31;
        String str4 = this.LJIIIIZZ;
        return iHashCode5 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TabRequestParams(keyword=");
        sb.append(this.LIZ);
        sb.append(", searchSource=");
        sb.append(this.LIZIZ);
        sb.append(", searchChannel=");
        sb.append(this.LIZJ);
        sb.append(", searchScene=");
        sb.append(this.LIZLLL);
        sb.append(", dyTabAdjust=");
        sb.append(this.LJ);
        sb.append(", fixedTabMap=");
        sb.append(this.LJFF);
        sb.append(", privacySearch=");
        sb.append(this.LJI);
        sb.append(", exitGuideIdList=");
        sb.append(this.LJII);
        sb.append(", fromGroupId=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1180470giQ(String keyword, String searchSource, String searchChannel, String str, String str2, String str3, JSONArray jSONArray, String str4) {
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        Intrinsics.checkNotNullParameter(searchSource, "searchSource");
        Intrinsics.checkNotNullParameter(searchChannel, "searchChannel");
        this.LIZ = keyword;
        this.LIZIZ = searchSource;
        this.LIZJ = searchChannel;
        this.LIZLLL = "douyin_search";
        this.LJ = str;
        this.LJFF = str2;
        this.LJI = str3;
        this.LJII = jSONArray;
        this.LJIIIIZZ = str4;
    }
}
