package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eml, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1106280eml {

    @SerializedName("task_key")
    public String LIZ;

    @SerializedName("reward_amount")
    public Integer LIZIZ;

    @SerializedName("has_next")
    public Boolean LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1106280eml)) {
            return false;
        }
        C1106280eml c1106280eml = (C1106280eml) obj;
        return Intrinsics.areEqual(this.LIZ, c1106280eml.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1106280eml.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1106280eml.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Boolean bool = this.LIZJ;
        return iHashCode2 + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FeedFollowTask(taskKey=");
        sb.append(this.LIZ);
        sb.append(", rewardAmount=");
        sb.append(this.LIZIZ);
        sb.append(", canShow=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1106280eml() {
        this(null, null, null);
    }

    public C1106280eml(String str, Integer num, Boolean bool) {
        this.LIZ = str;
        this.LIZIZ = num;
        this.LIZJ = bool;
    }
}
