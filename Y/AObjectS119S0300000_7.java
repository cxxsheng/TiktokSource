package Y;

import X.AbstractC339970DEi;
import X.C0DE8;
import X.C0DJW;
import X.C0DJX;
import X.C337620D5h;
import X.C339930DEe;
import X.C339950DEg;
import X.C339980DEj;
import X.C363010E4y;
import android.os.SystemClock;
import android.view.View;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.ec.model.inflowfeed.Promotion;
import com.bytedance.android.ec.model.response.anchorv3.ProductSpecInfoStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductBaseStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct;
import com.bytedance.android.ec.model.response.anchorv3.SpecDetail;
import com.bytedance.android.ec.model.sku.SkuRestoreState;
import com.bytedance.android.shopping.feed.viewmodel.ProductFeedViewModel;
import com.bytedance.android.shopping.feed.widget.BaseCardDetailView;
import com.bytedance.android.shopping.feed.widget.InFlowPriceViewV0;
import com.bytedance.android.shopping.inflow.view.InFlowNumberBannerIndicatorView;
import com.bytedance.android.shopping.product.flow.view.info.ProductFlowCardPriceAndSalesView;
import com.bytedance.android.shopping.store.search.viewmodel.ShopSearchViewModel;
import com.bytedance.android.ui.ec.widget.photodraweeview.ExtensionsKt;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS359S0000000_7;
import kotlin.jvm.internal.ALambdaS891S0100000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public class AObjectS119S0300000_7 implements Observer {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        switch (this.$t) {
            case 0:
                onChanged$0(this, obj);
                break;
            case 1:
                onChanged$1(this, obj);
                break;
        }
    }

    public static final void onChanged$1(AObjectS119S0300000_7 aObjectS119S0300000_7, Object obj) {
        if (C337620D5h.LIZJ((String) obj)) {
            ExtensionsKt.gone((LinearLayout) aObjectS119S0300000_7.l0);
            return;
        }
        ShopSearchViewModel shopSearchViewModel = ((C363010E4y) aObjectS119S0300000_7.l1).a;
        ShopSearchViewModel shopSearchViewModel2 = null;
        if (shopSearchViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            shopSearchViewModel = null;
        }
        shopSearchViewModel.o = 0L;
        ShopSearchViewModel shopSearchViewModel3 = ((C363010E4y) aObjectS119S0300000_7.l1).a;
        if (shopSearchViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            shopSearchViewModel2 = shopSearchViewModel3;
        }
        shopSearchViewModel2.n = SystemClock.elapsedRealtime();
        ExtensionsKt.visible((LinearLayout) aObjectS119S0300000_7.l0);
        ExtensionsKt.gone((RecyclerView) aObjectS119S0300000_7.l2);
    }

    public static final void onChanged$0(AObjectS119S0300000_7 aObjectS119S0300000_7, Object obj) {
        C339980DEj c339980DEj;
        String name;
        C0DJX c0djx;
        int size;
        PromotionProductStruct promotionInfo;
        PromotionProductBaseStruct baseInfo;
        ProductSpecInfoStruct specInfo;
        List<String> specSeqs;
        C339980DEj c339980DEj2;
        String name2;
        C339950DEg c339950DEg;
        Long effectivePrice;
        long jLongValue;
        Long effectivePrice2;
        long jLongValue2;
        long jLongValue3;
        SpecDetail specDetail = (SpecDetail) obj;
        Long lValueOf = null;
        if (((BaseCardDetailView) aObjectS119S0300000_7.l0).getPriceAndSalesView().getVisibility() == 0) {
            BaseCardDetailView baseCardDetailView = (BaseCardDetailView) aObjectS119S0300000_7.l0;
            if (baseCardDetailView.B) {
                View priceAndSalesView = baseCardDetailView.getPriceAndSalesView();
                Intrinsics.checkNotNull(priceAndSalesView, "null cannot be cast to non-null type com.bytedance.android.shopping.feed.widget.InFlowPriceAreaView");
                C339930DEe c339930DEe = (C339930DEe) priceAndSalesView;
                Integer num = c339930DEe.g;
                long jLongValue4 = 0;
                if (num != null) {
                    if (num.intValue() == 0) {
                        InFlowPriceViewV0 inFlowPriceViewV0 = c339930DEe.d;
                        if (inFlowPriceViewV0 != null) {
                            if (specDetail != null && (effectivePrice2 = specDetail.getEffectivePrice()) != null && effectivePrice2.longValue() > 0) {
                                Long marketPrice = specDetail.getMarketPrice();
                                if (marketPrice != null) {
                                    jLongValue2 = marketPrice.longValue();
                                } else {
                                    jLongValue2 = 0;
                                }
                                Long effectivePrice3 = specDetail.getEffectivePrice();
                                if (effectivePrice3 != null) {
                                    jLongValue3 = effectivePrice3.longValue();
                                } else {
                                    jLongValue3 = 0;
                                }
                                Long discountPrice = specDetail.getDiscountPrice();
                                if (discountPrice != null) {
                                    jLongValue4 = discountPrice.longValue();
                                }
                                inFlowPriceViewV0.LIZIZ(jLongValue3, jLongValue4, jLongValue2);
                                inFlowPriceViewV0.a.updatePrice(new ALambdaS891S0100000_7(inFlowPriceViewV0, 372));
                            } else {
                                inFlowPriceViewV0.LIZ();
                            }
                        }
                    } else if (num.intValue() == 1 && (c339950DEg = c339930DEe.c) != null) {
                        if (specDetail != null && (effectivePrice = specDetail.getEffectivePrice()) != null && effectivePrice.longValue() > 0) {
                            Long marketPrice2 = specDetail.getMarketPrice();
                            if (marketPrice2 != null) {
                                marketPrice2.longValue();
                            }
                            Long effectivePrice4 = specDetail.getEffectivePrice();
                            if (effectivePrice4 != null) {
                                jLongValue = effectivePrice4.longValue();
                            } else {
                                jLongValue = 0;
                            }
                            Long discountPrice2 = specDetail.getDiscountPrice();
                            if (discountPrice2 != null) {
                                jLongValue4 = discountPrice2.longValue();
                            }
                            c339950DEg.LIZJ(jLongValue, 0L, jLongValue4);
                            c339950DEg.a.updatePrice(AFLambdaS359S0000000_7.get$arr$(223));
                        } else {
                            c339950DEg.LIZIZ();
                        }
                    }
                }
            } else {
                View priceAndSalesView2 = baseCardDetailView.getPriceAndSalesView();
                Intrinsics.checkNotNull(priceAndSalesView2, "null cannot be cast to non-null type com.bytedance.android.shopping.product.flow.view.info.ProductFlowCardPriceAndSalesView");
                ((ProductFlowCardPriceAndSalesView) priceAndSalesView2).LIZ(specDetail);
            }
            AbstractC339970DEi cardHeaderView = ((BaseCardDetailView) aObjectS119S0300000_7.l0).getCardHeaderView();
            if (cardHeaderView != null && (c339980DEj2 = cardHeaderView.b) != null && c339980DEj2.f.getVisibility() == 0) {
                InFlowNumberBannerIndicatorView inFlowNumberBannerIndicatorView = c339980DEj2.f;
                if (specDetail != null) {
                    name2 = specDetail.getName();
                } else {
                    name2 = null;
                }
                inFlowNumberBannerIndicatorView.setDescription(name2);
            }
        } else {
            C0DJW c0djw = ((BaseCardDetailView) aObjectS119S0300000_7.l0).p;
            if (c0djw != null && c0djw.getVisibility() == 0) {
                BaseCardDetailView baseCardDetailView2 = (BaseCardDetailView) aObjectS119S0300000_7.l0;
                if (!baseCardDetailView2.B) {
                    C0DJW c0djw2 = baseCardDetailView2.p;
                    if ((c0djw2 instanceof C0DJX) && (c0djx = (C0DJX) c0djw2) != null) {
                        c0djx.setSpecPrice(specDetail);
                    }
                    AbstractC339970DEi cardHeaderView2 = ((BaseCardDetailView) aObjectS119S0300000_7.l0).getCardHeaderView();
                    if (cardHeaderView2 != null && (c339980DEj = cardHeaderView2.b) != null && c339980DEj.f.getVisibility() == 0) {
                        InFlowNumberBannerIndicatorView inFlowNumberBannerIndicatorView2 = c339980DEj.f;
                        if (specDetail != null) {
                            name = specDetail.getName();
                        } else {
                            name = null;
                        }
                        inFlowNumberBannerIndicatorView2.setDescription(name);
                    }
                }
            }
        }
        Promotion promotionLJFF = ((C0DE8) aObjectS119S0300000_7.l1).LJFF();
        if (promotionLJFF != null && (promotionInfo = promotionLJFF.getPromotionInfo()) != null && (baseInfo = promotionInfo.getBaseInfo()) != null && (specInfo = baseInfo.getSpecInfo()) != null && (specSeqs = specInfo.getSpecSeqs()) != null) {
            size = specSeqs.size();
        } else {
            size = 0;
        }
        ProductFeedViewModel productFeedViewModel = (ProductFeedViewModel) aObjectS119S0300000_7.l2;
        if (productFeedViewModel.B == null) {
            productFeedViewModel.B = new SkuRestoreState(size);
        }
        String[] strArr = new String[size];
        for (int i = 0; i < size; i++) {
            strArr[i] = null;
        }
        if (size > 0) {
            if (specDetail != null) {
                lValueOf = Long.valueOf(specDetail.getSpecDetailId());
            }
            strArr[0] = String.valueOf(lValueOf);
        }
        SkuRestoreState skuRestoreState = ((ProductFeedViewModel) aObjectS119S0300000_7.l2).B;
        if (skuRestoreState != null) {
            skuRestoreState.saveSelectedSpec(strArr, Long.valueOf(size), null, null, null, null, 1);
        }
    }

    public AObjectS119S0300000_7(Object obj, Object obj2, Object obj3, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
    }
}
