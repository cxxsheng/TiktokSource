package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.poi.model.PoiFeedDouInnerCardConf;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b89, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C965780b89 {

    @SerializedName("dou_discount_res")
    public final C964880b6h LIZ;

    @SerializedName("poi_rank_res")
    public final C964880b6h LIZIZ;

    @SerializedName("ui_conf")
    public final String LIZJ;

    @SerializedName("feed_popup")
    public final Boolean LIZLLL;

    @SerializedName("status_code")
    public final Integer LJ;

    @SerializedName("status_msg")
    public final String LJFF;

    @SerializedName("dou_discount_poi_card_conf")
    public final PoiFeedDouInnerCardConf LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C965780b89)) {
            return false;
        }
        C965780b89 c965780b89 = (C965780b89) obj;
        return Intrinsics.areEqual(this.LIZ, c965780b89.LIZ) && Intrinsics.areEqual(this.LIZIZ, c965780b89.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c965780b89.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c965780b89.LIZLLL) && Intrinsics.areEqual(this.LJ, c965780b89.LJ) && Intrinsics.areEqual(this.LJFF, c965780b89.LJFF) && Intrinsics.areEqual(this.LJI, c965780b89.LJI);
    }

    public final int hashCode() {
        C964880b6h c964880b6h = this.LIZ;
        int iHashCode = (c964880b6h == null ? 0 : c964880b6h.hashCode()) * 31;
        C964880b6h c964880b6h2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c964880b6h2 == null ? 0 : c964880b6h2.hashCode())) * 31;
        String str = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        Boolean bool = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (bool == null ? 0 : bool.hashCode())) * 31;
        Integer num = this.LJ;
        int iHashCode5 = (iHashCode4 + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.LJFF;
        return ((iHashCode5 + (str2 != null ? str2.hashCode() : 0)) * 31) + this.LJI.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiTradeFeedDouBottomBarResponse(tradeDouBottomBar=");
        sb.append(this.LIZ);
        sb.append(", rankBottomBar=");
        sb.append(this.LIZIZ);
        sb.append(", innerListUiStyle=");
        sb.append(this.LIZJ);
        sb.append(", innerFeedPopUpAuto=");
        sb.append(this.LIZLLL);
        sb.append(", statusCode=");
        sb.append(this.LJ);
        sb.append(", statusMsg=");
        sb.append(this.LJFF);
        sb.append(", feedDouInnerCardConf=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final PoiFeedDouInnerCardConf LIZ() {
        return this.LJI;
    }

    public final Boolean LIZIZ() {
        return this.LIZLLL;
    }

    public final String LIZJ() {
        return this.LIZJ;
    }

    public final C964880b6h LIZLLL() {
        return this.LIZIZ;
    }

    public final Integer LJ() {
        return this.LJ;
    }

    public final String LJFF() {
        return this.LJFF;
    }

    public final C964880b6h LJI() {
        return this.LIZ;
    }

    public C965780b89(C964880b6h c964880b6h, C964880b6h c964880b6h2, String str, Boolean bool, Integer num, String str2, PoiFeedDouInnerCardConf feedDouInnerCardConf) {
        Intrinsics.checkNotNullParameter(feedDouInnerCardConf, "feedDouInnerCardConf");
        this.LIZ = c964880b6h;
        this.LIZIZ = c964880b6h2;
        this.LIZJ = str;
        this.LIZLLL = bool;
        this.LJ = num;
        this.LJFF = str2;
        this.LJI = feedDouInnerCardConf;
    }
}
