package X;

import Y.ACListenerS70S0100000_33;
import Y.AUListenerS192S0100000_4;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.dux.font.DuxFontHelper;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.common.widget.VerticalViewPager;
import com.ss.android.ugc.aweme.detail.extensions.ui.DetailAwemeQModel;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenterKt;
import com.ss.android.ugc.aweme.payment.trackevent.EntRightType;
import com.ss.android.ugc.aweme.payment.trackevent.FeedBottomRightButtonStatus;
import com.ss.android.ugc.aweme.profile.util.extensions.UtilityKotlinExtentionsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.ugc.aweme.ItemEntRightDetail;
import com.ss.ugc.aweme.ItemEntRightInfo;
import com.ss.ugc.aweme.SeriesStructV2;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0tzR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1690740tzR extends QPresenter {
    public static final /* synthetic */ int d = 0;
    public View a;
    public Aweme b;
    public final C1690750tzS c = new InterfaceC2287261EXx() { // from class: X.0tzS
        @Override // X.InterfaceC2287261EXx
        public final /* synthetic */ void RR() {
        }

        @Override // X.InterfaceC2287261EXx
        public final /* synthetic */ void onCurrentPageDataChanged() {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public final void onPageScrollStateChanged(int i) {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public final void onPageScrolled(int i, float f, int i2) {
        }

        @Override // X.InterfaceC2287261EXx, androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public final void onPageSelected(int i) {
            SeriesStructV2 seriesStructV2;
            View view;
            SeriesStructV2 seriesStructV22;
            Aweme aweme = this.a.b;
            if (aweme != null && (seriesStructV2 = aweme.seriesInfo) != null && C1694940u6D.LJIIJ(seriesStructV2)) {
                Aweme aweme2 = this.a.b;
                if ((aweme2 != null && (seriesStructV22 = aweme2.seriesInfo) != null && C1694940u6D.LJIIJJI(seriesStructV22)) || (view = this.a.a) == null) {
                    return;
                }
                UtilityKotlinExtentionsKt.LJ(view, false);
            }
        }
    };

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        FragmentActivity fragmentActivity;
        VerticalViewPager viewPager;
        super.onUnBind();
        Context context = QPresenterKt.getContext(this);
        if (context instanceof FragmentActivity) {
            fragmentActivity = (FragmentActivity) context;
        } else {
            fragmentActivity = null;
        }
        BaseListFragmentPanel baseListFragmentPanelT = T(fragmentActivity);
        if (baseListFragmentPanelT != null && (viewPager = baseListFragmentPanelT.getViewPager()) != null) {
            viewPager.LJJIJIL(this.c);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final BaseListFragmentPanel T(FragmentActivity fragmentActivity) {
        if (!(fragmentActivity instanceof AnonymousClass1463)) {
            return null;
        }
        AbstractC1979207iN abstractC1979207iNLLIFFJFJJ = ((AnonymousClass1463) fragmentActivity).LLIFFJFJJ();
        if (!(abstractC1979207iNLLIFFJFJJ instanceof BaseListFragmentPanel)) {
            return null;
        }
        return (BaseListFragmentPanel) abstractC1979207iNLLIFFJFJJ;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        FragmentActivity fragmentActivity;
        VideoItemParams videoItemParams;
        boolean z;
        FeedParam feedParamLJJ;
        String eventType;
        SeriesStructV2 seriesStructV2;
        Aweme aweme;
        SeriesStructV2 seriesStructV22;
        VerticalViewPager viewPager;
        FeedParam feedParamLJJ2;
        ItemEntRightInfo itemEntRightInfo;
        List<ItemEntRightDetail> list;
        IFeedViewHolder currentViewHolderP;
        this.a = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.tm8);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.b_6_res_0x7f0a12c8);
        if (textView != null) {
            textView.setTypeface(DuxFontHelper.INSTANCE.getFontSync(QPresenterKt.getContext(this), "DouyinSansBold.otf", "dux_typeface"));
        }
        if (!(qModel instanceof DetailAwemeQModel)) {
            return;
        }
        DetailAwemeQModel detailAwemeQModel = (DetailAwemeQModel) qModel;
        if (detailAwemeQModel.getAweme().isSeriesAweme()) {
            this.b = detailAwemeQModel.getAweme();
        }
        View view = this.a;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS70S0100000_33(this, 21));
        }
        Context context = QPresenterKt.getContext(this);
        FragmentActivity fragmentActivity2 = null;
        if (context instanceof FragmentActivity) {
            fragmentActivity = (FragmentActivity) context;
        } else {
            fragmentActivity = null;
        }
        BaseListFragmentPanel baseListFragmentPanelT = T(fragmentActivity);
        if (baseListFragmentPanelT != null && (currentViewHolderP = baseListFragmentPanelT.getCurrentViewHolderP()) != null) {
            videoItemParams = currentViewHolderP.getVideoItemParams();
        } else {
            videoItemParams = null;
        }
        Aweme aweme2 = this.b;
        if (aweme2 == null || (itemEntRightInfo = aweme2.entRightInfo) == null || (list = itemEntRightInfo.entRights) == null || ((list instanceof Collection) && list.isEmpty())) {
            z = false;
        } else {
            for (ItemEntRightDetail itemEntRightDetail : list) {
                if (itemEntRightDetail.rightType == EntRightType.SERIES_VIP.getValue() && itemEntRightDetail.rightStatus == 1) {
                    z = true;
                    break;
                }
            }
            z = false;
        }
        if (videoItemParams != null) {
            feedParamLJJ = videoItemParams.LJJ();
        } else {
            feedParamLJJ = null;
        }
        C03O8 c03o8LJII = C1691380u0T.LJII(aweme2, feedParamLJJ, z, FeedBottomRightButtonStatus.VMEMBER);
        if (videoItemParams != null && (feedParamLJJ2 = videoItemParams.LJJ()) != null) {
            eventType = feedParamLJJ2.getEventType();
        } else {
            eventType = null;
        }
        C1697090u9g.LJIILJJIL(eventType, "ce_iaacontent_entrance_show", c03o8LJII.LIZIZ(), aweme2, null);
        Context context2 = QPresenterKt.getContext(this);
        if (context2 instanceof FragmentActivity) {
            fragmentActivity2 = (FragmentActivity) context2;
        }
        BaseListFragmentPanel baseListFragmentPanelT2 = T(fragmentActivity2);
        if (baseListFragmentPanelT2 != null && (viewPager = baseListFragmentPanelT2.getViewPager()) != null) {
            viewPager.LJIIIZ(this.c);
        }
        Aweme aweme3 = this.b;
        if (aweme3 == null || (seriesStructV2 = aweme3.seriesInfo) == null || !C1694940u6D.LJIIJ(seriesStructV2) || ((aweme = this.b) != null && (seriesStructV22 = aweme.seriesInfo) != null && C1694940u6D.LJIIJJI(seriesStructV22))) {
            View view2 = this.a;
            if (view2 != null) {
                TimonTransmit.android_view_View_postDelayed(view2, new Runnable() { // from class: X.07sA
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        ViewGroup.LayoutParams layoutParams;
                        final C1690740tzR c1690740tzR = this.a;
                        View view3 = c1690740tzR.a;
                        if (view3 != null && view3.getVisibility() == 0) {
                            return;
                        }
                        View view4 = c1690740tzR.a;
                        ViewGroup.LayoutParams layoutParams2 = null;
                        if (view4 != null) {
                            layoutParams = view4.getLayoutParams();
                        } else {
                            layoutParams = null;
                        }
                        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                            layoutParams2 = layoutParams;
                        }
                        View view5 = c1690740tzR.a;
                        if (view5 != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view5, layoutParams2);
                        }
                        ValueAnimator valueAnimatorOfInt = ObjectAnimator.ofInt(0, UnitUtils.dp2px(92.0d));
                        valueAnimatorOfInt.setDuration(300L);
                        valueAnimatorOfInt.setInterpolator(new LinearInterpolator());
                        valueAnimatorOfInt.addUpdateListener(new AUListenerS192S0100000_4(c1690740tzR, 137));
                        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfInt, new AnimatorListenerAdapter() { // from class: X.07s9
                            public DelegateAnimatorListener _d_p;

                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                            public final void onAnimationStart(Animator animation) {
                                ViewGroup.LayoutParams layoutParams3;
                                Intrinsics.checkNotNullParameter(animation, "animation");
                                View view6 = c1690740tzR.a;
                                if (view6 != null && (layoutParams3 = view6.getLayoutParams()) != null) {
                                    layoutParams3.width = 0;
                                }
                                View view7 = c1690740tzR.a;
                                if (view7 != null) {
                                    view7.requestLayout();
                                }
                                View view8 = c1690740tzR.a;
                                if (view8 != null) {
                                    view8.setVisibility(0);
                                }
                            }
                        });
                        valueAnimatorOfInt.start();
                    }
                }, 400L);
                return;
            }
            return;
        }
        View view3 = this.a;
        if (view3 != null) {
            UtilityKotlinExtentionsKt.LJ(view3, false);
        }
    }
}
