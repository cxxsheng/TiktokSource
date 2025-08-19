package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19Qh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21578819Qh {

    @SerializedName("icon_info")
    public final C1777900wG1 LIZ;

    @SerializedName("recommend_word_type")
    public final String LIZIZ;

    @SerializedName("target_tab")
    public final String LIZJ;

    @SerializedName("word_suffix")
    public final String LIZLLL;

    @SerializedName("history_word_tag")
    public final String LJ;

    @SerializedName("gid_query_total_click")
    public final C1760650voC LJFF;

    @SerializedName("mm_query")
    public final Map<String, Object> LJI;

    @SerializedName("query_tag")
    public final String LJII;

    @SerializedName("origin_query")
    public final String LJIIIIZZ;

    @SerializedName("origin_intent")
    public final String LJIIIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C21578819Qh)) {
            return false;
        }
        C21578819Qh c21578819Qh = (C21578819Qh) obj;
        return Intrinsics.areEqual(this.LIZ, c21578819Qh.LIZ) && Intrinsics.areEqual(this.LIZIZ, c21578819Qh.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c21578819Qh.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c21578819Qh.LIZLLL) && Intrinsics.areEqual(this.LJ, c21578819Qh.LJ) && Intrinsics.areEqual(this.LJFF, c21578819Qh.LJFF) && Intrinsics.areEqual(this.LJI, c21578819Qh.LJI) && Intrinsics.areEqual(this.LJII, c21578819Qh.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c21578819Qh.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c21578819Qh.LJIIIZ);
    }

    public final int hashCode() {
        C1777900wG1 c1777900wG1 = this.LIZ;
        int iHashCode = (c1777900wG1 == null ? 0 : c1777900wG1.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJ;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        C1760650voC c1760650voC = this.LJFF;
        int iHashCode6 = (iHashCode5 + (c1760650voC == null ? 0 : c1760650voC.hashCode())) * 31;
        Map<String, Object> map = this.LJI;
        int iHashCode7 = (iHashCode6 + (map == null ? 0 : map.hashCode())) * 31;
        String str5 = this.LJII;
        int iHashCode8 = (iHashCode7 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.LJIIIIZZ;
        int iHashCode9 = (iHashCode8 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.LJIIIZ;
        return iHashCode9 + (str7 != null ? str7.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("WordInfo(iconInfo=");
        sb.append(this.LIZ);
        sb.append(", recommendWordType=");
        sb.append(this.LIZIZ);
        sb.append(", targetTab=");
        sb.append(this.LIZJ);
        sb.append(", wordSuffix=");
        sb.append(this.LIZLLL);
        sb.append(", historyWordTag=");
        sb.append(this.LJ);
        sb.append(", textTotalClick=");
        sb.append(this.LJFF);
        sb.append(", mmQuery=");
        sb.append(this.LJI);
        sb.append(", queryTag=");
        sb.append(this.LJII);
        sb.append(", originQuery=");
        sb.append(this.LJIIIIZZ);
        sb.append(", originIntent=");
        sb.append(this.LJIIIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LJ;
    }

    public final C1777900wG1 LIZIZ() {
        return this.LIZ;
    }

    public final Map<String, Object> LIZJ() {
        return this.LJI;
    }

    public final String LIZLLL() {
        return this.LJIIIZ;
    }

    public final String LJ() {
        return this.LJIIIIZZ;
    }

    public final String LJFF() {
        return this.LJII;
    }

    public final String LJI() {
        return this.LIZIZ;
    }

    public final String LJII() {
        return this.LIZJ;
    }

    public final C1760650voC LJIIIIZZ() {
        return this.LJFF;
    }

    public final String LJIIIZ() {
        return this.LIZLLL;
    }

    public C21578819Qh() {
        this(null, null, null, null, null, null, null, null, null, null);
    }

    public final boolean LJIIJ() {
        return Intrinsics.areEqual(this.LJII, "ai");
    }

    public C21578819Qh(C1777900wG1 c1777900wG1, String str, String str2, String str3, String str4, C1760650voC c1760650voC, Map<String, ? extends Object> map, String str5, String str6, String str7) {
        this.LIZ = c1777900wG1;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJ = str4;
        this.LJFF = c1760650voC;
        this.LJI = map;
        this.LJII = str5;
        this.LJIIIIZZ = str6;
        this.LJIIIZ = str7;
    }
}
