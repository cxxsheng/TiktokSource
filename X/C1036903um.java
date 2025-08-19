package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03um, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C1036903um {

    @SerializedName("reward_amount")
    public final Integer LIZ;

    @SerializedName("reward_type")
    public final Integer LIZIZ;

    @SerializedName("schema")
    public final String LIZJ;

    @SerializedName("prompts")
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1036903um)) {
            return false;
        }
        C1036903um c1036903um = (C1036903um) obj;
        return Intrinsics.areEqual(this.LIZ, c1036903um.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1036903um.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1036903um.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1036903um.LIZLLL);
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
        sb.append("GuideTaskData(rewardAmount=");
        sb.append(this.LIZ);
        sb.append(", rewardType=");
        sb.append(this.LIZIZ);
        sb.append(", schema=");
        sb.append(this.LIZJ);
        sb.append(", prompts=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZLLL;
    }

    public final String LIZIZ() {
        return this.LIZJ;
    }

    public C1036903um() {
        this(null, 0, null, null);
    }

    public C1036903um(Integer num, Integer num2, String str, String str2) {
        this.LIZ = num;
        this.LIZIZ = num2;
        this.LIZJ = str;
        this.LIZLLL = str2;
    }
}
