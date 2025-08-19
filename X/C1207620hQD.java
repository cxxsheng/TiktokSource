package X;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hQD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1207620hQD {

    @SerializedName("aladdin_rank")
    public Integer LIZ;

    @SerializedName("conversation_id")
    public String LIZIZ;

    @SerializedName("conversation_rank")
    public Integer LIZJ;

    @SerializedName("key")
    public String LIZLLL;

    @SerializedName("key_word")
    public String LJ;

    @SerializedName("log_data")
    public List<C1207760hQR> LJFF;

    @SerializedName("next_key")
    public String LJI;

    @SerializedName("pre_search_id")
    public String LJII;

    @SerializedName("search_id")
    public String LJIIIIZZ;

    @SerializedName("search_result_id")
    public String LJIIIZ;

    @SerializedName("disable_typewriter_effect")
    public Boolean LJIIJ;

    @SerializedName("model_config")
    public C1207610hQC LJIIJJI;

    @SerializedName("is_douyin_search_video_jump")
    public Boolean LJIIL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1207620hQD)) {
            return false;
        }
        C1207620hQD c1207620hQD = (C1207620hQD) obj;
        return Intrinsics.areEqual(this.LIZ, c1207620hQD.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1207620hQD.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1207620hQD.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1207620hQD.LIZLLL) && Intrinsics.areEqual(this.LJ, c1207620hQD.LJ) && Intrinsics.areEqual(this.LJFF, c1207620hQD.LJFF) && Intrinsics.areEqual(this.LJI, c1207620hQD.LJI) && Intrinsics.areEqual(this.LJII, c1207620hQD.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1207620hQD.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c1207620hQD.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c1207620hQD.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c1207620hQD.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c1207620hQD.LJIIL);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Integer num2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str2 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJ;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        List<C1207760hQR> list = this.LJFF;
        int iHashCode6 = (iHashCode5 + (list == null ? 0 : list.hashCode())) * 31;
        String str4 = this.LJI;
        int iHashCode7 = (iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJII;
        int iHashCode8 = (iHashCode7 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.LJIIIIZZ;
        int iHashCode9 = (iHashCode8 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.LJIIIZ;
        int iHashCode10 = (iHashCode9 + (str7 == null ? 0 : str7.hashCode())) * 31;
        Boolean bool = this.LJIIJ;
        int iHashCode11 = (iHashCode10 + (bool == null ? 0 : bool.hashCode())) * 31;
        C1207610hQC c1207610hQC = this.LJIIJJI;
        int iHashCode12 = (iHashCode11 + (c1207610hQC == null ? 0 : c1207610hQC.hashCode())) * 31;
        Boolean bool2 = this.LJIIL;
        return iHashCode12 + (bool2 != null ? bool2.hashCode() : 0);
    }

    public final String toString() {
        return "Data(aladdinRank=" + this.LIZ + ", conversationId=" + this.LIZIZ + ", conversationRank=" + this.LIZJ + ", key=" + this.LIZLLL + ", keyWord=" + this.LJ + ", logData=" + this.LJFF + ", nextKey=" + this.LJI + ", preSearchId=" + this.LJII + ", searchId=" + this.LJIIIIZZ + ", searchResultId=" + this.LJIIIZ + ", disableTypewriter=" + this.LJIIJ + ", modelConfig=" + this.LJIIJJI + ", isDouyinSearchVideoJump=" + this.LJIIL + ')';
    }

    public final Integer LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final Boolean LIZJ() {
        return this.LJIIJ;
    }

    public final String LIZLLL() {
        return this.LJ;
    }

    public final List<C1207760hQR> LJ() {
        return this.LJFF;
    }

    public final C1207610hQC LJFF() {
        return this.LJIIJJI;
    }

    public final String LJI() {
        return this.LJIIIIZZ;
    }

    public final String LJII() {
        return this.LJIIIZ;
    }

    public final Boolean LJIIIIZZ() {
        return this.LJIIL;
    }

    public C1207620hQD() {
        this(null, null, null, null, null, null, null, null, null, null, Boolean.FALSE, null, null);
    }

    public C1207620hQD(Integer num, String str, Integer num2, String str2, String str3, List<C1207760hQR> list, String str4, String str5, String str6, String str7, Boolean bool, C1207610hQC c1207610hQC, Boolean bool2) {
        this.LIZ = num;
        this.LIZIZ = str;
        this.LIZJ = num2;
        this.LIZLLL = str2;
        this.LJ = str3;
        this.LJFF = list;
        this.LJI = str4;
        this.LJII = str5;
        this.LJIIIIZZ = str6;
        this.LJIIIZ = str7;
        this.LJIIJ = bool;
        this.LJIIJJI = c1207610hQC;
        this.LJIIL = bool2;
    }
}
