package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b0C, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C960850b0C {

    @SerializedName("reward_amount")
    public Integer LIZ;

    @SerializedName("reward_unit")
    public String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C960850b0C)) {
            return false;
        }
        C960850b0C c960850b0C = (C960850b0C) obj;
        return Intrinsics.areEqual(this.LIZ, c960850b0C.LIZ) && Intrinsics.areEqual(this.LIZIZ, c960850b0C.LIZIZ);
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

    public final Integer LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public C960850b0C() {
        this(null, null);
    }

    public C960850b0C(Integer num, String str) {
        this.LIZ = num;
        this.LIZIZ = str;
    }
}
