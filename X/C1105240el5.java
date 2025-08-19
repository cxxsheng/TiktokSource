package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0el5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1105240el5 {

    @SerializedName("has_next")
    public final Boolean LIZ;

    @SerializedName("task_token")
    public final String LIZIZ;

    @SerializedName("activity_id")
    public final String LIZJ;

    @SerializedName("bubble")
    public final C1107550eoo LIZLLL;

    @SerializedName("show_paths")
    public final List<String> LJ;

    @SerializedName("main_page_schema")
    public final String LJFF;

    @SerializedName("task_progress")
    public final C433801fh LJI;
    public final String LJII;
    public final String LJIIIIZZ;
    public final String LJIIIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1105240el5)) {
            return false;
        }
        C1105240el5 c1105240el5 = (C1105240el5) obj;
        return Intrinsics.areEqual(this.LIZ, c1105240el5.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1105240el5.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1105240el5.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1105240el5.LIZLLL) && Intrinsics.areEqual(this.LJ, c1105240el5.LJ) && Intrinsics.areEqual(this.LJFF, c1105240el5.LJFF) && Intrinsics.areEqual(this.LJI, c1105240el5.LJI) && Intrinsics.areEqual(this.LJII, c1105240el5.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1105240el5.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c1105240el5.LJIIIZ);
    }

    public final int hashCode() {
        Boolean bool = this.LIZ;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        C1107550eoo c1107550eoo = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (c1107550eoo == null ? 0 : c1107550eoo.hashCode())) * 31;
        List<String> list = this.LJ;
        int iHashCode5 = (iHashCode4 + (list == null ? 0 : list.hashCode())) * 31;
        String str3 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        C433801fh c433801fh = this.LJI;
        int iHashCode7 = (iHashCode6 + (c433801fh == null ? 0 : c433801fh.hashCode())) * 31;
        String str4 = this.LJII;
        int iHashCode8 = (iHashCode7 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJIIIIZZ;
        int iHashCode9 = (iHashCode8 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.LJIIIZ;
        return iHashCode9 + (str6 != null ? str6.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CoinFollowTaskData(hasNext=");
        sb.append(this.LIZ);
        sb.append(", taskToken=");
        sb.append(this.LIZIZ);
        sb.append(", activityId=");
        sb.append(this.LIZJ);
        sb.append(", bubble=");
        sb.append(this.LIZLLL);
        sb.append(", paths=");
        sb.append(this.LJ);
        sb.append(", mainPageSchema=");
        sb.append(this.LJFF);
        sb.append(", taskProgress=");
        sb.append(this.LJI);
        sb.append(", feedFollowBtnReplacedText=");
        sb.append(this.LJII);
        sb.append(", feedDoubleFollowReplacedText=");
        sb.append(this.LJIIIIZZ);
        sb.append(", currentFollowString=");
        sb.append(this.LJIIIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZJ;
    }

    public final C1107550eoo LIZIZ() {
        return this.LIZLLL;
    }

    public final Boolean LIZJ() {
        return this.LIZ;
    }

    public final List<String> LIZLLL() {
        return this.LJ;
    }

    public final String LJ() {
        return this.LIZIZ;
    }

    public C1105240el5() {
        this(Boolean.FALSE, null, "f_plan_activity", null, null, null, null, "关注领金币", "回关领金币", "关注领金币");
    }

    public C1105240el5(Boolean bool, String str, String str2, C1107550eoo c1107550eoo, List<String> list, String str3, C433801fh c433801fh, String str4, String str5, String str6) {
        this.LIZ = bool;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = c1107550eoo;
        this.LJ = list;
        this.LJFF = str3;
        this.LJI = c433801fh;
        this.LJII = str4;
        this.LJIIIIZZ = str5;
        this.LJIIIZ = str6;
    }
}
