package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1GMh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2335201GMh {

    @SerializedName("left_or_right_margin")
    public Integer LIZ;

    @SerializedName("top_or_bottom_margin")
    public Integer LIZIZ;

    @SerializedName("icon_size")
    public Integer LIZJ;

    @SerializedName("text_size")
    public Integer LIZLLL;

    @SerializedName("text_weight")
    public Integer LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2335201GMh)) {
            return false;
        }
        C2335201GMh c2335201GMh = (C2335201GMh) obj;
        return Intrinsics.areEqual(this.LIZ, c2335201GMh.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2335201GMh.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2335201GMh.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c2335201GMh.LIZLLL) && Intrinsics.areEqual(this.LJ, c2335201GMh.LJ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Integer num5 = this.LJ;
        return iHashCode4 + (num5 != null ? num5.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ElementConfigModel(leftRightMargin=");
        sb.append(this.LIZ);
        sb.append(", topBottomMargin=");
        sb.append(this.LIZIZ);
        sb.append(", iconSize=");
        sb.append(this.LIZJ);
        sb.append(", textSize=");
        sb.append(this.LIZLLL);
        sb.append(", textWeight=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LIZJ;
    }

    public final Integer LIZIZ() {
        return this.LIZLLL;
    }

    public final Integer LIZJ() {
        return this.LIZIZ;
    }

    public C2335201GMh() {
        this(8, 6, 10, 10, 0);
    }

    public final void LIZLLL(Integer num) {
        this.LIZJ = num;
    }

    public final void LJ(Integer num) {
        this.LIZ = num;
    }

    public final void LJFF(Integer num) {
        this.LIZIZ = num;
    }

    public C2335201GMh(Integer num, Integer num2, Integer num3, Integer num4, Integer num5) {
        this.LIZ = num;
        this.LIZIZ = num2;
        this.LIZJ = num3;
        this.LIZLLL = num4;
        this.LJ = num5;
    }
}
