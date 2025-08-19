package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b0A, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C960830b0A {

    @SerializedName("reward_amount")
    public final Integer LIZ;

    @SerializedName("toast")
    public final String LIZIZ;

    @SerializedName("shark_toast")
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C960830b0A)) {
            return false;
        }
        C960830b0A c960830b0A = (C960830b0A) obj;
        return Intrinsics.areEqual(this.LIZ, c960830b0A.LIZ) && Intrinsics.areEqual(this.LIZIZ, c960830b0A.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c960830b0A.LIZJ);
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
        sb.append("RewardInfo(rewardNum=");
        sb.append(this.LIZ);
        sb.append(", rewardTips=");
        sb.append(this.LIZIZ);
        sb.append(", sharkToast=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final String LIZJ() {
        return this.LIZJ;
    }

    public C960830b0A() {
        this(null, null, null);
    }

    public C960830b0A(Integer num, String str, String str2) {
        this.LIZ = num;
        this.LIZIZ = str;
        this.LIZJ = str2;
    }
}
