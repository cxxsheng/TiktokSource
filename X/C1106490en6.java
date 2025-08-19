package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0en6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1106490en6 {

    @SerializedName("task_list")
    public final List<Integer> LIZ;

    @SerializedName("stage")
    public Integer LIZIZ;

    @SerializedName("polling")
    public final C319080CVz LIZJ;

    @SerializedName("finish_toast")
    public final C1106500en7 LIZLLL;

    @SerializedName("start_extend")
    public final C1108330eq4 LJ;

    @SerializedName("finish_extend")
    public final C1108330eq4 LJFF;

    @SerializedName("capsule")
    public final C1108320eq3 LJI;

    @SerializedName("mob_extra")
    public final Map<String, String> LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1106490en6)) {
            return false;
        }
        C1106490en6 c1106490en6 = (C1106490en6) obj;
        return Intrinsics.areEqual(this.LIZ, c1106490en6.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1106490en6.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1106490en6.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1106490en6.LIZLLL) && Intrinsics.areEqual(this.LJ, c1106490en6.LJ) && Intrinsics.areEqual(this.LJFF, c1106490en6.LJFF) && Intrinsics.areEqual(this.LJI, c1106490en6.LJI) && Intrinsics.areEqual(this.LJII, c1106490en6.LJII);
    }

    public final int hashCode() {
        List<Integer> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        Integer num = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        C319080CVz c319080CVz = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (c319080CVz == null ? 0 : c319080CVz.hashCode())) * 31;
        C1106500en7 c1106500en7 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (c1106500en7 == null ? 0 : c1106500en7.hashCode())) * 31;
        C1108330eq4 c1108330eq4 = this.LJ;
        int iHashCode5 = (iHashCode4 + (c1108330eq4 == null ? 0 : c1108330eq4.hashCode())) * 31;
        C1108330eq4 c1108330eq42 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (c1108330eq42 == null ? 0 : c1108330eq42.hashCode())) * 31;
        C1108320eq3 c1108320eq3 = this.LJI;
        int iHashCode7 = (iHashCode6 + (c1108320eq3 == null ? 0 : c1108320eq3.hashCode())) * 31;
        Map<String, String> map = this.LJII;
        return iHashCode7 + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DyliteVideoTaskData(taskList=");
        sb.append(this.LIZ);
        sb.append(", stage=");
        sb.append(this.LIZIZ);
        sb.append(", polling=");
        sb.append(this.LIZJ);
        sb.append(", finishToast=");
        sb.append(this.LIZLLL);
        sb.append(", startExtend=");
        sb.append(this.LJ);
        sb.append(", finishExtend=");
        sb.append(this.LJFF);
        sb.append(", capsule=");
        sb.append(this.LJI);
        sb.append(", mobExtra=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C1108320eq3 LIZ() {
        return this.LJI;
    }

    public final C1108330eq4 LIZIZ() {
        return this.LJFF;
    }

    public final C1106500en7 LIZJ() {
        return this.LIZLLL;
    }

    public final Map<String, String> LIZLLL() {
        return this.LJII;
    }

    public final C319080CVz LJ() {
        return this.LIZJ;
    }

    public final Integer LJFF() {
        return this.LIZIZ;
    }

    public final C1108330eq4 LJI() {
        return this.LJ;
    }

    public final List<Integer> LJII() {
        return this.LIZ;
    }

    public C1106490en6() {
        this(null, null, null, null, null, null, null, null);
    }

    public final void LJIIIIZZ(Integer num) {
        this.LIZIZ = num;
    }

    public C1106490en6(List<Integer> list, Integer num, C319080CVz c319080CVz, C1106500en7 c1106500en7, C1108330eq4 c1108330eq4, C1108330eq4 c1108330eq42, C1108320eq3 c1108320eq3, Map<String, String> map) {
        this.LIZ = list;
        this.LIZIZ = num;
        this.LIZJ = c319080CVz;
        this.LIZLLL = c1106500en7;
        this.LJ = c1108330eq4;
        this.LJFF = c1108330eq42;
        this.LJI = c1108320eq3;
        this.LJII = map;
    }
}
