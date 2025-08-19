package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0f5j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1118040f5j {

    @SerializedName("reward_type")
    public final Integer LIZ;

    @SerializedName("reward_amount")
    public final Integer LIZIZ;

    @SerializedName("reward_desc")
    public final String LIZJ;

    @SerializedName("reward_text")
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1118040f5j)) {
            return false;
        }
        C1118040f5j c1118040f5j = (C1118040f5j) obj;
        return Intrinsics.areEqual(this.LIZ, c1118040f5j.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1118040f5j.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1118040f5j.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1118040f5j.LIZLLL);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZLLL;
        return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Reward(rewardType=");
        sb.append(this.LIZ);
        sb.append(", rewardAmount=");
        sb.append(this.LIZIZ);
        sb.append(", rewardDesc=");
        sb.append(this.LIZJ);
        sb.append(", rewardText=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZJ;
    }

    public final String LIZIZ() {
        return this.LIZLLL;
    }

    public final Integer LIZJ() {
        return this.LIZ;
    }

    public C1118040f5j() {
        this(0, 0, null, null);
    }

    public C1118040f5j(Integer num, Integer num2, String str, String str2) {
        this.LIZ = num;
        this.LIZIZ = num2;
        this.LIZJ = str;
        this.LIZLLL = str2;
    }
}
