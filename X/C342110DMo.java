package X;

import android.content.Context;
import com.bytedance.android.ec.model.inflowfeed.Promotion;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductBaseStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductExtraStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct;
import com.bytedance.android.shopping.searchsimilar.viewmodel.SimilarProductVM;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DMo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C342110DMo {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(String str, String str2) {
        C342130DMq c342130DMq = new C342130DMq("similar_product_notice_click");
        c342130DMq.a = str;
        c342130DMq.b = str2;
        c342130DMq.post(null, null);
    }

    public static void LIZ(Context context, String event, String str, SimilarProductVM similarProductVM, C0DE8 c0de8) {
        String str2;
        Integer numValueOf;
        String productId;
        String strLIZ;
        String str3;
        Promotion promotionLJFF;
        PromotionProductStruct promotionInfo;
        PromotionProductExtraStruct extraInfo;
        C0DBP c0dbpLIZLLL;
        Promotion promotionLJFF2;
        PromotionProductStruct promotionInfo2;
        PromotionProductBaseStruct baseInfo;
        Intrinsics.checkNotNullParameter(event, "event");
        C342120DMp c342120DMp = new C342120DMp(event);
        String similarProductType = null;
        if (similarProductVM != null) {
            str2 = similarProductVM.h;
        } else {
            str2 = null;
        }
        c342120DMp.a = str2;
        c342120DMp.f = "product_card";
        if (similarProductVM != null) {
            numValueOf = Integer.valueOf(similarProductVM.n);
        } else {
            numValueOf = null;
        }
        c342120DMp.b = String.valueOf(numValueOf);
        if (c0de8 != null && (promotionLJFF2 = c0de8.LJFF()) != null && (promotionInfo2 = promotionLJFF2.getPromotionInfo()) != null && (baseInfo = promotionInfo2.getBaseInfo()) != null) {
            productId = baseInfo.getProductId();
        } else {
            productId = null;
        }
        c342120DMp.d = productId;
        c342120DMp.c = str;
        if (c0de8 != null && (c0dbpLIZLLL = c0de8.LIZLLL()) != null) {
            strLIZ = c0dbpLIZLLL.LIZ();
        } else {
            strLIZ = null;
        }
        c342120DMp.g = strLIZ;
        if (similarProductVM != null) {
            str3 = similarProductVM.l;
        } else {
            str3 = null;
        }
        c342120DMp.h = str3;
        c342120DMp.e = "similar_product_homepage";
        if (c0de8 != null && (promotionLJFF = c0de8.LJFF()) != null && (promotionInfo = promotionLJFF.getPromotionInfo()) != null && (extraInfo = promotionInfo.getExtraInfo()) != null) {
            similarProductType = extraInfo.getSimilarProductType();
        }
        c342120DMp.i = similarProductType;
        C0DKI.LIZ(c342120DMp, context);
    }
}
