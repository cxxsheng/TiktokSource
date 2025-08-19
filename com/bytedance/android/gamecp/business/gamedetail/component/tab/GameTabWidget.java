package com.bytedance.android.gamecp.business.gamedetail.component.tab;

import X.AnonymousClass1208;
import X.C0WPS;
import X.C0X5B;
import X.C11U6;
import X.C12BW;
import X.C1478570oTE;
import X.C1627510sLS;
import X.C183P;
import X.C19546011Sl;
import X.C19616711iE;
import X.C19617511iM;
import X.C19619511ig;
import X.C19625611jf;
import X.C19626811jr;
import X.C19634211l3;
import X.C19659911pC;
import X.C19660011pD;
import X.C19660511pI;
import X.C19660911pM;
import X.C19664911q0;
import X.C19677511s2;
import X.C646030PFm;
import X.C826900WPd;
import X.InterfaceC19606011gV;
import X.InterfaceC19618411iV;
import Y.AConsumerS126S0100000_39;
import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps;
import com.bytedance.android.gamecp.business.datachannelmonitorlink.DataChannelMonitorLinkHandler;
import com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget;
import com.bytedance.android.gamecp.business.gamedetail.component.tab.GameTabWidget;
import com.bytedance.android.gamecp.business.gamedetail.page.BaseGameDetailTabWidget;
import com.bytedance.android.gamecp.common.track.GamecpTracker;
import com.bytedance.android.gamecp.common.track.TrackRegisterStrategy;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.gamecp.host_api.service.hybrid.GamecpSubscriberJsEvent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sve_core.Store;
import com.bytedance.ies.sve_core.WidgetEffect;
import com.bytedance.ies.viewpager.PagerItemWidget;
import com.bytedance.scene.Scene;
import com.google.android.material.tabs.TabLayout;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS397S0000000_39;
import kotlin.jvm.internal.AFLambdaS453S0000000_39;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.ALambdaS923S0100000_39;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* loaded from: classes35.dex */
public final class GameTabWidget extends BaseGameDetailWidget<C19660511pI> implements C12BW {
    public boolean A;
    public final /* synthetic */ C0X5B n;
    public final C19664911q0 o;
    public final C19626811jr p;
    public final boolean q;
    public final C19660911pM r;
    public TabLayout s;

    /* renamed from: t, reason: collision with root package name */
    public View f5469t;
    public C19659911pC u;
    public LinearLayout v;
    public final C19617511iM w;
    public C19677511s2 x;
    public boolean y;
    public int z;

    public GameTabWidget() {
        throw null;
    }

    @Override // X.C12BW
    public final void autoDispose(Disposable disposable) {
        Intrinsics.checkNotNullParameter(disposable, "<this>");
        this.n.autoDispose(disposable);
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d1432;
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
        this.x = null;
        this.n.LIZ();
    }

    public final BaseGameDetailTabWidget<?> Kh() {
        PagerItemWidget pagerItemWidget;
        C19660011pD c19660011pD;
        C19659911pC c19659911pC = this.u;
        if (c19659911pC != null && (c19660011pD = c19659911pC.c) != null) {
            pagerItemWidget = (PagerItemWidget) CollectionsKt___CollectionsKt.getOrNull(c19660011pD.a, c19660011pD.b);
        } else {
            pagerItemWidget = null;
        }
        if (!(pagerItemWidget instanceof BaseGameDetailTabWidget)) {
            return null;
        }
        return (BaseGameDetailTabWidget) pagerItemWidget;
    }

    @Override // com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget, com.bytedance.ies.sve_list.RecyclerViewItemWidget, com.bytedance.ies.sve_core.PureWidget
    public final void onMount() {
        Object parent;
        View view;
        int iHeight;
        int iLIZIZ;
        super.onMount();
        this.s = (TabLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id._0rl_res_0x7f0aae29);
        this.f5469t = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id._37w_res_0x7f0ac3b2);
        this.v = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.ptj);
        if (this.q) {
            this.contentView.setBackgroundResource(R.drawable.__res_0x7f082170);
        }
        Observable<GamecpSubscriberJsEvent> observableObserveOn = HostProxy.getHostService().getBrowserService().registerJsEventSubscriber("gamecpGameDetailTabToggle").observeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkNotNullExpressionValue(observableObserveOn, "observeOn(...)");
        Disposable disposableLIZJ = AnonymousClass1208.LIZJ(observableObserveOn, new ALambdaS923S0100000_39(this, 224));
        Intrinsics.checkNotNullExpressionValue(disposableLIZJ, "subscribeOnErrorNoOp(...)");
        autoDispose(disposableLIZJ);
        Observable<GamecpSubscriberJsEvent> observableObserveOn2 = HostProxy.getHostService().getBrowserService().registerJsEventSubscriber("gamecpOpenPropOrder").observeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkNotNullExpressionValue(observableObserveOn2, "observeOn(...)");
        Disposable disposableLIZJ2 = AnonymousClass1208.LIZJ(observableObserveOn2, new ALambdaS923S0100000_39(this, 225));
        Intrinsics.checkNotNullExpressionValue(disposableLIZJ2, "subscribeOnErrorNoOp(...)");
        autoDispose(disposableLIZJ2);
        Observable<GamecpSubscriberJsEvent> observableObserveOn3 = HostProxy.getHostService().getBrowserService().registerJsEventSubscriber("GameCPReceiveGiftPackSuccess").observeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkNotNullExpressionValue(observableObserveOn3, "observeOn(...)");
        Disposable disposableLIZJ3 = AnonymousClass1208.LIZJ(observableObserveOn3, new ALambdaS923S0100000_39(this, 226));
        Intrinsics.checkNotNullExpressionValue(disposableLIZJ3, "subscribeOnErrorNoOp(...)");
        autoDispose(disposableLIZJ3);
        Observable<GamecpSubscriberJsEvent> observableObserveOn4 = HostProxy.getHostService().getBrowserService().registerJsEventSubscriber("GameCPReceiveCouponSuccess").observeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkNotNullExpressionValue(observableObserveOn4, "observeOn(...)");
        Disposable disposableLIZJ4 = AnonymousClass1208.LIZJ(observableObserveOn4, new ALambdaS923S0100000_39(this, 227));
        Intrinsics.checkNotNullExpressionValue(disposableLIZJ4, "subscribeOnErrorNoOp(...)");
        autoDispose(disposableLIZJ4);
        Disposable disposableSubscribe = C1478570oTE.LIZ().LIZJ(C19616711iE.class).subscribe(new AConsumerS126S0100000_39((Function1) new ALambdaS923S0100000_39(this, 228), 52));
        if (disposableSubscribe != null) {
            autoDispose(disposableSubscribe);
        }
        int i = this.o.LJFF.LIZ;
        if (i == 0) {
            Context context = this.context;
            Rect rect = new Rect();
            if (context instanceof Activity) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_IpcLancet_getWindowVisibleDisplayFrame(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(((Activity) context).getWindow()), rect);
            }
            if (rect.height() == 0) {
                iHeight = C826900WPd.LJII();
                iLIZIZ = C826900WPd.LIZIZ(44.0f);
            } else {
                Context context2 = this.context;
                Rect rect2 = new Rect();
                if (context2 instanceof Activity) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_IpcLancet_getWindowVisibleDisplayFrame(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(((Activity) context2).getWindow()), rect2);
                }
                iHeight = rect2.height();
                iLIZIZ = C826900WPd.LIZIZ(44.0f);
            }
            i = iHeight - iLIZIZ;
        }
        LinearLayout linearLayout = this.v;
        if (linearLayout != null) {
            ViewGroup.LayoutParams layoutParams = linearLayout.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.height = i;
            }
            if (linearLayout != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, layoutParams);
            }
        }
        LinearLayout linearLayout2 = this.v;
        if (linearLayout2 != null) {
            parent = linearLayout2.getParent();
        } else {
            parent = null;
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
        TabLayout tabLayout = this.s;
        if (tabLayout != null) {
            tabLayout.setTabMode(0);
        }
        TabLayout tabLayout2 = this.s;
        if (tabLayout2 != null) {
            tabLayout2.setTabGravity(0);
        }
        final Store storeObtainStore = obtainStore();
        a1(new WidgetEffect(storeObtainStore) { // from class: X.11pY
            @Override // X.InterfaceC19675411rh
            public final void LIZ(InterfaceC19618211iT action) {
                Intrinsics.checkNotNullParameter(action, "action");
                if (action instanceof C1758350vkU) {
                    GameTabWidget gameTabWidget = this.d;
                    if (gameTabWidget.y) {
                        gameTabWidget.Mh(((C1758350vkU) action).LIZ);
                    }
                }
            }
        }, AFLambdaS397S0000000_39.get$arr$(187));
        ((InterfaceC19618411iV) useState(C19625611jf.LIZ(), null).getFirst()).LIZ(this, new ALambdaS923S0100000_39(this, 223));
        GamecpTracker gamecpTracker = GamecpTracker.LIZ;
        TabLayout tabLayout3 = this.s;
        Intrinsics.checkNotNull(tabLayout3);
        GamecpTracker.LJIIZILJ(tabLayout3, "tab_list", MapsKt__MapsKt.emptyMap(), new TrackRegisterStrategy() { // from class: X.0QYz
            @Override // com.bytedance.android.gamecp.common.track.TrackRegisterStrategy
            public final int getAutoReportStrategy() {
                return 3;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.bytedance.android.gamecp.common.track.TrackRegisterStrategy
            public final Map<String, String> getShowExtraAttrs() {
                List arrayList;
                ArrayList arrayList2 = new ArrayList();
                C19660511pI c19660511pI = (C19660511pI) this.LIZ.props();
                if (c19660511pI == null || (arrayList = c19660511pI.LIZIZ) == null) {
                    arrayList = new ArrayList();
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    arrayList2.add(((C19660711pK) it.next()).LIZ);
                }
                return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("tab_content_list", arrayList2.toString()));
            }
        }, false, 48);
    }

    public final void Mh(int i) {
        FrameLayout.LayoutParams layoutParams;
        View view;
        View view2;
        C19659911pC c19659911pC = this.u;
        ViewGroup.LayoutParams layoutParams2 = null;
        if (c19659911pC != null && (view2 = c19659911pC.contentView) != null) {
            layoutParams2 = view2.getLayoutParams();
        }
        if ((layoutParams2 instanceof FrameLayout.LayoutParams) && (layoutParams = (FrameLayout.LayoutParams) layoutParams2) != null) {
            layoutParams.bottomMargin = Math.max(i, 0);
            C19659911pC c19659911pC2 = this.u;
            if (c19659911pC2 != null && (view = c19659911pC2.contentView) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
            }
        }
    }

    @Override // com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget, com.bytedance.android.gamecp.business.monitor.widget.BaseMonitorRecyclerItemWidget, X.InterfaceC19672311rC
    /* renamed from: Lh, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public final void J4(C19660511pI props) {
        Intrinsics.checkNotNullParameter(props, "props");
        super.J4(props);
        k2(props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.business.gamedetail.component.tab.GameTabWidget$onUpdate$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C19660511pI) obj).LIZIZ;
            }
        }, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS923S0100000_39(this, 229));
        k2(props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.business.gamedetail.component.tab.GameTabWidget$onUpdate$3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C19660511pI) obj).LJ;
            }
        }, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS923S0100000_39(this, 230));
        k2(props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.business.gamedetail.component.tab.GameTabWidget$onUpdate$5
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Integer.valueOf(((C19660511pI) obj).LIZJ);
            }
        }, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS923S0100000_39(this, 231));
        k2(props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.business.gamedetail.component.tab.GameTabWidget$onUpdate$7
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C19660511pI) obj).LIZLLL;
            }
        }, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS900S0100000_16(this, 7));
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GameTabWidget(C19664911q0 uiStyle, C19626811jr c19626811jr, boolean z, C19660911pM componentFactory) {
        super(null, null, null, 4);
        Intrinsics.checkNotNullParameter(uiStyle, "uiStyle");
        Intrinsics.checkNotNullParameter(componentFactory, "componentFactory");
        this.n = new C0X5B();
        this.o = uiStyle;
        this.p = c19626811jr;
        this.q = z;
        this.r = componentFactory;
        C0WPS.LIZ();
        C1627510sLS c1627510sLSLJFF = C183P.LJFF(C19617511iM.class);
        this.w = (C19617511iM) (c1627510sLSLJFF instanceof C19617511iM ? c1627510sLSLJFF : null);
    }
}
