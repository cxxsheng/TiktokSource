package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Fzm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C412550Fzm {

    @SerializedName("reward_num")
    public final Integer LIZ;

    @SerializedName("reward_type")
    public final String LIZIZ;

    @SerializedName("reward_tag")
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C412550Fzm)) {
            return false;
        }
        C412550Fzm c412550Fzm = (C412550Fzm) obj;
        return Intrinsics.areEqual(this.LIZ, c412550Fzm.LIZ) && Intrinsics.areEqual(this.LIZIZ, c412550Fzm.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c412550Fzm.LIZJ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RewardItem(rewardNum=");
        sb.append(this.LIZ);
        sb.append(", rewardType=");
        sb.append(this.LIZIZ);
        sb.append(", rewardTag=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZJ;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public C412550Fzm() {
        this(null, null, null);
    }

    public C412550Fzm(Integer num, String str, String str2) {
        this.LIZ = num;
        this.LIZIZ = str;
        this.LIZJ = str2;
    }
}
