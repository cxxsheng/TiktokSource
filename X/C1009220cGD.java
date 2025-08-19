package X;

import Y.ACListenerS60S0100000_23;
import Y.AObjectS161S0100000_23;
import android.animation.AnimatorSet;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.experiments.LiveTabTopOpenCleanFix;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.cleanmode.CleanModeServiceImpl;
import com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FullFeedExtensionsFactory;
import com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.SkyViewProvider;
import com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.sky.FullScreenSkyLightManager;
import com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.ui.SkyLightTouchEventFrameLayout;
import com.ss.android.ugc.aweme.lancet.OnPreDrawLancet;
import com.ss.android.ugc.aweme.metrics.ShowVideoMetricsEvent;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.List;
import kotlin.jvm.internal.ALambdaS907S0100000_23;
import kotlin.jvm.internal.ALambdaS941S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cGD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1009220cGD extends C1231970i3U implements C1ER5 {
    public FullScreenSkyLightManager C2;
    public C1009230cGE G2;
    public View H2;
    public C788920UqN P2;
    public InterfaceC1009270cGI T2;
    public final FullFeedExtensionsFactory b2;
    public InterfaceC1017820cU5 g2;
    public ViewGroup p2;
    public ViewGroup u2;
    public View v2;
    public View x2;
    public SkyLightTouchEventFrameLayout y2;

    @Override // X.C1231970i3U, com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel, com.ss.android.ugc.aweme.feed.panel.IBaseListFragmentPanel, X.InterfaceC20053613Rr
    public /* bridge */ /* synthetic */ void onLogInfoEvent(long j, long j2, String str) {
        C1024360ced.LIZ(this, j, j2, str);
    }

    @Override // X.C1231970i3U
    public final void LLLLIL() {
        InterfaceC1009300cGL interfaceC1009300cGLLJJ = this.b2.LJJ();
        if (interfaceC1009300cGLLJJ != null) {
            interfaceC1009300cGLLJJ.LIZ();
        }
    }

    @Override // X.C1231970i3U
    public final void LLLLILI() {
        InterfaceC1009300cGL interfaceC1009300cGLLJJ = this.b2.LJJ();
        if (interfaceC1009300cGLLJJ != null) {
            interfaceC1009300cGLLJJ.LIZIZ();
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
    public final boolean isSkylightShowing() {
        C1009230cGE c1009230cGE = this.G2;
        if (c1009230cGE != null) {
            return c1009230cGE.a;
        }
        return false;
    }

    @Override // X.C1231970i3U
    public final boolean LLLFF() {
        InterfaceC1009290cGK interfaceC1009290cGKLJIJJ = this.b2.LJIJJ();
        if (interfaceC1009290cGKLJIJJ != null) {
            getActivity();
            interfaceC1009290cGKLJIJJ.LIZ();
            return true;
        }
        return super.LLLFF();
    }

    @Override // X.C1231970i3U, com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
    public final boolean isUnderMainTab() {
        InterfaceC1009290cGK interfaceC1009290cGKLJIJJ = this.b2.LJIJJ();
        if (interfaceC1009290cGKLJIJJ != null) {
            return interfaceC1009290cGKLJIJJ.isUnderMainTab(getActivity());
        }
        return super.isUnderMainTab();
    }

    @Override // X.C1ER5
    public final void LJJZ() {
        MutableLiveData<C963560b4Z> mutableLiveData;
        MutableLiveData<Integer> mutableLiveData2;
        C1009230cGE c1009230cGE = this.G2;
        if (c1009230cGE != null && (mutableLiveData2 = c1009230cGE.i) != null) {
            mutableLiveData2.setValue(4);
        }
        C1009230cGE c1009230cGE2 = this.G2;
        if (c1009230cGE2 != null && (mutableLiveData = c1009230cGE2.f) != null) {
            mutableLiveData.setValue(new C963560b4Z(4, -1));
        }
    }

    @Override // X.C1231970i3U, com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel, X.AbstractC1970207gv, X.InterfaceC1403770mWa
    public final void onDestroy() {
        ViewTreeObserver viewTreeObserver;
        super.onDestroy();
        FullScreenSkyLightManager fullScreenSkyLightManager = this.C2;
        if (fullScreenSkyLightManager != null) {
            AnimatorSet animatorSet = fullScreenSkyLightManager.LJIILJJIL;
            if (animatorSet != null) {
                animatorSet.cancel();
                animatorSet.removeAllListeners();
            }
            fullScreenSkyLightManager.LJIILJJIL = null;
            ViewGroup viewGroup = fullScreenSkyLightManager.LIZJ;
            if (viewGroup != null && (viewTreeObserver = viewGroup.getViewTreeObserver()) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(viewTreeObserver, fullScreenSkyLightManager.LJIILIIL);
            }
        }
        EventBusWrapper.unregister(this);
    }

    public final void LLLZZ() {
        Aweme aweme;
        IFeedViewHolder curViewHolder;
        Aweme aweme2;
        boolean zLIZIZ = C1007540cDV.LIZ().LIZIZ(getEventType());
        if (((Boolean) LiveTabTopOpenCleanFix.LIZ.getValue()).booleanValue() && (curViewHolder = getCurViewHolder()) != null && (aweme2 = curViewHolder.getAweme()) != null && aweme2.isLive() && getEventType().equals("homepage_tablive")) {
            return;
        }
        IFeedViewHolder curViewHolder2 = getCurViewHolder();
        if (curViewHolder2 != null && (aweme = curViewHolder2.getAweme()) != null && aweme.isLive()) {
            IFeedViewHolder curViewHolder3 = getCurViewHolder();
            if (curViewHolder3 != null) {
                curViewHolder3.enterDislikeMode(zLIZIZ, 0);
                return;
            }
            return;
        }
        IFeedViewHolder curViewHolder4 = getCurViewHolder();
        if (curViewHolder4 == null) {
            return;
        }
        curViewHolder4.openCleanMode(zLIZIZ);
    }

    /* JADX WARN: Removed duplicated region for block: B:73:0x0125  */
    @Override // X.C1ER5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJ() {
        /*
            Method dump skipped, instructions count: 307
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1009220cGD.LJJ():void");
    }

    @Override // X.C1231970i3U, com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel, X.AbstractC1979207iN
    public final void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1009220cGD(FullFeedExtensionsFactory extensions) {
        super(extensions.LJIJI().getEventType(), extensions.LJIJI().getPageType());
        Intrinsics.checkNotNullParameter(extensions, "extensions");
        this.b2 = extensions;
    }

    @Override // X.C1231970i3U, X.C0XH9
    public final void showLoadMoreError(Exception exc) {
        super.showLoadMoreError(exc);
        if (!isViewValid()) {
            return;
        }
        DmtToast.makeNegativeToast(getContext(), R.string.__res_0x7f11853d).show();
    }

    public final void LLLZLZ(int i) {
        ShowVideoMetricsEvent showVideoMetricsEvent = new ShowVideoMetricsEvent();
        showVideoMetricsEvent.LIZJ = this.param.getEventType();
        showVideoMetricsEvent.LJIJJLI(getPageType(), this.mAdapter.getItem(i));
        this.param.getTabName();
        showVideoMetricsEvent.LJJIJLIJ = String.valueOf(i + 1);
        showVideoMetricsEvent.LJJIIJ = "full";
        showVideoMetricsEvent.post();
    }

    @Override // X.C1231970i3U
    public void onDislikeAwemeEvent(C1351460lAD event) {
        C1009230cGE c1009230cGE;
        MutableLiveData<Integer> mutableLiveData;
        Intrinsics.checkNotNullParameter(event, "event");
        super.onDislikeAwemeEvent(event);
        Activity activity = getActivity();
        if (activity == null || event.LJ != activity.hashCode()) {
            return;
        }
        if (event.LIZ) {
            C1009230cGE c1009230cGE2 = this.G2;
            if (c1009230cGE2 != null) {
                c1009230cGE2.q = true;
                MutableLiveData<Integer> mutableLiveData2 = c1009230cGE2.i;
                if (mutableLiveData2 != null) {
                    mutableLiveData2.setValue(4);
                    return;
                }
                return;
            }
            return;
        }
        C1009230cGE c1009230cGE3 = this.G2;
        if (c1009230cGE3 == null) {
            return;
        }
        c1009230cGE3.q = false;
        FullScreenSkyLightManager fullScreenSkyLightManager = this.C2;
        if (fullScreenSkyLightManager == null || fullScreenSkyLightManager.LJIIIZ <= 0 || c1009230cGE3.a || FeedPinchService.INSTANCE.isPinchStableView(activity, getEventType()) || (c1009230cGE = this.G2) == null || (mutableLiveData = c1009230cGE.i) == null) {
            return;
        }
        mutableLiveData.setValue(2);
    }

    @Override // X.C1231970i3U, X.C0XH9
    public final void onRefreshResult(List<? extends Aweme> list, boolean z) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
        Intrinsics.checkNotNullParameter(list, "list");
        C19353610gt.LIZJ(this.b2.LJIJI().getEventType()).LJII(list.size());
        super.onRefreshResult(list, z);
        ViewGroup viewGroup = this.u2;
        if (viewGroup != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, 0)) != null) {
            this.b2.LJIJ().Ot(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, list);
        }
        if (!this.b2.LJIJ().IQ()) {
            LJJ();
        }
    }

    @Override // X.C1231970i3U, com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel, X.AbstractC1979207iN, X.AbstractC1970207gv, X.InterfaceC1403770mWa
    public final void onViewCreated(View view, Bundle bundle) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
        MutableLiveData<C963560b4Z> mutableLiveData;
        Fragment fragment;
        MutableLiveData<Boolean> mutableLiveData2;
        super.onViewCreated(view, bundle);
        if (view != null) {
            if (getContext() != null) {
                this.p2 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ij2);
                this.y2 = (SkyLightTouchEventFrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.r0k);
                this.u2 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.r2n);
                this.H2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.byq);
                ViewGroup viewGroup = this.u2;
                if (viewGroup != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
                    SkyViewProvider skyViewProviderLJIJ = this.b2.LJIJ();
                    Context context = viewGroup.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    getFeedContext();
                    View viewEc = skyViewProviderLJIJ.ec(context, this);
                    if (viewEc != null) {
                        viewGroup.addView(viewEc);
                    }
                }
                this.v2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.r2a);
                this.x2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.r0r);
                Fragment fragment2 = getFragment();
                Intrinsics.checkNotNullExpressionValue(fragment2, "getFragment(...)");
                C1009230cGE c1009230cGELIZ = C934240aJH.LIZ(fragment2);
                InterfaceC1009270cGI interfaceC1009270cGI = this.T2;
                if (interfaceC1009270cGI != null) {
                    c1009230cGELIZ.getClass();
                    interfaceC1009270cGI.h6();
                }
                c1009230cGELIZ.getClass();
                if (interfaceC1009270cGI != null) {
                    interfaceC1009270cGI.k6();
                }
                c1009230cGELIZ.j.setValue(this.b2.LJIJ().CR());
                FullScreenSkyLightManager fullScreenSkyLightManager = new FullScreenSkyLightManager(this.b2, c1009230cGELIZ);
                Context context2 = getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                Fragment fragment3 = getFragment();
                Intrinsics.checkNotNullExpressionValue(fragment3, "getFragment(...)");
                fullScreenSkyLightManager.LIZIZ(context2, this, fragment3);
                this.C2 = fullScreenSkyLightManager;
                C1009170cG8 c1009170cG8 = new C1009170cG8(view, c1009230cGELIZ, this.b2);
                Fragment fragment4 = getFragment();
                Intrinsics.checkNotNullExpressionValue(fragment4, "getFragment(...)");
                ViewGroup.LayoutParams layoutParams = c1009170cG8.LIZJ.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                marginLayoutParams.topMargin += UnitUtils.dp2px(59.0d) + ScreenUtils.getStatusBarHeight();
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c1009170cG8.LIZJ, marginLayoutParams);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1009170cG8.LIZJ, new ACListenerS60S0100000_23(c1009170cG8, 2));
                c1009170cG8.LIZ.i.observe(fragment4, new AObjectS161S0100000_23(c1009170cG8, 73));
                c1009170cG8.LIZ.j.observe(fragment4, new AObjectS161S0100000_23(c1009170cG8, 74));
                c1009230cGELIZ.d = this;
                c1009230cGELIZ.o.observe(getFragment(), new AObjectS161S0100000_23(this, 66));
                this.G2 = c1009230cGELIZ;
                this.b2.LJIJJLI(c1009230cGELIZ);
                C1009230cGE c1009230cGE = this.G2;
                if (c1009230cGE != null && (mutableLiveData2 = c1009230cGE.p) != null) {
                    mutableLiveData2.observe(getFragment(), new C2284908qa(new ALambdaS907S0100000_23(this, 379)));
                }
                C1009230cGE c1009230cGE2 = this.G2;
                Intrinsics.checkNotNull(c1009230cGE2);
                c1009230cGE2.g.observe(getFragment(), new AObjectS161S0100000_23(this, 67));
                C1009230cGE c1009230cGE3 = this.G2;
                Intrinsics.checkNotNull(c1009230cGE3);
                c1009230cGE3.e.observe(getFragment(), new AObjectS161S0100000_23(this, 68));
                SkyLightTouchEventFrameLayout skyLightTouchEventFrameLayout = this.y2;
                if (skyLightTouchEventFrameLayout != null) {
                    skyLightTouchEventFrameLayout.setScrollPredicate(new ALambdaS941S0100000_4(this, 43));
                }
                CleanModeServiceImpl.LJJIIJ().observeHolderClean(getFragment(), getEventType(), new AObjectS161S0100000_23(this, 69));
            }
            this.P2 = new C788920UqN();
            C788920UqN c788920UqN = this.P2;
            if (c788920UqN != null && (fragment = getFragment()) != null) {
                C788130Up6.LIZ.getClass();
                C788130Up6.LIZ(InterfaceC788930UqO.class, c788920UqN, fragment);
            }
            C1009230cGE c1009230cGE4 = this.G2;
            if (c1009230cGE4 != null && (mutableLiveData = c1009230cGE4.f) != null) {
                mutableLiveData.observe(getFragment(), new AObjectS161S0100000_23(this, 70));
            }
        }
        SkyViewProvider skyViewProviderLJIJ2 = this.b2.LJIJ();
        ViewGroup viewGroup2 = this.u2;
        if (viewGroup2 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup2, 0);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = null;
        }
        skyViewProviderLJIJ2.Gf(this, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
        C1275350jBS.LIZ.getClass();
        if (C1275350jBS.LIZJ() && C1275350jBS.LIZ("remove_nearby_viewpager_bg")) {
            this.mViewPager.setBackground(null);
        } else {
            this.mViewPager.setBackgroundResource(R.color.ConstBGInverse);
        }
        this.mViewPager.LJFF(new ViewPager.OnPageChangeListener() { // from class: X.0cGH
            public boolean a;
            public int b;

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrollStateChanged(int i) {
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageSelected(int i) {
                this.c.LLLZLZ(i);
                this.b = i;
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrolled(int i, float f, int i2) {
                if (this.b == 0) {
                    this.b = i;
                }
                if (this.a) {
                    return;
                }
                this.a = true;
                this.c.LLLZLZ(i);
                if (this.c.mViewPager.getChildCount() > 0) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnPreDrawListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this.c.mViewPager, 0).getViewTreeObserver(), new ViewTreeObserver.OnPreDrawListener() { // from class: X.0cGJ
                        @Override // android.view.ViewTreeObserver.OnPreDrawListener
                        public final boolean onPreDraw() {
                            OnPreDrawLancet.cancelCount = 0;
                            return true;
                        }
                    });
                }
            }
        });
        C1318760kJT.Yk1(C1669240tQl.LIZ(getFragment(), getFragment()), getFragment());
        EventBusWrapper.register(this);
    }
}
