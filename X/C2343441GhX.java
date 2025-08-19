package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1GhX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2343441GhX {

    @SerializedName("card_url")
    public final String LIZ;

    @SerializedName("card_style")
    public final Integer LIZIZ;

    @SerializedName("show_duration")
    public final Integer LIZJ;

    @SerializedName("show_seconds")
    public final Long LIZLLL;

    @SerializedName("need_show")
    public final Boolean LJ;

    @SerializedName("delay_fade_time")
    public final Integer LJFF;

    @SerializedName("update_only_sticker")
    public final Integer LJI;

    @SerializedName("live_sticker_style")
    public final Integer LJII;

    @SerializedName("is_sticker_product")
    public final Integer LJIIIIZZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2343441GhX)) {
            return false;
        }
        C2343441GhX c2343441GhX = (C2343441GhX) obj;
        return Intrinsics.areEqual(this.LIZ, c2343441GhX.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2343441GhX.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2343441GhX.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c2343441GhX.LIZLLL) && Intrinsics.areEqual(this.LJ, c2343441GhX.LJ) && Intrinsics.areEqual(this.LJFF, c2343441GhX.LJFF) && Intrinsics.areEqual(this.LJI, c2343441GhX.LJI) && Intrinsics.areEqual(this.LJII, c2343441GhX.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c2343441GhX.LJIIIIZZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Long l = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (l == null ? 0 : l.hashCode())) * 31;
        Boolean bool = this.LJ;
        int iHashCode5 = (iHashCode4 + (bool == null ? 0 : bool.hashCode())) * 31;
        Integer num3 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.LJI;
        int iHashCode7 = (iHashCode6 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Integer num5 = this.LJII;
        int iHashCode8 = (iHashCode7 + (num5 == null ? 0 : num5.hashCode())) * 31;
        Integer num6 = this.LJIIIIZZ;
        return iHashCode8 + (num6 != null ? num6.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GroupPurchaseControlData(cardUrl=");
        sb.append(this.LIZ);
        sb.append(", cardStyle=");
        sb.append(this.LIZIZ);
        sb.append(", showDuration=");
        sb.append(this.LIZJ);
        sb.append(", showSeconds=");
        sb.append(this.LIZLLL);
        sb.append(", needShow=");
        sb.append(this.LJ);
        sb.append(", delayFadeTime=");
        sb.append(this.LJFF);
        sb.append(", onlyUpdateSticker=");
        sb.append(this.LJI);
        sb.append(", liveStickerStyle=");
        sb.append(this.LJII);
        sb.append(", isAttrProduct=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LJFF;
    }

    public final Boolean LIZIZ() {
        return this.LJ;
    }

    public final Integer LIZJ() {
        return this.LJI;
    }

    public final Integer LIZLLL() {
        return this.LIZJ;
    }

    public final Integer LJ() {
        return this.LJIIIIZZ;
    }

    public C2343441GhX() {
        this(null, null, null, null, Boolean.FALSE, null, null, null, null);
    }

    public C2343441GhX(String str, Integer num, Integer num2, Long l, Boolean bool, Integer num3, Integer num4, Integer num5, Integer num6) {
        this.LIZ = str;
        this.LIZIZ = num;
        this.LIZJ = num2;
        this.LIZLLL = l;
        this.LJ = bool;
        this.LJFF = num3;
        this.LJI = num4;
        this.LJII = num5;
        this.LJIIIIZZ = num6;
    }
}
