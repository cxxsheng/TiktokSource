package X;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hYr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1212980hYr {

    @SerializedName("curr_search_id")
    public String LIZ;

    @SerializedName("pitaya_trace_id")
    public String LIZIZ;

    @SerializedName("code")
    public Integer LIZJ;

    @SerializedName("timestamp")
    public String LIZLLL;

    @SerializedName("action_name")
    public String LJ;

    @SerializedName("trigger_source")
    public String LJFF;

    @SerializedName("first_candidate_doc")
    public C1212970hYq LJI;

    @SerializedName("last_candidate_doc")
    public C1212970hYq LJII;

    @SerializedName("rerank_result")
    public List<? extends C1212970hYq> LJIIIIZZ;

    @SerializedName("need_dynamic_request")
    public Boolean LJIIIZ;

    @SerializedName("extra_info")
    public String LJIIJ;

    @SerializedName("fake_rerank")
    public boolean LJIIJJI;

    @SerializedName("client_tags")
    public List<String> LJIIL;

    @SerializedName("debug_info")
    public String LJIILIIL;

    @SerializedName("need_upload_sbs_log")
    public boolean LJIILJJIL;

    @SerializedName("sbs_log_doc_cnt")
    public int LJIILL;

    @SerializedName("pre_rerank_result")
    public List<? extends C1212970hYq> LJIILLIIL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1212980hYr)) {
            return false;
        }
        C1212980hYr c1212980hYr = (C1212980hYr) obj;
        return Intrinsics.areEqual(this.LIZ, c1212980hYr.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1212980hYr.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1212980hYr.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1212980hYr.LIZLLL) && Intrinsics.areEqual(this.LJ, c1212980hYr.LJ) && Intrinsics.areEqual(this.LJFF, c1212980hYr.LJFF) && Intrinsics.areEqual(this.LJI, c1212980hYr.LJI) && Intrinsics.areEqual(this.LJII, c1212980hYr.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1212980hYr.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c1212980hYr.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c1212980hYr.LJIIJ) && this.LJIIJJI == c1212980hYr.LJIIJJI && Intrinsics.areEqual(this.LJIIL, c1212980hYr.LJIIL) && Intrinsics.areEqual(this.LJIILIIL, c1212980hYr.LJIILIIL) && this.LJIILJJIL == c1212980hYr.LJIILJJIL && this.LJIILL == c1212980hYr.LJIILL && Intrinsics.areEqual(this.LJIILLIIL, c1212980hYr.LJIILLIIL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        String str3 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJ;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        C1212970hYq c1212970hYq = this.LJI;
        int iHashCode7 = (iHashCode6 + (c1212970hYq == null ? 0 : c1212970hYq.hashCode())) * 31;
        C1212970hYq c1212970hYq2 = this.LJII;
        int iHashCode8 = (iHashCode7 + (c1212970hYq2 == null ? 0 : c1212970hYq2.hashCode())) * 31;
        List<? extends C1212970hYq> list = this.LJIIIIZZ;
        int iHashCode9 = (iHashCode8 + (list == null ? 0 : list.hashCode())) * 31;
        Boolean bool = this.LJIIIZ;
        int iHashCode10 = (iHashCode9 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str6 = this.LJIIJ;
        int iHashCode11 = (((iHashCode10 + (str6 == null ? 0 : str6.hashCode())) * 31) + (this.LJIIJJI ? 1231 : 1237)) * 31;
        List<String> list2 = this.LJIIL;
        int iHashCode12 = (iHashCode11 + (list2 == null ? 0 : list2.hashCode())) * 31;
        String str7 = this.LJIILIIL;
        int iHashCode13 = (((((iHashCode12 + (str7 == null ? 0 : str7.hashCode())) * 31) + (this.LJIILJJIL ? 1231 : 1237)) * 31) + this.LJIILL) * 31;
        List<? extends C1212970hYq> list3 = this.LJIILLIIL;
        return iHashCode13 + (list3 != null ? list3.hashCode() : 0);
    }

    public final String toString() {
        return "SearchRankOutputModel(currSearchId=" + this.LIZ + ", pitayaTraceId=" + this.LIZIZ + ", code=" + this.LIZJ + ", timestamp=" + this.LIZLLL + ", actionName=" + this.LJ + ", triggerSource=" + this.LJFF + ", firstCandidateDoc=" + this.LJI + ", lastCandidateDoc=" + this.LJII + ", reRankResult=" + this.LJIIIIZZ + ", needDynamicRequest=" + this.LJIIIZ + ", extraInfo=" + this.LJIIJ + ", fakeRerank=" + this.LJIIJJI + ", clientTags=" + this.LJIIL + ", debugInfo=" + this.LJIILIIL + ", needUploadSbsLog=" + this.LJIILJJIL + ", sbsLogDocCnt=" + this.LJIILL + ", preRerankResult=" + this.LJIILLIIL + ')';
    }

    public final String LIZ() {
        return this.LJ;
    }

    public final List<String> LIZIZ() {
        return this.LJIIL;
    }

    public final Integer LIZJ() {
        return this.LIZJ;
    }

    public final String LIZLLL() {
        return this.LIZ;
    }

    public final String LJ() {
        return this.LJIILIIL;
    }

    public final boolean LJFF() {
        return this.LJIIJJI;
    }

    public final C1212970hYq LJI() {
        return this.LJI;
    }

    public final C1212970hYq LJII() {
        return this.LJII;
    }

    public final boolean LJIIIIZZ() {
        return this.LJIILJJIL;
    }

    public final List<C1212970hYq> LJIIIZ() {
        return this.LJIILLIIL;
    }

    public final List<C1212970hYq> LJIIJ() {
        return this.LJIIIIZZ;
    }

    public final int LJIIJJI() {
        return this.LJIILL;
    }

    public C1212980hYr() {
        this(null, null, null, null, null, null, null, null, null, null, null, false, null, null, false, 20, null);
    }

    public C1212980hYr(String str, String str2, Integer num, String str3, String str4, String str5, C1212970hYq c1212970hYq, C1212970hYq c1212970hYq2, List<? extends C1212970hYq> list, Boolean bool, String str6, boolean z, List<String> list2, String str7, boolean z2, int i, List<? extends C1212970hYq> list3) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = num;
        this.LIZLLL = str3;
        this.LJ = str4;
        this.LJFF = str5;
        this.LJI = c1212970hYq;
        this.LJII = c1212970hYq2;
        this.LJIIIIZZ = list;
        this.LJIIIZ = bool;
        this.LJIIJ = str6;
        this.LJIIJJI = z;
        this.LJIIL = list2;
        this.LJIILIIL = str7;
        this.LJIILJJIL = z2;
        this.LJIILL = i;
        this.LJIILLIIL = list3;
    }
}
