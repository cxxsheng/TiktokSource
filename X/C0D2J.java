package X;

import O.O;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0D2J, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0D2J {
    public final String LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final String LIZLLL;
    public final int LJ;
    public final String LJFF;
    public final String LJI;
    public final String LJII;
    public final String LJIIIIZZ;
    public final int LJIIIZ;
    public final boolean LJIIJ;
    public final int LJIIJJI;
    public final int LJIIL;
    public final String LJIILIIL;
    public final String LJIILJJIL;
    public final String LJIILL;
    public final String LJIILLIIL;
    public final String LJIIZILJ;
    public final String LJIJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0D2J)) {
            return false;
        }
        C0D2J c0d2j = (C0D2J) obj;
        return Intrinsics.areEqual(this.LIZ, c0d2j.LIZ) && this.LIZIZ == c0d2j.LIZIZ && this.LIZJ == c0d2j.LIZJ && Intrinsics.areEqual(this.LIZLLL, c0d2j.LIZLLL) && this.LJ == c0d2j.LJ && Intrinsics.areEqual(this.LJFF, c0d2j.LJFF) && Intrinsics.areEqual(this.LJI, c0d2j.LJI) && Intrinsics.areEqual(this.LJII, c0d2j.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c0d2j.LJIIIIZZ) && this.LJIIIZ == c0d2j.LJIIIZ && this.LJIIJ == c0d2j.LJIIJ && this.LJIIJJI == c0d2j.LJIIJJI && this.LJIIL == c0d2j.LJIIL && Intrinsics.areEqual(this.LJIILIIL, c0d2j.LJIILIIL) && Intrinsics.areEqual(this.LJIILJJIL, c0d2j.LJIILJJIL) && Intrinsics.areEqual(this.LJIILL, c0d2j.LJIILL) && Intrinsics.areEqual(this.LJIILLIIL, c0d2j.LJIILLIIL) && Intrinsics.areEqual(this.LJIIZILJ, c0d2j.LJIIZILJ) && Intrinsics.areEqual(this.LJIJ, c0d2j.LJIJ);
    }

    public final int hashCode() {
        int iHashCode = ((((((((((((((((((((((((this.LIZ.hashCode() * 31) + this.LIZIZ) * 31) + this.LIZJ) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ) * 31) + this.LJFF.hashCode()) * 31) + this.LJI.hashCode()) * 31) + this.LJII.hashCode()) * 31) + this.LJIIIIZZ.hashCode()) * 31) + this.LJIIIZ) * 31) + (this.LJIIJ ? 1231 : 1237)) * 31) + this.LJIIJJI) * 31) + this.LJIIL) * 31;
        String str = this.LJIILIIL;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LJIILJJIL;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJIILL;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJIILLIIL;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJIIZILJ;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.LJIJ;
        return iHashCode6 + (str6 != null ? str6.hashCode() : 0);
    }

    public final String toString() {
        return O.C("GuessULikeRequestParam(productId=", this.LIZ, ", count=", Integer.valueOf(this.LIZIZ), ", pageNum=", Integer.valueOf(this.LIZJ), ", pageName=", this.LIZLLL, ", cursor=", Integer.valueOf(this.LJ), ", feedbacks=", this.LJFF, ", filters=", this.LJI, ", enterFrom=", this.LJII, ", metaParam=", this.LJIIIIZZ, ", internalFeedAB=", Integer.valueOf(this.LJIIIZ), ", productIsInvalid=", Boolean.valueOf(this.LJIIJ), ", width=", Integer.valueOf(this.LJIIJJI), ", height=", Integer.valueOf(this.LJIIL), ", authorId=", this.LJIILIIL, ", shopId=", this.LJIILJJIL, ", videoId=", this.LJIILL, ", ecomSceneId=", this.LJIILLIIL, ", forceInsertTypeList=", this.LJIIZILJ, ", sessionId=", this.LJIJ, ')');
    }

    public C0D2J(String productId, int i, int i2, String feedbacks, String filters, String metaParam, boolean z, int i3, int i4, String str, String str2, String str3, String str4, String str5, String str6) {
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(feedbacks, "feedbacks");
        Intrinsics.checkNotNullParameter(filters, "filters");
        Intrinsics.checkNotNullParameter(metaParam, "metaParam");
        this.LIZ = productId;
        this.LIZIZ = 20;
        this.LIZJ = i;
        this.LIZLLL = "product_detail";
        this.LJ = i2;
        this.LJFF = feedbacks;
        this.LJI = filters;
        this.LJII = "";
        this.LJIIIIZZ = metaParam;
        this.LJIIIZ = 0;
        this.LJIIJ = z;
        this.LJIIJJI = i3;
        this.LJIIL = i4;
        this.LJIILIIL = str;
        this.LJIILJJIL = str2;
        this.LJIILL = str3;
        this.LJIILLIIL = str4;
        this.LJIIZILJ = str5;
        this.LJIJ = str6;
    }
}
