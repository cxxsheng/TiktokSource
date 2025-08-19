package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b0B, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C960840b0B {

    @SerializedName("reward_amount")
    public Integer LIZ;

    @SerializedName("reward_unit")
    public String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C960840b0B)) {
            return false;
        }
        C960840b0B c960840b0B = (C960840b0B) obj;
        return Intrinsics.areEqual(this.LIZ, c960840b0B.LIZ) && Intrinsics.areEqual(this.LIZIZ, c960840b0B.LIZIZ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.LIZIZ;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GrowthTaskRewardConfig(rewardAmount=");
        sb.append(this.LIZ);
        sb.append(", rewardUnit=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C960840b0B() {
        this(null, null);
    }

    public C960840b0B(Integer num, String str) {
        this.LIZ = num;
        this.LIZIZ = str;
    }
}
