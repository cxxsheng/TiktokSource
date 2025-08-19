package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ekv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1105140ekv {

    @SerializedName("ID")
    public final String LIZ;

    @SerializedName("RewardAmount")
    public final Integer LIZIZ;

    @SerializedName("RewardType")
    public final Integer LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1105140ekv)) {
            return false;
        }
        C1105140ekv c1105140ekv = (C1105140ekv) obj;
        return Intrinsics.areEqual(this.LIZ, c1105140ekv.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1105140ekv.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1105140ekv.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.LIZJ;
        return iHashCode2 + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Reward(ID=");
        sb.append(this.LIZ);
        sb.append(", RewardAmount=");
        sb.append(this.LIZIZ);
        sb.append(", RewardType=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LIZIZ;
    }

    public final Integer LIZIZ() {
        return this.LIZJ;
    }

    public C1105140ekv() {
        this(null, null, null);
    }

    public C1105140ekv(String str, Integer num, Integer num2) {
        this.LIZ = str;
        this.LIZIZ = num;
        this.LIZJ = num2;
    }
}
