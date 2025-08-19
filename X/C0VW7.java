package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VW7, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VW7 {

    @SerializedName("frequency_update_cycle")
    public Integer LIZ;

    @SerializedName("flush_frequency_time")
    public int LIZIZ;

    @SerializedName("is_logout_reset_frequency")
    public Boolean LIZJ;

    @SerializedName("guide_indifferent_skip_strategy")
    public final C0VWA LIZLLL;

    @SerializedName("most_launch_time")
    public final C0VWB LJ;

    @SerializedName("avoid_scene_list")
    public final List<String> LJFF;

    @SerializedName("most_launch_time_list")
    public final List<C0VWB> LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0VW7)) {
            return false;
        }
        C0VW7 c0vw7 = (C0VW7) obj;
        return Intrinsics.areEqual(this.LIZ, c0vw7.LIZ) && this.LIZIZ == c0vw7.LIZIZ && Intrinsics.areEqual(this.LIZJ, c0vw7.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0vw7.LIZLLL) && Intrinsics.areEqual(this.LJ, c0vw7.LJ) && Intrinsics.areEqual(this.LJFF, c0vw7.LJFF) && Intrinsics.areEqual(this.LJI, c0vw7.LJI);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (((num == null ? 0 : num.hashCode()) * 31) + this.LIZIZ) * 31;
        Boolean bool = this.LIZJ;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        C0VWA c0vwa = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (c0vwa == null ? 0 : c0vwa.hashCode())) * 31;
        C0VWB c0vwb = this.LJ;
        int iHashCode4 = (iHashCode3 + (c0vwb == null ? 0 : c0vwb.hashCode())) * 31;
        List<String> list = this.LJFF;
        int iHashCode5 = (iHashCode4 + (list == null ? 0 : list.hashCode())) * 31;
        List<C0VWB> list2 = this.LJI;
        return iHashCode5 + (list2 != null ? list2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ExtraInfo(resetPeriodDays=");
        sb.append(this.LIZ);
        sb.append(", flushFreqHour=");
        sb.append(this.LIZIZ);
        sb.append(", shouldResetWhenLogout=");
        sb.append(this.LIZJ);
        sb.append(", skipRemitStrategy=");
        sb.append(this.LIZLLL);
        sb.append(", timeInterval=");
        sb.append(this.LJ);
        sb.append(", avoidSceneList=");
        sb.append(this.LJFF);
        sb.append(", timeIntervalList=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<String> LIZ() {
        return this.LJFF;
    }

    public final int LIZIZ() {
        return this.LIZIZ;
    }

    public final Integer LIZJ() {
        return this.LIZ;
    }

    public final Boolean LIZLLL() {
        return this.LIZJ;
    }

    public final C0VWA LJ() {
        return this.LIZLLL;
    }

    public final C0VWB LJFF() {
        return this.LJ;
    }

    public final List<C0VWB> LJI() {
        return this.LJI;
    }

    public C0VW7() {
        this(null, 0, null, null, null, null, null);
    }

    public final void LJII(Integer num) {
        this.LIZ = num;
    }

    public final void LJIIIIZZ(Boolean bool) {
        this.LIZJ = bool;
    }

    public C0VW7(Integer num, int i, Boolean bool, C0VWA c0vwa, C0VWB c0vwb, List<String> list, List<C0VWB> list2) {
        this.LIZ = num;
        this.LIZIZ = i;
        this.LIZJ = bool;
        this.LIZLLL = c0vwa;
        this.LJ = c0vwb;
        this.LJFF = list;
        this.LJI = list2;
    }
}
