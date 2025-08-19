package X;

import Y.ACListenerS42S0100000_4;
import android.content.Context;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.model.inflowfeed.Promotion;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductBaseStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductPrivilegesStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductServiceStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.feed.widget.SellPointView;
import com.bytedance.android.shopping.feed.widget.TinyCardPriceView;
import com.bytedance.android.shopping.product.flow.view.info.ProductFlowCardTitleView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0DC2, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DC2 extends C0DC3 {
    public Function2<? super Integer, ? super View, Unit> k;
    public Function3<? super C0DE8, ? super Integer, ? super View, Unit> l;

    public final void setBuyButtonClickListener(Function3<? super C0DE8, ? super Integer, ? super View, Unit> buyButtonOnClickListener) {
        Intrinsics.checkNotNullParameter(buyButtonOnClickListener, "buyButtonOnClickListener");
        this.l = buyButtonOnClickListener;
    }

    public final void setEnterProductDetailListener(Function2<? super Integer, ? super View, Unit> detailOnClickListener) {
        Intrinsics.checkNotNullParameter(detailOnClickListener, "detailOnClickListener");
        this.k = detailOnClickListener;
    }

    @Override // X.C0DC3, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sh.f.pro104.doublefeedproductcard.v.DoubleFeedSameProductCardView", "com_bytedance_android_shopping_feed_productcard_doublefeedproductcard_view_DoubleFeedSameProductCardView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0DC2(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        TextView buyButtonView = getBuyButtonView();
        if (buyButtonView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(buyButtonView, new ACListenerS42S0100000_4(this, 42));
        }
        View productCardRootView = getProductCardRootView();
        if (productCardRootView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(productCardRootView, new AbstractViewOnClickListenerC324150CgU() { // from class: X.08S8
                {
                    super(null, null, 3);
                }

                @Override // X.AbstractViewOnClickListenerC324150CgU
                public final void LIZ(View v) {
                    int i;
                    Intrinsics.checkNotNullParameter(v, "v");
                    C0DC2 c0dc2 = this.g;
                    Function2<? super Integer, ? super View, Unit> function2 = c0dc2.k;
                    if (function2 != null) {
                        C0DE8 anchorInflowFeedItem = c0dc2.getAnchorInflowFeedItem();
                        if (anchorInflowFeedItem != null) {
                            i = anchorInflowFeedItem.LJIL;
                        } else {
                            i = 0;
                        }
                        function2.invoke(Integer.valueOf(i), v);
                    }
                }
            });
        }
        getServiceView().setVisibility(0);
        getServiceView().setDividerDrawableRes(R.drawable.__res_0x7f0811b0);
        ProductFlowCardTitleView productTitle = getProductTitle();
        if (productTitle != null) {
            int imageSize = getImageSize() + C1385705Ns.LIZ(getImageSize() - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 20, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), productTitle.getTextview(), getTestText()) + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 74, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            View productCardRootView2 = getProductCardRootView();
            ViewGroup.LayoutParams layoutParams = productCardRootView2 != null ? productCardRootView2.getLayoutParams() : null;
            if ((layoutParams instanceof ViewGroup.LayoutParams) && layoutParams != null) {
                layoutParams.height = imageSize;
                View productCardRootView3 = getProductCardRootView();
                if (productCardRootView3 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(productCardRootView3, layoutParams);
                }
            }
        }
    }

    @Override // X.C0DC3
    public final void LIZ(C0DE8 c0de8) {
        PromotionProductPrivilegesStruct privilegeInfo;
        List<PromotionProductServiceStruct> services;
        Long sales;
        Promotion promotionLJFF;
        Promotion promotionLJFF2;
        PromotionProductStruct promotionInfo;
        TinyCardPriceView priceView;
        super.LIZ(c0de8);
        PromotionProductStruct promotionInfo2 = null;
        if (c0de8 != null && (promotionLJFF2 = c0de8.LJFF()) != null && (promotionInfo = promotionLJFF2.getPromotionInfo()) != null && (priceView = getPriceView()) != null) {
            priceView.LIZ(promotionInfo);
        }
        C0DE8 anchorInflowFeedItem = getAnchorInflowFeedItem();
        if (anchorInflowFeedItem != null && (promotionLJFF = anchorInflowFeedItem.LJFF()) != null) {
            promotionInfo2 = promotionLJFF.getPromotionInfo();
        }
        if (promotionInfo2 != null && (privilegeInfo = promotionInfo2.getPrivilegeInfo()) != null && (services = privilegeInfo.getServices()) != null) {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(services, 10));
            Iterator<T> it = services.iterator();
            while (it.hasNext()) {
                arrayList.add(((PromotionProductServiceStruct) it.next()).getTitle());
            }
            PromotionProductBaseStruct baseInfo = promotionInfo2.getBaseInfo();
            if (baseInfo != null && (sales = baseInfo.getSales()) != null && sales.longValue() > 0) {
                long jLongValue = sales.longValue();
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                arrayList.add(0, PluginResourcesKt.string(context, R.string.__res_0x7f1182ea, C345000DXr.LIZ(jLongValue)));
            }
            getServiceView().LIZ(arrayList);
        }
        SellPointView sellPointView = getSellPointView();
        if (sellPointView != null && sellPointView.getChildCount() == 0) {
            ProductFlowCardTitleView productTitle = getProductTitle();
            if (productTitle != null) {
                productTitle.setMaxLine(2);
            }
        } else {
            ProductFlowCardTitleView productTitle2 = getProductTitle();
            if (productTitle2 != null) {
                productTitle2.setMaxLine(1);
            }
        }
        SellPointView sellPointView2 = getSellPointView();
        if (sellPointView2 != null && sellPointView2.getChildCount() > 0) {
            SellPointView sellPointView3 = getSellPointView();
            if (sellPointView3 != null) {
                sellPointView3.setVisibility(0);
                return;
            }
            return;
        }
        SellPointView sellPointView4 = getSellPointView();
        if (sellPointView4 == null) {
            return;
        }
        sellPointView4.setVisibility(8);
    }
}
