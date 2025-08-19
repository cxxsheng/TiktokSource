package X;

import Y.ACListenerS8S0300000_7;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.anchorv3.repository.dto.InnerFlowPageStyleDTO;
import com.bytedance.android.shopping.anchorv3.repository.dto.PageStyle;
import com.bytedance.android.shopping.feed.event.FeedProductEventTracker;
import com.bytedance.android.shopping.feed.viewmodel.ProductFeedViewModel;
import com.bytedance.android.shopping.feed.widget.BaseCardDetailView;
import com.bytedance.android.shopping.widget.banner.BannerRecyclerView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DEP, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DEP extends BaseCardDetailView {
    public static final /* synthetic */ int Q = 0;
    public ViewGroup P;

    public final ViewGroup getSkeletonView() {
        return this.P;
    }

    @Override // com.bytedance.android.shopping.feed.widget.BaseCardDetailView
    public final void LJ() {
        FeedProductEventTracker feedProductEventTracker = FeedProductEventTracker.LIZ;
        Context context = getContext();
        feedProductEventTracker.getClass();
        FeedProductEventTracker.LJJIIJ(context, "click_inflow_similar_tab", "product_info", true);
    }

    public final void setSkeletonView(ViewGroup viewGroup) {
        this.P = viewGroup;
    }

    public final void setHeaderInfoViewAlpha(float f) {
        AbstractC339970DEi cardHeaderView = getCardHeaderView();
        Intrinsics.checkNotNull(cardHeaderView, "null cannot be cast to non-null type com.bytedance.android.shopping.feed.widget.MainProductCardHeaderView");
        ((C0DEY) cardHeaderView).setInfoViewTransitionAlpha(f);
    }

    public final void setProductAttentionVisible(boolean z) {
        AbstractC339970DEi cardHeaderView = getCardHeaderView();
        Intrinsics.checkNotNull(cardHeaderView, "null cannot be cast to non-null type com.bytedance.android.shopping.feed.widget.MainProductCardHeaderView");
        ((C0DEY) cardHeaderView).setProductAttentionVisible(z);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0DEP(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        setCardHeaderView(new C0DEY(context));
        getHeaderViewContainer().addView(getCardHeaderView(), new FrameLayout.LayoutParams(-1, -2));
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.f.w.MainProductCardDetailView", "com_bytedance_android_shopping_feed_widget_MainProductCardDetailView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LJIIIIZZ(int i) {
        C339980DEj videoProductFeedBanner;
        BannerRecyclerView viewPager;
        View childAt;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        C339980DEj videoProductFeedBanner2;
        C0DIW c0diw;
        AbstractC339970DEi cardHeaderView = getCardHeaderView();
        if (cardHeaderView != null && (videoProductFeedBanner2 = cardHeaderView.getVideoProductFeedBanner()) != null) {
            RecyclerView.Adapter<C341030DIk> adapter = videoProductFeedBanner2.b;
            if ((adapter instanceof C0DIW) && (c0diw = (C0DIW) adapter) != null) {
                c0diw.e = Integer.valueOf(i);
            }
        }
        AbstractC339970DEi cardHeaderView2 = getCardHeaderView();
        if (cardHeaderView2 != null && (videoProductFeedBanner = cardHeaderView2.getVideoProductFeedBanner()) != null && (viewPager = videoProductFeedBanner.getViewPager()) != null && (childAt = viewPager.getChildAt(0)) != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(childAt, R.id.lgx)) != null) {
            ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.width = i;
            }
            ViewGroup.LayoutParams layoutParams2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
            if (layoutParams2 != null) {
                layoutParams2.height = i;
            }
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.requestLayout();
        }
    }

    public final void LJIIIZ(int i) {
        C339980DEj videoProductFeedBanner;
        BannerRecyclerView viewPager;
        View childAt;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        C339980DEj videoProductFeedBanner2;
        C0DIW c0diw;
        AbstractC339970DEi cardHeaderView = getCardHeaderView();
        if (cardHeaderView != null && (videoProductFeedBanner2 = cardHeaderView.getVideoProductFeedBanner()) != null) {
            RecyclerView.Adapter<C341030DIk> adapter = videoProductFeedBanner2.b;
            if ((adapter instanceof C0DIW) && (c0diw = (C0DIW) adapter) != null) {
                c0diw.f = Integer.valueOf(i);
            }
        }
        AbstractC339970DEi cardHeaderView2 = getCardHeaderView();
        if (cardHeaderView2 != null && (videoProductFeedBanner = cardHeaderView2.getVideoProductFeedBanner()) != null && (viewPager = videoProductFeedBanner.getViewPager()) != null && (childAt = viewPager.getChildAt(0)) != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(childAt, R.id.gdn)) != null) {
            ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.height = i;
            }
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.requestLayout();
        }
    }

    @Override // com.bytedance.android.shopping.feed.widget.BaseCardDetailView
    public final void LIZIZ(Function3<? super View, ? super String, ? super String, Unit> detailOnClickListener, C0DE8 c0de8) {
        ViewTreeObserver viewTreeObserver;
        InnerFlowPageStyleDTO innerFlowPageStyleDTO;
        PageStyle pageStyle;
        ProductFeedViewModel viewModel;
        InnerFlowPageStyleDTO innerFlowPageStyleDTO2;
        PageStyle pageStyle2;
        ProductFeedViewModel viewModel2;
        Intrinsics.checkNotNullParameter(detailOnClickListener, "detailOnClickListener");
        getPriceAndSalesView().setVisibility(0);
        getPriceContainer().setVisibility(0);
        getBarContainer().setVisibility(0);
        getExtraInfoContainer().setVisibility(0);
        getDiscountInfoContainer().setVisibility(0);
        getProductTitleView().setVisibility(0);
        getBottomBarView().setVisibility(0);
        ViewGroup viewGroup = this.P;
        if (viewGroup != null) {
            viewGroup.setVisibility(8);
        }
        super.LIZIZ(detailOnClickListener, c0de8);
        ProductFeedViewModel viewModel3 = getViewModel();
        if (viewModel3 != null && (innerFlowPageStyleDTO = viewModel3.z) != null && (pageStyle = innerFlowPageStyleDTO.getPageStyle()) != null && pageStyle.getSearchPdtSwitch() == 1 && (viewModel = getViewModel()) != null && (innerFlowPageStyleDTO2 = viewModel.z) != null && (pageStyle2 = innerFlowPageStyleDTO2.getPageStyle()) != null && pageStyle2.getSearchPdtStyle() == 1 && (viewModel2 = getViewModel()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.h, new ACListenerS8S0300000_7(this, viewModel2, c0de8, 16));
            getSameProductEntrance().setVisibility(0);
            getProductTitleDivider().setVisibility(0);
        } else {
            getSameProductEntrance().setVisibility(8);
            getProductTitleDivider().setVisibility(8);
        }
        C0DEO c0deo = new C0DEO(this);
        if (C337520D4x.LJ(C337520D4x.LIZIZ()) && (viewTreeObserver = getViewTreeObserver()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(viewTreeObserver, c0deo);
        }
    }
}
