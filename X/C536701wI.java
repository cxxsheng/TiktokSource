package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01wI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C536701wI {

    @SerializedName("task_key")
    public String LIZ;

    @SerializedName("reward_amount")
    public Integer LIZIZ;

    @SerializedName("more_reward_amount")
    public Integer LIZJ;

    @SerializedName("has_next")
    public boolean LIZLLL;

    @SerializedName("show_guide_extra")
    public C01M1 LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C536701wI)) {
            return false;
        }
        C536701wI c536701wI = (C536701wI) obj;
        return Intrinsics.areEqual(this.LIZ, c536701wI.LIZ) && Intrinsics.areEqual(this.LIZIZ, c536701wI.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c536701wI.LIZJ) && this.LIZLLL == c536701wI.LIZLLL && Intrinsics.areEqual(this.LJ, c536701wI.LJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.LIZJ;
        int iHashCode3 = (((iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31;
        C01M1 c01m1 = this.LJ;
        return iHashCode3 + (c01m1 != null ? c01m1.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FeedCommentTaskInfo(taskKey=");
        sb.append(this.LIZ);
        sb.append(", rewardAmount=");
        sb.append(this.LIZIZ);
        sb.append(", moreRewardAmount=");
        sb.append(this.LIZJ);
        sb.append(", hasNext=");
        sb.append(this.LIZLLL);
        sb.append(", commentGuideExtra=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C536701wI() {
        this(null, null, null, false, null);
    }

    public C536701wI(String str, Integer num, Integer num2, boolean z, C01M1 c01m1) {
        this.LIZ = str;
        this.LIZIZ = num;
        this.LIZJ = num2;
        this.LIZLLL = z;
        this.LJ = c01m1;
    }
}
