package X;

import com.bytedance.android.ec.model.response.ECRitTag;
import com.bytedance.android.ec.model.response.anchorv3.PromotionDiscountLabel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NrU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C611250NrU {
    public static final /* synthetic */ int LJIIL = 0;
    public final String LIZ;
    public final String LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final Class<? extends Object> LJ;
    public final String LJFF;
    public final String LJI;
    public final Integer LJII;
    public final Integer LJIIIIZZ;
    public final PromotionDiscountLabel LJIIIZ;
    public final String LJIIJ;
    public final ECRitTag LJIIJJI;

    public C611250NrU() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C611250NrU)) {
            return false;
        }
        C611250NrU c611250NrU = (C611250NrU) obj;
        return Intrinsics.areEqual(this.LIZ, c611250NrU.LIZ) && Intrinsics.areEqual(this.LIZIZ, c611250NrU.LIZIZ) && this.LIZJ == c611250NrU.LIZJ && this.LIZLLL == c611250NrU.LIZLLL && Intrinsics.areEqual(this.LJ, c611250NrU.LJ) && Intrinsics.areEqual(this.LJFF, c611250NrU.LJFF) && Intrinsics.areEqual(this.LJI, c611250NrU.LJI) && Intrinsics.areEqual(this.LJII, c611250NrU.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c611250NrU.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c611250NrU.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c611250NrU.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c611250NrU.LJIIJJI);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (((((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + this.LIZJ) * 31) + this.LIZLLL) * 31;
        Class<? extends Object> cls = this.LJ;
        int iHashCode3 = (iHashCode2 + (cls == null ? 0 : cls.hashCode())) * 31;
        String str3 = this.LJFF;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJI;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Integer num = this.LJII;
        int iHashCode6 = (iHashCode5 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.LJIIIIZZ;
        int iHashCode7 = (iHashCode6 + (num2 == null ? 0 : num2.hashCode())) * 31;
        PromotionDiscountLabel promotionDiscountLabel = this.LJIIIZ;
        int iHashCode8 = (iHashCode7 + (promotionDiscountLabel == null ? 0 : promotionDiscountLabel.hashCode())) * 31;
        String str5 = this.LJIIJ;
        int iHashCode9 = (iHashCode8 + (str5 == null ? 0 : str5.hashCode())) * 31;
        ECRitTag eCRitTag = this.LJIIJJI;
        return iHashCode9 + (eCRitTag != null ? eCRitTag.hashCode() : 0);
    }

    public final String toString() {
        return "WindowProductTagVO(prefix=" + this.LIZ + ", text=" + this.LIZIZ + ", textColor=" + this.LIZJ + ", strokeColor=" + this.LIZLLL + ", type=" + this.LJ + ", tagIcon=" + this.LJFF + ", headerBgColor=" + this.LJI + ", backgroundColor=" + this.LJII + ", lineType=" + this.LJIIIIZZ + ", promotionDiscountLabel=" + this.LJIIIZ + ", tagId=" + this.LJIIJ + ", ritTag=" + this.LJIIJJI + ')';
    }

    public C611250NrU(String str, String str2, int i, int i2, Class cls, String str3, String str4, Integer num, Integer num2, PromotionDiscountLabel promotionDiscountLabel, String str5, ECRitTag eCRitTag, int i3) {
        str = (i3 & 1) != 0 ? null : str;
        str2 = (i3 & 2) != 0 ? null : str2;
        cls = (i3 & 16) != 0 ? null : cls;
        str3 = (i3 & 32) != 0 ? null : str3;
        str4 = (i3 & 64) != 0 ? null : str4;
        num = (i3 & 128) != 0 ? null : num;
        num2 = (i3 & 256) != 0 ? null : num2;
        promotionDiscountLabel = (i3 & 512) != 0 ? null : promotionDiscountLabel;
        str5 = (i3 & 1024) != 0 ? null : str5;
        eCRitTag = (i3 & 2048) != 0 ? null : eCRitTag;
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = i;
        this.LIZLLL = i2;
        this.LJ = cls;
        this.LJFF = str3;
        this.LJI = str4;
        this.LJII = num;
        this.LJIIIIZZ = num2;
        this.LJIIIZ = promotionDiscountLabel;
        this.LJIIJ = str5;
        this.LJIIJJI = eCRitTag;
    }
}
