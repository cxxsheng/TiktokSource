package X;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ViewFlipper;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.BtmItemBuilder;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncCacheInflater;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductBaseStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct;
import com.bytedance.android.ec.opt.asyncInflate.ICachedAsyncInflater;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.shopping.anchorv3.AnchorV3Param;
import com.bytedance.android.shopping.api.IEShoppingService;
import com.bytedance.android.shopping.api.IInflowFeedCouponUrgeView;
import com.bytedance.android.shopping.feed.adapter.ProductFeedAdapter;
import com.bytedance.android.shopping.feed.event.FeedProductEventTracker;
import com.bytedance.android.shopping.feed.photofindsimilar.enums.InflowMainCardLocationType;
import com.bytedance.android.shopping.feed.utils.ProductFeedActionHelper;
import com.bytedance.android.shopping.feed.viewmodel.ProductFeedViewModel;
import com.bytedance.android.shopping.feed.widget.BaseCardDetailView;
import com.bytedance.android.shopping.widget.banner.BannerRecyclerView;
import com.bytedance.android.ui.base.widget.viewflipper.ECViewFlipper;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.ss.android.ugc.aweme.R;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DEL, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DEL extends C0DEN<C0DCT<PromotionProductStruct>> implements InterfaceC340530DGm {
    public boolean i;

    @Override // X.C0DEN, com.bytedance.jedi.ext.adapter.JediSimpleViewHolder, com.bytedance.jedi.ext.adapter.JediViewHolder, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.C0DEN, com.bytedance.jedi.ext.adapter.JediViewHolder, com.bytedance.jedi.ext.adapter.multitype.MultiTypeViewHolder
    public final void attachToWindow() {
        BaseCardDetailView baseCardDetailView;
        super.attachToWindow();
        if (getLayoutPosition() == 0) {
            View view = this.itemView;
            if ((view instanceof C0DEP) && (baseCardDetailView = (BaseCardDetailView) view) != null) {
                AbstractC339970DEi cardHeaderView = baseCardDetailView.getCardHeaderView();
                Intrinsics.checkNotNull(cardHeaderView, "null cannot be cast to non-null type com.bytedance.android.shopping.feed.widget.MainProductCardHeaderView");
                C0DEY c0dey = (C0DEY) cardHeaderView;
                ViewFlipper viewFlipper = c0dey.n;
                if (viewFlipper != null) {
                    viewFlipper.startFlipping();
                }
                if (c0dey.E != 0) {
                    ECViewFlipper eCViewFlipper = c0dey.B;
                    if (eCViewFlipper != null) {
                        eCViewFlipper.startFlipping();
                        return;
                    }
                    return;
                }
                ECViewFlipper eCViewFlipper2 = c0dey.o;
                if (eCViewFlipper2 == null) {
                    return;
                }
                eCViewFlipper2.startFlipping();
            }
        }
    }

    @Override // com.bytedance.jedi.ext.adapter.JediViewHolder, com.bytedance.jedi.ext.adapter.multitype.MultiTypeViewHolder
    public final void detachFromWindow() {
        BaseCardDetailView baseCardDetailView;
        BaseCardDetailView baseCardDetailView2;
        IInflowFeedCouponUrgeView iInflowFeedCouponUrgeView;
        super.detachFromWindow();
        if (getLayoutPosition() == 0) {
            View view = this.itemView;
            if (view instanceof C0DEP) {
                baseCardDetailView = (BaseCardDetailView) view;
            } else {
                baseCardDetailView = null;
            }
            if (baseCardDetailView != null) {
                AbstractC339970DEi cardHeaderView = baseCardDetailView.getCardHeaderView();
                Intrinsics.checkNotNull(cardHeaderView, "null cannot be cast to non-null type com.bytedance.android.shopping.feed.widget.MainProductCardHeaderView");
                ((C0DEY) cardHeaderView).LIZLLL();
            }
            View view2 = this.itemView;
            if ((view2 instanceof C0DEP) && (baseCardDetailView2 = (BaseCardDetailView) view2) != null) {
                AbstractC339970DEi cardHeaderView2 = baseCardDetailView2.getCardHeaderView();
                Intrinsics.checkNotNull(cardHeaderView2, "null cannot be cast to non-null type com.bytedance.android.shopping.feed.widget.MainProductCardHeaderView");
                C0DEY c0dey = (C0DEY) cardHeaderView2;
                c0dey.getClass();
                IEShoppingService iEShoppingService = (IEShoppingService) ECSdk.INSTANCE.getService(IEShoppingService.class);
                if (iEShoppingService != null && iEShoppingService.shouldShowSaasCouponUrge() && (iInflowFeedCouponUrgeView = c0dey.D) != null) {
                    iInflowFeedCouponUrgeView.stopCountDown();
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:133:0x023c  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x025a  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0285  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0293  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x029d A[Catch: all -> 0x02c5, TRY_ENTER, TryCatch #0 {all -> 0x02c5, blocks: (B:152:0x0295, B:155:0x029d, B:157:0x02ab, B:158:0x02ae, B:159:0x02b3, B:161:0x02c1), top: B:304:0x0295 }] */
    /* JADX WARN: Removed duplicated region for block: B:159:0x02b3 A[Catch: all -> 0x02c5, TryCatch #0 {all -> 0x02c5, blocks: (B:152:0x0295, B:155:0x029d, B:157:0x02ab, B:158:0x02ae, B:159:0x02b3, B:161:0x02c1), top: B:304:0x0295 }] */
    /* JADX WARN: Removed duplicated region for block: B:185:0x031d  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x032c  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0337  */
    @Override // com.bytedance.jedi.ext.adapter.JediSimpleViewHolder
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onBind(java.lang.Object r13) {
        /*
            Method dump skipped, instructions count: 1284
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0DEL.onBind(java.lang.Object):void");
    }

    @Override // X.InterfaceC340530DGm
    public final void LLLLIIIILLL(float f, boolean z) {
        AnchorV3Param anchorV3ParamAl1;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        LottieAnimationView lottieAnimationView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        C339980DEj videoProductFeedBanner;
        BannerRecyclerView viewPager;
        View childAt;
        C339980DEj videoProductFeedBanner2;
        BannerRecyclerView viewPager2;
        View childAt2;
        ProductFeedViewModel productFeedViewModel;
        C0DEP c0dep;
        BaseCardDetailView baseCardDetailView = this.c;
        if ((baseCardDetailView instanceof BaseCardDetailView) && baseCardDetailView != null) {
            baseCardDetailView.setTransitionFactor(f);
        }
        BaseCardDetailView baseCardDetailView2 = this.c;
        if ((baseCardDetailView2 instanceof C0DEP) && (c0dep = (C0DEP) baseCardDetailView2) != null) {
            c0dep.setHeaderInfoViewAlpha(f);
        }
        BaseCardDetailView baseCardDetailView3 = this.c;
        if ((baseCardDetailView3 instanceof C0DEP) && baseCardDetailView3 != null) {
            C0DE8 anchorInflowFeedItem = baseCardDetailView3.getAnchorInflowFeedItem();
            if (anchorInflowFeedItem != null && (productFeedViewModel = anchorInflowFeedItem.LJIJ) != null) {
                anchorV3ParamAl1 = productFeedViewModel.al1();
            } else {
                anchorV3ParamAl1 = null;
            }
            if (C0DAA.LIZ(anchorV3ParamAl1) && C0DCA.LIZ()) {
                AbstractC339970DEi cardHeaderView = baseCardDetailView3.getCardHeaderView();
                int i = 0;
                if (cardHeaderView != null && (videoProductFeedBanner2 = cardHeaderView.getVideoProductFeedBanner()) != null && (viewPager2 = videoProductFeedBanner2.getViewPager()) != null && (childAt2 = viewPager2.getChildAt(0)) != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(childAt2, R.id.lg3);
                } else {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
                }
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof LottieAnimationView) {
                    lottieAnimationView = (LottieAnimationView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                } else {
                    lottieAnimationView = null;
                }
                AbstractC339970DEi cardHeaderView2 = baseCardDetailView3.getCardHeaderView();
                if (cardHeaderView2 != null && (videoProductFeedBanner = cardHeaderView2.getVideoProductFeedBanner()) != null && (viewPager = videoProductFeedBanner.getViewPager()) != null && (childAt = viewPager.getChildAt(0)) != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(childAt, R.id.lgy);
                } else {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
                }
                if (!z) {
                    if (lottieAnimationView != null && lottieAnimationView.getVisibility() == 0) {
                        lottieAnimationView.setVisibility(8);
                        lottieAnimationView.cancelAnimation();
                        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setBackground(null);
                            return;
                        }
                        return;
                    }
                    return;
                }
                if (f <= 0.0f || f >= 1.0f) {
                    i = 8;
                }
                if (lottieAnimationView == null) {
                    return;
                }
                lottieAnimationView.setVisibility(i);
                if (i == 0) {
                    if (lottieAnimationView.isAnimating()) {
                        return;
                    }
                    lottieAnimationView.playAnimation();
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 == null) {
                        return;
                    }
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#80000000"));
                    return;
                }
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setBackground(null);
                }
                lottieAnimationView.cancelAnimation();
            }
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C0DEL(ViewGroup viewGroup, AbstractC334310Cws fragment, ProductFeedAdapter adapter) throws Exception {
        BaseCardDetailView c0dep;
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        Context context = viewGroup.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        if (C337190D3q.LIZ()) {
            View view = ShoppingAsyncCacheInflater.Companion.get(context).getView("ec_commerce_main_feed_product_detail_card_view", new ICachedAsyncInflater.ViewCreator() { // from class: X.0DFr
                @Override // com.bytedance.android.ec.opt.asyncInflate.ICachedAsyncInflater.ViewCreator
                public final View createView(Activity activity) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    return new C0DEP(activity);
                }
            });
            Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.bytedance.android.shopping.feed.widget.MainProductCardDetailView");
            c0dep = (BaseCardDetailView) view;
        } else {
            c0dep = new C0DEP(context);
        }
        super(fragment, adapter, c0dep);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C0DEN, com.bytedance.jedi.ext.adapter.JediSimpleViewHolder
    public final void onBind(Object obj, int i, List list) {
        String promotionId;
        C0DEP c0dep;
        C0DEP c0dep2;
        PromotionProductBaseStruct baseInfo;
        PromotionProductBaseStruct baseInfo2;
        C0DCT item = (C0DCT) obj;
        Intrinsics.checkNotNullParameter(item, "item");
        PromotionProductStruct promotionProductStruct = (PromotionProductStruct) item.LIZIZ;
        if (promotionProductStruct != null && (baseInfo2 = promotionProductStruct.getBaseInfo()) != null && baseInfo2.isSoldOut() && !h2().ll1() && !h2().Zk1()) {
            return;
        }
        ProductFeedViewModel productFeedViewModelH2 = h2();
        PromotionProductStruct promotionProductStruct2 = (PromotionProductStruct) item.LIZIZ;
        if (promotionProductStruct2 == null || (baseInfo = promotionProductStruct2.getBaseInfo()) == null || (promotionId = baseInfo.getPromotionId()) == null) {
            promotionId = GeckoXAdapter.INVALID_BUCKET_ID;
        }
        C0DE8 c0de8LIZIZ = C0DBO.LIZIZ(productFeedViewModelH2, promotionId, item);
        this.e = c0de8LIZIZ;
        String strLLLLL = this.b.LLLLL();
        Intrinsics.checkNotNullParameter(strLLLLL, "<set-?>");
        c0de8LIZIZ.LJJIIJZLJL = strLLLLL;
        C0DE8 c0de8 = this.e;
        if (c0de8 != null) {
            c0de8.LJIL = i;
        }
        if (i > 0) {
            View view = this.itemView;
            if ((view instanceof C0DEP) && (c0dep2 = (C0DEP) view) != null) {
                c0dep2.setProductAttentionVisible(true);
            }
        } else {
            View view2 = this.itemView;
            if ((view2 instanceof C0DEP) && (c0dep = (C0DEP) view2) != null) {
                c0dep.setProductAttentionVisible(false);
            }
        }
        h2().d = this.e;
        super.onBind(item, i, list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C0DEN
    public final void i2(View view, String str, String str2, String str3) {
        ProductFeedViewModel productFeedViewModel;
        String productId;
        PromotionProductBaseStruct baseInfo;
        Intrinsics.checkNotNullParameter(view, "view");
        C0DE8 c0de8 = this.e;
        if (c0de8 != null && (productFeedViewModel = c0de8.LJIJ) != null) {
            PromotionProductStruct promotionProductStruct = (PromotionProductStruct) ((C0DCT) getItem()).LIZIZ;
            if (promotionProductStruct != null && (baseInfo = promotionProductStruct.getBaseInfo()) != null) {
                productId = baseInfo.getProductId();
            } else {
                productId = null;
            }
            productFeedViewModel.V = productId;
        }
        FeedProductEventTracker feedProductEventTracker = FeedProductEventTracker.LIZ;
        C0DE8 c0de82 = this.e;
        Boolean bool = Boolean.TRUE;
        Context context = this.itemView.getContext();
        feedProductEventTracker.getClass();
        FeedProductEventTracker.LJIIJJI(c0de82, str2, null, null, bool, context, null);
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        BtmItemBuilder btmItemBuilder = new BtmItemBuilder("a1.b7365.c4701.d5727", Boolean.FALSE);
        btmItemBuilder.withView(view);
        btmSDK.createBtmId(btmItemBuilder.build());
        if (!Intrinsics.areEqual(str2, "blank") && !Intrinsics.areEqual(str2, "pic")) {
            if (str2 == null) {
                ProductFeedActionHelper.LJII(view, this.e, str, str2, null, null, 112);
                return;
            }
            return;
        }
        C0DEM.LIZ(this.e, str2, "a1.b7365.c4701.d5727", InflowMainCardLocationType.HALF.getType(), this.c, null);
    }
}
