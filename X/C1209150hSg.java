package X;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hSg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1209150hSg {

    @SerializedName("debug_info")
    public String LIZ;

    @SerializedName("generation_spans")
    public List<C1209370hT2> LIZIZ;

    @SerializedName("patch_spans")
    public List<C1209430hT8> LIZJ;

    @SerializedName("generation_refs")
    public List<C1209370hT2> LIZLLL;

    @SerializedName("rich_medias")
    public List<C1209390hT4> LJ;

    @SerializedName("has_evaluation_card")
    public Boolean LJFF;

    @SerializedName("hide_action_bar")
    public Integer LJI;

    @SerializedName("hide_analysis_bar")
    public Integer LJII;

    @SerializedName("hit_cache")
    public Boolean LJIIIIZZ;

    @SerializedName("hit_security_check")
    public Boolean LJIIIZ;

    @SerializedName("is_end")
    public Boolean LJIIJ;

    @SerializedName("key")
    public String LJIIJJI;

    @SerializedName("next_key")
    public String LJIIL;

    @SerializedName("res_type")
    public Integer LJIILIIL;

    @SerializedName("ret_message")
    public String LJIILJJIL;

    @SerializedName("search_id")
    public String LJIILL;

    @SerializedName("security_message")
    public String LJIILLIIL;

    @SerializedName("trace_info")
    public C0LUS LJIIZILJ;

    @SerializedName("copilot_info")
    public C1209140hSf LJIJ;

    @SerializedName("revoke_action")
    public Boolean LJIJI;

    @SerializedName("use_copilot_type")
    public String LJIJJ;

    @SerializedName("recommend_subject_id")
    public String LJIJJLI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1209150hSg)) {
            return false;
        }
        C1209150hSg c1209150hSg = (C1209150hSg) obj;
        return Intrinsics.areEqual(this.LIZ, c1209150hSg.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1209150hSg.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1209150hSg.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1209150hSg.LIZLLL) && Intrinsics.areEqual(this.LJ, c1209150hSg.LJ) && Intrinsics.areEqual(this.LJFF, c1209150hSg.LJFF) && Intrinsics.areEqual(this.LJI, c1209150hSg.LJI) && Intrinsics.areEqual(this.LJII, c1209150hSg.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1209150hSg.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c1209150hSg.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c1209150hSg.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c1209150hSg.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c1209150hSg.LJIIL) && Intrinsics.areEqual(this.LJIILIIL, c1209150hSg.LJIILIIL) && Intrinsics.areEqual(this.LJIILJJIL, c1209150hSg.LJIILJJIL) && Intrinsics.areEqual(this.LJIILL, c1209150hSg.LJIILL) && Intrinsics.areEqual(this.LJIILLIIL, c1209150hSg.LJIILLIIL) && Intrinsics.areEqual(this.LJIIZILJ, c1209150hSg.LJIIZILJ) && Intrinsics.areEqual(this.LJIJ, c1209150hSg.LJIJ) && Intrinsics.areEqual(this.LJIJI, c1209150hSg.LJIJI) && Intrinsics.areEqual(this.LJIJJ, c1209150hSg.LJIJJ) && Intrinsics.areEqual(this.LJIJJLI, c1209150hSg.LJIJJLI);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<C1209370hT2> list = this.LIZIZ;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        List<C1209430hT8> list2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<C1209370hT2> list3 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (list3 == null ? 0 : list3.hashCode())) * 31;
        List<C1209390hT4> list4 = this.LJ;
        int iHashCode5 = (iHashCode4 + (list4 == null ? 0 : list4.hashCode())) * 31;
        Boolean bool = this.LJFF;
        int iHashCode6 = (iHashCode5 + (bool == null ? 0 : bool.hashCode())) * 31;
        Integer num = this.LJI;
        int iHashCode7 = (iHashCode6 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.LJII;
        int iHashCode8 = (iHashCode7 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Boolean bool2 = this.LJIIIIZZ;
        int iHashCode9 = (iHashCode8 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.LJIIIZ;
        int iHashCode10 = (iHashCode9 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        Boolean bool4 = this.LJIIJ;
        int iHashCode11 = (iHashCode10 + (bool4 == null ? 0 : bool4.hashCode())) * 31;
        String str2 = this.LJIIJJI;
        int iHashCode12 = (iHashCode11 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJIIL;
        int iHashCode13 = (iHashCode12 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num3 = this.LJIILIIL;
        int iHashCode14 = (iHashCode13 + (num3 == null ? 0 : num3.hashCode())) * 31;
        String str4 = this.LJIILJJIL;
        int iHashCode15 = (iHashCode14 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJIILL;
        int iHashCode16 = (iHashCode15 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.LJIILLIIL;
        int iHashCode17 = (iHashCode16 + (str6 == null ? 0 : str6.hashCode())) * 31;
        C0LUS c0lus = this.LJIIZILJ;
        int iHashCode18 = (iHashCode17 + (c0lus == null ? 0 : c0lus.hashCode())) * 31;
        C1209140hSf c1209140hSf = this.LJIJ;
        int iHashCode19 = (iHashCode18 + (c1209140hSf == null ? 0 : c1209140hSf.hashCode())) * 31;
        Boolean bool5 = this.LJIJI;
        int iHashCode20 = (iHashCode19 + (bool5 == null ? 0 : bool5.hashCode())) * 31;
        String str7 = this.LJIJJ;
        int iHashCode21 = (iHashCode20 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.LJIJJLI;
        return iHashCode21 + (str8 != null ? str8.hashCode() : 0);
    }

    public final String toString() {
        return "Display(debugInfo=" + this.LIZ + ", generationSpans=" + this.LIZIZ + ", patchSpans=" + this.LIZJ + ", generationRefs=" + this.LIZLLL + ", richMedias=" + this.LJ + ", hasEvaluationCard=" + this.LJFF + ", hideActionBar=" + this.LJI + ", hideAnalysisBar=" + this.LJII + ", hitCache=" + this.LJIIIIZZ + ", hitSecurityCheck=" + this.LJIIIZ + ", isEnd=" + this.LJIIJ + ", key=" + this.LJIIJJI + ", nextKey=" + this.LJIIL + ", resType=" + this.LJIILIIL + ", retMessage=" + this.LJIILJJIL + ", searchId=" + this.LJIILL + ", securityMessage=" + this.LJIILLIIL + ", traceInfo=" + this.LJIIZILJ + ", copilotInfo=" + this.LJIJ + ", revokeAction=" + this.LJIJI + ", useCopilotType=" + this.LJIJJ + ", recommendSubjectId=" + this.LJIJJLI + ')';
    }

    public final C1209140hSf LIZ() {
        return this.LJIJ;
    }

    public final List<C1209370hT2> LIZIZ() {
        return this.LIZIZ;
    }

    public final Boolean LIZJ() {
        return this.LJFF;
    }

    public final Boolean LIZLLL() {
        return this.LJIIIIZZ;
    }

    public final List<C1209430hT8> LJ() {
        return this.LIZJ;
    }

    public final String LJFF() {
        return this.LJIJJLI;
    }

    public final Boolean LJI() {
        return this.LJIJI;
    }

    public final List<C1209390hT4> LJII() {
        return this.LJ;
    }

    public final C0LUS LJIIIIZZ() {
        return this.LJIIZILJ;
    }

    public final String LJIIIZ() {
        return this.LJIJJ;
    }

    public final Boolean LJIIJ() {
        return this.LJIIJ;
    }

    public C1209150hSg() {
        this(null, null, null, null, null, Boolean.FALSE, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null);
    }

    public C1209150hSg(String str, List<C1209370hT2> list, List<C1209430hT8> list2, List<C1209370hT2> list3, List<C1209390hT4> list4, Boolean bool, Integer num, Integer num2, Boolean bool2, Boolean bool3, Boolean bool4, String str2, String str3, Integer num3, String str4, String str5, String str6, C0LUS c0lus, C1209140hSf c1209140hSf, Boolean bool5, String str7, String str8) {
        this.LIZ = str;
        this.LIZIZ = list;
        this.LIZJ = list2;
        this.LIZLLL = list3;
        this.LJ = list4;
        this.LJFF = bool;
        this.LJI = num;
        this.LJII = num2;
        this.LJIIIIZZ = bool2;
        this.LJIIIZ = bool3;
        this.LJIIJ = bool4;
        this.LJIIJJI = str2;
        this.LJIIL = str3;
        this.LJIILIIL = num3;
        this.LJIILJJIL = str4;
        this.LJIILL = str5;
        this.LJIILLIIL = str6;
        this.LJIIZILJ = c0lus;
        this.LJIJ = c1209140hSf;
        this.LJIJI = bool5;
        this.LJIJJ = str7;
        this.LJIJJLI = str8;
    }
}
