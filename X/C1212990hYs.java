package X;

import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hYs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1212990hYs {

    @SerializedName("curr_search_id")
    public final String LIZ;

    @SerializedName("pitaya_trace_id")
    public final String LIZIZ;

    @SerializedName("query")
    public final String LIZJ;

    @SerializedName("enter_from")
    public final String LIZLLL;

    @SerializedName("trigger_source")
    public final String LJ;

    @SerializedName("search_time")
    public final Long LJFF;

    @SerializedName("pitaya_session_feature")
    public final JsonObject LJI;

    @SerializedName("action_name")
    public final String LJII;

    @SerializedName("search_result_list")
    public final List<C1212970hYq> LJIIIIZZ;

    @SerializedName("recent_impression_list")
    public final List<C1212970hYq> LJIIIZ;

    @SerializedName("candidate_doc_list")
    public final List<C1212970hYq> LJIIJ;

    @SerializedName("realtime_pull_doc_list")
    public final List<C1212970hYq> LJIIJJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1212990hYs)) {
            return false;
        }
        C1212990hYs c1212990hYs = (C1212990hYs) obj;
        return Intrinsics.areEqual(this.LIZ, c1212990hYs.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1212990hYs.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1212990hYs.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1212990hYs.LIZLLL) && Intrinsics.areEqual(this.LJ, c1212990hYs.LJ) && Intrinsics.areEqual(this.LJFF, c1212990hYs.LJFF) && Intrinsics.areEqual(this.LJI, c1212990hYs.LJI) && Intrinsics.areEqual(this.LJII, c1212990hYs.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1212990hYs.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c1212990hYs.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c1212990hYs.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c1212990hYs.LJIIJJI);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJ;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Long l = this.LJFF;
        int iHashCode6 = (iHashCode5 + (l == null ? 0 : l.hashCode())) * 31;
        JsonObject jsonObject = this.LJI;
        int iHashCode7 = (iHashCode6 + (jsonObject == null ? 0 : jsonObject.hashCode())) * 31;
        String str6 = this.LJII;
        int iHashCode8 = (iHashCode7 + (str6 == null ? 0 : str6.hashCode())) * 31;
        List<C1212970hYq> list = this.LJIIIIZZ;
        int iHashCode9 = (iHashCode8 + (list == null ? 0 : list.hashCode())) * 31;
        List<C1212970hYq> list2 = this.LJIIIZ;
        int iHashCode10 = (iHashCode9 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<C1212970hYq> list3 = this.LJIIJ;
        int iHashCode11 = (iHashCode10 + (list3 == null ? 0 : list3.hashCode())) * 31;
        List<C1212970hYq> list4 = this.LJIIJJI;
        return iHashCode11 + (list4 != null ? list4.hashCode() : 0);
    }

    public final String toString() {
        return "SearchReRankModel(currSearchId=" + this.LIZ + ", pitayaTraceId=" + this.LIZIZ + ", query=" + this.LIZJ + ", enterFrom=" + this.LIZLLL + ", triggerSource=" + this.LJ + ", searchTime=" + this.LJFF + ", pitayaSessionFeature=" + this.LJI + ", actionName=" + this.LJII + ", searchResultList=" + this.LJIIIIZZ + ", recentImpressionList=" + this.LJIIIZ + ", candidateDocList=" + this.LJIIJ + ", realtimePullDocList=" + this.LJIIJJI + ')';
    }

    public final List<C1212970hYq> LIZ() {
        return this.LJIIJ;
    }

    public C1212990hYs() {
        this("", "0", "", "", "", null, null, null, null, null, null, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1212990hYs(String str, String str2, String str3, String str4, String str5, Long l, JsonObject jsonObject, String str6, List<? extends C1212970hYq> list, List<? extends C1212970hYq> list2, List<? extends C1212970hYq> list3, List<? extends C1212970hYq> list4) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = str5;
        this.LJFF = l;
        this.LJI = jsonObject;
        this.LJII = str6;
        this.LJIIIIZZ = list;
        this.LJIIIZ = list2;
        this.LJIIJ = list3;
        this.LJIIJJI = list4;
    }
}
