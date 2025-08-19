package X;

import Y.ACListenerS82S0100000_46;
import android.content.Context;
import android.content.res.Resources;
import android.util.Size;
import android.util.TypedValue;
import android.view.Display;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.core.app.ComponentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.ui.FlippableViewPager;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.HpBugfixPhoneTopTabOffsetExp;
import com.ss.android.ugc.aweme.experiment.HpLazyLoadLaunchDrawableExp;
import com.ss.android.ugc.aweme.experiment.HpPriorityToShowLatterTab;
import com.ss.android.ugc.aweme.homepage.experiment.AccessibilityAdaptExp;
import com.ss.android.ugc.aweme.homepage.experiment.HomeTopActivityTabExposeOptExp;
import com.ss.android.ugc.aweme.homepage.experiment.HpDragEndAdsorbToRightExp;
import com.ss.android.ugc.aweme.homepage.multitabs.utils.MultiTabChangeEvent;
import com.ss.android.ugc.aweme.homepage.tab.top.ITopTabContainerMargin;
import com.ss.android.ugc.aweme.homepage.tab.top.PadMultiTabsContainer;
import com.ss.android.ugc.aweme.homepage.tab.top.TopTabClickManager;
import com.ss.android.ugc.aweme.homepage.tab.top.impl.defaultimpl.TopTabContainerMarginDefaultImpl;
import com.ss.android.ugc.aweme.homepage.tab.util.ViewExtKt;
import com.ss.android.ugc.aweme.homepage.ui.titlebar.MainTitleBar;
import com.ss.android.ugc.aweme.homepage.ui.view.MainTabStripScrollView;
import com.ss.android.ugc.aweme.homepage.ui.view.OnMainTabStripScrollListener;
import com.ss.android.ugc.aweme.main.experiment.ScreenInBurnStrategyV6Experiment;
import com.ss.android.ugc.aweme.service.MainTopbarIconService;
import com.ss.android.ugc.aweme.service.MainTopbarIconServiceImpl;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS518S0200000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import org.greenrobot.eventbus.Subscribe;
import t.TimonTransmit;

/* renamed from: X.1BVa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public class C2210071BVa implements InterfaceC2210131BVg, InterfaceC853440XTf {
    public MainTabStripScrollView LIZ;
    public ViewGroup LIZIZ;
    public ViewGroup LIZJ;
    public ImageView LIZLLL;
    public boolean LJ;
    public int LJFF;
    public C1BV7 LJI;
    public InterfaceC2210481BWp LJII;
    public C1BXF LJIIIIZZ;
    public C1BVZ LJIIIZ;
    public C1BWK LJIIJ;
    public int LJIIJJI = -1;
    public int LJIIL = -1;
    public int LJIILIIL = -1;
    public final C2210091BVc LJIILJJIL = new InterfaceC2210551BWw() { // from class: X.1BVc
        @Override // X.InterfaceC2210551BWw
        public final void LIZ(InterfaceC2210451BWm strategy, boolean z) {
            Intrinsics.checkNotNullParameter(strategy, "strategy");
            C2210071BVa c2210071BVa = this.LIZ;
            c2210071BVa.getClass();
            if (!z && !C1E7Q.LIZIZ.LJFF(false) && Intrinsics.areEqual(c2210071BVa.LJIJ, Boolean.valueOf(strategy.LIZLLL()))) {
                if (C1FJ4.LIZ.W3()) {
                    Integer num = c2210071BVa.LJIJI;
                    int iLIZIZ = strategy.LIZIZ();
                    if (num != null && num.intValue() == iLIZIZ) {
                        return;
                    }
                } else {
                    return;
                }
            }
            c2210071BVa.LJIJ = Boolean.valueOf(strategy.LIZLLL());
            c2210071BVa.LJIJI = Integer.valueOf(strategy.LIZIZ());
            ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
            if (topTabAbility != null) {
                topTabAbility.getViewModel().d.setValue(Boolean.TRUE);
            }
        }
    };
    public C1BVY LJIILL;
    public boolean LJIILLIIL;
    public int LJIIZILJ;
    public Boolean LJIJ;
    public Integer LJIJI;

    @Override // X.InterfaceC2210131BVg
    public final void onStop() {
    }

    @Override // X.InterfaceC2210131BVg
    public final void LIZLLL() {
        Intrinsics.checkNotNullParameter(null, "listener");
    }

    public final boolean LJIIZILJ() {
        if (this.LIZ != null) {
            return true;
        }
        return false;
    }

    public final ViewGroup LJIIJ() {
        ViewGroup viewGroup = this.LIZJ;
        if (viewGroup != null) {
            return viewGroup;
        }
        Intrinsics.throwUninitializedPropertyAccessException("rootView");
        return null;
    }

    public final MainTabStripScrollView LJIIL() {
        MainTabStripScrollView mainTabStripScrollView = this.LIZ;
        if (mainTabStripScrollView != null) {
            return mainTabStripScrollView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("scrollView");
        return null;
    }

    public final ImageView LJIILIIL() {
        ImageView imageView = this.LIZLLL;
        if (imageView != null) {
            return imageView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("tabArrowView");
        return null;
    }

    @Override // X.InterfaceC853440XTf
    public final int getContentWidth() {
        ViewGroup viewGroup = this.LIZIZ;
        if (viewGroup != null) {
            return viewGroup.getWidth();
        }
        Intrinsics.throwUninitializedPropertyAccessException("tabContainerView");
        return 0;
    }

    @Override // X.InterfaceC853440XTf
    public final int getScrollX() {
        MainTabStripScrollView mainTabStripScrollViewLJIIL = LJIIL();
        if (mainTabStripScrollViewLJIIL != null) {
            return mainTabStripScrollViewLJIIL.getScrollX();
        }
        return 0;
    }

    @Override // X.InterfaceC2210131BVg
    public final void onHide() {
        if (LJIIZILJ()) {
            LJIIL().o = false;
        }
    }

    @Override // X.InterfaceC2210131BVg
    public final void onShow() {
        if (LJIIZILJ()) {
            LJIIL().o = true;
        }
    }

    @Override // X.InterfaceC2210131BVg
    public final void onStart() {
        if (LJIIZILJ()) {
            ThreadUtils.runOnUiThread(new Runnable() { // from class: X.1BWN
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    MainTabStripScrollView mainTabStripScrollViewLJIIL = this.a.LJIIL();
                    mainTabStripScrollViewLJIIL.LJIIL(mainTabStripScrollViewLJIIL.e, false);
                }
            });
        }
    }

    @Override // X.InterfaceC853440XTf
    public final int[] LIZ() {
        if (this.LIZ == null) {
            return null;
        }
        return new int[]{LJIIL().getLeft(), LJIIL().getTop()};
    }

    @Override // X.InterfaceC853440XTf
    public final Integer LIZJ() {
        ImageView imageViewLJIILIIL;
        if (this.LIZLLL == null || (imageViewLJIILIIL = LJIILIIL()) == null || imageViewLJIILIIL.getVisibility() != 0) {
            return null;
        }
        return Integer.valueOf(LJIILIIL().getWidth());
    }

    @Override // X.InterfaceC853440XTf
    public final Integer LJI() {
        if (this.LIZ == null) {
            return null;
        }
        return Integer.valueOf(LJIIL().getWidth());
    }

    public final void LJIJ() {
        ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
        String str = "homepage_hot";
        if (topTabAbility == null || topTabAbility.getTabPosition("homepage_hot") < 0) {
            str = "homepage_hot_container";
        }
        C2208461BOv c2208461BOv = C2208461BOv.LIZ;
        String strLJ = C2208461BOv.LJ("homepage_home", true);
        if (strLJ != null) {
            str = strLJ;
        }
        LJIJI(str);
    }

    @Override // X.InterfaceC2210131BVg
    public final int[] LJIIIIZZ() {
        if (this.LIZJ == null) {
            return null;
        }
        return new int[]{LJIIJ().getLeft(), LJIIJ().getTop(), LJIIJ().getRight(), LJIIJ().getBottom()};
    }

    @Override // X.InterfaceC2210131BVg
    public void onDestroy() {
        C1BV7 c1bv7LIZIZ;
        MainTitleBar mainTitleBarLIZLLL;
        EventBusWrapper.unregister(this);
        if (LJIIZILJ()) {
            MainTabStripScrollView mainTabStripScrollViewLJIIL = LJIIL();
            mainTabStripScrollViewLJIIL.getClass();
            if (HpDragEndAdsorbToRightExp.LIZ() && (mainTitleBarLIZLLL = mainTabStripScrollViewLJIIL.LIZLLL(mainTabStripScrollViewLJIIL)) != null) {
                Function1<Integer, Unit> observer = mainTabStripScrollViewLJIIL.v;
                Intrinsics.checkNotNullParameter(observer, "observer");
                mainTitleBarLIZLLL.f10401t.remove(observer);
            }
        }
        if (this.LJII != null) {
            this.LJII = null;
        }
        if (this.LJIIIIZZ != null) {
            this.LJIIIIZZ = null;
        }
        if (this.LJIIJ != null) {
            this.LJIIJ = null;
        }
        C1BVZ c1bvz = this.LJIIIZ;
        if (c1bvz != null) {
            C2208361BOl.LJI(c1bvz);
        }
        C2210091BVc c2210091BVc = this.LJIILJJIL;
        if (c2210091BVc != null && (c1bv7LIZIZ = C1BWF.LIZIZ()) != null) {
            c1bv7LIZIZ.LJLIIIL(c2210091BVc);
        }
        C2210121BVf.LIZIZ = null;
    }

    public int LJIIJJI() {
        int orientation;
        WindowManager windowManagerLIZJ;
        Display defaultDisplay;
        C1E7Q.LIZIZ.LJFF(true);
        int iLIZIZ = C2210101BVd.LIZIZ();
        int iLIZ = C2210101BVd.LIZ();
        if (((Boolean) HpBugfixPhoneTopTabOffsetExp.LIZ.getValue()).booleanValue() && C1BXN.LIZIZ.F7() && iLIZIZ > iLIZ) {
            C1BTG c1btg = C1BTG.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getPhoneScreenSize error: originWidth=");
            sb.append(iLIZIZ);
            sb.append(", originHeight=");
            sb.append(iLIZ);
            sb.append(", orientation=");
            try {
                windowManagerLIZJ = C2210101BVd.LIZJ();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ho.tab.uti.hom14", "getScreenOrientation", "java/lang/Throwable", ProfileManager.VERSION);
                C790970Utg.LIZIZ.LIZIZ("HomeScreenUtil", "getScreenHeightByWindowManager catch error", th);
            }
            if (windowManagerLIZJ != null && (defaultDisplay = windowManagerLIZJ.getDefaultDisplay()) != null) {
                orientation = defaultDisplay.getOrientation();
            } else {
                orientation = 0;
            }
            sb.append(orientation);
            c1btg.LIZ("MultiTabsContainer", StringBuilderCache.release(sb));
            iLIZ = iLIZIZ;
            iLIZIZ = iLIZ;
        }
        return new Size(iLIZIZ, iLIZ).getWidth();
    }

    @Override // X.InterfaceC2210131BVg
    public final void LJ(InterfaceC2210481BWp listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LJII = listener;
    }

    @Override // X.InterfaceC2210131BVg
    public final void LJII(C1BWK manager) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        this.LJIIJ = manager;
    }

    @Override // X.InterfaceC2210131BVg
    public final void LJIIIZ(TopTabClickManager listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LJIIIIZZ = listener;
    }

    public final void LJIJI(String tabId) {
        int tabPosition;
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
        if (topTabAbility != null) {
            tabPosition = topTabAbility.getTabPosition(tabId);
        } else {
            tabPosition = -1;
        }
        this.LJIIJJI = tabPosition;
    }

    @Subscribe
    public final void onFullFeedScrollChangeEvent(C1232460i4H c1232460i4H) {
        ITopTabAbility topTabAbility;
        if (this.LIZ != null && (topTabAbility = EzHomePage.getTopTabAbility()) != null) {
            LJIIL().LJIILJJIL(topTabAbility.currentTabPosition(), false);
        }
    }

    @Subscribe
    public final void onScrollMallLynxFragmentEventEvent(C1BXM c1bxm) {
        ITopTabAbility topTabAbility;
        int tabPosition;
        if (this.LIZ != null && (topTabAbility = EzHomePage.getTopTabAbility()) != null && (tabPosition = topTabAbility.getTabPosition("homepage_mall")) >= 0) {
            LJIIL().LJIILJJIL(tabPosition, false);
        }
    }

    public final void LJIILLIIL(final int i) {
        final Integer numValueOf;
        if (this.LIZ != null) {
            ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
            if (topTabAbility != null) {
                numValueOf = Integer.valueOf(topTabAbility.currentTabPosition());
            } else {
                numValueOf = null;
            }
            TimonTransmit.android_view_View_postDelayed(LJIIL(), new Runnable() { // from class: X.1BVi
                public CallbackRunnable _d_p;
                public final /* synthetic */ boolean d = false;

                @Override // java.lang.Runnable
                public final void run() {
                    Integer numValueOf2;
                    Integer num = numValueOf;
                    ITopTabAbility topTabAbility2 = EzHomePage.getTopTabAbility();
                    if (topTabAbility2 != null) {
                        numValueOf2 = Integer.valueOf(topTabAbility2.currentTabPosition());
                    } else {
                        numValueOf2 = null;
                    }
                    if (Intrinsics.areEqual(num, numValueOf2)) {
                        C2210071BVa c2210071BVa = this;
                        int i2 = i;
                        boolean z = this.d;
                        if (i2 >= 0) {
                            if (c2210071BVa.LJIIZILJ()) {
                                c2210071BVa.LJIIL().LJIILJJIL(i2, z);
                                return;
                            }
                            return;
                        }
                        c2210071BVa.getClass();
                    }
                }
            }, 350L);
        }
    }

    @Override // X.InterfaceC2210131BVg
    public final void LIZIZ(int i) {
        RelativeLayout.LayoutParams layoutParams;
        RelativeLayout.LayoutParams layoutParams2;
        if (!(!C1FJ4.LIZ.W3())) {
            ViewGroup.LayoutParams layoutParams3 = LJIIL().getLayoutParams();
            if ((layoutParams3 instanceof RelativeLayout.LayoutParams) && (layoutParams2 = (RelativeLayout.LayoutParams) layoutParams3) != null) {
                layoutParams2.removeRule(14);
            }
            this.LJIILLIIL = true;
        } else {
            ViewGroup.LayoutParams layoutParams4 = LJIIL().getLayoutParams();
            if ((layoutParams4 instanceof RelativeLayout.LayoutParams) && (layoutParams = (RelativeLayout.LayoutParams) layoutParams4) != null) {
                layoutParams.addRule(14);
            }
            this.LJIILLIIL = false;
        }
        final ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
        if (this.LIZIZ != null && topTabAbility != null) {
            LJIJJ(i);
            if (LJIIZILJ()) {
                TimonTransmit.android_view_View_post(LJIIL(), new Runnable() { // from class: X.1BVx
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        if (HomeTopActivityTabExposeOptExp.LIZ()) {
                            MainTabStripScrollView mainTabStripScrollViewLJIIL = this.a.LJIIL();
                            ITopTabAbility iTopTabAbility = topTabAbility;
                            Intrinsics.checkNotNull(iTopTabAbility);
                            int iCurrentTabPosition = iTopTabAbility.currentTabPosition();
                            if (!mainTabStripScrollViewLJIIL.LJIIJ(iCurrentTabPosition)) {
                                mainTabStripScrollViewLJIIL.LJIIL(iCurrentTabPosition, true);
                                return;
                            }
                            return;
                        }
                        MainTabStripScrollView mainTabStripScrollViewLJIIL2 = this.a.LJIIL();
                        ITopTabAbility iTopTabAbility2 = topTabAbility;
                        Intrinsics.checkNotNull(iTopTabAbility2);
                        mainTabStripScrollViewLJIIL2.LJIIL(iTopTabAbility2.currentTabPosition(), true);
                    }
                });
            }
            topTabAbility.updateIndicatorPosition(true);
        }
    }

    @Override // X.InterfaceC2210131BVg
    public final void LJFF(C1BV7 topViewManager) {
        Intrinsics.checkNotNullParameter(topViewManager, "topViewManager");
        this.LJI = topViewManager;
        C1BVY c1bvy = new C1BVY(this);
        this.LJIILL = c1bvy;
        C2210121BVf.LIZIZ = c1bvy;
        ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
        if (topTabAbility != null) {
            MutableLiveData<Boolean> mutableLiveData = topTabAbility.getViewModel().c;
            Context context = LJIIL().getContext();
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            mutableLiveData.observe((ComponentActivity) context, new C509490Jrk(new ALambdaS518S0200000_46(this, topTabAbility, 113)));
        }
        if (!HpLazyLoadLaunchDrawableExp.LIZ()) {
            MainTopbarIconService mainTopbarIconServiceLJFF = MainTopbarIconServiceImpl.LJFF();
            if (HpPriorityToShowLatterTab.LIZJ()) {
                LJIILIIL().setImageResource(R.drawable.__res_0x7f082476);
                mainTopbarIconServiceLJFF.LIZ(LJIILIIL(), R.drawable.__res_0x7f082476, R.drawable.__res_0x7f082477);
            } else {
                mainTopbarIconServiceLJFF.LIZ(LJIILIIL(), R.drawable.__res_0x7f082475, R.drawable.__res_0x7f082474);
            }
        }
        C1BV7 c1bv7LIZIZ = C1BWF.LIZIZ();
        if (c1bv7LIZIZ != null) {
            c1bv7LIZIZ.LJJZZIII(this.LJIILJJIL);
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.1BVZ, com.ss.android.ugc.aweme.homepage.multitabs.utils.MultiTabChangeEvent, java.lang.Object] */
    @Override // X.InterfaceC2210131BVg
    public void setViewPager(final FlippableViewPager viewPager) {
        Intrinsics.checkNotNullParameter(viewPager, "viewPager");
        LJIJ();
        ?? r0 = new C1360100lO9() { // from class: X.1BVZ
            @Override // com.ss.android.ugc.aweme.homepage.multitabs.utils.MultiTabChangeEvent
            public final void LIZ(MultiTabChangeEvent.Reason reason, C781740Uen params) {
                Intrinsics.checkNotNullParameter(reason, "reason");
                Intrinsics.checkNotNullParameter(params, "params");
                InterfaceC2210481BWp interfaceC2210481BWp = this.LIZ.LJII;
                if (interfaceC2210481BWp != null) {
                    interfaceC2210481BWp.LJLLLL(reason, params);
                }
                if (reason == MultiTabChangeEvent.Reason.MAIN_TAB_CONFIG) {
                    ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
                    if (topTabAbility != null) {
                        topTabAbility.refreshTheme(Boolean.FALSE);
                    }
                    IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
                    if (bottomTabAbility != null) {
                        bottomTabAbility.e31();
                    }
                }
                this.LIZ.LJIJ();
                MainTabStripScrollView mainTabStripScrollViewLJIIL = this.LIZ.LJIIL();
                if (mainTabStripScrollViewLJIIL != null) {
                    FlippableViewPager flippableViewPager = viewPager;
                    C1BV7 c1bv7 = this.LIZ.LJI;
                    if (c1bv7 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("topViewManager");
                        c1bv7 = null;
                    }
                    List<View> listLJJLJLI = c1bv7.LJJLJLI();
                    C2210071BVa c2210071BVa = this.LIZ;
                    mainTabStripScrollViewLJIIL.LJIILIIL(flippableViewPager, listLJJLJLI, c2210071BVa.LJIIL, c2210071BVa.LJIIJJI, c2210071BVa.LJIILIIL(), this.LIZ.LJFF);
                }
            }
        };
        this.LJIIIZ = r0;
        Intrinsics.checkNotNull(r0);
        C2208361BOl.LIZ(r0);
        if (LJIIZILJ()) {
            MainTabStripScrollView mainTabStripScrollViewLJIIL = LJIIL();
            C1BV7 c1bv7 = this.LJI;
            if (c1bv7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("topViewManager");
                c1bv7 = null;
            }
            mainTabStripScrollViewLJIIL.LJIILIIL(viewPager, c1bv7.LJJLJLI(), this.LJIIL, this.LJIIJJI, LJIILIIL(), this.LJFF);
        }
        if (LJIIZILJ()) {
            LJIIL().setOnMainTabStripScrollListener(new OnMainTabStripScrollListener() { // from class: X.1BVb
                @Override // com.ss.android.ugc.aweme.homepage.ui.view.OnMainTabStripScrollListener
                public final void LIZIZ() {
                    ALog.i("MultiTabsContainer", "onDragMove");
                    C1BXN c1bxn = C1BXN.LIZIZ;
                    if (c1bxn.S7() && c1bxn.S7()) {
                        Iterator it = ((LinkedHashMap) C2210121BVf.LIZ).entrySet().iterator();
                        while (it.hasNext()) {
                            ((InterfaceC2210461BWn) ((Map.Entry) it.next()).getValue()).LIZ();
                        }
                    }
                    C2266561Dgp.LIZ.getClass();
                    C1D5G mPFHomeTabBubbleAbility = EzHomePage.getMPFHomeTabBubbleAbility();
                    if (mPFHomeTabBubbleAbility != null) {
                        mPFHomeTabBubbleAbility.V01();
                    }
                    C2266561Dgp.LJII();
                }

                @Override // com.ss.android.ugc.aweme.homepage.ui.view.OnMainTabStripScrollListener
                public final void LIZ(boolean z) {
                    this.LIZ.LJIILJJIL(z);
                }

                @Override // com.ss.android.ugc.aweme.homepage.ui.view.OnMainTabStripScrollListener
                public final void LIZJ(OnMainTabStripScrollListener.TouchScrollState touchScrollState) {
                    Intrinsics.checkNotNullParameter(touchScrollState, "touchScrollState");
                    if (touchScrollState == OnMainTabStripScrollListener.TouchScrollState.IDLE) {
                        TrackerAttributionWrapper.LIZLLL("homepage_tab_slide", "com.ss.android.ugc.aweme.homepage.tab.top.MultiTabsContainer", "com.ss.android.ugc.aweme.homepage.tab.top.MultiTabsContainer$setOnTabScrollListener$1", "onTouchScrollStateChanged", "(Lcom/ss/android/ugc/aweme/homepage/ui/view/OnMainTabStripScrollListener$TouchScrollState;)V", "0");
                        C1700310uEs.LIZIZ.LIZIZ(this.LIZ.LJIIL());
                        EventBusWrapper.post(new Object() { // from class: X.0lOB
                        });
                    }
                    EventBusWrapper.post(touchScrollState);
                }

                @Override // com.ss.android.ugc.aweme.homepage.ui.view.OnMainTabStripScrollListener
                public final void LIZLLL(OnMainTabStripScrollListener.ScrollReason scrollReason) {
                    Intrinsics.checkNotNullParameter(scrollReason, "scrollReason");
                    LifecycleOwner mainActivityLifecycleOwner = EzHomePage.INSTANCE.getMainActivityLifecycleOwner();
                    if (mainActivityLifecycleOwner != null) {
                        C788130Up6.LIZ.getClass();
                        InterfaceC2208901BQn interfaceC2208901BQn = (InterfaceC2208901BQn) C788130Up6.LJFF(InterfaceC2208901BQn.class, mainActivityLifecycleOwner);
                        if (interfaceC2208901BQn != null) {
                            interfaceC2208901BQn.uA(scrollReason.getReasonName());
                        }
                    }
                }

                @Override // com.ss.android.ugc.aweme.homepage.ui.view.OnMainTabStripScrollListener
                public final void onTabSelected(String str) {
                    C1BXN c1bxn = C1BXN.LIZIZ;
                    if (c1bxn.S7() && c1bxn.S7()) {
                        Iterator it = ((LinkedHashMap) C2210121BVf.LIZ).entrySet().iterator();
                        while (it.hasNext()) {
                            ((InterfaceC2210461BWn) ((Map.Entry) it.next()).getValue()).LIZIZ();
                        }
                    }
                }
            });
        }
        if (this.LIZLLL != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LJIILIIL(), new ACListenerS82S0100000_46(this, 35));
        }
    }

    public void LJIILJJIL(boolean z) {
        String strCurrentSelectTab;
        String str;
        int i;
        ITopTabAbility topTabAbility;
        C2209671BTm viewModel;
        MutableLiveData<Float> mutableLiveData;
        Float value;
        if (!LJIIZILJ()) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = LJIIL().getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
        if (z) {
            if (!this.LJ) {
                this.LJ = true;
                MainTopbarIconService mainTopbarIconServiceLJFF = MainTopbarIconServiceImpl.LJFF();
                if (HpPriorityToShowLatterTab.LIZJ()) {
                    if (mainTopbarIconServiceLJFF.isDarkMode()) {
                        i = R.drawable.__res_0x7f082476;
                    } else {
                        i = R.drawable.__res_0x7f082477;
                    }
                    mainTopbarIconServiceLJFF.LIZ(LJIILIIL(), R.drawable.__res_0x7f082476, R.drawable.__res_0x7f082477);
                } else {
                    if (mainTopbarIconServiceLJFF.isDarkMode()) {
                        i = R.drawable.__res_0x7f082475;
                    } else {
                        i = R.drawable.__res_0x7f082474;
                    }
                    mainTopbarIconServiceLJFF.LIZ(LJIILIIL(), R.drawable.__res_0x7f082475, R.drawable.__res_0x7f082474);
                }
                LJIILIIL().setImageResource(i);
                if (ScreenInBurnStrategyV6Experiment.LIZ() && (topTabAbility = EzHomePage.getTopTabAbility()) != null && (viewModel = topTabAbility.getViewModel()) != null && (mutableLiveData = viewModel.j) != null && (value = mutableLiveData.getValue()) != null) {
                    mainTopbarIconServiceLJFF.LIZJ(LJIILIIL(), value.floatValue());
                    mainTopbarIconServiceLJFF.LIZIZ(LJIILIIL());
                }
            }
            ImageView imageViewLJIILIIL = LJIILIIL();
            if (imageViewLJIILIIL == null || imageViewLJIILIIL.getVisibility() != 0) {
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                ITopTabAbility topTabAbility2 = EzHomePage.getTopTabAbility();
                if (topTabAbility2 == null || (strCurrentSelectTab = topTabAbility2.currentSelectTab(true)) == null) {
                    strCurrentSelectTab = "null";
                }
                eventMapBuilderNewBuilder.appendParam("land_tab", strCurrentSelectTab);
                if (HpPriorityToShowLatterTab.LIZJ()) {
                    str = "enter_key";
                } else {
                    str = "triangle";
                }
                eventMapBuilderNewBuilder.appendParam("button_style", str);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("top_tab_return_feed_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.homepage.tab.top.MultiTabsContainer", "com.ss.android.ugc.aweme.homepage.tab.top.MultiTabsContainer", "handleOnLastTabFullyGone", "(Z)V", "0");
            }
            ImageView imageViewLJIILIIL2 = LJIILIIL();
            if (imageViewLJIILIIL2 != null) {
                imageViewLJIILIIL2.setVisibility(0);
            }
            layoutParams2.rightMargin = 0;
        } else {
            ImageView imageViewLJIILIIL3 = LJIILIIL();
            if (imageViewLJIILIIL3 != null) {
                imageViewLJIILIIL3.setVisibility(8);
            }
            layoutParams2.rightMargin = this.LJIILIIL;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(LJIIL(), layoutParams2);
    }

    public void LJIJJ(int i) {
        ViewGroup.LayoutParams layoutParams;
        int iLIZ;
        int iLIZJ;
        int iIntValue;
        ITopTabContainerMargin iTopTabContainerMarginLIZIZ = TopTabContainerMarginDefaultImpl.LIZIZ();
        ViewGroup viewGroup = this.LIZIZ;
        ViewGroup.MarginLayoutParams marginLayoutParams = null;
        if (viewGroup != null) {
            layoutParams = viewGroup.getLayoutParams();
        } else {
            Intrinsics.throwUninitializedPropertyAccessException("tabContainerView");
            layoutParams = null;
        }
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        }
        if (marginLayoutParams != null) {
            marginLayoutParams.leftMargin = 0;
            marginLayoutParams.rightMargin = 0;
            marginLayoutParams.setMarginStart(0);
            marginLayoutParams.setMarginEnd(0);
        }
        C1FJ4 c1fj4 = C1FJ4.LIZ;
        if (c1fj4.W3()) {
            C20517715Ae.LIZ.getClass();
            iLIZ = C20517715Ae.LIZ();
        } else {
            Boolean bool = this.LJIJ;
            if (bool != null) {
                bool.booleanValue();
            }
            iLIZ = iTopTabContainerMarginLIZIZ.LIZ();
        }
        this.LJIIL = iLIZ;
        MainTabStripScrollView scrollContainerView = LJIIL();
        if (LJIIZILJ()) {
            if (c1fj4.W3()) {
                C20517715Ae.LIZ.getClass();
                iLIZJ = C20517715Ae.LIZIZ();
            } else {
                Boolean bool2 = this.LJIJ;
                if (bool2 != null) {
                    bool2.booleanValue();
                }
                iLIZJ = iTopTabContainerMarginLIZIZ.LIZJ();
            }
            this.LJIILIIL = iLIZJ;
            if (!(!c1fj4.W3())) {
                boolean z = scrollContainerView.getParent() instanceof View;
                int iLJIIJJI = LJIIJJI();
                this.LJIIZILJ = iLJIIJJI;
                Integer num = this.LJIJI;
                if (num != null) {
                    iIntValue = num.intValue();
                } else {
                    iIntValue = 0;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("before: screenWidth: ");
                sb.append(iLJIIJJI);
                sb.append(", tabContentWidthWithSpace = ");
                sb.append(iIntValue);
                sb.append(", scrollViewLeftSpace = ");
                sb.append(this.LJIIL);
                sb.append(", scrollViewRightSpace =");
                sb.append(this.LJIILIIL);
                ALog.i("MultiTabsContainer", StringBuilderCache.release(sb));
                if (iLJIIJJI > 0 && iIntValue > 0 && Intrinsics.areEqual(this.LJIJ, Boolean.TRUE)) {
                    int i2 = this.LJIIL;
                    int i3 = this.LJIILIIL;
                    int i4 = (((iLJIIJJI - iIntValue) - i2) - i3) / 2;
                    if (i4 > 0) {
                        this.LJIIL = i2 + i4;
                        this.LJIILIIL = i3 + i4;
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("after: offsetMargin = ");
                    sb2.append(i4);
                    sb2.append(", scrollViewLeftSpace = ");
                    sb2.append(this.LJIIL);
                    sb2.append(", scrollViewRightSpace =");
                    sb2.append(this.LJIILIIL);
                    ALog.i("MultiTabsContainer", StringBuilderCache.release(sb2));
                }
            }
            C1214150hak.LJI(scrollContainerView, this.LJIIL);
            ViewExtKt.setMarginStart(scrollContainerView, this.LJIIL);
            int i5 = this.LJIILIIL;
            Intrinsics.checkNotNullParameter(scrollContainerView, "scrollContainerView");
            C1214150hak.LJII(LJIILIIL(), i5);
            ImageView imageViewLJIILIIL = LJIILIIL();
            if (imageViewLJIILIIL == null || imageViewLJIILIIL.getVisibility() != 0) {
                C1214150hak.LJII(scrollContainerView, i5);
                ViewExtKt.LIZJ(i5, scrollContainerView);
            }
            scrollContainerView.requestLayout();
            LJIIL().setLeftSpace(this.LJIIL);
            if (Intrinsics.areEqual(this.LJIJ, Boolean.TRUE)) {
                LJIILJJIL(false);
            }
        }
    }

    public final void LJIILL(ViewGroup rootView, ViewGroup tabContainerView) throws Resources.NotFoundException {
        int i;
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(tabContainerView, "tabContainerView");
        EventBusWrapper.register(this);
        this.LIZIZ = tabContainerView;
        this.LIZJ = rootView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id._4oy_res_0x7f0ac701);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        ImageView imageView = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Intrinsics.checkNotNullParameter(imageView, "<set-?>");
        this.LIZLLL = imageView;
        if (HpPriorityToShowLatterTab.LIZ() != 2 && HpPriorityToShowLatterTab.LIZ() != 3) {
            C1FJ4 c1fj4 = C1FJ4.LIZ;
            if (C1FJ4.LIZ()) {
                ViewGroup.LayoutParams layoutParams = LJIILIIL().getLayoutParams();
                int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 32 * c1fj4.s3(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                layoutParams.width = iRoundToInt;
                layoutParams.height = iRoundToInt;
            }
        } else {
            float f = 28;
            int iRoundToInt2 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            float f2 = 5;
            int iRoundToInt3 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            C1FJ4 c1fj42 = C1FJ4.LIZ;
            if (C1FJ4.LIZ()) {
                float fS3 = c1fj42.s3();
                iRoundToInt2 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f * fS3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                iRoundToInt3 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2 * fS3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            }
            ViewGroup.LayoutParams layoutParams2 = LJIILIIL().getLayoutParams();
            layoutParams2.width = iRoundToInt2;
            layoutParams2.height = iRoundToInt2;
            LJIILIIL().setPadding(iRoundToInt3, iRoundToInt3, iRoundToInt3, iRoundToInt3);
        }
        if (!(this instanceof PadMultiTabsContainer)) {
            i = LJIILIIL().getLayoutParams().width;
        } else {
            i = 0;
        }
        this.LJFF = i;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.kv5);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        MainTabStripScrollView mainTabStripScrollView = (MainTabStripScrollView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        Intrinsics.checkNotNullParameter(mainTabStripScrollView, "<set-?>");
        this.LIZ = mainTabStripScrollView;
        ViewGroup viewGroup = this.LIZIZ;
        ViewGroup viewGroup2 = null;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabContainerView");
            viewGroup = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(rootView, viewGroup);
        MainTabStripScrollView mainTabStripScrollViewLJIIL = LJIIL();
        ViewGroup viewGroup3 = this.LIZIZ;
        if (viewGroup3 != null) {
            viewGroup2 = viewGroup3;
        } else {
            Intrinsics.throwUninitializedPropertyAccessException("tabContainerView");
        }
        mainTabStripScrollViewLJIIL.addView(viewGroup2);
        LJIIL().setFadingEdgeLength(UnitUtils.dp2px(2 * C1FJ4.LIZ.k4()));
        C1214150hak.LJII(LJIILIIL(), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 55, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        if (!HpLazyLoadLaunchDrawableExp.LIZ() && !HpPriorityToShowLatterTab.LIZJ()) {
            LJIILIIL().setImageResource(R.drawable.__res_0x7f082475);
        }
        if (((Number) AccessibilityAdaptExp.LIZ.getValue()).intValue() == 1) {
            LJIILIIL().setContentDescription("返回推荐页");
        }
        int dimensionPixelSize = LJIIL().getResources().getDimensionPixelSize(R.dimen.__res_0x7f07061c);
        this.LJIIL = dimensionPixelSize;
        this.LJIILIIL = dimensionPixelSize;
    }
}
