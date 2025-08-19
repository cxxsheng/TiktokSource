package X;

import Y.ACListenerS8S0300000_7;
import android.content.Context;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.anchorv3.repository.dto.FeedCardStyle;
import com.bytedance.android.shopping.anchorv3.repository.dto.InnerFlowPageStyleDTO;
import com.bytedance.android.shopping.anchorv3.repository.dto.PageStyle;
import com.bytedance.android.shopping.feed.event.FeedProductEventTracker;
import com.bytedance.android.shopping.feed.viewmodel.ProductFeedViewModel;
import com.bytedance.android.shopping.feed.widget.BaseCardDetailView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0DEQ, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DEQ extends BaseCardDetailView {
    public static final /* synthetic */ int P = 0;

    @Override // com.bytedance.android.shopping.feed.widget.BaseCardDetailView
    public final void LJ() {
        FeedProductEventTracker feedProductEventTracker = FeedProductEventTracker.LIZ;
        Context context = getContext();
        feedProductEventTracker.getClass();
        FeedProductEventTracker.LJJIIJ(context, "click_inflow_similar_tab", null, true);
    }

    @Override // com.bytedance.android.shopping.feed.widget.BaseCardDetailView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.f.w.GuessULikeProductCardDetailView", "com_bytedance_android_shopping_feed_widget_GuessULikeProductCardDetailView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0DEQ(Context context) {
        ProductFeedViewModel viewModel;
        InnerFlowPageStyleDTO innerFlowPageStyleDTO;
        FeedCardStyle feedCardStyle;
        Integer cardSpacing;
        LinearLayout.LayoutParams layoutParams;
        LinearLayout.LayoutParams layoutParams2;
        LinearLayout.LayoutParams layoutParams3;
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        setCardHeaderView(new C0DEZ(context));
        getHeaderViewContainer().addView(getCardHeaderView(), new FrameLayout.LayoutParams(-1, -2));
        if (!this.B && (viewModel = getViewModel()) != null && (innerFlowPageStyleDTO = viewModel.z) != null && (feedCardStyle = innerFlowPageStyleDTO.getFeedCardStyle()) != null && (cardSpacing = feedCardStyle.getCardSpacing()) != null && cardSpacing.intValue() == 1) {
            ViewGroup.LayoutParams layoutParams4 = getPriceAndSalesView().getLayoutParams();
            if (layoutParams4 instanceof LinearLayout.LayoutParams) {
                layoutParams = (LinearLayout.LayoutParams) layoutParams4;
            } else {
                layoutParams = null;
            }
            if (layoutParams != null) {
                layoutParams.topMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            }
            ViewGroup.LayoutParams layoutParams5 = getProductTitleView().getLayoutParams();
            if ((layoutParams5 instanceof LinearLayout.LayoutParams) && (layoutParams3 = (LinearLayout.LayoutParams) layoutParams5) != null) {
                layoutParams3.topMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            }
            ViewGroup.LayoutParams layoutParams6 = getBottomBarView().getLayoutParams();
            if ((layoutParams6 instanceof LinearLayout.LayoutParams) && (layoutParams2 = (LinearLayout.LayoutParams) layoutParams6) != null) {
                float f = 12;
                layoutParams2.topMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                layoutParams2.bottomMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            }
        }
    }

    @Override // com.bytedance.android.shopping.feed.widget.BaseCardDetailView
    public final void LIZIZ(Function3<? super View, ? super String, ? super String, Unit> detailOnClickListener, C0DE8 c0de8) {
        ProductFeedViewModel productFeedViewModel;
        PageStyle pageStyle;
        InnerFlowPageStyleDTO innerFlowPageStyleDTO;
        PageStyle pageStyle2;
        InnerFlowPageStyleDTO innerFlowPageStyleDTO2;
        FeedCardStyle feedCardStyle;
        Integer cardSpacing;
        LinearLayout.LayoutParams layoutParams;
        LinearLayout.LayoutParams layoutParams2;
        LinearLayout.LayoutParams layoutParams3;
        Intrinsics.checkNotNullParameter(detailOnClickListener, "detailOnClickListener");
        super.LIZIZ(detailOnClickListener, c0de8);
        if (c0de8 != null && (productFeedViewModel = c0de8.LJIJ) != null) {
            if (!this.B && (innerFlowPageStyleDTO2 = productFeedViewModel.z) != null && (feedCardStyle = innerFlowPageStyleDTO2.getFeedCardStyle()) != null && (cardSpacing = feedCardStyle.getCardSpacing()) != null && cardSpacing.intValue() == 1) {
                ViewGroup.LayoutParams layoutParams4 = getPriceAndSalesView().getLayoutParams();
                if (layoutParams4 instanceof LinearLayout.LayoutParams) {
                    layoutParams = (LinearLayout.LayoutParams) layoutParams4;
                } else {
                    layoutParams = null;
                }
                if (layoutParams != null) {
                    layoutParams.topMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                }
                ViewGroup.LayoutParams layoutParams5 = getProductTitleView().getLayoutParams();
                if ((layoutParams5 instanceof LinearLayout.LayoutParams) && (layoutParams3 = (LinearLayout.LayoutParams) layoutParams5) != null) {
                    layoutParams3.topMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                }
                ViewGroup.LayoutParams layoutParams6 = getBottomBarView().getLayoutParams();
                if ((layoutParams6 instanceof LinearLayout.LayoutParams) && (layoutParams2 = (LinearLayout.LayoutParams) layoutParams6) != null) {
                    float f = 12;
                    layoutParams2.topMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    layoutParams2.bottomMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                }
            }
            InnerFlowPageStyleDTO innerFlowPageStyleDTO3 = productFeedViewModel.z;
            if (innerFlowPageStyleDTO3 != null && (pageStyle = innerFlowPageStyleDTO3.getPageStyle()) != null && pageStyle.isGuessULikeShowSearchPdt() && (innerFlowPageStyleDTO = productFeedViewModel.z) != null && (pageStyle2 = innerFlowPageStyleDTO.getPageStyle()) != null && pageStyle2.getSearchPdtStyle() == 1) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.h, new ACListenerS8S0300000_7(this, productFeedViewModel, c0de8, 16));
                getSameProductEntrance().setVisibility(0);
                getProductTitleDivider().setVisibility(0);
            } else {
                getSameProductEntrance().setVisibility(8);
                getProductTitleDivider().setVisibility(8);
            }
        }
    }
}
