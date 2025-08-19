package X;

import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductPrice;
import com.bytedance.android.ec.model.response.anchorv3.matchpurchase.ImageTips;
import com.bytedance.android.ec.model.response.anchorv3.matchpurchase.SingleSkuSpecInfo;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DPh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C342820DPh implements QModel {
    public final boolean a;
    public final String b;
    public final String c;
    public final ECUrlModel d;
    public final boolean e;
    public final boolean f;
    public final String g;
    public final PromotionProductPrice h;
    public final C342800DPf i;
    public final boolean j;
    public final ImageTips k;
    public final SingleSkuSpecInfo l;

    /* renamed from: m, reason: collision with root package name */
    public final boolean f1516m;
    public final String n;
    public int o;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C342820DPh)) {
            return false;
        }
        C342820DPh c342820DPh = (C342820DPh) obj;
        return this.a == c342820DPh.a && Intrinsics.areEqual(this.b, c342820DPh.b) && Intrinsics.areEqual(this.c, c342820DPh.c) && Intrinsics.areEqual(this.d, c342820DPh.d) && this.e == c342820DPh.e && this.f == c342820DPh.f && Intrinsics.areEqual(this.g, c342820DPh.g) && Intrinsics.areEqual(this.h, c342820DPh.h) && Intrinsics.areEqual(this.i, c342820DPh.i) && this.j == c342820DPh.j && Intrinsics.areEqual(this.k, c342820DPh.k) && Intrinsics.areEqual(this.l, c342820DPh.l) && this.f1516m == c342820DPh.f1516m && Intrinsics.areEqual(this.n, c342820DPh.n);
    }

    public final int hashCode() {
        int i = (this.a ? 1231 : 1237) * 31;
        String str = this.b;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.c;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        ECUrlModel eCUrlModel = this.d;
        int iHashCode3 = (((((iHashCode2 + (eCUrlModel == null ? 0 : eCUrlModel.hashCode())) * 31) + (this.e ? 1231 : 1237)) * 31) + (this.f ? 1231 : 1237)) * 31;
        String str3 = this.g;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        PromotionProductPrice promotionProductPrice = this.h;
        int iHashCode5 = (iHashCode4 + (promotionProductPrice == null ? 0 : promotionProductPrice.hashCode())) * 31;
        C342800DPf c342800DPf = this.i;
        int iHashCode6 = (((iHashCode5 + (c342800DPf == null ? 0 : c342800DPf.hashCode())) * 31) + (this.j ? 1231 : 1237)) * 31;
        ImageTips imageTips = this.k;
        int iHashCode7 = (iHashCode6 + (imageTips == null ? 0 : imageTips.hashCode())) * 31;
        SingleSkuSpecInfo singleSkuSpecInfo = this.l;
        int iHashCode8 = (((iHashCode7 + (singleSkuSpecInfo == null ? 0 : singleSkuSpecInfo.hashCode())) * 31) + (this.f1516m ? 1231 : 1237)) * 31;
        String str4 = this.n;
        return iHashCode8 + (str4 != null ? str4.hashCode() : 0);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.model.QModel
    public final int modelType() {
        return 1;
    }

    public final String toString() {
        return "SingleProductSkuVO(firstBind=" + this.a + ", productId=" + this.b + ", promotionId=" + this.c + ", picture=" + this.d + ", needCheck=" + this.e + ", isChecked=" + this.f + ", productTitle=" + this.g + ", price=" + this.h + ", selectedSkuInfo=" + this.i + ", onSale=" + this.j + ", tips=" + this.k + ", singleSpecInfo=" + this.l + ", needEmphasize=" + this.f1516m + ", schema=" + this.n + ')';
    }

    public static C342820DPh LIZ(C342820DPh c342820DPh, boolean z, C342800DPf c342800DPf, boolean z2, int i) {
        boolean z3;
        String str;
        String str2;
        ECUrlModel eCUrlModel;
        boolean z4;
        String str3;
        PromotionProductPrice promotionProductPrice;
        ImageTips imageTips;
        SingleSkuSpecInfo singleSkuSpecInfo;
        boolean z5 = z2;
        C342800DPf c342800DPf2 = c342800DPf;
        boolean z6 = z;
        boolean z7 = false;
        if ((i & 1) != 0) {
            z3 = c342820DPh.a;
        } else {
            z3 = false;
        }
        String str4 = null;
        if ((i & 2) != 0) {
            str = c342820DPh.b;
        } else {
            str = null;
        }
        if ((i & 4) != 0) {
            str2 = c342820DPh.c;
        } else {
            str2 = null;
        }
        if ((i & 8) != 0) {
            eCUrlModel = c342820DPh.d;
        } else {
            eCUrlModel = null;
        }
        if ((i & 16) != 0) {
            z4 = c342820DPh.e;
        } else {
            z4 = false;
        }
        if ((i & 32) != 0) {
            z6 = c342820DPh.f;
        }
        if ((i & 64) != 0) {
            str3 = c342820DPh.g;
        } else {
            str3 = null;
        }
        if ((i & 128) != 0) {
            promotionProductPrice = c342820DPh.h;
        } else {
            promotionProductPrice = null;
        }
        if ((i & 256) != 0) {
            c342800DPf2 = c342820DPh.i;
        }
        if ((i & 512) != 0) {
            z7 = c342820DPh.j;
        }
        if ((i & 1024) != 0) {
            imageTips = c342820DPh.k;
        } else {
            imageTips = null;
        }
        if ((i & 2048) != 0) {
            singleSkuSpecInfo = c342820DPh.l;
        } else {
            singleSkuSpecInfo = null;
        }
        if ((i & 4096) != 0) {
            z5 = c342820DPh.f1516m;
        }
        if ((i & 8192) != 0) {
            str4 = c342820DPh.n;
        }
        c342820DPh.getClass();
        return new C342820DPh(z3, str, str2, eCUrlModel, z4, z6, str3, promotionProductPrice, c342800DPf2, z7, imageTips, singleSkuSpecInfo, z5, str4);
    }

    public C342820DPh(boolean z, String str, String str2, ECUrlModel eCUrlModel, boolean z2, boolean z3, String str3, PromotionProductPrice promotionProductPrice, C342800DPf c342800DPf, boolean z4, ImageTips imageTips, SingleSkuSpecInfo singleSkuSpecInfo, boolean z5, String str4) {
        this.a = z;
        this.b = str;
        this.c = str2;
        this.d = eCUrlModel;
        this.e = z2;
        this.f = z3;
        this.g = str3;
        this.h = promotionProductPrice;
        this.i = c342800DPf;
        this.j = z4;
        this.k = imageTips;
        this.l = singleSkuSpecInfo;
        this.f1516m = z5;
        this.n = str4;
    }
}
