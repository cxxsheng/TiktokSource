package X;

import com.bytedance.android.ec.model.ButtonTime;
import com.bytedance.android.ec.model.ButtonType;
import com.bytedance.android.ec.model.response.anchorv3.ButtonTipsStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductLink;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DPH, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DPH {
    public final Integer LIZ;
    public final PromotionProductLink LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final Integer LJFF;
    public final Long LJI;
    public final Boolean LJII;
    public final Boolean LJIIIIZZ;
    public final Integer LJIIIZ;
    public final ButtonTipsStruct LJIIJ;
    public final String LJIIJJI;
    public final Boolean LJIIL;
    public final ButtonTime LJIILIIL;
    public final ButtonType LJIILJJIL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0DPH)) {
            return false;
        }
        C0DPH c0dph = (C0DPH) obj;
        return Intrinsics.areEqual(this.LIZ, c0dph.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0dph.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0dph.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0dph.LIZLLL) && Intrinsics.areEqual(this.LJ, c0dph.LJ) && Intrinsics.areEqual(this.LJFF, c0dph.LJFF) && Intrinsics.areEqual(this.LJI, c0dph.LJI) && Intrinsics.areEqual(this.LJII, c0dph.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c0dph.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c0dph.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c0dph.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c0dph.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c0dph.LJIIL) && Intrinsics.areEqual(this.LJIILIIL, c0dph.LJIILIIL) && this.LJIILJJIL == c0dph.LJIILJJIL;
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        PromotionProductLink promotionProductLink = this.LIZIZ;
        int iHashCode2 = (iHashCode + (promotionProductLink == null ? 0 : promotionProductLink.hashCode())) * 31;
        String str = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJ;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num2 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Long l = this.LJI;
        int iHashCode7 = (iHashCode6 + (l == null ? 0 : l.hashCode())) * 31;
        Boolean bool = this.LJII;
        int iHashCode8 = (iHashCode7 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.LJIIIIZZ;
        int iHashCode9 = (iHashCode8 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Integer num3 = this.LJIIIZ;
        int iHashCode10 = (iHashCode9 + (num3 == null ? 0 : num3.hashCode())) * 31;
        ButtonTipsStruct buttonTipsStruct = this.LJIIJ;
        int iHashCode11 = (iHashCode10 + (buttonTipsStruct == null ? 0 : buttonTipsStruct.hashCode())) * 31;
        String str4 = this.LJIIJJI;
        int iHashCode12 = (iHashCode11 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Boolean bool3 = this.LJIIL;
        int iHashCode13 = (iHashCode12 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        ButtonTime buttonTime = this.LJIILIIL;
        return ((iHashCode13 + (buttonTime != null ? buttonTime.hashCode() : 0)) * 31) + this.LJIILJJIL.hashCode();
    }

    public final String toString() {
        return "SingleButtonModel(orderStatus=" + this.LIZ + ", links=" + this.LIZIZ + ", text=" + this.LIZJ + ", subText=" + this.LIZLLL + ", tips=" + this.LJ + ", applyCoupon=" + this.LJFF + ", applyCouponPrice=" + this.LJI + ", alreadyBuy=" + this.LJII + ", needCheckSku=" + this.LJIIIIZZ + ", payType=" + this.LJIIIZ + ", buttonTips=" + this.LJIIJ + ", wordColor=" + this.LJIIJJI + ", grayButton=" + this.LJIIL + ", buttonTime=" + this.LJIILIIL + ", buttonType=" + this.LJIILJJIL + ')';
    }

    public C0DPH() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, ButtonType.NORMAL);
    }

    public C0DPH(Integer num, PromotionProductLink promotionProductLink, String str, String str2, String str3, Integer num2, Long l, Boolean bool, Boolean bool2, Integer num3, ButtonTipsStruct buttonTipsStruct, String str4, Boolean bool3, ButtonTime buttonTime, ButtonType buttonType) {
        Intrinsics.checkNotNullParameter(buttonType, "buttonType");
        this.LIZ = num;
        this.LIZIZ = promotionProductLink;
        this.LIZJ = str;
        this.LIZLLL = str2;
        this.LJ = str3;
        this.LJFF = num2;
        this.LJI = l;
        this.LJII = bool;
        this.LJIIIIZZ = bool2;
        this.LJIIIZ = num3;
        this.LJIIJ = buttonTipsStruct;
        this.LJIIJJI = str4;
        this.LJIIL = bool3;
        this.LJIILIIL = buttonTime;
        this.LJIILJJIL = buttonType;
    }
}
