package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CYd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C319640CYd {

    @SerializedName("full_enhance")
    public final Boolean LIZ;

    @SerializedName("enhance_reward_amount")
    public final Integer LIZIZ;

    @SerializedName("enhance_reward_type")
    public final Integer LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C319640CYd)) {
            return false;
        }
        C319640CYd c319640CYd = (C319640CYd) obj;
        return Intrinsics.areEqual(this.LIZ, c319640CYd.LIZ) && Intrinsics.areEqual(this.LIZIZ, c319640CYd.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c319640CYd.LIZJ);
    }

    public final int hashCode() {
        Boolean bool = this.LIZ;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Integer num = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.LIZJ;
        return iHashCode2 + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FullEnhanceConfig(fullEnhance=");
        sb.append(this.LIZ);
        sb.append(", enhanceRewardAmount=");
        sb.append(this.LIZIZ);
        sb.append(", enhanceRewardType=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LIZIZ;
    }

    public final Boolean LIZIZ() {
        return this.LIZ;
    }

    public C319640CYd() {
        this(null, null, null);
    }

    public C319640CYd(Boolean bool, Integer num, Integer num2) {
        this.LIZ = bool;
        this.LIZIZ = num;
        this.LIZJ = num2;
    }
}
