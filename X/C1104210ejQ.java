package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ejQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1104210ejQ {

    @SerializedName("report_interval")
    public final Long LIZ;

    @SerializedName("support_scene")
    public final List<String> LIZIZ;

    @SerializedName("evade_type")
    public final List<String> LIZJ;

    @SerializedName("task_id")
    public final String LIZLLL;

    @SerializedName("buoy_running_text")
    public final String LJ;

    @SerializedName("buoy_finish_text_login")
    public final String LJFF;

    @SerializedName("buoy_finish_text_unlogin")
    public final String LJI;

    @SerializedName("finish_schema")
    public final String LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1104210ejQ)) {
            return false;
        }
        C1104210ejQ c1104210ejQ = (C1104210ejQ) obj;
        return Intrinsics.areEqual(this.LIZ, c1104210ejQ.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1104210ejQ.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1104210ejQ.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1104210ejQ.LIZLLL) && Intrinsics.areEqual(this.LJ, c1104210ejQ.LJ) && Intrinsics.areEqual(this.LJFF, c1104210ejQ.LJFF) && Intrinsics.areEqual(this.LJI, c1104210ejQ.LJI) && Intrinsics.areEqual(this.LJII, c1104210ejQ.LJII);
    }

    public final int hashCode() {
        Long l = this.LIZ;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        List<String> list = this.LIZIZ;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        List<String> list2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (list2 == null ? 0 : list2.hashCode())) * 31;
        String str = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LJ;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJI;
        int iHashCode7 = (iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJII;
        return iHashCode7 + (str5 != null ? str5.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TimeConfig(reportInterval=");
        sb.append(this.LIZ);
        sb.append(", supportScene=");
        sb.append(this.LIZIZ);
        sb.append(", evadeType=");
        sb.append(this.LIZJ);
        sb.append(", taskId=");
        sb.append(this.LIZLLL);
        sb.append(", buoyRunningText=");
        sb.append(this.LJ);
        sb.append(", buoyFinishTextLogin=");
        sb.append(this.LJFF);
        sb.append(", buoyFinishTextUnLogin=");
        sb.append(this.LJI);
        sb.append(", finishSchema=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LJFF;
    }

    public final String LIZIZ() {
        return this.LJI;
    }

    public final String LIZJ() {
        return this.LJ;
    }

    public final List<String> LIZLLL() {
        return this.LIZJ;
    }

    public final String LJ() {
        return this.LJII;
    }

    public final Long LJFF() {
        return this.LIZ;
    }

    public final List<String> LJI() {
        return this.LIZIZ;
    }

    public final String LJII() {
        return this.LIZLLL;
    }

    public C1104210ejQ() {
        this(null, null, null, null, null, null, null, null);
    }

    public C1104210ejQ(Long l, List<String> list, List<String> list2, String str, String str2, String str3, String str4, String str5) {
        this.LIZ = l;
        this.LIZIZ = list;
        this.LIZJ = list2;
        this.LIZLLL = str;
        this.LJ = str2;
        this.LJFF = str3;
        this.LJI = str4;
        this.LJII = str5;
    }
}
