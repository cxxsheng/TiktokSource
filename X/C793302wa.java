package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02wa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C793302wa {

    @SerializedName("feed_mix_goods_card")
    public final Integer LIZ;

    @SerializedName("feed_mix_goods_card_crowd_no_purchase_limit")
    public final Integer LIZIZ;

    @SerializedName("idx_shop_moment_card_m_feed")
    public final Integer LIZJ;

    @SerializedName("pos_shop_moment_card_m_feed")
    public final Integer LIZLLL;

    @SerializedName("show_shop_moment_card_m_feed")
    public final Integer LJ;

    @SerializedName("item_pos_idx_shop_moment_card_m_feed")
    public final Integer LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C793302wa)) {
            return false;
        }
        C793302wa c793302wa = (C793302wa) obj;
        return Intrinsics.areEqual(this.LIZ, c793302wa.LIZ) && Intrinsics.areEqual(this.LIZIZ, c793302wa.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c793302wa.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c793302wa.LIZLLL) && Intrinsics.areEqual(this.LJ, c793302wa.LJ) && Intrinsics.areEqual(this.LJFF, c793302wa.LJFF);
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
        int iHashCode5 = (iHashCode4 + (num5 == null ? 0 : num5.hashCode())) * 31;
        Integer num6 = this.LJFF;
        return iHashCode5 + (num6 != null ? num6.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StoreFollowInsertConfig(goodsCard=");
        sb.append(this.LIZ);
        sb.append(", noPurchaseLimit=");
        sb.append(this.LIZIZ);
        sb.append(", idx=");
        sb.append(this.LIZJ);
        sb.append(", pos=");
        sb.append(this.LIZLLL);
        sb.append(", showShopMoment=");
        sb.append(this.LJ);
        sb.append(", itemIndex=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LIZ;
    }

    public final Integer LIZIZ() {
        return this.LJFF;
    }

    public C793302wa() {
        this(0, 1, 1, 0, 1, 0);
    }

    public C793302wa(Integer num, Integer num2, Integer num3, Integer num4, Integer num5, Integer num6) {
        this.LIZ = num;
        this.LIZIZ = num2;
        this.LIZJ = num3;
        this.LIZLLL = num4;
        this.LJ = num5;
        this.LJFF = num6;
    }
}
