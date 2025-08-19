package X;

import com.bytedance.android.gamecp.business.EvaluationVideoList;
import com.bytedance.android.gamecp.host_api.model.GameImageBundler;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11ta, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19687111ta {

    @SerializedName("download_status")
    public Long LIZ;

    @SerializedName("images")
    public List<C2555109t4> LIZIZ;

    @SerializedName("videos")
    public ArrayList<C2542909r6> LIZJ;

    @SerializedName("evaluation_video_list")
    public EvaluationVideoList LIZLLL;

    @SerializedName("game_award_list")
    public List<C2457109dG> LJ;

    @SerializedName("show_business_info")
    public Boolean LJFF;

    @SerializedName("game_images")
    public List<GameImageBundler> LJI;

    @SerializedName("compliance_elements_visible")
    public Boolean LJII;

    @SerializedName("online_time_visible")
    public Boolean LJIIIIZZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19687111ta)) {
            return false;
        }
        C19687111ta c19687111ta = (C19687111ta) obj;
        return Intrinsics.areEqual(this.LIZ, c19687111ta.LIZ) && Intrinsics.areEqual(this.LIZIZ, c19687111ta.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c19687111ta.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c19687111ta.LIZLLL) && Intrinsics.areEqual(this.LJ, c19687111ta.LJ) && Intrinsics.areEqual(this.LJFF, c19687111ta.LJFF) && Intrinsics.areEqual(this.LJI, c19687111ta.LJI) && Intrinsics.areEqual(this.LJII, c19687111ta.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c19687111ta.LJIIIIZZ);
    }

    public final int hashCode() {
        Long l = this.LIZ;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        List<C2555109t4> list = this.LIZIZ;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        ArrayList<C2542909r6> arrayList = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (arrayList == null ? 0 : arrayList.hashCode())) * 31;
        EvaluationVideoList evaluationVideoList = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (evaluationVideoList == null ? 0 : evaluationVideoList.hashCode())) * 31;
        List<C2457109dG> list2 = this.LJ;
        int iHashCode5 = (iHashCode4 + (list2 == null ? 0 : list2.hashCode())) * 31;
        Boolean bool = this.LJFF;
        int iHashCode6 = (iHashCode5 + (bool == null ? 0 : bool.hashCode())) * 31;
        List<GameImageBundler> list3 = this.LJI;
        int iHashCode7 = (iHashCode6 + (list3 == null ? 0 : list3.hashCode())) * 31;
        Boolean bool2 = this.LJII;
        int iHashCode8 = (iHashCode7 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.LJIIIIZZ;
        return iHashCode8 + (bool3 != null ? bool3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GameIntroData(downloadStatus=");
        sb.append(this.LIZ);
        sb.append(", images=");
        sb.append(this.LIZIZ);
        sb.append(", videoList=");
        sb.append(this.LIZJ);
        sb.append(", evaluationVideoList=");
        sb.append(this.LIZLLL);
        sb.append(", gameAwardList=");
        sb.append(this.LJ);
        sb.append(", showBusinessInfo=");
        sb.append(this.LJFF);
        sb.append(", gameImages=");
        sb.append(this.LJI);
        sb.append(", complianceElementsVisible=");
        sb.append(this.LJII);
        sb.append(", onlineTimeVisible=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Boolean LIZ() {
        return this.LJII;
    }

    public final Long LIZIZ() {
        return this.LIZ;
    }

    public final EvaluationVideoList LIZJ() {
        return this.LIZLLL;
    }

    public final List<C2457109dG> LIZLLL() {
        return this.LJ;
    }

    public final List<GameImageBundler> LJ() {
        return this.LJI;
    }

    public final List<C2555109t4> LJFF() {
        return this.LIZIZ;
    }

    public C19687111ta() {
        this(-1L, null, null, null, null, Boolean.FALSE, null, Boolean.FALSE, Boolean.FALSE);
    }

    public C19687111ta(Long l, List<C2555109t4> list, ArrayList<C2542909r6> arrayList, EvaluationVideoList evaluationVideoList, List<C2457109dG> list2, Boolean bool, List<GameImageBundler> list3, Boolean bool2, Boolean bool3) {
        this.LIZ = l;
        this.LIZIZ = list;
        this.LIZJ = arrayList;
        this.LIZLLL = evaluationVideoList;
        this.LJ = list2;
        this.LJFF = bool;
        this.LJI = list3;
        this.LJII = bool2;
        this.LJIIIIZZ = bool3;
    }
}
