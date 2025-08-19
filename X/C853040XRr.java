package X;

import O.O;
import X.C0XF5;
import X.C0XHH;
import X.C1BQX;
import X.C853040XRr;
import Y.AObjectS157S0100000_19;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.gateway.TabRouteConfig;
import com.ss.android.ugc.aweme.pad_api.multi_screen.multi_screen.IPadMultiScreenDelegate;
import com.ss.android.ugc.aweme.sidebar.AbsHomeSideBarFragment;
import com.ss.android.ugc.aweme.sidebar.HomeSideBarFragmentV2;
import com.ss.android.ugc.aweme.sidebar.HomeSideBarServiceProxy;
import com.ss.android.ugc.aweme.sidebar.ILiteComponentLifeCycle;
import com.ss.android.ugc.aweme.sidebar.LiteComponentManager;
import com.ss.android.ugc.aweme.sidebar.bubble.BaseSideBarBubbleManager;
import com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent;
import com.ss.android.ugc.aweme.sidebar.component.otherbusiness.msg.SideBarNotificationCellComponent;
import com.ss.android.ugc.aweme.sidebar.entrance.HomeSideBarContainerViewModel;
import com.ss.android.ugc.aweme.sidebar.setting.BusinessRefreshSideBarConfigWhiteList;
import com.ss.android.ugc.aweme.sidebar.utils.HomeSideBarLargeModeUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS0S2120000_20;
import kotlin.jvm.internal.ALambdaS27S2000000_20;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* renamed from: X.0XRr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C853040XRr implements C0XRT, ByteXGenericLifecycleObserver {
    public final AbsHomeSideBarFragment a;
    public final LiteComponentManager<BaseSideBarCellComponent> b;
    public final Map<String, Map<String, MutableLiveData<Object>>> c;
    public final Lazy d;
    public final Lazy e;
    public int f;
    public final List<InterfaceC565180LzN> g;
    public int h;
    public final HomeSideBarContainerViewModel i;
    public final List<C0XS7> j;
    public final HomeSideBarLargeModeUtils k;
    public RunnableC853110XRy l;

    /* renamed from: m, reason: collision with root package name */
    public C853090XRw f2439m;

    @Override // X.C0XS1
    public final void LJIJ() {
        this.f2439m = null;
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    @Override // X.InterfaceC851170XKm
    public final C0WY0 LJIL() {
        return this.k;
    }

    @Override // X.C0XJ0
    public final String LJI() {
        return this.a.h;
    }

    @Override // X.C0XJ0
    public final String LJIIL() {
        return this.a.j;
    }

    @Override // X.InterfaceC851170XKm
    public final boolean LJIIZILJ() {
        if (this.l != null) {
            return true;
        }
        return false;
    }

    @Override // X.C0XJ0
    public final String LJJIIJZLJL() {
        return this.a.uV();
    }

    @Override // X.C0XJ0
    public final long LJJJJIZL() {
        return this.a.r;
    }

    @Override // X.C0XRK
    public final void Y1() {
        ((HomeSideBarFragmentV2) this.a).Y1();
    }

    @Override // X.C0XJ0
    public final String getEnterFrom() {
        return this.a.g;
    }

    @Override // X.C0XJ0
    public final String getEnterMethod() {
        return this.a.getEnterMethod();
    }

    @Override // X.InterfaceC851170XKm
    public final int LIZ() {
        return ((Number) this.a.v.getValue()).intValue();
    }

    public final AbstractC21647719h2 LIZJ() {
        return (AbstractC21647719h2) this.e.getValue();
    }

    @Override // X.InterfaceC851170XKm
    public final boolean LJIILIIL() {
        AbstractC21647719h2 abstractC21647719h2LIZJ = LIZJ();
        if (abstractC21647719h2LIZJ != null) {
            return abstractC21647719h2LIZJ.isCurrentPager("page_side_bar");
        }
        return false;
    }

    @Override // X.C0XJ0
    public final boolean LJJIIZI() {
        if (LIZIZ("recently_apps") != null) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC851170XKm
    public final void LJJLIIIJLLLLLLLZ() {
        ALog.d("HomeSideBarAbility", "Components Release");
        ((LinkedHashMap) this.c).clear();
    }

    @Override // X.C0XRK
    public final void LJIILL() {
        Iterator<C0XS7> it = this.j.iterator();
        while (it.hasNext()) {
            it.next().LIZ();
        }
    }

    @Override // X.C0XRK
    public final void LJJIJ() {
        this.f2439m = null;
        Iterator<InterfaceC565180LzN> it = this.g.iterator();
        while (it.hasNext()) {
            it.next().onClose();
        }
    }

    @Override // X.C0XS1
    public final void LJJIJIL() {
        C853090XRw c853090XRw = this.f2439m;
        this.f2439m = null;
        if (c853090XRw != null) {
            LJJIJLIJ(c853090XRw.LIZ, c853090XRw.LIZIZ, c853090XRw.LIZJ, c853090XRw.LIZLLL);
        }
    }

    @Override // X.C0XJ0
    public final C0XOJ LJJIL() {
        BaseSideBarBubbleManager baseSideBarBubbleManager = (BaseSideBarBubbleManager) this.d.getValue();
        baseSideBarBubbleManager.getClass();
        return new C0XOJ(baseSideBarBubbleManager.LJI, baseSideBarBubbleManager.LJ, baseSideBarBubbleManager.LJFF);
    }

    @Override // X.C0XRK
    public final void LLFII() {
        Iterator it = ((ArrayList) this.g).iterator();
        while (it.hasNext()) {
            ((InterfaceC565180LzN) it.next()).onOpen();
        }
        RunnableC853110XRy runnableC853110XRy = this.l;
        if (runnableC853110XRy != null) {
            runnableC853110XRy.run();
        }
    }

    @Override // X.C0XJ0
    public final long LJJLI() {
        long j = this.a.r;
        if (j <= 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("durationAfterEnterSideBar, enterTimeStamp:");
            sb.append(j);
            sb.append(", sidebar is opened:");
            sb.append(LJIILIIL());
            ALog.e("HomeSideBarAbility", StringBuilderCache.release(sb));
            return 0L;
        }
        return SystemClock.elapsedRealtime() - j;
    }

    @Override // X.InterfaceC851170XKm
    public final void LJLJJLL(InterfaceC565180LzN interfaceC565180LzN) {
        LJIJJLI(null, interfaceC565180LzN);
    }

    @Override // X.InterfaceC851170XKm
    public final void LJLL(boolean z) {
        LJJLJ("auto", z);
    }

    @Override // X.C0XJ0
    public final int LJLLI(String businessId) {
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        return 1;
    }

    @Override // X.C0XJ0
    public final void setEnterFrom(String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
    }

    @Override // X.InterfaceC851170XKm
    public final void LJJJJZ(InterfaceC565180LzN interfaceC565180LzN) {
        if (interfaceC565180LzN != null) {
            ((ArrayList) this.g).remove(interfaceC565180LzN);
        }
    }

    @Override // X.C0XJ0
    public final void LJJLL(final String businessId) {
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        ThreadUtils.runOnUiThread(new Runnable() { // from class: com.ss.android.ugc.aweme.sidebar.ability.HomeSideBarAbility$removeComponent$1
            public CallbackRunnable _d_p;
            public final /* synthetic */ boolean c = true;

            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            public final void run() {
                Object objCreateFailure;
                C0XF5 homeSideBarEntranceAbility;
                ViewParent parent;
                ViewGroup viewGroup;
                C1BQX.LIZIZ.LIZLLL("HomeSideBarAbility", O.C("Remove Component:", businessId));
                C853040XRr c853040XRr = this;
                String str = businessId;
                boolean z = this.c;
                try {
                    BaseSideBarCellComponent baseSideBarCellComponent = (BaseSideBarCellComponent) c853040XRr.b.LIZIZ(str);
                    if (baseSideBarCellComponent != 0) {
                        List<String> listFl1 = null;
                        if ((baseSideBarCellComponent instanceof C0XHH) && ((C0XHH) baseSideBarCellComponent).LJIJI() >= 0) {
                            ((C0XHH) baseSideBarCellComponent).LJIIIIZZ(new ALambdaS851S0100000_20(baseSideBarCellComponent, 713));
                        } else {
                            View viewLJJ = BaseSideBarCellComponent.LJJ(baseSideBarCellComponent);
                            if (viewLJJ != null) {
                                parent = viewLJJ.getParent();
                            } else {
                                parent = null;
                            }
                            if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, viewLJJ);
                                if (viewGroup.getChildCount() <= 0) {
                                    ViewExtensionsKt.LJIIIZ(viewGroup);
                                }
                            }
                            baseSideBarCellComponent.LJII();
                            baseSideBarCellComponent.LJIIIZ();
                        }
                        c853040XRr.b.LIZLLL(str);
                        HomeSideBarContainerViewModel homeSideBarContainerViewModel = c853040XRr.i;
                        if (homeSideBarContainerViewModel != null) {
                            listFl1 = homeSideBarContainerViewModel.fl1();
                        }
                        if (TypeIntrinsics.isMutableList(listFl1) && listFl1 != null) {
                            listFl1.remove(str);
                        }
                    }
                    if (z && (homeSideBarEntranceAbility = EzHomePage.INSTANCE.getHomeSideBarEntranceAbility()) != null) {
                        homeSideBarEntranceAbility.LJI(str);
                    }
                    objCreateFailure = Unit.INSTANCE;
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.si.abi.HomeSideBarAbility$removeComponent$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                if (thM1869exceptionOrNullimpl != null) {
                    C1BQX.LIZIZ.LIZIZ("HomeSideBarAbility", "HomeSideBar#removeComponent", thM1869exceptionOrNullimpl);
                    EnsureManager.ensureNotReachHere(thM1869exceptionOrNullimpl, "HomeSideBar#removeComponent");
                }
            }
        });
    }

    @Override // X.C0XFV
    public final BaseSideBarCellComponent LJL(String businessId) {
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        return (BaseSideBarCellComponent) this.b.LIZIZ(businessId);
    }

    @Override // X.InterfaceC851170XKm
    public final void x1(String businessId) {
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        AbsHomeSideBarFragment absHomeSideBarFragment = this.a;
        absHomeSideBarFragment.getClass();
        absHomeSideBarFragment.l = businessId;
    }

    public final BaseSideBarCellComponent LIZIZ(String str) {
        C0XRZ c0xrz;
        BaseSideBarCellComponent baseSideBarCellComponent = (BaseSideBarCellComponent) this.b.LIZIZ(str);
        if (baseSideBarCellComponent == null) {
            ILiteComponentLifeCycle iLiteComponentLifeCycleLIZIZ = this.b.LIZIZ("more_function_page");
            if (!(iLiteComponentLifeCycleLIZIZ instanceof C0XRZ) || (c0xrz = (C0XRZ) iLiteComponentLifeCycleLIZIZ) == null) {
                return null;
            }
            return c0xrz.LIZLLL(str);
        }
        return baseSideBarCellComponent;
    }

    @Override // X.InterfaceC851170XKm
    public final boolean LJJIJL(String businessId) {
        CopyOnWriteArrayList<String> copyOnWriteArrayList;
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        HomeSideBarContainerViewModel homeSideBarContainerViewModel = this.i;
        if (homeSideBarContainerViewModel != null && (copyOnWriteArrayList = homeSideBarContainerViewModel.h) != null) {
            return copyOnWriteArrayList.contains(businessId);
        }
        return false;
    }

    @Override // X.C0XJ0
    public final void LJJLIIIIJ(String businessId) {
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        if (businessId.length() > 0) {
            ((C0XS9) this.d.getValue()).LIZLLL(businessId);
        }
    }

    @Override // X.InterfaceC851170XKm
    public final void LLD(C852460XPl listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (!((ArrayList) this.j).contains(listener)) {
            ((ArrayList) this.j).add(listener);
        }
    }

    @Override // X.InterfaceC851170XKm
    public final void LJJJJLL(AObjectS157S0100000_19 observer) {
        LiveData liveData;
        Intrinsics.checkNotNullParameter(observer, "observer");
        Map map = (Map) ((LinkedHashMap) this.c).get("customer_service_component");
        if (map != null && (liveData = (LiveData) map.get("notice_outer_sidebar_dot")) != null) {
            liveData.removeObserver(observer);
        }
    }

    @Override // X.InterfaceC851170XKm
    public final void LJJLIIIJLJLI(SideBarNotificationCellComponent self) {
        Intrinsics.checkNotNullParameter(self, "self");
        String str = self.a.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateOutEntryNumDot:");
        sb.append(str);
        sb.append(" num:");
        sb.append(0);
        ALog.i("HomeSideBarAbility", StringBuilderCache.release(sb));
        C0XF5 homeSideBarEntranceAbility = EzHomePage.INSTANCE.getHomeSideBarEntranceAbility();
        if (homeSideBarEntranceAbility != null) {
            homeSideBarEntranceAbility.updateNumberDotTips(str, 0, null, null, null, null, null);
        }
    }

    @Override // X.InterfaceC851170XKm
    public final void LJLIL(AObjectS157S0100000_19 observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        if (!this.c.containsKey("customer_service_component")) {
            this.c.put("customer_service_component", new LinkedHashMap());
        }
        Map map = (Map) ((LinkedHashMap) this.c).get("customer_service_component");
        if (map != null) {
            if (!map.containsKey("notice_outer_sidebar_dot")) {
                map.put("notice_outer_sidebar_dot", new MutableLiveData());
            }
            LiveData liveData = (LiveData) map.get("notice_outer_sidebar_dot");
            if (liveData != null) {
                liveData.observeForever(observer);
            }
        }
    }

    @Override // X.InterfaceC851170XKm
    public final void LJJJJLI(String str, boolean z) {
        LJJLIIIJ(str, "", z);
    }

    @Override // X.C0XJ0
    public final void setEnterMethod(String enterMethod, boolean z) {
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
    }

    @Override // X.C0XRK
    public final void LJLIIIL(C0XJ0 innerAbility, InterfaceC853080XRv fragmentAbility) {
        Intrinsics.checkNotNullParameter(innerAbility, "innerAbility");
        Intrinsics.checkNotNullParameter(fragmentAbility, "fragmentAbility");
    }

    @Override // X.C0XFV
    public final void LJJIZ(String businessId, List<String> tabIds) {
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        Intrinsics.checkNotNullParameter(tabIds, "tabIds");
        ((HomeSideBarFragmentV2) this.a).yj(businessId, tabIds);
    }

    @Override // X.InterfaceC851170XKm
    public final void LJJLJ(String method, boolean z) {
        Intrinsics.checkNotNullParameter(method, "method");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("closeSideBar smooth:");
        sb.append(z);
        sb.append(" method:");
        sb.append(method);
        ALog.i("HomeSideBarAbility", StringBuilderCache.release(sb));
        ((HomeSideBarFragmentV2) this.a).setQuitMethod(method);
        TabRouteConfig tabRouteConfig = new TabRouteConfig("close_side_bar", method, "HomeSideBarAbility_closeSideBar", 0);
        AbstractC21647719h2 abstractC21647719h2LIZJ = LIZJ();
        if (abstractC21647719h2LIZJ != null) {
            abstractC21647719h2LIZJ.Hl1(tabRouteConfig, "page_feed", z);
        }
    }

    @Override // X.InterfaceC851170XKm
    public final void LJIJJLI(final LifecycleOwner lifecycleOwner, InterfaceC565180LzN interfaceC565180LzN) {
        Lifecycle.State currentState;
        Lifecycle lifecycle;
        Lifecycle lifecycle2;
        Lifecycle.State currentState2 = null;
        if (lifecycleOwner != null && (lifecycle2 = lifecycleOwner.getLifecycle()) != null) {
            currentState = lifecycle2.getCurrentState();
        } else {
            currentState = null;
        }
        if (currentState != Lifecycle.State.DESTROYED && !CollectionsKt___CollectionsKt.contains(this.g, interfaceC565180LzN)) {
            if (interfaceC565180LzN != null) {
                ((ArrayList) this.g).add(interfaceC565180LzN);
                if (lifecycleOwner != null) {
                    final WeakReference weakReference = new WeakReference(interfaceC565180LzN);
                    lifecycleOwner.getLifecycle().addObserver(new LifecycleEventObserver(this, lifecycleOwner, weakReference) { // from class: X.0UqI
                        public final LifecycleOwner a;
                        public final WeakReference<InterfaceC565180LzN> b;
                        public final /* synthetic */ C853040XRr c;

                        @Override // androidx.lifecycle.LifecycleEventObserver
                        public final void onStateChanged(LifecycleOwner source, Lifecycle.Event event) {
                            InterfaceC565180LzN interfaceC565180LzN2;
                            Intrinsics.checkNotNullParameter(source, "source");
                            Intrinsics.checkNotNullParameter(event, "event");
                            if (this.a.getLifecycle().getCurrentState() == Lifecycle.State.DESTROYED && (interfaceC565180LzN2 = this.b.get()) != null) {
                                this.c.LJJJJZ(interfaceC565180LzN2);
                            }
                        }

                        {
                            Intrinsics.checkNotNullParameter(lifecycleOwner, "mOwner");
                            Intrinsics.checkNotNullParameter(weakReference, "mWrapped");
                            this.c = this;
                            this.a = lifecycleOwner;
                            this.b = weakReference;
                        }
                    });
                    return;
                }
                return;
            }
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("current lifecycle state:");
        if (lifecycleOwner != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
            currentState2 = lifecycle.getCurrentState();
        }
        sb.append(currentState2);
        sb.append(", or has contained this listener");
        ALog.e("HomeSideBarAbility", StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC851170XKm
    public final void LJJ(String businessId, String businessScene) {
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        Intrinsics.checkNotNullParameter(businessScene, "businessScene");
        BusinessRefreshSideBarConfigWhiteList.LIZ.getClass();
        if (!BusinessRefreshSideBarConfigWhiteList.LIZ(businessScene)) {
            C1BQX c1bqx = C1BQX.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("refreshSideBarConfig failed.");
            sb.append(businessId);
            sb.append(" scene:");
            sb.append(businessScene);
            sb.append(" not in white list.");
            c1bqx.LJIIIIZZ("HomeSideBarAbility", StringBuilderCache.release(sb));
            return;
        }
        if (!this.a.s) {
            C1BQX c1bqx2 = C1BQX.LIZIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("refreshSideBarConfig failed.");
            sb2.append(businessId);
            sb2.append(" scene:");
            sb2.append(businessScene);
            sb2.append(" sidebar is not opening.");
            c1bqx2.LJIIIIZZ("HomeSideBarAbility", StringBuilderCache.release(sb2));
            this.l = new RunnableC853110XRy(this, businessId, businessScene);
            return;
        }
        this.l = null;
        HomeSideBarServiceProxy.INSTANCE.businessInHomeSideBar(businessId, new ALambdaS27S2000000_20(businessId, businessScene, 1));
    }

    public C853040XRr(AbsHomeSideBarFragment fragment, C0XG6 componentManager) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(componentManager, "componentManager");
        this.a = fragment;
        this.b = componentManager;
        this.c = new LinkedHashMap();
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 712));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 714));
        this.f = -1;
        this.g = new ArrayList();
        this.h = -1;
        this.j = new ArrayList();
        this.k = new HomeSideBarLargeModeUtils();
        AbstractC21647719h2 abstractC21647719h2LIZJ = LIZJ();
        if (abstractC21647719h2LIZJ != null) {
            abstractC21647719h2LIZJ.rl1(fragment, new AObjectS157S0100000_19(this, 87));
        }
        AbstractC21647719h2 abstractC21647719h2LIZJ2 = LIZJ();
        if (abstractC21647719h2LIZJ2 != null) {
            abstractC21647719h2LIZJ2.ul1(fragment, new AObjectS157S0100000_19(this, 88));
        }
        FragmentActivity activity = fragment.getActivity();
        if (activity != null) {
            this.i = (HomeSideBarContainerViewModel) ViewModelProviders.of(activity).get(HomeSideBarContainerViewModel.class);
        }
    }

    @Override // X.InterfaceC851170XKm
    public final void LJJLIIIJ(String str, String targetBusinessId, boolean z) {
        Intrinsics.checkNotNullParameter(targetBusinessId, "targetBusinessId");
        IPadMultiScreenDelegate iPadMultiScreenDelegate = IPadMultiScreenDelegate.INSTANCE;
        if (iPadMultiScreenDelegate.isMultiSplitScreenOpen(this.a.getActivity())) {
            FragmentActivity activity = this.a.getActivity();
            if (activity != null) {
                iPadMultiScreenDelegate.LIZJ(activity, true, "click_sidebar", new ALambdaS0S2120000_20(this, str, true, targetBusinessId, z, 1));
                return;
            }
            return;
        }
        LIZLLL(str, targetBusinessId, true, z);
    }

    @Override // X.InterfaceC851170XKm
    public final void LJJJJI(Object obj, String businessId, String key) {
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        Intrinsics.checkNotNullParameter(key, "key");
        if (!this.c.containsKey(businessId)) {
            this.c.put(businessId, new LinkedHashMap());
        }
        Map map = (Map) ((LinkedHashMap) this.c).get(businessId);
        if (map != null) {
            if (!map.containsKey(key)) {
                map.put(key, new MutableLiveData());
            }
            if (ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) == ThreadMethodProxy.currentThread()) {
                LiveData liveData = (LiveData) map.get(key);
                if (liveData != null) {
                    liveData.setValue(obj);
                    return;
                }
                return;
            }
            LiveData liveData2 = (LiveData) map.get(key);
            if (liveData2 == null) {
                return;
            }
            liveData2.postValue(obj);
        }
    }

    @Override // X.InterfaceC851170XKm
    public final void LJJLIIJ(String enterFrom, String enterEntrancePendantStatus, String businessId, String componentId) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterEntrancePendantStatus, "enterEntrancePendantStatus");
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        ((HomeSideBarFragmentV2) this.a).setEnterFrom(enterFrom);
        ((HomeSideBarFragmentV2) this.a).GJ(enterEntrancePendantStatus);
        ((HomeSideBarFragmentV2) this.a).mP(businessId);
        ((HomeSideBarFragmentV2) this.a).Gw(componentId);
    }

    @Override // X.InterfaceC851170XKm
    public final void LJJJLZIJ(String businessId, String key, LifecycleOwner lifecycleOwner, Observer<Object> observer) {
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        if (!this.c.containsKey(businessId)) {
            this.c.put(businessId, new LinkedHashMap());
        }
        Map map = (Map) ((LinkedHashMap) this.c).get(businessId);
        if (map != null) {
            if (!map.containsKey(key)) {
                map.put(key, new MutableLiveData());
            }
            LiveData liveData = (LiveData) map.get(key);
            if (liveData != null) {
                liveData.observe(lifecycleOwner, observer);
            }
        }
    }

    public final void LIZLLL(String str, String str2, boolean z, boolean z2) {
        String str3;
        String str4;
        String strCurrentShowTab;
        AbstractC21647719h2 abstractC21647719h2LIZJ;
        C1BQX c1bqx = C1BQX.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("openSideBar enterFrom:");
        sb.append(str);
        sb.append(", business_id:");
        sb.append(str2);
        sb.append(", track_default_info:");
        sb.append(z2);
        c1bqx.LIZLLL("HomeSideBarAbility", StringBuilderCache.release(sb));
        if (str == null) {
            str3 = "unknown";
        } else {
            str3 = str;
        }
        if (z2) {
            str4 = "click";
        } else {
            str4 = "auto";
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("HomeSideBarAbility_internalOpenSideBar_");
        sb2.append(str2);
        TabRouteConfig tabRouteConfig = new TabRouteConfig(str3, str4, StringBuilderCache.release(sb2), 0);
        IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
        if (bottomTabAbility != null) {
            strCurrentShowTab = bottomTabAbility.currentShowTab();
        } else {
            strCurrentShowTab = null;
        }
        if (!Intrinsics.areEqual(strCurrentShowTab, "homepage_home")) {
            AbstractC21647719h2 abstractC21647719h2LIZJ2 = LIZJ();
            if ((abstractC21647719h2LIZJ2 == null || !abstractC21647719h2LIZJ2.isCurrentPager("page_feed")) && (abstractC21647719h2LIZJ = LIZJ()) != null) {
                abstractC21647719h2LIZJ.Kl1(tabRouteConfig);
            }
            C1BSL iMPFPageAbility = EzHomePage.getIMPFPageAbility();
            if (iMPFPageAbility != null) {
                iMPFPageAbility.Sj0("homepage_home", tabRouteConfig);
            }
        }
        AbsHomeSideBarFragment absHomeSideBarFragment = this.a;
        if ((absHomeSideBarFragment instanceof InterfaceC853080XRv) && absHomeSideBarFragment != null) {
            if (z2) {
                HomeSideBarFragmentV2 homeSideBarFragmentV2 = (HomeSideBarFragmentV2) absHomeSideBarFragment;
                homeSideBarFragmentV2.setEnterMethod("click", false);
                homeSideBarFragmentV2.setEnterFrom("");
            } else {
                HomeSideBarFragmentV2 homeSideBarFragmentV22 = (HomeSideBarFragmentV2) absHomeSideBarFragment;
                homeSideBarFragmentV22.setEnterMethod("auto", false);
                if (str != null && str.length() != 0) {
                    homeSideBarFragmentV22.setEnterFrom(str);
                }
            }
        }
        LifecycleOwner mainActivityLifecycleOwner = EzHomePage.INSTANCE.getMainActivityLifecycleOwner();
        if (mainActivityLifecycleOwner != null) {
            C788130Up6.LIZ.getClass();
            C0XS2 c0xs2 = (C0XS2) C788130Up6.LJFF(C0XS2.class, mainActivityLifecycleOwner);
            if (c0xs2 != null) {
                c0xs2.dismissShareDialog();
            }
        }
        if (str2.length() > 0) {
            ((HomeSideBarFragmentV2) this.a).mP(str2);
            ((HomeSideBarFragmentV2) this.a).LLLIZZ(str2);
        }
        if (LJIILIIL()) {
            AbsHomeSideBarFragment absHomeSideBarFragment2 = this.a;
            if ((absHomeSideBarFragment2 instanceof InterfaceC853080XRv) && absHomeSideBarFragment2 != null) {
                absHomeSideBarFragment2.yL();
                absHomeSideBarFragment2.vm(null);
                return;
            }
            return;
        }
        AbstractC21647719h2 abstractC21647719h2LIZJ3 = LIZJ();
        if (abstractC21647719h2LIZJ3 == null) {
            return;
        }
        abstractC21647719h2LIZJ3.Hl1(tabRouteConfig, "page_side_bar", z);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0113  */
    @Override // X.C0XJ0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIJLIJ(java.lang.String r14, java.lang.String r15, com.ss.android.ugc.aweme.sidebar.IHomePageBubbleListener r16, java.lang.String r17) {
        /*
            Method dump skipped, instructions count: 316
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C853040XRr.LJJIJLIJ(java.lang.String, java.lang.String, com.ss.android.ugc.aweme.sidebar.IHomePageBubbleListener, java.lang.String):void");
    }
}
