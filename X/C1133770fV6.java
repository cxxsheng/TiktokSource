package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fV6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1133770fV6 {

    @SerializedName("loop_status")
    public final Integer LIZ;

    @SerializedName("pendant_jump_to_task_page")
    public final Integer LIZIZ;

    @SerializedName("lucky_bag_show_asset")
    public final Integer LIZJ;

    @SerializedName("lucky_bag_tips")
    public final String LIZLLL;

    @SerializedName("loop_tomorrow")
    public final Integer LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1133770fV6)) {
            return false;
        }
        C1133770fV6 c1133770fV6 = (C1133770fV6) obj;
        return Intrinsics.areEqual(this.LIZ, c1133770fV6.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1133770fV6.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1133770fV6.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1133770fV6.LIZLLL) && Intrinsics.areEqual(this.LJ, c1133770fV6.LJ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (num3 == null ? 0 : num3.hashCode())) * 31;
        String str = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        Integer num4 = this.LJ;
        return iHashCode4 + (num4 != null ? num4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DyliteUnloginTaskData(loopStatus=");
        sb.append(this.LIZ);
        sb.append(", pendantJumpToTaskPage=");
        sb.append(this.LIZIZ);
        sb.append(", luckyBagShowAsset=");
        sb.append(this.LIZJ);
        sb.append(", luckyBagTips=");
        sb.append(this.LIZLLL);
        sb.append(", loopTomorrow=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LIZ;
    }

    public final Integer LIZIZ() {
        return this.LJ;
    }

    public final Integer LIZJ() {
        return this.LIZJ;
    }

    public final String LIZLLL() {
        return this.LIZLLL;
    }

    public final Integer LJ() {
        return this.LIZIZ;
    }

    public C1133770fV6() {
        this(null, null, null, null, null);
    }

    public C1133770fV6(Integer num, Integer num2, Integer num3, String str, Integer num4) {
        this.LIZ = num;
        this.LIZIZ = num2;
        this.LIZJ = num3;
        this.LIZLLL = str;
        this.LJ = num4;
    }
}
