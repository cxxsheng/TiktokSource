package com.bytedance.android.gamecp.business.gamedetail.component.nav;

import X.AnonymousClass1208;
import X.C0WPS;
import X.C0WQT;
import X.C0WTU;
import X.C0X5B;
import X.C11U6;
import X.C12BW;
import X.C1478570oTE;
import X.C1627510sLS;
import X.C1758360vkV;
import X.C183P;
import X.C19546011Sl;
import X.C19617511iM;
import X.C19619511ig;
import X.C19625611jf;
import X.C19626811jr;
import X.C19634211l3;
import X.C19649911na;
import X.C19656111oa;
import X.C19657411on;
import X.C19658011ot;
import X.C19659011p3;
import X.C19664911q0;
import X.C19666211qD;
import X.C19669911qo;
import X.C19670011qp;
import X.C646030PFm;
import X.C826900WPd;
import X.C961480b1D;
import X.InterfaceC19606011gV;
import X.InterfaceC19618411iV;
import X.InterfaceC19657211ol;
import X.InterfaceC19671611r5;
import Y.AConsumerS126S0100000_39;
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
import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.android.gamecp.business.datachannelmonitorlink.DataChannelMonitorLinkHandler;
import com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget;
import com.bytedance.android.gamecp.business.gamedetail.component.nav.NavBarWidget;
import com.bytedance.android.gamecp.business.gamedetail.view.NestedChildRecyclerView;
import com.bytedance.android.gamecp.business.gamedetail.view.NestedParentRecyclerView;
import com.bytedance.android.gamecp.common.track.GamecpTracker;
import com.bytedance.android.gamecp.common.track.TrackRegisterStrategy;
import com.bytedance.android.gamecp.common.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.gamecp.host_api.service.hybrid.GamecpSubscriberJsEvent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sve_core.PureWidget;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.google.android.material.tabs.TabLayout;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS378S0000000_20;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.AFLambdaS453S0000000_39;
import kotlin.jvm.internal.ALambdaS215S1100000_39;
import kotlin.jvm.internal.ALambdaS512S0200000_39;
import kotlin.jvm.internal.ALambdaS870S0100000_39;
import kotlin.jvm.internal.ALambdaS904S0100000_20;
import kotlin.jvm.internal.ALambdaS923S0100000_39;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference1Impl;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class NavBarWidget extends BaseGameDetailWidget<C19657411on> implements InterfaceC19657211ol, C12BW {
    public final Set<String> A;
    public boolean B;
    public long C;
    public boolean D;
    public String E;
    public String F;
    public final Lazy G;
    public Boolean H;
    public int I;

    /* renamed from: J, reason: collision with root package name */
    public int f5444J;
    public final /* synthetic */ C0X5B n;
    public final C19664911q0 o;
    public final C19626811jr p;
    public final Function1<Integer, PureWidget<DetailPageViewItemProps>> q;
    public PureWidget<DetailPageViewItemProps> r;
    public final boolean s;

    /* renamed from: t, reason: collision with root package name */
    public TabLayout f5445t;
    public LinearLayout u;
    public FrameLayout v;
    public View w;
    public FrameLayout x;
    public final C19617511iM y;
    public boolean z;

    @Override // X.C12BW
    public final void autoDispose(Disposable disposable) {
        Intrinsics.checkNotNullParameter(disposable, "<this>");
        this.n.autoDispose(disposable);
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d1430;
    }

    @Override // com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget, com.bytedance.android.gamecp.business.monitor.widget.BaseMonitorRecyclerItemWidget, com.bytedance.ies.sve_list.RecyclerViewItemWidget, com.bytedance.ies.sve_core.PureWidget, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final void onStart() {
        super.onStart();
        this.C = System.currentTimeMillis();
    }

    @Override // com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget, com.bytedance.ies.sve_list.RecyclerViewItemWidget, com.bytedance.ies.sve_core.PureWidget
    public final void onUnMount() {
        super.onUnMount();
        this.n.LIZ();
    }

    @Override // X.InterfaceC19657211ol
    public final NestedChildRecyclerView Zb() {
        LifecycleOwner lifecycleOwner = this.r;
        if (lifecycleOwner instanceof InterfaceC19657211ol) {
            Intrinsics.checkNotNull(lifecycleOwner, "null cannot be cast to non-null type com.bytedance.android.gamecp.business.gamedetail.view.INestedChildRecyclerViewProvider");
            return ((InterfaceC19657211ol) lifecycleOwner).Zb();
        }
        return null;
    }

    @Override // com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget, com.bytedance.ies.sve_list.RecyclerViewItemWidget, com.bytedance.ies.sve_core.PureWidget
    public final void onMount() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        int iLJII;
        View view;
        C19649911na c19649911na;
        Window window;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        super.onMount();
        this.f5445t = (TabLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id._0rl_res_0x7f0aae29);
        this.u = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.piq);
        this.v = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.i2o);
        this.x = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.containerView, R.id._41y_res_0x7f0ac90d);
        this.w = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.containerView, R.id.ryw);
        this.contentView.setBackgroundResource(R.drawable.__res_0x7f082170);
        Disposable disposableSubscribe = C1478570oTE.LIZ().LIZJ(C0WQT.class).subscribe(new AConsumerS126S0100000_39((Function1) new ALambdaS923S0100000_39(this, 168), 47), new AConsumerS126S0100000_39((Function1) AFLambdaS383S0000000_25.get$arr$(16), 47));
        if (disposableSubscribe != null) {
            autoDispose(disposableSubscribe);
        }
        Disposable disposableSubscribe2 = C1478570oTE.LIZ().LIZJ(C961480b1D.class).subscribe(new AConsumerS126S0100000_39((Function1) new ALambdaS923S0100000_39(this, 167), 47), new AConsumerS126S0100000_39((Function1) AFLambdaS378S0000000_20.get$arr$(9), 47));
        if (disposableSubscribe2 != null) {
            autoDispose(disposableSubscribe2);
        }
        Object parent = null;
        ((InterfaceC19618411iV) useState(C19625611jf.LIZ(), null).getFirst()).LIZ(this, new ALambdaS923S0100000_39(this, 161));
        Observable<GamecpSubscriberJsEvent> observableObserveOn = HostProxy.getHostService().getBrowserService().registerJsEventSubscriber("gamecpOpenPropOrder").observeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkNotNullExpressionValue(observableObserveOn, "observeOn(...)");
        Disposable disposableLIZJ = AnonymousClass1208.LIZJ(observableObserveOn, new ALambdaS923S0100000_39(this, 162));
        Intrinsics.checkNotNullExpressionValue(disposableLIZJ, "subscribeOnErrorNoOp(...)");
        autoDispose(disposableLIZJ);
        Observable<GamecpSubscriberJsEvent> observableObserveOn2 = HostProxy.getHostService().getBrowserService().registerJsEventSubscriber("GameCPReceiveGiftPackSuccess").observeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkNotNullExpressionValue(observableObserveOn2, "observeOn(...)");
        Disposable disposableLIZJ2 = AnonymousClass1208.LIZJ(observableObserveOn2, new ALambdaS923S0100000_39(this, 163));
        Intrinsics.checkNotNullExpressionValue(disposableLIZJ2, "subscribeOnErrorNoOp(...)");
        autoDispose(disposableLIZJ2);
        Observable<GamecpSubscriberJsEvent> observableObserveOn3 = HostProxy.getHostService().getBrowserService().registerJsEventSubscriber("GameCPReceiveCouponSuccess").observeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkNotNullExpressionValue(observableObserveOn3, "observeOn(...)");
        Disposable disposableLIZJ3 = AnonymousClass1208.LIZJ(observableObserveOn3, new ALambdaS923S0100000_39(this, 164));
        Intrinsics.checkNotNullExpressionValue(disposableLIZJ3, "subscribeOnErrorNoOp(...)");
        autoDispose(disposableLIZJ3);
        Observable<GamecpSubscriberJsEvent> observableObserveOn4 = HostProxy.getHostService().getBrowserService().registerJsEventSubscriber("gamecpComplianceVisibility").observeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkNotNullExpressionValue(observableObserveOn4, "observeOn(...)");
        Disposable disposableLIZJ4 = AnonymousClass1208.LIZJ(observableObserveOn4, new ALambdaS923S0100000_39(this, 165));
        Intrinsics.checkNotNullExpressionValue(disposableLIZJ4, "subscribeOnErrorNoOp(...)");
        autoDispose(disposableLIZJ4);
        Observable<GamecpSubscriberJsEvent> observableObserveOn5 = HostProxy.getHostService().getBrowserService().registerJsEventSubscriber("EVALUATION_PUBLISH_COMMENT_NOTIFICATION").observeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkNotNullExpressionValue(observableObserveOn5, "observeOn(...)");
        Disposable disposableLIZJ5 = AnonymousClass1208.LIZJ(observableObserveOn5, new ALambdaS923S0100000_39(this, 166));
        Intrinsics.checkNotNullExpressionValue(disposableLIZJ5, "subscribeOnErrorNoOp(...)");
        autoDispose(disposableLIZJ5);
        C19664911q0 c19664911q0 = this.o;
        if (c19664911q0 != null && (c19649911na = c19664911q0.LIZ) != null && (window = c19649911na.LJFF) != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, R.id.ehu);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        final int iLIZLLL = 0;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            iLJII = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getMeasuredHeight();
        } else {
            iLJII = 0;
        }
        this.f5444J = iLJII;
        if (iLJII <= 0) {
            iLJII = C826900WPd.LJII();
        }
        this.f5444J = iLJII;
        if (this.s) {
            iLIZLLL = C0WTU.LIZLLL();
        }
        final int iLIZIZ = C826900WPd.LIZIZ(44.0f);
        int i = (this.f5444J - iLIZIZ) - iLIZLLL;
        if (i > 0) {
            FrameLayout frameLayout = this.v;
            if (frameLayout != null) {
                ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
                if (layoutParams != null) {
                    layoutParams.height = i;
                }
                if (frameLayout != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, layoutParams);
                }
            }
            FrameLayout frameLayout2 = this.v;
            if (frameLayout2 != null) {
                parent = frameLayout2.getParent();
            }
            if ((parent instanceof FrameLayout) && (view = (View) parent) != null) {
                ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
                if (layoutParams2 != null) {
                    layoutParams2.height = i;
                }
                if (view != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams2);
                }
            }
        }
        NestedParentRecyclerView nestedParentRecyclerViewKh = Kh(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        if (nestedParentRecyclerViewKh != null) {
            nestedParentRecyclerViewKh.LJIJJLI(new InterfaceC19671611r5() { // from class: X.11ov
                @Override // X.InterfaceC19671611r5
                public final void LIZ(int i2, int i3) {
                    ViewGroup viewGroupLJFF;
                    ViewGroup.LayoutParams layoutParams3;
                    ViewGroup.LayoutParams layoutParams4;
                    int size = View.MeasureSpec.getSize(i3);
                    NavBarWidget navBarWidget = this.LIZ;
                    if (navBarWidget.f5444J != size) {
                        navBarWidget.f5444J = size;
                        int i4 = (size - iLIZIZ) - iLIZLLL;
                        if (i4 > 0) {
                            FrameLayout frameLayout3 = navBarWidget.v;
                            if (frameLayout3 != null && (layoutParams4 = frameLayout3.getLayoutParams()) != null) {
                                layoutParams4.height = i4;
                            }
                            FrameLayout frameLayout4 = this.LIZ.v;
                            if (frameLayout4 != null && (viewGroupLJFF = UtilityKotlinExtentionsKt.LJFF(frameLayout4)) != null && (layoutParams3 = viewGroupLJFF.getLayoutParams()) != null) {
                                layoutParams3.height = i4;
                            }
                        }
                    }
                }
            });
        }
        this.D = true;
        TabLayout tabLayout = this.f5445t;
        if (tabLayout != null) {
            tabLayout.addOnTabSelectedListener(new TabLayout.OnTabSelectedListener() { // from class: X.11os
                @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
                public final void onTabReselected(TabLayout.Tab tab) {
                }

                @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
                public final void onTabUnselected(TabLayout.Tab tab) {
                    View customView;
                    TextView textView;
                    if (tab != null && (customView = tab.getCustomView()) != null && (textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(customView, R.id.pmr)) != null) {
                        C2199608cp.LIZ(400, textView);
                    }
                }

                /* JADX WARN: Removed duplicated region for block: B:20:0x0049  */
                @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void onTabSelected(com.google.android.material.tabs.TabLayout.Tab r12) {
                    /*
                        r11 = this;
                        r3 = 0
                        if (r12 == 0) goto L49
                        android.view.View r1 = r12.getCustomView()
                        if (r1 == 0) goto L1b
                        r0 = 2131388433(0x7f0a6811, float:1.839738E38)
                        android.view.View r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r1, r0)
                        android.widget.TextView r1 = (android.widget.TextView) r1
                        if (r1 == 0) goto L19
                        r0 = 500(0x1f4, float:7.0E-43)
                        X.C2199608cp.LIZ(r0, r1)
                    L19:
                        if (r12 == 0) goto L49
                    L1b:
                        java.lang.Object r2 = r12.getTag()
                    L1f:
                        boolean r0 = r2 instanceof X.C19658011ot
                        if (r0 == 0) goto L33
                        X.11ot r2 = (X.C19658011ot) r2
                        if (r2 == 0) goto L33
                        com.bytedance.android.gamecp.business.gamedetail.component.nav.NavBarWidget r1 = r11.a
                        java.lang.String r0 = r2.LIZIZ()
                        java.lang.String r0 = java.lang.String.valueOf(r0)
                        r1.F = r0
                    L33:
                        com.bytedance.android.gamecp.business.gamedetail.component.nav.NavBarWidget r2 = r11.a
                        boolean r0 = r2.D
                        r9 = 0
                        if (r0 == 0) goto L4b
                        r2.D = r9
                        long r0 = java.lang.System.currentTimeMillis()
                        r2.C = r0
                        com.bytedance.android.gamecp.business.gamedetail.component.nav.NavBarWidget r1 = r11.a
                        java.lang.String r0 = r1.F
                        r1.E = r0
                        return
                    L49:
                        r2 = r3
                        goto L1f
                    L4b:
                        long r6 = java.lang.System.currentTimeMillis()
                        r8 = 1
                        java.lang.Object[] r10 = new java.lang.Object[r8]
                        com.bytedance.android.gamecp.business.gamedetail.component.nav.NavBarWidget r0 = r11.a
                        long r4 = r0.C
                        long r0 = r6 - r4
                        float r2 = (float) r0
                        r0 = 1148846080(0x447a0000, float:1000.0)
                        float r2 = r2 / r0
                        java.lang.Float r0 = java.lang.Float.valueOf(r2)
                        r10[r9] = r0
                        java.lang.Object[] r1 = java.util.Arrays.copyOf(r10, r8)
                        java.lang.String r0 = "%.3f"
                        java.lang.String r1 = java.lang.String.format(r0, r1)
                        java.lang.String r0 = "format(...)"
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
                        com.bytedance.android.gamecp.business.gamedetail.component.nav.NavBarWidget r0 = r11.a
                        r0.C = r6
                        if (r12 == 0) goto L9f
                        android.view.View r4 = r12.getCustomView()
                        if (r4 == 0) goto L9f
                        com.bytedance.android.gamecp.business.gamedetail.component.nav.NavBarWidget r5 = r11.a
                        com.bytedance.android.gamecp.common.track.GamecpTracker r0 = com.bytedance.android.gamecp.common.track.GamecpTracker.LIZ
                        r0 = 2
                        kotlin.Pair[] r2 = new kotlin.Pair[r0]
                        java.lang.String r0 = "duration"
                        kotlin.Pair r0 = kotlin.TuplesKt.to(r0, r1)
                        r2[r9] = r0
                        java.lang.String r1 = "tab_name"
                        java.lang.String r0 = r5.E
                        kotlin.Pair r0 = kotlin.TuplesKt.to(r1, r0)
                        r2[r8] = r0
                        java.util.Map r1 = kotlin.collections.MapsKt.mapOf(r2)
                        java.lang.String r0 = "promote_tab_duration"
                        com.bytedance.android.gamecp.common.track.GamecpTracker.LJJIIJ(r4, r0, r1)
                    L9f:
                        com.bytedance.android.gamecp.business.gamedetail.component.nav.NavBarWidget r1 = r11.a
                        java.lang.String r0 = r1.F
                        r1.E = r0
                        if (r12 == 0) goto Lab
                        java.lang.Object r3 = r12.getTag()
                    Lab:
                        boolean r0 = r3 instanceof X.C19658011ot
                        if (r0 == 0) goto Lc1
                        X.11ot r3 = (X.C19658011ot) r3
                        if (r3 == 0) goto Lc1
                        com.bytedance.android.gamecp.business.gamedetail.component.nav.NavBarWidget r2 = r11.a
                        X.11oz r1 = new X.11oz
                        java.lang.String r0 = r3.LIZIZ()
                        r1.<init>(r0)
                        r2.sendIntent(r1)
                    Lc1:
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C19657911os.onTabSelected(com.google.android.material.tabs.TabLayout$Tab):void");
                }
            });
        }
        GamecpTracker gamecpTracker = GamecpTracker.LIZ;
        TabLayout tabLayout2 = this.f5445t;
        Intrinsics.checkNotNull(tabLayout2);
        GamecpTracker.LJIIZILJ(tabLayout2, "tab_list", MapsKt__MapsKt.emptyMap(), new TrackRegisterStrategy() { // from class: X.11or
            @Override // com.bytedance.android.gamecp.common.track.TrackRegisterStrategy
            public final int getAutoReportStrategy() {
                return 3;
            }

            @Override // com.bytedance.android.gamecp.common.track.TrackRegisterStrategy
            public final Map<String, Object> getDurationTempExtraAttrs() {
                String str = String.format("%.3f", Arrays.copyOf(new Object[]{Float.valueOf((System.currentTimeMillis() - this.LIZ.C) / 1000.0f)}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                NavBarWidget navBarWidget = this.LIZ;
                TabLayout tabLayout3 = navBarWidget.f5445t;
                if (tabLayout3 != null) {
                    GamecpTracker gamecpTracker2 = GamecpTracker.LIZ;
                    GamecpTracker.LJJIIJ(tabLayout3, "promote_tab_duration", MapsKt__MapsKt.mapOf(TuplesKt.to("duration", str), TuplesKt.to("tab_name", navBarWidget.E)));
                }
                return super.getDurationTempExtraAttrs();
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.bytedance.android.gamecp.common.track.TrackRegisterStrategy
            public final Map<String, String> getShowExtraAttrs() {
                List arrayList;
                String str;
                ArrayList arrayList2 = new ArrayList();
                C19657411on c19657411on = (C19657411on) this.LIZ.props();
                if (c19657411on == null || (arrayList = c19657411on.LIZIZ) == null) {
                    arrayList = new ArrayList();
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    String strLIZIZ = ((C19658011ot) it.next()).LIZIZ();
                    if (strLIZIZ != null) {
                        arrayList2.add(strLIZIZ);
                    }
                }
                Pair[] pairArr = new Pair[2];
                String strLIZ = C1753206n1.LIZ(arrayList2);
                if (strLIZ == null) {
                    strLIZ = "";
                }
                pairArr[0] = TuplesKt.to("tab_content_list", strLIZ);
                if (this.LIZ.s) {
                    str = "portrait";
                } else {
                    str = "landscape";
                }
                pairArr[1] = TuplesKt.to("player_direction", str);
                return MapsKt__MapsKt.mapOf(pairArr);
            }
        }, false, 48);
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

    /* JADX WARN: Multi-variable type inference failed */
    public final Integer Lh(String str) {
        DetailPageViewItemProps detailPageViewItemProps;
        C19656111oa c19656111oa;
        C19659011p3<DetailPageViewItemProps> c19659011p3;
        List<P> list;
        C19657411on c19657411on = (C19657411on) props();
        if (c19657411on != null) {
            detailPageViewItemProps = c19657411on.LJFF;
        } else {
            detailPageViewItemProps = null;
        }
        if ((detailPageViewItemProps instanceof C19656111oa) && (c19656111oa = (C19656111oa) detailPageViewItemProps) != null && (c19659011p3 = c19656111oa.LJ) != null && (list = c19659011p3.LIZ) != 0) {
            int size = list.size();
            for (int i = 0; i < size; i++) {
                if (Intrinsics.areEqual(((DetailPageViewItemProps) list.get(i)).LIZ(), str)) {
                    return Integer.valueOf(i);
                }
            }
        }
        return null;
    }

    public final void Nh(C19658011ot c19658011ot) {
        String strLIZJ;
        String strLIZIZ = c19658011ot.LIZIZ();
        if (strLIZIZ == null || (strLIZJ = c19658011ot.LIZJ()) == null) {
            return;
        }
        if (!Intrinsics.areEqual(strLIZIZ, "tab_game_detail")) {
            obtainStore().Yk1(C19669911qo.LIZIZ, new C19670011qp("lynx_card", new JSONObject(), false, false));
        }
        this.B = true;
        sendIntent(new C1758360vkV(new ALambdaS215S1100000_39(this, strLIZJ, 18)));
        obtainStore().Yk1(C19625611jf.LIZ(), new C19666211qD(strLIZIZ));
    }

    public final void Oh(C19658011ot c19658011ot) {
        String strLIZJ = c19658011ot.LIZJ();
        if (strLIZJ == null) {
            return;
        }
        Integer numLh = Lh(strLIZJ);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("findTargetPosition ");
        sb.append(numLh);
        sb.append(", mFindTargetPositionTimes  ");
        sb.append(this.I);
        GameCPLogger.LIZJ("NavBarWidget", StringBuilderCache.release(sb));
        if (numLh == null) {
            int i = this.I + 1;
            this.I = i;
            if (i <= 20) {
                Observable<Long> observableObserveOn = Observable.timer(100L, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread());
                Intrinsics.checkNotNullExpressionValue(observableObserveOn, "observeOn(...)");
                Disposable disposableLIZJ = AnonymousClass1208.LIZJ(observableObserveOn, new ALambdaS512S0200000_39(this, c19658011ot, 72));
                Intrinsics.checkNotNullExpressionValue(disposableLIZJ, "subscribeOnErrorNoOp(...)");
                autoDispose(disposableLIZJ);
                return;
            }
            Nh(c19658011ot);
            return;
        }
        Nh(c19658011ot);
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

    @Override // com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget, com.bytedance.android.gamecp.business.monitor.widget.BaseMonitorRecyclerItemWidget, X.InterfaceC19672311rC
    /* renamed from: Mh, reason: merged with bridge method [inline-methods] */
    public final void J4(C19657411on props) {
        Intrinsics.checkNotNullParameter(props, "props");
        super.J4(props);
        k2(props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.business.gamedetail.component.nav.NavBarWidget$onUpdate$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C19657411on) obj).LIZIZ;
            }
        }, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS923S0100000_39(this, 170));
        k2(props, new MutablePropertyReference1Impl() { // from class: com.bytedance.android.gamecp.business.gamedetail.component.nav.NavBarWidget$onUpdate$3
            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C19657411on) obj).LJFF;
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KMutableProperty1
            public void set(Object obj, Object obj2) {
                ((C19657411on) obj).LJFF = (DetailPageViewItemProps) obj2;
            }
        }, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS923S0100000_39(this, 171));
        k2(props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.business.gamedetail.component.nav.NavBarWidget$onUpdate$5
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C19657411on) obj).LIZJ;
            }
        }, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS923S0100000_39(this, 172));
        k2(props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.business.gamedetail.component.nav.NavBarWidget$onUpdate$7
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C19657411on) obj).LIZIZ;
            }
        }, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS512S0200000_39(this, props, 71));
        k2(props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.business.gamedetail.component.nav.NavBarWidget$onUpdate$9
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C19657411on) obj).LJ;
            }
        }, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS512S0200000_39(props, this, 69));
        k2(props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.business.gamedetail.component.nav.NavBarWidget$onUpdate$11
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Integer.valueOf(((C19657411on) obj).LIZLLL);
            }
        }, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS923S0100000_39(this, 169));
        k2(props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.business.gamedetail.component.nav.NavBarWidget$onUpdate$13
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C19657411on) obj).LJI;
            }
        }, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS904S0100000_20(this, 20));
    }

    @Override // com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget
    public final void Ih(boolean z, DetailPageViewItemProps data) {
        Intrinsics.checkNotNullParameter(data, "data");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public NavBarWidget(C19664911q0 c19664911q0, C19626811jr c19626811jr, Function1<? super Integer, ? extends PureWidget<DetailPageViewItemProps>> factory) {
        super(null, null, null, 7);
        Intrinsics.checkNotNullParameter(factory, "factory");
        this.n = new C0X5B();
        this.o = c19664911q0;
        this.p = c19626811jr;
        this.q = factory;
        this.s = !C0WPS.LIZ();
        C1627510sLS c1627510sLSLJFF = C183P.LJFF(C19617511iM.class);
        this.y = (C19617511iM) (c1627510sLSLJFF instanceof C19617511iM ? c1627510sLSLJFF : null);
        Set<String> setSynchronizedSet = Collections.synchronizedSet(new LinkedHashSet());
        Intrinsics.checkNotNullExpressionValue(setSynchronizedSet, "synchronizedSet(...)");
        this.A = setSynchronizedSet;
        this.E = "";
        this.F = "";
        this.G = LazyKt__LazyJVMKt.lazy(new ALambdaS870S0100000_39(this, 105));
    }
}
