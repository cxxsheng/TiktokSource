package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0f5G, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1117750f5G {

    @SerializedName("reward_type")
    public final Integer LIZ;

    @SerializedName("reward_amount")
    public final Integer LIZIZ;

    @SerializedName("reward_text")
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1117750f5G)) {
            return false;
        }
        C1117750f5G c1117750f5G = (C1117750f5G) obj;
        return Intrinsics.areEqual(this.LIZ, c1117750f5G.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1117750f5G.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1117750f5G.LIZJ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str = this.LIZJ;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Reward(rewardType=");
        sb.append(this.LIZ);
        sb.append(", rewardAmount=");
        sb.append(this.LIZIZ);
        sb.append(", rewardText=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZJ;
    }

    public final Integer LIZJ() {
        return this.LIZ;
    }

    public C1117750f5G() {
        this(null, null, null);
    }

    public C1117750f5G(Integer num, Integer num2, String str) {
        this.LIZ = num;
        this.LIZIZ = num2;
        this.LIZJ = str;
    }
}
