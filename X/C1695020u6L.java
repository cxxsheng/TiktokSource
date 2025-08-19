package X;

import android.content.Context;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.view.animation.AccelerateDecelerateInterpolator;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.common.widget.VerticalViewPager;
import com.ss.android.ugc.aweme.detail.extensions.IDetailFeedContext;
import com.ss.android.ugc.aweme.detail.extensions.ui.DetailAwemeQModel;
import com.ss.android.ugc.aweme.detail.extensions.ui.DetailFeedQPresenter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenterKt;
import com.ss.android.ugc.aweme.payment.trackevent.CePaidEntrance;
import com.ss.android.ugc.aweme.playlet.exp.PlayletInnerMoreSeriesEntryExp;
import com.ss.android.ugc.aweme.playlet.playfailed.SeriesRefreshVM;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.EntButtonInfo;
import com.ss.ugc.aweme.SeriesStructV2;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0u6L, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1695020u6L extends DetailFeedQPresenter<FeedParam> {

    /* renamed from: m, reason: collision with root package name */
    public static final String f3652m;
    public final double a;
    public View b;
    public DmtTextView c;
    public View d;
    public View e;
    public View f;
    public Aweme g;
    public int h;
    public Aweme i;
    public final boolean j;
    public final C1695030u6M k;
    public EntButtonInfo l;

    static {
        Object obj = new Object() { // from class: X.0u6N
        };
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PlayletInnerRightBottomSkipAdPresenter ");
        sb.append(obj.hashCode());
        f3652m = StringBuilderCache.release(sb);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        FragmentActivity fragmentActivity;
        VerticalViewPager viewPager;
        super.onUnBind();
        EventBusWrapper.unregister(this);
        ALog.d(f3652m, "onUnBind");
        Context context = QPresenterKt.getContext(this);
        if (context instanceof FragmentActivity) {
            fragmentActivity = (FragmentActivity) context;
        } else {
            fragmentActivity = null;
        }
        BaseListFragmentPanel baseListFragmentPanelU = U(fragmentActivity);
        if (baseListFragmentPanelU != null && (viewPager = baseListFragmentPanelU.getViewPager()) != null) {
            viewPager.LJJIJIL(this.k);
        }
        ((SeriesRefreshVM) ViewModelProviders.of(QPresenterKt.getActivity(this)).get(SeriesRefreshVM.class)).f.setValue(null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final BaseListFragmentPanel U(FragmentActivity fragmentActivity) {
        if (!(fragmentActivity instanceof AnonymousClass1463)) {
            return null;
        }
        AbstractC1979207iN abstractC1979207iNLLIFFJFJJ = ((AnonymousClass1463) fragmentActivity).LLIFFJFJJ();
        if (!(abstractC1979207iNLLIFFJFJJ instanceof BaseListFragmentPanel)) {
            return null;
        }
        return (BaseListFragmentPanel) abstractC1979207iNLLIFFJFJJ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.0u6M] */
    public C1695020u6L(IDetailFeedContext<FeedParam> detailFeedContext) {
        double d;
        super(detailFeedContext);
        Intrinsics.checkNotNullParameter(detailFeedContext, "detailFeedContext");
        if (PlayletInnerMoreSeriesEntryExp.LIZ()) {
            d = 118.0d;
        } else {
            d = 90.0d;
        }
        this.a = d;
        this.j = PlayletInnerMoreSeriesEntryExp.LIZ();
        this.k = new InterfaceC2287261EXx() { // from class: X.0u6M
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

            /* JADX WARN: Removed duplicated region for block: B:26:0x008a  */
            /* JADX WARN: Removed duplicated region for block: B:53:0x0108  */
            @Override // X.InterfaceC2287261EXx, androidx.viewpager.widget.ViewPager.OnPageChangeListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onPageSelected(int r10) {
                /*
                    Method dump skipped, instructions count: 491
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1695030u6M.onPageSelected(int):void");
            }
        };
    }

    public final void V(String str) {
        SeriesStructV2 seriesStructV2;
        HashMap map = new HashMap();
        map.put("from_group_id", "");
        map.put("ce_paid_entrance", CePaidEntrance.MIDROLL_AD_UNBLOCKED_BELOW_AD_FREE.getValue());
        Aweme aweme = this.i;
        if (aweme != null) {
            seriesStructV2 = aweme.seriesInfo;
        } else {
            seriesStructV2 = null;
        }
        C1697090u9g.LJIILL("playlet", str, map, seriesStructV2, null, aweme);
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.ui.DetailFeedQPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        Context context;
        VerticalViewPager viewPager;
        ALog.d(f3652m, "onBind");
        super.onBind(qModel);
        this.e = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getQContext().getUiManager().rootView(), R.id.toi);
        this.f = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getQContext().getUiManager().rootView(), R.id.rkv);
        View view = this.e;
        FragmentActivity fragmentActivity = null;
        if (view != null) {
            context = view.getContext();
        } else {
            context = null;
        }
        this.h = ScreenUtils.getScreenWidth(context) - UnitUtils.dp2px(20.0d);
        if (!(qModel instanceof DetailAwemeQModel)) {
            return;
        }
        DetailAwemeQModel detailAwemeQModel = (DetailAwemeQModel) qModel;
        if (detailAwemeQModel.getAweme().isSeriesAweme()) {
            this.g = detailAwemeQModel.getAweme();
        }
        Context context2 = QPresenterKt.getContext(this);
        if (context2 instanceof FragmentActivity) {
            fragmentActivity = (FragmentActivity) context2;
        }
        BaseListFragmentPanel baseListFragmentPanelU = U(fragmentActivity);
        if (baseListFragmentPanelU != null && (viewPager = baseListFragmentPanelU.getViewPager()) != null) {
            viewPager.LJIIIZ(this.k);
        }
    }

    public static void T(final View view, View view2) {
        ViewPropertyAnimator viewPropertyAnimatorTranslationY;
        ViewPropertyAnimator viewPropertyAnimatorAlpha;
        ViewPropertyAnimator duration;
        ViewPropertyAnimator interpolator;
        ViewPropertyAnimator viewPropertyAnimatorWithEndAction;
        ViewPropertyAnimator viewPropertyAnimatorTranslationY2;
        ViewPropertyAnimator viewPropertyAnimatorAlpha2;
        ViewPropertyAnimator duration2;
        ViewPropertyAnimator interpolator2;
        if (view != null && view2 != null) {
            ViewExtensionsKt.LJIIIIZZ(view2);
            view2.setAlpha(0.0f);
            float fDp2px = UnitUtils.dp2px(18.0d);
            view2.setTranslationY(fDp2px);
            view2.setAlpha(0.0f);
            ViewExtensionsKt.LJIIIIZZ(view2);
            ViewPropertyAnimator viewPropertyAnimatorAnimate = view2.animate();
            if (viewPropertyAnimatorAnimate != null && (viewPropertyAnimatorTranslationY2 = viewPropertyAnimatorAnimate.translationY(0.0f)) != null && (viewPropertyAnimatorAlpha2 = viewPropertyAnimatorTranslationY2.alpha(1.0f)) != null && (duration2 = viewPropertyAnimatorAlpha2.setDuration(300L)) != null && (interpolator2 = duration2.setInterpolator(new AccelerateDecelerateInterpolator())) != null) {
                interpolator2.start();
            }
            ViewPropertyAnimator viewPropertyAnimatorAnimate2 = view.animate();
            if (viewPropertyAnimatorAnimate2 != null && (viewPropertyAnimatorTranslationY = viewPropertyAnimatorAnimate2.translationY((-2) * fDp2px)) != null && (viewPropertyAnimatorAlpha = viewPropertyAnimatorTranslationY.alpha(0.2f)) != null && (duration = viewPropertyAnimatorAlpha.setDuration(300L)) != null && (interpolator = duration.setInterpolator(new AccelerateDecelerateInterpolator())) != null && (viewPropertyAnimatorWithEndAction = interpolator.withEndAction(new Runnable() { // from class: X.0858
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    View view3 = view;
                    ViewExtensionsKt.makeGone(view3);
                    view3.setTranslationY(0.0f);
                }
            })) != null) {
                viewPropertyAnimatorWithEndAction.start();
            }
        }
    }
}
