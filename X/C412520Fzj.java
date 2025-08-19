package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Fzj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C412520Fzj {

    @SerializedName("icon_style")
    public Integer LIZ;

    @SerializedName("weekly_limit")
    public Integer LIZIZ;

    @SerializedName("daily_limit")
    public Integer LIZJ;

    @SerializedName("exit_count_limit")
    public Integer LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C412520Fzj)) {
            return false;
        }
        C412520Fzj c412520Fzj = (C412520Fzj) obj;
        return Intrinsics.areEqual(this.LIZ, c412520Fzj.LIZ) && Intrinsics.areEqual(this.LIZIZ, c412520Fzj.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c412520Fzj.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c412520Fzj.LIZLLL);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.LIZLLL;
        return iHashCode3 + (num4 != null ? num4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FriendTabIconStruct(iconStyle=");
        sb.append(this.LIZ);
        sb.append(", weeklyLimit=");
        sb.append(this.LIZIZ);
        sb.append(", dailyLimit=");
        sb.append(this.LIZJ);
        sb.append(", exitCountLimit=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C412520Fzj() {
        this(null, null, null, null);
    }

    public C412520Fzj(Integer num, Integer num2, Integer num3, Integer num4) {
        this.LIZ = num;
        this.LIZIZ = num2;
        this.LIZJ = num3;
        this.LIZLLL = num4;
    }
}
