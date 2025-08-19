package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.021M, reason: invalid class name */
/* loaded from: classes.dex */
public final class C021M {

    @SerializedName("task_key")
    public final String LIZ;

    @SerializedName("task_id")
    public final Integer LIZIZ;

    @SerializedName("reward_amount")
    public final Integer LIZJ;

    @SerializedName("total_count")
    public final Integer LIZLLL;

    @SerializedName("current_count")
    public final Integer LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C021M)) {
            return false;
        }
        C021M c021m = (C021M) obj;
        return Intrinsics.areEqual(this.LIZ, c021m.LIZ) && Intrinsics.areEqual(this.LIZIZ, c021m.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c021m.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c021m.LIZLLL) && Intrinsics.areEqual(this.LJ, c021m.LJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.LJ;
        return iHashCode4 + (num4 != null ? num4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SocialGoldTaskDoneResponse(taskKey=");
        sb.append(this.LIZ);
        sb.append(", taskId=");
        sb.append(this.LIZIZ);
        sb.append(", rewardAmount=");
        sb.append(this.LIZJ);
        sb.append(", totalCount=");
        sb.append(this.LIZLLL);
        sb.append(", currentCount=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LIZJ;
    }

    public C021M() {
        this(null, null, 0, 0, 0);
    }

    public C021M(String str, Integer num, Integer num2, Integer num3, Integer num4) {
        this.LIZ = str;
        this.LIZIZ = num;
        this.LIZJ = num2;
        this.LIZLLL = num3;
        this.LJ = num4;
    }
}
