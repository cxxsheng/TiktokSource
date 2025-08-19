package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Fzh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C412500Fzh {

    @SerializedName("complete_token")
    public final String LIZ;

    @SerializedName("task_limit")
    public final Integer LIZIZ;

    @SerializedName("reward_num")
    public final Integer LIZJ;

    @SerializedName("reward_type")
    public final Integer LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C412500Fzh)) {
            return false;
        }
        C412500Fzh c412500Fzh = (C412500Fzh) obj;
        return Intrinsics.areEqual(this.LIZ, c412500Fzh.LIZ) && Intrinsics.areEqual(this.LIZIZ, c412500Fzh.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c412500Fzh.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c412500Fzh.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.LIZLLL;
        return iHashCode3 + (num3 != null ? num3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TaskConfStruct(completeToken=");
        sb.append(this.LIZ);
        sb.append(", taskLimit=");
        sb.append(this.LIZIZ);
        sb.append(", rewardNum=");
        sb.append(this.LIZJ);
        sb.append(", rewardType=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C412500Fzh() {
        this(null, null, null, null);
    }

    public C412500Fzh(String str, Integer num, Integer num2, Integer num3) {
        this.LIZ = str;
        this.LIZIZ = num;
        this.LIZJ = num2;
        this.LIZLLL = num3;
    }
}
