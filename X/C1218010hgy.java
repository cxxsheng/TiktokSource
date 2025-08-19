package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hgy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1218010hgy {

    @SerializedName("enter_from")
    public final String LIZ;

    @SerializedName("enter_type")
    public final String LIZIZ;

    @SerializedName("page_id")
    public final String LIZJ;

    @SerializedName("rank")
    public final Integer LIZLLL;

    @SerializedName("token_type")
    public final String LJ;

    @SerializedName("unique_page_id")
    public final String LJFF;

    @SerializedName("url")
    public final String LJI;

    @SerializedName("previous_page")
    public final String LJII;

    @SerializedName("search_session_id")
    public final String LJIIIIZZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1218010hgy)) {
            return false;
        }
        C1218010hgy c1218010hgy = (C1218010hgy) obj;
        return Intrinsics.areEqual(this.LIZ, c1218010hgy.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1218010hgy.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1218010hgy.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1218010hgy.LIZLLL) && Intrinsics.areEqual(this.LJ, c1218010hgy.LJ) && Intrinsics.areEqual(this.LJFF, c1218010hgy.LJFF) && Intrinsics.areEqual(this.LJI, c1218010hgy.LJI) && Intrinsics.areEqual(this.LJII, c1218010hgy.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1218010hgy.LJIIIIZZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        String str4 = this.LJ;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.LJI;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.LJII;
        int iHashCode8 = (iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.LJIIIIZZ;
        return iHashCode8 + (str8 != null ? str8.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SearchParams(enterFrom=");
        sb.append(this.LIZ);
        sb.append(", enterType=");
        sb.append(this.LIZIZ);
        sb.append(", pageId=");
        sb.append(this.LIZJ);
        sb.append(", rank=");
        sb.append(this.LIZLLL);
        sb.append(", tokenType=");
        sb.append(this.LJ);
        sb.append(", uniquePageId=");
        sb.append(this.LJFF);
        sb.append(", url=");
        sb.append(this.LJI);
        sb.append(", previousPage=");
        sb.append(this.LJII);
        sb.append(", searchSessionId=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZJ;
    }

    public final String LIZIZ() {
        return this.LJII;
    }

    public final String LIZJ() {
        return this.LJIIIIZZ;
    }

    public final String LIZLLL() {
        return this.LJ;
    }

    public C1218010hgy(String str, String str2, String str3, Integer num, String str4, String str5, String str6, String str7, String str8) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = num;
        this.LJ = str4;
        this.LJFF = str5;
        this.LJI = str6;
        this.LJII = str7;
        this.LJIIIIZZ = str8;
    }
}
