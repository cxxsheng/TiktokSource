package X;

import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.model.PromotionDiscountPrice;
import com.bytedance.android.ec.model.response.anchorv3.BenefitComponent;
import com.bytedance.android.ec.model.response.anchorv3.PromotionBrandPromiseStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionExclusiveStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionNewbeeChannelComponent;
import com.bytedance.android.ec.model.response.anchorv3.PromotionShoppingGuideItemStruct;
import com.bytedance.android.shopping.anchorv4.voavhs.VOIdentifier;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0D9x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C338820D9x extends VOIdentifier {
    public final List<PromotionShoppingGuideItemStruct> A;
    public final String B;
    public final PromotionBrandPromiseStruct C;
    public final BenefitComponent D;
    public final PromotionNewbeeChannelComponent E;
    public final PromotionExclusiveStruct F;
    public final String G;
    public final String b;
    public final Long c;
    public final Long d;
    public final Long e;
    public final Long f;
    public final ECUrlModel g;
    public final List<C0DA0> h;
    public final List<C2163008Sr> i;
    public final String j;
    public final List<String> k;
    public final Integer l;

    /* renamed from: m, reason: collision with root package name */
    public final long f1479m;
    public final Long n;
    public final boolean o;
    public final boolean p;
    public final PromotionDiscountPrice q;
    public final List<String> r;
    public final String s;

    /* renamed from: t, reason: collision with root package name */
    public final boolean f1480t;
    public final C0A8S u;
    public final C2066207wP v;
    public final C0AD3 w;
    public final C319240CWp x;
    public final boolean y;
    public final List<C425801eP> z;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C338820D9x)) {
            return false;
        }
        C338820D9x c338820D9x = (C338820D9x) obj;
        return Intrinsics.areEqual(this.b, c338820D9x.b) && Intrinsics.areEqual(this.c, c338820D9x.c) && Intrinsics.areEqual(this.d, c338820D9x.d) && Intrinsics.areEqual(this.e, c338820D9x.e) && Intrinsics.areEqual(this.f, c338820D9x.f) && Intrinsics.areEqual(this.g, c338820D9x.g) && Intrinsics.areEqual(this.h, c338820D9x.h) && Intrinsics.areEqual(this.i, c338820D9x.i) && Intrinsics.areEqual(this.j, c338820D9x.j) && Intrinsics.areEqual(this.k, c338820D9x.k) && Intrinsics.areEqual(this.l, c338820D9x.l) && this.f1479m == c338820D9x.f1479m && Intrinsics.areEqual(this.n, c338820D9x.n) && this.o == c338820D9x.o && this.p == c338820D9x.p && Intrinsics.areEqual(this.q, c338820D9x.q) && Intrinsics.areEqual(this.r, c338820D9x.r) && Intrinsics.areEqual(this.s, c338820D9x.s) && this.f1480t == c338820D9x.f1480t && Intrinsics.areEqual(this.u, c338820D9x.u) && Intrinsics.areEqual(this.v, c338820D9x.v) && Intrinsics.areEqual(this.w, c338820D9x.w) && Intrinsics.areEqual(this.x, c338820D9x.x) && this.y == c338820D9x.y && Intrinsics.areEqual(this.z, c338820D9x.z) && Intrinsics.areEqual(this.A, c338820D9x.A) && Intrinsics.areEqual(this.B, c338820D9x.B) && Intrinsics.areEqual(this.C, c338820D9x.C) && Intrinsics.areEqual(this.D, c338820D9x.D) && Intrinsics.areEqual(this.E, c338820D9x.E) && Intrinsics.areEqual(this.F, c338820D9x.F) && Intrinsics.areEqual(this.G, c338820D9x.G);
    }

    public final int hashCode() {
        int iHashCode = this.b.hashCode() * 31;
        Long l = this.c;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.d;
        int iHashCode3 = (iHashCode2 + (l2 == null ? 0 : l2.hashCode())) * 31;
        Long l3 = this.e;
        int iHashCode4 = (iHashCode3 + (l3 == null ? 0 : l3.hashCode())) * 31;
        Long l4 = this.f;
        int iHashCode5 = (iHashCode4 + (l4 == null ? 0 : l4.hashCode())) * 31;
        ECUrlModel eCUrlModel = this.g;
        int iHashCode6 = (iHashCode5 + (eCUrlModel == null ? 0 : eCUrlModel.hashCode())) * 31;
        List<C0DA0> list = this.h;
        int iHashCode7 = (iHashCode6 + (list == null ? 0 : list.hashCode())) * 31;
        List<C2163008Sr> list2 = this.i;
        int iHashCode8 = (((iHashCode7 + (list2 == null ? 0 : list2.hashCode())) * 31) + this.j.hashCode()) * 31;
        List<String> list3 = this.k;
        int iHashCode9 = (iHashCode8 + (list3 == null ? 0 : list3.hashCode())) * 31;
        Integer num = this.l;
        int iHashCode10 = num == null ? 0 : num.hashCode();
        long j = this.f1479m;
        int i = (((iHashCode9 + iHashCode10) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        Long l5 = this.n;
        int iHashCode11 = (((((((i + (l5 == null ? 0 : l5.hashCode())) * 31) + (this.o ? 1231 : 1237)) * 31) + (this.p ? 1231 : 1237)) * 31) + this.q.hashCode()) * 31;
        List<String> list4 = this.r;
        int iHashCode12 = (iHashCode11 + (list4 == null ? 0 : list4.hashCode())) * 31;
        String str = this.s;
        int iHashCode13 = (((iHashCode12 + (str == null ? 0 : str.hashCode())) * 31) + (this.f1480t ? 1231 : 1237)) * 31;
        C0A8S c0a8s = this.u;
        int iHashCode14 = (iHashCode13 + (c0a8s == null ? 0 : c0a8s.hashCode())) * 31;
        C2066207wP c2066207wP = this.v;
        int iHashCode15 = (iHashCode14 + (c2066207wP == null ? 0 : c2066207wP.hashCode())) * 31;
        C0AD3 c0ad3 = this.w;
        int iHashCode16 = (iHashCode15 + (c0ad3 == null ? 0 : c0ad3.hashCode())) * 31;
        C319240CWp c319240CWp = this.x;
        int iHashCode17 = (((iHashCode16 + (c319240CWp == null ? 0 : c319240CWp.hashCode())) * 31) + (this.y ? 1231 : 1237)) * 31;
        List<C425801eP> list5 = this.z;
        int iHashCode18 = (iHashCode17 + (list5 == null ? 0 : list5.hashCode())) * 31;
        List<PromotionShoppingGuideItemStruct> list6 = this.A;
        int iHashCode19 = (iHashCode18 + (list6 == null ? 0 : list6.hashCode())) * 31;
        String str2 = this.B;
        int iHashCode20 = (iHashCode19 + (str2 == null ? 0 : str2.hashCode())) * 31;
        PromotionBrandPromiseStruct promotionBrandPromiseStruct = this.C;
        int iHashCode21 = (iHashCode20 + (promotionBrandPromiseStruct == null ? 0 : promotionBrandPromiseStruct.hashCode())) * 31;
        BenefitComponent benefitComponent = this.D;
        int iHashCode22 = (iHashCode21 + (benefitComponent == null ? 0 : benefitComponent.hashCode())) * 31;
        PromotionNewbeeChannelComponent promotionNewbeeChannelComponent = this.E;
        int iHashCode23 = (iHashCode22 + (promotionNewbeeChannelComponent == null ? 0 : promotionNewbeeChannelComponent.hashCode())) * 31;
        PromotionExclusiveStruct promotionExclusiveStruct = this.F;
        int iHashCode24 = (iHashCode23 + (promotionExclusiveStruct == null ? 0 : promotionExclusiveStruct.hashCode())) * 31;
        String str3 = this.G;
        return iHashCode24 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        return "GoodInfoVO(title=" + this.b + ", minPrice=" + this.c + ", maxPrice=" + this.d + ", marketPrice=" + this.e + ", sales=" + this.f + ", titleIcon=" + this.g + ", serviceInfos=" + this.h + ", coupons=" + this.i + ", promotionSource=" + this.j + ", logisticText=" + this.k + ", fastDispatch=" + this.l + ", commentNum=" + this.f1479m + ", praiseRate=" + this.n + ", showCollect=" + this.o + ", collected=" + this.p + ", discountPrice=" + this.q + ", sellingPoints=" + this.r + ", header=" + this.s + ", isFindGoods=" + this.f1480t + ", purchaseQualification=" + this.u + ", taxInfo=" + this.v + ", hainanBrandVO=" + this.w + ", addressInfo=" + this.x + ", isBigSale=" + this.y + ", logisticLines=" + this.z + ", shoppingGuideAttr=" + this.A + ", shoppingGuideSchema=" + this.B + ", brandPromise=" + this.C + ", benefitComponent=" + this.D + ", newbeeChannelComponent=" + this.E + ", livePriceInfo=" + this.F + ", pricePreText=" + this.G + ')';
    }

    public C338820D9x(String title, Long l, Long l2, Long l3, Long l4, ECUrlModel eCUrlModel, List list, List list2, String promotionSource, List list3, Integer num, long j, Long l5, boolean z, PromotionDiscountPrice discountPrice, List list4, String str, boolean z2, C0A8S c0a8s, C2066207wP c2066207wP, C0AD3 c0ad3, C319240CWp c319240CWp, boolean z3, List list5, List list6, String str2, PromotionBrandPromiseStruct promotionBrandPromiseStruct, BenefitComponent benefitComponent, PromotionNewbeeChannelComponent promotionNewbeeChannelComponent, PromotionExclusiveStruct promotionExclusiveStruct, String str3) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(promotionSource, "promotionSource");
        Intrinsics.checkNotNullParameter(discountPrice, "discountPrice");
        this.b = title;
        this.c = l;
        this.d = l2;
        this.e = l3;
        this.f = l4;
        this.g = eCUrlModel;
        this.h = list;
        this.i = list2;
        this.j = promotionSource;
        this.k = list3;
        this.l = num;
        this.f1479m = j;
        this.n = l5;
        this.o = false;
        this.p = z;
        this.q = discountPrice;
        this.r = list4;
        this.s = str;
        this.f1480t = z2;
        this.u = c0a8s;
        this.v = c2066207wP;
        this.w = c0ad3;
        this.x = c319240CWp;
        this.y = z3;
        this.z = list5;
        this.A = list6;
        this.B = str2;
        this.C = promotionBrandPromiseStruct;
        this.D = benefitComponent;
        this.E = promotionNewbeeChannelComponent;
        this.F = promotionExclusiveStruct;
        this.G = str3;
    }
}
