package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eAT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1082540eAT {

    @SerializedName("strategy_type")
    public final Integer LIZ;

    @SerializedName("desc")
    public final String LIZIZ;

    @SerializedName("inner_day_time")
    public final Integer LIZJ;

    @SerializedName("outer_day_time")
    public final Integer LIZLLL;

    @SerializedName("show_percent")
    public final Double LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1082540eAT)) {
            return false;
        }
        C1082540eAT c1082540eAT = (C1082540eAT) obj;
        return Intrinsics.areEqual(this.LIZ, c1082540eAT.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1082540eAT.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1082540eAT.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1082540eAT.LIZLLL) && Intrinsics.areEqual((Object) this.LJ, (Object) c1082540eAT.LJ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Integer num2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Double d = this.LJ;
        return iHashCode4 + (d != null ? d.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SocialBubbleModel(type=");
        sb.append(this.LIZ);
        sb.append(", desc=");
        sb.append(this.LIZIZ);
        sb.append(", innerDayTimes=");
        sb.append(this.LIZJ);
        sb.append(", outerDayTimes=");
        sb.append(this.LIZLLL);
        sb.append(", showPercent=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final Integer LIZIZ() {
        return this.LIZJ;
    }

    public final Integer LIZJ() {
        return this.LIZLLL;
    }

    public final Integer LIZLLL() {
        return this.LIZ;
    }

    public C1082540eAT() {
        this(1, "点击头像一键发送", null, null, Double.valueOf(0.5d));
    }

    public C1082540eAT(Integer num, String str, Integer num2, Integer num3, Double d) {
        this.LIZ = num;
        this.LIZIZ = str;
        this.LIZJ = num2;
        this.LIZLLL = num3;
        this.LJ = d;
    }
}
