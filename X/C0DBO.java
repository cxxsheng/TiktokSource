package X;

import com.bytedance.android.ec.model.inflowfeed.Promotion;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductBaseStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct;
import com.bytedance.android.shopping.anchorv3.AnchorV3Param;
import com.bytedance.android.shopping.feed.viewmodel.ProductFeedViewModel;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DBO, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DBO {
    public static C0DE8 LIZJ(PromotionProductStruct promotionStruct) {
        Intrinsics.checkNotNullParameter(promotionStruct, "promotionStruct");
        C0DE8 c0de8 = new C0DE8();
        c0de8.LJIIL(2);
        Promotion promotion = new Promotion();
        promotion.setPromotionInfo(promotionStruct);
        c0de8.LJIIJJI(promotion);
        c0de8.LJIL = 0;
        c0de8.LJIJJLI = false;
        return c0de8;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00cd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C0DE8 LIZ(com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct r6, com.bytedance.android.shopping.anchorv3.AnchorV3Param r7) {
        /*
            X.0DE8 r4 = new X.0DE8
            r4.<init>()
            r0 = 2
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r4.LJIIL(r0)
            com.bytedance.android.ec.model.inflowfeed.Promotion r0 = new com.bytedance.android.ec.model.inflowfeed.Promotion
            r0.<init>()
            r0.setPromotionInfo(r6)
            r4.LJIIJJI(r0)
            r0 = 0
            r4.LJIJJLI = r0
            java.lang.String r5 = ""
            r3 = 0
            if (r7 == 0) goto Lcf
            com.bytedance.android.shopping.api.anchorv3.ECLogExtraData r0 = r7.getLogExtraData()
            if (r0 == 0) goto L2c
            java.lang.String r0 = r0.getRequestId()
            if (r0 != 0) goto L3f
        L2c:
            java.lang.String r0 = r7.getEntranceInfo()
        L30:
            org.json.JSONObject r1 = com.bytedance.android.shopping.anchorv3.AnchorV3ParamKt.toJSONObjectOrNull(r0)
            if (r1 == 0) goto L3e
            java.lang.String r0 = "request_id"
            java.lang.String r0 = r1.optString(r0)
            if (r0 != 0) goto L3f
        L3e:
            r0 = r5
        L3f:
            r4.LJIJJ = r0
            X.0DBP r2 = new X.0DBP
            r2.<init>()
            if (r7 == 0) goto L55
            com.bytedance.android.shopping.api.anchorv3.ECLogExtraData r0 = r7.getLogExtraData()
            if (r0 == 0) goto L55
            java.lang.String r0 = r0.getRecommendInfo()
            if (r0 == 0) goto L55
            r5 = r0
        L55:
            r2.LIZLLL(r5)
            r1 = 1
            if (r7 == 0) goto Lcd
            java.lang.Integer r0 = r7.getFollowStatus()
            if (r0 == 0) goto Lcd
            int r0 = r0.intValue()
            if (r0 != r1) goto Lcd
            r0 = 1
        L68:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            r2.LIZJ(r0)
            r4.LJIIJ(r2)
            if (r7 == 0) goto Lcb
            com.bytedance.android.ec.model.InnerFlowAdRawData r0 = r7.getAdInnerFlowLogExtra()
        L78:
            r4.LJIILLIIL = r0
            if (r7 == 0) goto Lb4
            boolean r0 = com.bytedance.android.shopping.anchorv3.AnchorV3ParamKt.LIZIZ(r7)
            if (r0 != r1) goto Lb4
            com.bytedance.android.ec.model.InnerFlowAdRawData r2 = r4.LJIILLIIL
            if (r2 == 0) goto L95
            org.json.JSONObject r1 = com.bytedance.android.shopping.anchorv3.AnchorV3ParamKt.LIZ(r7)
            if (r1 == 0) goto Lc9
            java.lang.String r0 = "log_extra"
            java.lang.String r0 = r1.optString(r0)
        L92:
            r2.setLogExtra(r0)
        L95:
            com.bytedance.android.ec.model.InnerFlowAdRawData r0 = r4.LJIILLIIL
            if (r0 == 0) goto Lb4
            com.bytedance.android.ec.model.InnerFlowAdData r2 = r0.getAdData()
            if (r2 == 0) goto Lb4
            org.json.JSONObject r1 = com.bytedance.android.shopping.anchorv3.AnchorV3ParamKt.LIZ(r7)
            if (r1 == 0) goto Lc7
            java.lang.String r0 = "cid"
            java.lang.String r0 = r1.optString(r0)
            if (r0 == 0) goto Lc7
            java.lang.Long r0 = kotlin.text.StringsKt.toLongOrNull(r0)
        Lb1:
            r2.setCreativeId(r0)
        Lb4:
            if (r6 == 0) goto Lc5
            java.lang.String r0 = r6.getGoodPriceStripData()
        Lba:
            r4.LJJIIZI = r0
            if (r6 == 0) goto Lc2
            java.util.Map r3 = r6.getGoodPriceStripLogExtra()
        Lc2:
            r4.LJJIJ = r3
            return r4
        Lc5:
            r0 = r3
            goto Lba
        Lc7:
            r0 = r3
            goto Lb1
        Lc9:
            r0 = r3
            goto L92
        Lcb:
            r0 = r3
            goto L78
        Lcd:
            r0 = 0
            goto L68
        Lcf:
            r0 = r3
            goto L30
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0DBO.LIZ(com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct, com.bytedance.android.shopping.anchorv3.AnchorV3Param):X.0DE8");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static C0DE8 LIZIZ(ProductFeedViewModel productFeedViewModel, String promotionId, C0DCT c0dct) {
        PromotionProductStruct promotionProductStruct;
        List<PromotionProductStruct> promotions;
        String promotionId2;
        Intrinsics.checkNotNullParameter(productFeedViewModel, "productFeedViewModel");
        Intrinsics.checkNotNullParameter(promotionId, "promotionId");
        AnchorV3Param anchorV3ParamAl1 = productFeedViewModel.al1();
        if (c0dct != null) {
            promotionProductStruct = (PromotionProductStruct) c0dct.LIZIZ;
        } else {
            promotionProductStruct = null;
        }
        if (anchorV3ParamAl1 != null && (promotions = anchorV3ParamAl1.getPromotions()) != null) {
            for (PromotionProductStruct promotionProductStruct2 : promotions) {
                PromotionProductBaseStruct baseInfo = promotionProductStruct2.getBaseInfo();
                if (baseInfo != null) {
                    promotionId2 = baseInfo.getPromotionId();
                } else {
                    promotionId2 = null;
                }
                if (Intrinsics.areEqual(promotionId2, promotionId)) {
                    promotionProductStruct = promotionProductStruct2;
                }
            }
        }
        C0DE8 c0de8LIZ = LIZ(promotionProductStruct, anchorV3ParamAl1);
        c0de8LIZ.LJIJ = productFeedViewModel;
        return c0de8LIZ;
    }
}
