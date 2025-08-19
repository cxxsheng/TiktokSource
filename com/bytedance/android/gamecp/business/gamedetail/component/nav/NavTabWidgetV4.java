package com.bytedance.android.gamecp.business.gamedetail.component.nav;

import X.AnonymousClass1208;
import X.C0WPS;
import X.C0X5B;
import X.C11U6;
import X.C12BW;
import X.C1627510sLS;
import X.C183P;
import X.C19546011Sl;
import X.C19617511iM;
import X.C19619511ig;
import X.C19626811jr;
import X.C19634211l3;
import X.C19638211lh;
import X.C19649911na;
import X.C19659311p6;
import X.C19659911pC;
import X.C19660011pD;
import X.C19660911pM;
import X.C19664911q0;
import X.C2199608cp;
import X.C646030PFm;
import X.InterfaceC19606011gV;
import X.InterfaceC19657211ol;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps;
import com.bytedance.android.gamecp.business.datachannelmonitorlink.DataChannelMonitorLinkHandler;
import com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget;
import com.bytedance.android.gamecp.business.gamedetail.component.nav.NavTabWidgetV4;
import com.bytedance.android.gamecp.business.gamedetail.page.BaseGameDetailTabWidget;
import com.bytedance.android.gamecp.business.gamedetail.view.NestedChildRecyclerView;
import com.bytedance.android.gamecp.business.gamedetail.view.NestedParentRecyclerView;
import com.bytedance.android.gamecp.common.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.gamecp.host_api.service.hybrid.GamecpSubscriberJsEvent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sve_list.RecyclerViewItemWidget;
import com.bytedance.ies.sve_list.SVEAdapter;
import com.bytedance.ies.viewpager.PagerItemWidget;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.tabs.TabLayout;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS453S0000000_39;
import kotlin.jvm.internal.ALambdaS512S0200000_39;
import kotlin.jvm.internal.ALambdaS870S0100000_39;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.ALambdaS923S0100000_39;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import t.TimonTransmit;

/* loaded from: classes35.dex */
public final class NavTabWidgetV4 extends BaseGameDetailWidget<C19659311p6> implements InterfaceC19657211ol, C12BW {
    public final C19617511iM A;
    public final Lazy B;
    public final int C;
    public final int D;
    public Boolean E;
    public boolean F;
    public boolean G;
    public int H;
    public int I;
    public final /* synthetic */ C0X5B n;
    public final C19664911q0 o;
    public final C19626811jr p;
    public final C19660911pM q;
    public final Function1<RecyclerViewItemWidget<C19659311p6>, Object> r;
    public final SVEAdapter<DetailPageViewItemProps, ?> s;

    /* renamed from: t, reason: collision with root package name */
    public C19659911pC f5446t;
    public final boolean u;
    public TabLayout v;
    public LinearLayout w;
    public FrameLayout x;
    public View y;
    public FrameLayout z;

    @Override // X.C12BW
    public final void autoDispose(Disposable disposable) {
        Intrinsics.checkNotNullParameter(disposable, "<this>");
        this.n.autoDispose(disposable);
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d1431;
    }

    @Override // com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget, com.bytedance.android.gamecp.business.monitor.widget.BaseMonitorRecyclerItemWidget, com.bytedance.ies.sve_list.RecyclerViewItemWidget, com.bytedance.ies.sve_core.PureWidget, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget, com.bytedance.ies.sve_list.RecyclerViewItemWidget
    public final boolean xh() {
        return false;
    }

    @Override // com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget, com.bytedance.ies.sve_list.RecyclerViewItemWidget, com.bytedance.ies.sve_core.PureWidget
    public final void onUnMount() {
        super.onUnMount();
        this.n.LIZ();
    }

    @Override // X.InterfaceC19657211ol
    public final NestedChildRecyclerView Zb() {
        PagerItemWidget pagerItemWidget;
        BaseGameDetailTabWidget baseGameDetailTabWidget;
        C19660011pD c19660011pD;
        C19659911pC c19659911pC = this.f5446t;
        if (c19659911pC != null && (c19660011pD = c19659911pC.c) != null) {
            pagerItemWidget = (PagerItemWidget) CollectionsKt___CollectionsKt.getOrNull(c19660011pD.a, c19660011pD.b);
        } else {
            pagerItemWidget = null;
        }
        if (!(pagerItemWidget instanceof BaseGameDetailTabWidget) || (baseGameDetailTabWidget = (BaseGameDetailTabWidget) pagerItemWidget) == null) {
            return null;
        }
        return baseGameDetailTabWidget.Zb();
    }

    public final void Oh() {
        Observable<GamecpSubscriberJsEvent> observableObserveOn = HostProxy.getHostService().getBrowserService().registerJsEventSubscriber("gamecpGameDetailTabToggle").observeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkNotNullExpressionValue(observableObserveOn, "observeOn(...)");
        Disposable disposableLIZJ = AnonymousClass1208.LIZJ(observableObserveOn, new ALambdaS923S0100000_39(this, 179));
        Intrinsics.checkNotNullExpressionValue(disposableLIZJ, "subscribeOnErrorNoOp(...)");
        autoDispose(disposableLIZJ);
        Observable<GamecpSubscriberJsEvent> observableObserveOn2 = HostProxy.getHostService().getBrowserService().registerJsEventSubscriber("gamecpOpenPropOrder").observeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkNotNullExpressionValue(observableObserveOn2, "observeOn(...)");
        Disposable disposableLIZJ2 = AnonymousClass1208.LIZJ(observableObserveOn2, new ALambdaS923S0100000_39(this, 180));
        Intrinsics.checkNotNullExpressionValue(disposableLIZJ2, "subscribeOnErrorNoOp(...)");
        autoDispose(disposableLIZJ2);
        Observable<GamecpSubscriberJsEvent> observableObserveOn3 = HostProxy.getHostService().getBrowserService().registerJsEventSubscriber("GameCPReceiveGiftPackSuccess").observeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkNotNullExpressionValue(observableObserveOn3, "observeOn(...)");
        Disposable disposableLIZJ3 = AnonymousClass1208.LIZJ(observableObserveOn3, new ALambdaS923S0100000_39(this, 181));
        Intrinsics.checkNotNullExpressionValue(disposableLIZJ3, "subscribeOnErrorNoOp(...)");
        autoDispose(disposableLIZJ3);
        Observable<GamecpSubscriberJsEvent> observableObserveOn4 = HostProxy.getHostService().getBrowserService().registerJsEventSubscriber("GameCPReceiveCouponSuccess").observeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkNotNullExpressionValue(observableObserveOn4, "observeOn(...)");
        Disposable disposableLIZJ4 = AnonymousClass1208.LIZJ(observableObserveOn4, new ALambdaS923S0100000_39(this, 182));
        Intrinsics.checkNotNullExpressionValue(disposableLIZJ4, "subscribeOnErrorNoOp(...)");
        autoDispose(disposableLIZJ4);
        Observable<GamecpSubscriberJsEvent> observableObserveOn5 = HostProxy.getHostService().getBrowserService().registerJsEventSubscriber("gamecpComplianceVisibility").observeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkNotNullExpressionValue(observableObserveOn5, "observeOn(...)");
        Disposable disposableLIZJ5 = AnonymousClass1208.LIZJ(observableObserveOn5, new ALambdaS923S0100000_39(this, 183));
        Intrinsics.checkNotNullExpressionValue(disposableLIZJ5, "subscribeOnErrorNoOp(...)");
        autoDispose(disposableLIZJ5);
        Observable<GamecpSubscriberJsEvent> observableObserveOn6 = HostProxy.getHostService().getBrowserService().registerJsEventSubscriber("EVALUATION_PUBLISH_COMMENT_NOTIFICATION").observeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkNotNullExpressionValue(observableObserveOn6, "observeOn(...)");
        Disposable disposableLIZJ6 = AnonymousClass1208.LIZJ(observableObserveOn6, new ALambdaS923S0100000_39(this, 184));
        Intrinsics.checkNotNullExpressionValue(disposableLIZJ6, "subscribeOnErrorNoOp(...)");
        autoDispose(disposableLIZJ6);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01b6 A[PHI: r5
      0x01b6: PHI (r5v2 android.view.View) = (r5v1 android.view.View), (r5v5 android.view.View) binds: [B:93:0x01b5, B:23:0x00d6] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget, com.bytedance.ies.sve_list.RecyclerViewItemWidget, com.bytedance.ies.sve_core.PureWidget
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onMount() {
        /*
            Method dump skipped, instructions count: 446
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.gamecp.business.gamedetail.component.nav.NavTabWidgetV4.onMount():void");
    }

    public static View Mh(TabLayout.Tab tab) {
        View view;
        Object obj;
        try {
            Field declaredField = TabLayout.Tab.class.getDeclaredField("view");
            if (declaredField != null) {
                declaredField.setAccessible(true);
            }
            if (declaredField == null) {
                obj = null;
            } else {
                obj = declaredField.get(tab);
            }
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type android.view.View");
            view = (View) obj;
            try {
                Result.m1866constructorimpl(Unit.INSTANCE);
                return view;
            } catch (Throwable th) {
                th = th;
                CatcherTrace.reportThrowable(th, "c.b.a.g.bu.gam2.com3.nav2.nav7", "gtabv", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
                return view;
            }
        } catch (Throwable th2) {
            th = th2;
            view = null;
        }
    }

    public final NestedParentRecyclerView Kh(View view) {
        if (view instanceof NestedParentRecyclerView) {
            return (NestedParentRecyclerView) view;
        }
        if (view instanceof ViewGroup) {
            Iterator<View> it = UtilityKotlinExtentionsKt.LIZ((ViewGroup) view).iterator();
            while (it.hasNext()) {
                NestedParentRecyclerView nestedParentRecyclerViewKh = Kh(it.next());
                if (nestedParentRecyclerViewKh != null) {
                    return nestedParentRecyclerViewKh;
                }
            }
            return null;
        }
        return null;
    }

    public final void Qh(long j) {
        C19649911na c19649911na;
        Window window;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        final FrameLayout frameLayout;
        C19664911q0 c19664911q0 = this.o;
        if (c19664911q0 != null && (c19649911na = c19664911q0.LIZ) != null && (window = c19649911na.LJFF) != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null && (frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, R.id.ehu)) != null) {
            BottomSheetBehavior bottomSheetBehaviorFrom = BottomSheetBehavior.from(frameLayout);
            if (bottomSheetBehaviorFrom != null && bottomSheetBehaviorFrom.getState() != 3) {
                bottomSheetBehaviorFrom.setState(3);
            }
            TabLayout tabLayout = this.v;
            if (tabLayout != null) {
                TimonTransmit.android_view_View_postDelayed(tabLayout, new Runnable() { // from class: X.11p9
                    public CallbackRunnable _d_p;

                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // java.lang.Runnable
                    public final void run() {
                        Unit unit;
                        NestedParentRecyclerView nestedParentRecyclerViewKh;
                        NavTabWidgetV4 navTabWidgetV4 = this.a;
                        FrameLayout frameLayout2 = frameLayout;
                        try {
                            SVEAdapter<DetailPageViewItemProps, ?> sVEAdapter = navTabWidgetV4.s;
                            if (sVEAdapter != null) {
                                List<DetailPageViewItemProps> currentList = sVEAdapter.getCurrentList();
                                Intrinsics.checkNotNullExpressionValue(currentList, "getCurrentList(...)");
                                Iterator<DetailPageViewItemProps> it = currentList.iterator();
                                int i = 0;
                                while (true) {
                                    if (!it.hasNext()) {
                                        break;
                                    }
                                    DetailPageViewItemProps next = it.next();
                                    if (((C19659311p6) navTabWidgetV4.props()) == null || next.getType() != 51) {
                                        i++;
                                    } else if (i >= 0 && i < navTabWidgetV4.s.getItemCount() && (nestedParentRecyclerViewKh = navTabWidgetV4.Kh(frameLayout2)) != null) {
                                        nestedParentRecyclerViewKh.smoothScrollToPosition(i);
                                    }
                                }
                                unit = Unit.INSTANCE;
                            } else {
                                unit = null;
                            }
                            Result.m1866constructorimpl(unit);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.a.g.bu.gam2.com3.nav2.NavTabWidgetV4$tabStickyTop$1$2", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                            Result.m1866constructorimpl(ResultKt.createFailure(th));
                        }
                    }
                }, j);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1, types: [android.widget.TextView] */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [android.widget.TextView] */
    /* JADX WARN: Type inference failed for: r5v4 */
    public static TextView Lh(TabLayout.Tab tab) {
        ?? r5;
        Object obj;
        View view;
        Object obj2;
        Object obj3 = null;
        try {
            Field declaredField = TabLayout.Tab.class.getDeclaredField("view");
            if (declaredField != null) {
                declaredField.setAccessible(true);
            }
            if (declaredField == null) {
                obj = null;
            } else {
                obj = declaredField.get(tab);
            }
            if (obj instanceof View) {
                view = (View) obj;
            } else {
                view = null;
            }
            if (view != null) {
                Field declaredField2 = view.getClass().getDeclaredField("textView");
                if (declaredField2 != null) {
                    declaredField2.setAccessible(true);
                }
                if (declaredField2 == null) {
                    obj2 = null;
                } else {
                    obj2 = declaredField2.get(view);
                }
                if (obj2 instanceof TextView) {
                    obj3 = (TextView) obj2;
                }
                r5 = obj3;
                obj3 = Unit.INSTANCE;
            } else {
                r5 = 0;
            }
            try {
                Result.m1866constructorimpl(obj3);
                return r5;
            } catch (Throwable th) {
                th = th;
                CatcherTrace.reportThrowable(th, "c.b.a.g.bu.gam2.com3.nav2.nav7", "gtabtev", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
                return r5;
            }
        } catch (Throwable th2) {
            th = th2;
            r5 = obj3;
        }
    }

    @Override // com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget, com.bytedance.android.gamecp.business.monitor.widget.BaseMonitorRecyclerItemWidget, X.InterfaceC19672311rC
    /* renamed from: Nh, reason: merged with bridge method [inline-methods] */
    public final void J4(C19659311p6 props) {
        Intrinsics.checkNotNullParameter(props, "props");
        super.J4(props);
        k2(props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.business.gamedetail.component.nav.NavTabWidgetV4$onUpdate$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C19659311p6) obj).LJ;
            }
        }, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS923S0100000_39(this, 175));
        k2(props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.business.gamedetail.component.nav.NavTabWidgetV4$onUpdate$3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C19659311p6) obj).LIZJ;
            }
        }, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS923S0100000_39(this, 177));
        k2(props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.business.gamedetail.component.nav.NavTabWidgetV4$onUpdate$5
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C19659311p6) obj).LJFF;
            }
        }, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS512S0200000_39(this, props, 74));
        k2(props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.business.gamedetail.component.nav.NavTabWidgetV4$onUpdate$7
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Integer.valueOf(((C19659311p6) obj).LIZLLL);
            }
        }, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS923S0100000_39(this, 178));
        k2(props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.business.gamedetail.component.nav.NavTabWidgetV4$onUpdate$9
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C19659311p6) obj).LJI;
            }
        }, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS900S0100000_16(this, 5));
    }

    public final void Jh(String str) {
        String strLIZ;
        String strLIZ2;
        String str2;
        String str3;
        InterfaceC19606011gV interfaceC19606011gV;
        String str4;
        C19619511ig c19619511ig = (C19619511ig) useConstant(C19634211l3.LIZIZ);
        C19546011Sl c19546011Sl = c19619511ig.LJJLJ;
        if (c19546011Sl != null && (strLIZ = c19546011Sl.LIZ()) != null && strLIZ.length() != 0) {
            HashMap map = new HashMap();
            C19546011Sl c19546011Sl2 = c19619511ig.LJJLJ;
            String str5 = "";
            if (c19546011Sl2 == null || (strLIZ2 = c19546011Sl2.LIZ()) == null) {
                strLIZ2 = "";
            }
            map.put("game_id", strLIZ2);
            map.put("action_type", str);
            int i = c19619511ig.LJIIJ;
            map.put("is_ads", C11U6.LIZJ(i));
            if (c19619511ig.LJIIJJI.length() > 0) {
                str2 = c19619511ig.LJIIJJI;
            } else {
                String str6 = c19619511ig.LIZLLL;
                if (str6 == null || str6.length() <= 0) {
                    str2 = "";
                } else {
                    str2 = c19619511ig.LIZLLL;
                }
            }
            map.put("host_id", str2);
            if (i != 0) {
                if (i != 1) {
                    str3 = "";
                    str5 = str3;
                    map.put("content_id", str5);
                    map.put(Scene.SCENE_SERVICE, String.valueOf(i));
                    map.put("req_id", C11U6.LJ(i));
                    interfaceC19606011gV = (InterfaceC19606011gV) C646030PFm.LIZ(InterfaceC19606011gV.class);
                    if ((interfaceC19606011gV == null && interfaceC19606011gV.hasToolbarShow()) || (c19619511ig.LJIIJ == 1 && Intrinsics.areEqual(c19619511ig.LJJJJIZL, "video_anchor"))) {
                        str4 = ProfileManager.VERSION;
                    }
                    map.put("if_promote_icon", str4);
                    DataChannelMonitorLinkHandler.LJI("douyin_game_content_consume_click_monitor", map);
                }
                str3 = c19619511ig.LJIIL;
            } else {
                str3 = c19619511ig.LJ;
            }
            if (str3 != null) {
                str5 = str3;
            }
            map.put("content_id", str5);
            map.put(Scene.SCENE_SERVICE, String.valueOf(i));
            map.put("req_id", C11U6.LJ(i));
            interfaceC19606011gV = (InterfaceC19606011gV) C646030PFm.LIZ(InterfaceC19606011gV.class);
            str4 = interfaceC19606011gV == null ? "0" : "0";
            map.put("if_promote_icon", str4);
            DataChannelMonitorLinkHandler.LJI("douyin_game_content_consume_click_monitor", map);
        }
    }

    @Override // com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget
    public final void Ih(boolean z, DetailPageViewItemProps data) {
        Intrinsics.checkNotNullParameter(data, "data");
    }

    public final void Rh(TextView textView, boolean z) {
        if (textView != null) {
            if (z) {
                C2199608cp.LIZ(LivePhotoEditExperiments.DEFAULT, textView);
                textView.setTextColor(this.C);
            } else {
                C2199608cp.LIZ(400, textView);
                textView.setTextColor(this.D);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NavTabWidgetV4(C19664911q0 c19664911q0, C19626811jr c19626811jr, C19660911pM componentFactory, SVEAdapter sVEAdapter) {
        C19638211lh c19638211lhLIZJ;
        super(sVEAdapter, null, null, 4);
        Intrinsics.checkNotNullParameter(componentFactory, "componentFactory");
        this.n = new C0X5B();
        this.o = c19664911q0;
        this.p = c19626811jr;
        this.q = componentFactory;
        this.r = null;
        this.s = sVEAdapter;
        if (c19626811jr != null && (c19638211lhLIZJ = c19626811jr.LIZJ()) != null) {
            Intrinsics.areEqual(c19638211lhLIZJ.LJI(), Boolean.TRUE);
        }
        this.u = !C0WPS.LIZ();
        C1627510sLS c1627510sLSLJFF = C183P.LJFF(C19617511iM.class);
        this.A = (C19617511iM) (c1627510sLSLJFF instanceof C19617511iM ? c1627510sLSLJFF : null);
        this.B = LazyKt__LazyJVMKt.lazy(new ALambdaS870S0100000_39(this, 107));
        this.C = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#ff161823");
        this.D = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#99161823");
        this.F = true;
    }
}
