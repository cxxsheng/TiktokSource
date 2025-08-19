package X;

import com.bytedance.android.ec.model.PromotionDiscountPrice;
import com.bytedance.android.ec.model.response.anchorv3.PromotionGroupBuyPrice;
import com.bytedance.android.ec.model.response.anchorv3.PromotionIPActivity;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductPriceStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionSeckillPrice;

/* renamed from: X.0DAJ, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DAJ {
    public static final /* synthetic */ int LIZ = 0;

    public static Long LIZJ(PromotionProductPriceStruct promotionProductPriceStruct) {
        if (promotionProductPriceStruct != null) {
            return promotionProductPriceStruct.getRegularPrice();
        }
        return null;
    }

    public static Long LJ(PromotionProductPriceStruct promotionProductPriceStruct) {
        if (promotionProductPriceStruct != null) {
            return promotionProductPriceStruct.getMinPrice();
        }
        return null;
    }

    public static PromotionDiscountPrice LIZIZ(PromotionProductPriceStruct promotionProductPriceStruct) {
        PromotionDiscountPrice discountPrice;
        if (promotionProductPriceStruct == null || (discountPrice = promotionProductPriceStruct.getDiscountPrice()) == null) {
            return new PromotionDiscountPrice(null, null, "", "");
        }
        return discountPrice;
    }

    public static long LJI(PromotionProductPriceStruct promotionProductPriceStruct) {
        PromotionDiscountPrice discountPrice;
        Long maxPrice;
        if (promotionProductPriceStruct != null && (discountPrice = promotionProductPriceStruct.getDiscountPrice()) != null && (maxPrice = discountPrice.getMaxPrice()) != null) {
            return maxPrice.longValue();
        }
        return 0L;
    }

    public static long LJIIIZ(PromotionProductPriceStruct promotionProductPriceStruct) {
        PromotionDiscountPrice discountPrice;
        Long minPrice;
        if (promotionProductPriceStruct != null && (discountPrice = promotionProductPriceStruct.getDiscountPrice()) != null && (minPrice = discountPrice.getMinPrice()) != null) {
            return minPrice.longValue();
        }
        return 0L;
    }

    public static long LJIIJ(PromotionProductPriceStruct promotionProductPriceStruct) {
        Long minPrice;
        if (promotionProductPriceStruct != null) {
            if (promotionProductPriceStruct.getRegularPrice() != null) {
                if (promotionProductPriceStruct != null) {
                    minPrice = promotionProductPriceStruct.getRegularPrice();
                } else {
                    return 0L;
                }
            } else if (promotionProductPriceStruct != null) {
                minPrice = promotionProductPriceStruct.getMinPrice();
            } else {
                return 0L;
            }
            if (minPrice != null) {
                return minPrice.longValue();
            }
            return 0L;
        }
        return 0L;
    }

    public static long LJFF(PromotionProductPriceStruct promotionProductPriceStruct) {
        Long minPrice;
        PromotionDiscountPrice discountPrice;
        if (promotionProductPriceStruct != null) {
            PromotionDiscountPrice discountPrice2 = promotionProductPriceStruct.getDiscountPrice();
            if (discountPrice2 != null) {
                if (discountPrice2.getMinPrice() != null) {
                    if (promotionProductPriceStruct != null && (discountPrice = promotionProductPriceStruct.getDiscountPrice()) != null) {
                        minPrice = discountPrice.getMinPrice();
                    } else {
                        return 0L;
                    }
                } else {
                    if (promotionProductPriceStruct == null) {
                        return 0L;
                    }
                    minPrice = promotionProductPriceStruct.getMinPrice();
                }
            } else {
                minPrice = promotionProductPriceStruct.getMinPrice();
            }
            if (minPrice != null) {
                return minPrice.longValue();
            }
            return 0L;
        }
        return 0L;
    }

    public static Long LIZLLL(PromotionProductPriceStruct promotionProductPriceStruct) {
        Long lLIZJ = LIZJ(promotionProductPriceStruct);
        Long minPrice = LIZIZ(promotionProductPriceStruct).getMinPrice();
        Long lLJ = LJ(promotionProductPriceStruct);
        if (lLIZJ == null || lLIZJ.longValue() <= 0) {
            lLIZJ = null;
        }
        if (minPrice != null && minPrice.longValue() > 0) {
            if (lLIZJ != null) {
                minPrice = Long.valueOf(Math.min(minPrice.longValue(), lLIZJ.longValue()));
            }
            lLIZJ = minPrice;
        }
        if (lLJ != null && lLJ.longValue() > 0) {
            if (lLIZJ != null) {
                return Long.valueOf(Math.min(lLIZJ.longValue(), lLJ.longValue()));
            }
            return lLJ;
        }
        return lLIZJ;
    }

    public static Long LJII(PromotionProductPriceStruct promotionProductPriceStruct, int i, boolean z, PromotionIPActivity promotionIPActivity, boolean z2) {
        PromotionSeckillPrice seckillPrice;
        if (i == 1 && z && (promotionIPActivity == null || z2)) {
            if (promotionProductPriceStruct == null || (seckillPrice = promotionProductPriceStruct.getSeckillPrice()) == null) {
                return null;
            }
            return seckillPrice.getSeckillMinPrice();
        }
        if (promotionProductPriceStruct == null) {
            return null;
        }
        return promotionProductPriceStruct.getMinPrice();
    }

    public static Long LIZ(PromotionProductPriceStruct promotionProductPriceStruct, int i, boolean z, boolean z2, PromotionIPActivity promotionIPActivity, int i2) {
        PromotionGroupBuyPrice groupBuyPrice;
        PromotionSeckillPrice seckillPrice;
        if ((i2 & 8) != 0) {
            z2 = false;
        }
        if ((i2 & 16) != 0) {
            promotionIPActivity = null;
        }
        if (i == 1) {
            if (z2 && promotionIPActivity == null) {
                if (promotionProductPriceStruct == null || (seckillPrice = promotionProductPriceStruct.getSeckillPrice()) == null) {
                    return null;
                }
                return seckillPrice.getSeckillMaxPrice();
            }
        } else if (i == 6 && z) {
            if (promotionProductPriceStruct == null || (groupBuyPrice = promotionProductPriceStruct.getGroupBuyPrice()) == null) {
                return null;
            }
            return groupBuyPrice.getOriginMaxPrice();
        }
        if (promotionProductPriceStruct == null) {
            return null;
        }
        return promotionProductPriceStruct.getMaxPrice();
    }
}
