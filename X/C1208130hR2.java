package X;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hR2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1208130hR2 {

    @SerializedName("ala_src")
    public String LIZ;

    @SerializedName("display")
    public C963880b55 LIZIZ;

    @SerializedName("doc_id")
    public String LIZJ;

    @SerializedName("feedback")
    public C320270CaE LIZLLL;

    @SerializedName("query")
    public String LJ;

    @SerializedName("schema")
    public String LJFF;

    @SerializedName("search_enter_from")
    public String LJI;

    @SerializedName("disable_operation")
    public List<String> LJII;

    @SerializedName("common_repeat_answer_schema")
    public String LJIIIIZZ;

    @SerializedName("deepmode_repeat_answer_schema")
    public String LJIIIZ;

    @SerializedName("click_select_words_schema")
    public String LJIIJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1208130hR2)) {
            return false;
        }
        C1208130hR2 c1208130hR2 = (C1208130hR2) obj;
        return Intrinsics.areEqual(this.LIZ, c1208130hR2.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1208130hR2.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1208130hR2.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1208130hR2.LIZLLL) && Intrinsics.areEqual(this.LJ, c1208130hR2.LJ) && Intrinsics.areEqual(this.LJFF, c1208130hR2.LJFF) && Intrinsics.areEqual(this.LJI, c1208130hR2.LJI) && Intrinsics.areEqual(this.LJII, c1208130hR2.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1208130hR2.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c1208130hR2.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c1208130hR2.LJIIJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        C963880b55 c963880b55 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c963880b55 == null ? 0 : c963880b55.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        C320270CaE c320270CaE = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (c320270CaE == null ? 0 : c320270CaE.hashCode())) * 31;
        String str3 = this.LJ;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJI;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        List<String> list = this.LJII;
        int iHashCode8 = (iHashCode7 + (list == null ? 0 : list.hashCode())) * 31;
        String str6 = this.LJIIIIZZ;
        int iHashCode9 = (iHashCode8 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.LJIIIZ;
        int iHashCode10 = (iHashCode9 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.LJIIJ;
        return iHashCode10 + (str8 != null ? str8.hashCode() : 0);
    }

    public final String toString() {
        return "CardData(alaSrc=" + this.LIZ + ", display=" + this.LIZIZ + ", docId=" + this.LIZJ + ", feedback=" + this.LIZLLL + ", query=" + this.LJ + ", schema=" + this.LJFF + ", searchEnterFrom=" + this.LJI + ", disableOperation=" + this.LJII + ", commonRepeatAnswerSchema=" + this.LJIIIIZZ + ", deepModeRepeatAnswerSchema=" + this.LJIIIZ + ", selectWordsSchema=" + this.LJIIJ + ')';
    }

    public final String LIZ() {
        return this.LJIIIIZZ;
    }

    public final String LIZIZ() {
        return this.LJIIIZ;
    }

    public final List<String> LIZJ() {
        return this.LJII;
    }

    public final C963880b55 LIZLLL() {
        return this.LIZIZ;
    }

    public final C320270CaE LJ() {
        return this.LIZLLL;
    }

    public final String LJFF() {
        return this.LJI;
    }

    public final String LJI() {
        return this.LJIIJ;
    }

    public C1208130hR2() {
        this(null, null, null, null, null, null, null, null, null, null, null);
    }

    public C1208130hR2(String str, C963880b55 c963880b55, String str2, C320270CaE c320270CaE, String str3, String str4, String str5, List<String> list, String str6, String str7, String str8) {
        this.LIZ = str;
        this.LIZIZ = c963880b55;
        this.LIZJ = str2;
        this.LIZLLL = c320270CaE;
        this.LJ = str3;
        this.LJFF = str4;
        this.LJI = str5;
        this.LJII = list;
        this.LJIIIIZZ = str6;
        this.LJIIIZ = str7;
        this.LJIIJ = str8;
    }
}
