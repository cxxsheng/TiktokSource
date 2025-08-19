package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Fzk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C412530Fzk {

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public String LIZ;

    @SerializedName("icon_style")
    public Integer LIZIZ;

    @SerializedName("show_seconds")
    public Integer LIZJ;

    @SerializedName("style")
    public Integer LIZLLL;

    @SerializedName("weekly_limit")
    public Integer LJ;

    @SerializedName("daily_limit")
    public Integer LJFF;

    @SerializedName("exit_count_limit")
    public Integer LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C412530Fzk)) {
            return false;
        }
        C412530Fzk c412530Fzk = (C412530Fzk) obj;
        return Intrinsics.areEqual(this.LIZ, c412530Fzk.LIZ) && Intrinsics.areEqual(this.LIZIZ, c412530Fzk.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c412530Fzk.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c412530Fzk.LIZLLL) && Intrinsics.areEqual(this.LJ, c412530Fzk.LJ) && Intrinsics.areEqual(this.LJFF, c412530Fzk.LJFF) && Intrinsics.areEqual(this.LJI, c412530Fzk.LJI);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.LJ;
        int iHashCode5 = (iHashCode4 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Integer num5 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (num5 == null ? 0 : num5.hashCode())) * 31;
        Integer num6 = this.LJI;
        return iHashCode6 + (num6 != null ? num6.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FriendTabBubbleStruct(content=");
        sb.append(this.LIZ);
        sb.append(", iconStyle=");
        sb.append(this.LIZIZ);
        sb.append(", showSeconds=");
        sb.append(this.LIZJ);
        sb.append(", style=");
        sb.append(this.LIZLLL);
        sb.append(", weeklyLimit=");
        sb.append(this.LJ);
        sb.append(", dailyLimit=");
        sb.append(this.LJFF);
        sb.append(", exitCountLimit=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C412530Fzk() {
        this(null, null, null, null, null, null, null);
    }

    public C412530Fzk(String str, Integer num, Integer num2, Integer num3, Integer num4, Integer num5, Integer num6) {
        this.LIZ = str;
        this.LIZIZ = num;
        this.LIZJ = num2;
        this.LIZLLL = num3;
        this.LJ = num4;
        this.LJFF = num5;
        this.LJI = num6;
    }
}
