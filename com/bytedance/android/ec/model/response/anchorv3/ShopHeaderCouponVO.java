package com.bytedance.android.ec.model.response.anchorv3;

import com.bytedance.android.ec.model.ECUrlModel;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes49.dex */
public final class ShopHeaderCouponVO {
    public static final Companion Companion = new Companion();
    public PromotionGeneralStructVO couponInfo;
    public String couponTitle;
    public Integer couponType;
    public ECUrlModel promotionPicUrl;

    public final PromotionGeneralStructVO getCouponInfo() {
        return this.couponInfo;
    }

    public final String getCouponTitle() {
        return this.couponTitle;
    }

    public final Integer getCouponType() {
        return this.couponType;
    }

    public final ECUrlModel getPromotionPicUrl() {
        return this.promotionPicUrl;
    }

    public final void setCouponInfo(PromotionGeneralStructVO promotionGeneralStructVO) {
        this.couponInfo = promotionGeneralStructVO;
    }

    public final void setCouponTitle(String str) {
        this.couponTitle = str;
    }

    public final void setCouponType(Integer num) {
        this.couponType = num;
    }

    public final void setPromotionPicUrl(ECUrlModel eCUrlModel) {
        this.promotionPicUrl = eCUrlModel;
    }

    public static final class Companion {
        public final ShopHeaderCouponVO transFromShopHeaderCouponDTO(ShopHeaderCouponDTO dto) {
            PromotionGeneralStructVO promotionGeneralStructVO;
            Intrinsics.checkNotNullParameter(dto, "dto");
            ShopHeaderCouponVO shopHeaderCouponVO = new ShopHeaderCouponVO();
            shopHeaderCouponVO.setCouponTitle(dto.getCouponTitle());
            shopHeaderCouponVO.setCouponType(dto.getCouponType());
            PromotionGeneralStructDTO couponInfo = dto.getCouponInfo();
            if (couponInfo != null) {
                PromotionGeneralStructVO.Companion.getClass();
                promotionGeneralStructVO = new PromotionGeneralStructVO();
                promotionGeneralStructVO.setCouponText(couponInfo.getCouponText());
                promotionGeneralStructVO.setCouponUrl(couponInfo.getCouponUrl());
                promotionGeneralStructVO.setActivityID(couponInfo.getActivityID());
            } else {
                promotionGeneralStructVO = null;
            }
            shopHeaderCouponVO.setCouponInfo(promotionGeneralStructVO);
            shopHeaderCouponVO.setPromotionPicUrl(dto.getPromotionPicUrl());
            return shopHeaderCouponVO;
        }
    }
}
