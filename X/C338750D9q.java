package X;

import com.bytedance.android.ec.model.response.anchorv3.PromotionProductButtonStruct;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0D9q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C338750D9q {
    public final boolean LIZ;
    public final int LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;
    public final boolean LJ;
    public final boolean LJFF;
    public final String LJI;
    public final boolean LJII;
    public final boolean LJIIIIZZ;
    public final Integer LJIIIZ;
    public final boolean LJIIJ;
    public final boolean LJIIJJI;
    public final boolean LJIIL;
    public final boolean LJIILIIL;
    public final boolean LJIILJJIL;
    public final String LJIILL;
    public final String LJIILLIIL;
    public final int LJIIZILJ;
    public final C338760D9r LJIJ;
    public final C0AQU LJIJI;
    public final List<PromotionProductButtonStruct> LJIJJ;
    public final boolean LJIJJLI;
    public final boolean LJIL;
    public final boolean LJJ;

    public C338750D9q() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C338750D9q)) {
            return false;
        }
        C338750D9q c338750D9q = (C338750D9q) obj;
        return this.LIZ == c338750D9q.LIZ && this.LIZIZ == c338750D9q.LIZIZ && this.LIZJ == c338750D9q.LIZJ && this.LIZLLL == c338750D9q.LIZLLL && this.LJ == c338750D9q.LJ && this.LJFF == c338750D9q.LJFF && Intrinsics.areEqual(this.LJI, c338750D9q.LJI) && this.LJII == c338750D9q.LJII && this.LJIIIIZZ == c338750D9q.LJIIIIZZ && Intrinsics.areEqual(this.LJIIIZ, c338750D9q.LJIIIZ) && this.LJIIJ == c338750D9q.LJIIJ && this.LJIIJJI == c338750D9q.LJIIJJI && this.LJIIL == c338750D9q.LJIIL && this.LJIILIIL == c338750D9q.LJIILIIL && this.LJIILJJIL == c338750D9q.LJIILJJIL && Intrinsics.areEqual(this.LJIILL, c338750D9q.LJIILL) && Intrinsics.areEqual(this.LJIILLIIL, c338750D9q.LJIILLIIL) && this.LJIIZILJ == c338750D9q.LJIIZILJ && Intrinsics.areEqual(this.LJIJ, c338750D9q.LJIJ) && Intrinsics.areEqual(this.LJIJI, c338750D9q.LJIJI) && Intrinsics.areEqual(this.LJIJJ, c338750D9q.LJIJJ) && this.LJIJJLI == c338750D9q.LJIJJLI && this.LJIL == c338750D9q.LJIL && this.LJJ == c338750D9q.LJJ;
    }

    public final int hashCode() {
        int i = (((((((((((this.LIZ ? 1231 : 1237) * 31) + this.LIZIZ) * 31) + (this.LIZJ ? 1231 : 1237)) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31) + (this.LJ ? 1231 : 1237)) * 31) + (this.LJFF ? 1231 : 1237)) * 31;
        String str = this.LJI;
        int iHashCode = (((((i + (str == null ? 0 : str.hashCode())) * 31) + (this.LJII ? 1231 : 1237)) * 31) + (this.LJIIIIZZ ? 1231 : 1237)) * 31;
        Integer num = this.LJIIIZ;
        int iHashCode2 = (((((((((((iHashCode + (num == null ? 0 : num.hashCode())) * 31) + (this.LJIIJ ? 1231 : 1237)) * 31) + (this.LJIIJJI ? 1231 : 1237)) * 31) + (this.LJIIL ? 1231 : 1237)) * 31) + (this.LJIILIIL ? 1231 : 1237)) * 31) + (this.LJIILJJIL ? 1231 : 1237)) * 31;
        String str2 = this.LJIILL;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJIILLIIL;
        int iHashCode4 = (((iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.LJIIZILJ) * 31;
        C338760D9r c338760D9r = this.LJIJ;
        int iHashCode5 = (iHashCode4 + (c338760D9r == null ? 0 : c338760D9r.hashCode())) * 31;
        C0AQU c0aqu = this.LJIJI;
        int iHashCode6 = (iHashCode5 + (c0aqu == null ? 0 : c0aqu.hashCode())) * 31;
        List<PromotionProductButtonStruct> list = this.LJIJJ;
        return ((((((iHashCode6 + (list != null ? list.hashCode() : 0)) * 31) + (this.LJIJJLI ? 1231 : 1237)) * 31) + (this.LJIL ? 1231 : 1237)) * 31) + (this.LJJ ? 1231 : 1237);
    }

    public final String toString() {
        return "NavBtnVO(soldOut=" + this.LIZ + ", soldStatus=" + this.LIZIZ + ", offSale=" + this.LIZJ + ", alreadyBuy=" + this.LIZLLL + ", selfGood=" + this.LJ + ", virtualGood=" + this.LJFF + ", imUrl=" + this.LJI + ", isFavoured=" + this.LJII + ", needCheck=" + this.LJIIIIZZ + ", promotionSource=" + this.LJIIIZ + ", displayStoreIcon=" + this.LJIIJ + ", disPlayCollectIcon=" + this.LJIIJJI + ", disPlayAdvisoryIcon=" + this.LJIIL + ", disPlayAddShopCart=" + this.LJIILIIL + ", setCartGray=" + this.LJIILJJIL + ", buyButtonText=" + this.LJIILL + ", buyButtonSubText=" + this.LJIILLIIL + ", couponAmountText=" + this.LJIIZILJ + ", shopIconInfoVO=" + this.LJIJ + ", giftSendBtnVO=" + this.LJIJI + ", buyButtons=" + this.LJIJJ + ", visible=" + this.LJIJJLI + ", isMemberSampleGood=" + this.LJIL + ", isQualificationBuy=" + this.LJJ + ')';
    }

    public C338750D9q(boolean z, int i, boolean z2, boolean z3, boolean z4, boolean z5, String str, boolean z6, boolean z7, Integer num, boolean z8, boolean z9, boolean z10, boolean z11, boolean z12, String str2, String str3, int i2, C338760D9r c338760D9r, C0AQU c0aqu, List list, boolean z13, boolean z14) {
        this.LIZ = z;
        this.LIZIZ = i;
        this.LIZJ = z2;
        this.LIZLLL = z3;
        this.LJ = z4;
        this.LJFF = z5;
        this.LJI = str;
        this.LJII = z6;
        this.LJIIIIZZ = z7;
        this.LJIIIZ = num;
        this.LJIIJ = z8;
        this.LJIIJJI = z9;
        this.LJIIL = z10;
        this.LJIILIIL = z11;
        this.LJIILJJIL = z12;
        this.LJIILL = str2;
        this.LJIILLIIL = str3;
        this.LJIIZILJ = i2;
        this.LJIJ = c338760D9r;
        this.LJIJI = c0aqu;
        this.LJIJJ = list;
        this.LJIJJLI = true;
        this.LJIL = z13;
        this.LJJ = z14;
    }
}
