package com.bytedance.android.live.recharge.widget;

import X.AbstractC21160417kd;
import X.C07IB;
import X.C0XNL;
import X.C1456850nuC;
import X.C1456860nuD;
import X.C1486800ogV;
import X.C15979067i;
import X.C1621630sBy;
import X.C1637570sbg;
import X.C1641000shD;
import X.C17N2;
import X.C17O1;
import X.C17ZO;
import X.C21146617iP;
import X.C21148617ij;
import X.C21155417jp;
import X.C21156417jz;
import X.C21157217k7;
import X.C21160317kc;
import X.C21163017l3;
import X.C21164317lG;
import X.C21172817md;
import X.C21179117ne;
import X.C21181417o1;
import X.C21198317qk;
import X.C2488609iL;
import X.C658270Pl8;
import X.C945080aal;
import X.InterfaceC15980067j;
import X.InterfaceC1642330sjM;
import X.InterfaceC824070WEg;
import X.ViewOnClickListenerC21148017id;
import X.ViewOnClickListenerC21159917kY;
import X.ViewOnClickListenerC21183517oM;
import X.ViewTreeObserverOnGlobalLayoutListenerC21185217od;
import Y.ACListenerS262S0200000_43;
import Y.ACListenerS80S0100000_43;
import Y.AConsumerS130S0100000_43;
import Y.AObjectS134S0000000_43;
import Y.AObjectS204S0200000_43;
import Y.AObjectS332S0100000_43;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.api.AnnieHelper;
import com.bytedance.android.annie.param.UtilsKt;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.recharge.IRechargeService;
import com.bytedance.android.live.recharge.order.Order;
import com.bytedance.android.live.recharge.platform.core.config.RechargeConfigKey;
import com.bytedance.android.live.recharge.platform.core.scope.RechargePanelScope;
import com.bytedance.android.live.recharge.widget.RechargePanelWidgetComposite;
import com.bytedance.android.live.revenue.model.extension.main.IMainGiftRoom;
import com.bytedance.android.live.revenue.model.extension.main.IMainRoomOthersData;
import com.bytedance.android.live.uikit.recyclerview.LoadingStatusView;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.chatroom.ui.DouyinLoadingLayout;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.WidgetManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.xiaomi.camera.sdk.BuildConfig;
import defpackage.v2;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.subjects.ReplaySubject;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes39.dex */
public final class RechargePanelWidgetComposite extends LiveRecyclableWidget implements View.OnClickListener {
    public final C21157217k7 a;
    public final RechargePanelScope b;
    public View c;
    public FrameLayout d;
    public FrameLayout e;
    public FrameLayout f;
    public FrameLayout g;
    public View h;
    public final boolean i;
    public final int j;
    public LoadingStatusView k;
    public final CompositeDisposable l;

    /* renamed from: m, reason: collision with root package name */
    public String f6062m;
    public int n;
    public boolean o;
    public View p;
    public float q;
    public FrameLayout r;
    public ViewTreeObserverOnGlobalLayoutListenerC21185217od s;

    /* renamed from: t, reason: collision with root package name */
    public C21164317lG f6063t;
    public RechargeBottomWidget u;
    public final C21179117ne v;
    public long w;
    public Mode x;

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes13.dex */
    public static final class Mode {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Mode[] $VALUES;
        public static final Mode NORMAL;
        public static final Mode NO_PASSWORD;

        public static EnumEntries<Mode> getEntries() {
            return $ENTRIES;
        }

        public static Mode[] values() {
            return (Mode[]) $VALUES.clone();
        }

        static {
            Mode mode = new Mode("NORMAL", 0);
            NORMAL = mode;
            Mode mode2 = new Mode("NO_PASSWORD", 1);
            NO_PASSWORD = mode2;
            Mode[] modeArr = {mode, mode2};
            $VALUES = modeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(modeArr);
        }

        public static Mode valueOf(String str) {
            return (Mode) Enum.valueOf(Mode.class, str);
        }

        public Mode(String str, int i) {
        }
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        if (((C17O1) C658270Pl8.LIZ(C17O1.class)).S10()) {
            return R.layout.__res_0x7f0d40aa;
        }
        if (this.i) {
            return R.layout.__res_0x7f0d40a9;
        }
        return R.layout.__res_0x7f0d40a8;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean Jg() {
        findViewById(R.id.qab).setVisibility(8);
        C21156417jz c21156417jz = this.a.f;
        if (c21156417jz.LJJJJI && !((Boolean) c21156417jz.LJIJJ.c).booleanValue()) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        View view = this.h;
        ViewTreeObserverOnGlobalLayoutListenerC21185217od viewTreeObserverOnGlobalLayoutListenerC21185217od = null;
        if (view != null) {
            Integer numValueOf = Integer.valueOf(view.getHeight());
            if (numValueOf.intValue() > 0) {
                C17N2.LJFF.setValue(null, C17N2.LIZ[4], Integer.valueOf(numValueOf.intValue()));
            }
        }
        ViewTreeObserver viewTreeObserver = this.containerView.getViewTreeObserver();
        ViewTreeObserverOnGlobalLayoutListenerC21185217od viewTreeObserverOnGlobalLayoutListenerC21185217od2 = this.s;
        if (viewTreeObserverOnGlobalLayoutListenerC21185217od2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLayoutListener");
        } else {
            viewTreeObserverOnGlobalLayoutListenerC21185217od = viewTreeObserverOnGlobalLayoutListenerC21185217od2;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(viewTreeObserver, viewTreeObserverOnGlobalLayoutListenerC21185217od);
        this.l.clear();
    }

    public final void Ig() {
        RxUtilKt.LIZIZ(((IRechargeService) ServiceManager.LJIIJ(IRechargeService.class)).rechargeCenter().observeWallet().subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(this, 302), 568), new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(this, 308), 573)), this.l);
        ((IRechargeService) ServiceManager.LJIIJ(IRechargeService.class)).rechargeCenter().sync("recharge");
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            Kg(this, view);
        } else {
            OperateMonitor.onClick(view, RechargePanelWidgetComposite.class.getName());
            Kg(this, view);
        }
    }

    public final View th(Context context) {
        if (C1641000shD.LIZ()) {
            DouyinLoadingLayout douyinLoadingLayout = new DouyinLoadingLayout(context);
            douyinLoadingLayout.setBackgroundResource(R.drawable.__res_0x7f08649f);
            return douyinLoadingLayout;
        }
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d3e74, (ViewGroup) null);
        Intrinsics.checkNotNull(viewInflate);
        return viewInflate;
    }

    public final void Lg(String str) {
        int i;
        JSONObject jSONObject = JSONObjectProtectorUtils.getJSONObject(new JSONObject(str), "prompt");
        String string = JSONObjectProtectorUtils.getString(jSONObject, "Prompt");
        JSONArray jSONArray = JSONObjectProtectorUtils.getJSONArray(jSONObject, "ButtonList");
        if (jSONArray.length() == 0) {
            C21198317qk.LIZIZ(string, 0);
            return;
        }
        if (jSONArray.length() == 1) {
            i = 1;
        } else {
            i = 2;
        }
        C1456850nuC c1456850nuC = new C1456850nuC(this.context, i);
        C1456860nuD c1456860nuD = c1456850nuC.LIZ;
        c1456860nuD.LJI = string;
        c1456860nuD.LJII = 17;
        c1456860nuD.LJIJJ = false;
        c1456860nuD.LIZJ = R.layout.__res_0x7f0d3a91;
        JSONObject jSONObject2 = JSONArrayProtectorUtils.getJSONObject(jSONArray, 0);
        if (jSONArray.length() == 1) {
            c1456850nuC.LJIIIIZZ(JSONObjectProtectorUtils.getString(jSONObject2, "Text"), new ACListenerS262S0200000_43(this, jSONObject2, 5));
        } else {
            c1456850nuC.LIZLLL(JSONObjectProtectorUtils.getString(jSONObject2, "Text"), new ACListenerS262S0200000_43(this, jSONObject2, 6));
            JSONObject jSONObject3 = JSONArrayProtectorUtils.getJSONObject(jSONArray, 1);
            c1456850nuC.LJFF(JSONObjectProtectorUtils.getString(jSONObject3, "Text"), new ACListenerS262S0200000_43(this, jSONObject3, 7));
        }
        c1456850nuC.LJIIIZ();
    }

    public final void xh(boolean z) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        View viewFindViewById = findViewById(R.id.vkk);
        int i8 = 8;
        if (z) {
            i = 8;
        } else {
            i = 0;
        }
        viewFindViewById.setVisibility(i);
        View viewFindViewById2 = findViewById(R.id.vj9);
        if (z) {
            i2 = 8;
        } else {
            i2 = 0;
        }
        viewFindViewById2.setVisibility(i2);
        View viewFindViewById3 = findViewById(R.id.qab);
        if (z) {
            i3 = 8;
        } else {
            i3 = 0;
        }
        viewFindViewById3.setVisibility(i3);
        View viewFindViewById4 = findViewById(R.id.vj5);
        if (z) {
            i4 = 8;
        } else {
            i4 = 0;
        }
        viewFindViewById4.setVisibility(i4);
        View viewFindViewById5 = findViewById(R.id.vj2);
        if (z) {
            i5 = 8;
        } else {
            i5 = 0;
        }
        viewFindViewById5.setVisibility(i5);
        View viewFindViewById6 = findViewById(R.id._0zc_res_0x7f0aaf78);
        if (z) {
            i6 = 8;
        } else {
            i6 = 0;
        }
        viewFindViewById6.setVisibility(i6);
        View viewFindViewById7 = findViewById(R.id.vkc);
        if (z) {
            i7 = 8;
        } else {
            i7 = 0;
        }
        viewFindViewById7.setVisibility(i7);
        View viewFindViewById8 = findViewById(R.id.vkb);
        if (z) {
            i8 = 0;
        }
        viewFindViewById8.setVisibility(i8);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        if (!this.a.w) {
            wh(Mode.NORMAL);
        }
        RxUtilKt.LIZIZ(this.a.f.LJJIIJZLJL.subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(this, 280), 543)), this.a.b);
        RxUtilKt.LIZIZ(this.a.f.LJJJJ.subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(this, 281), 546)), this.a.b);
        ReplaySubject replaySubject = this.a.f.LJJIJIIJI;
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        RxUtilKt.LIZIZ(replaySubject.compose(new C945080aal()).subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(this, 285), 551)), this.a.b);
        RxUtilKt.LIZIZ(this.a.cl1().onValueChanged().subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(this, 282), 548)), this.l);
        RxUtilKt.LIZIZ(this.a.g.subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(this, 288), 553)), this.l);
        RxUtilKt.LIZIZ(this.a.l.subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(this, 298), 577)), this.l);
        C21157217k7 c21157217k7 = this.a;
        C21156417jz c21156417jz = c21157217k7.f;
        RxUtilKt.LIZIZ(c21156417jz.LJJIIZ.subscribe(new AConsumerS130S0100000_43((Object) new AObjectS204S0200000_43(c21156417jz, c21157217k7.n, 49), 578)), this.l);
    }

    /* JADX WARN: Type inference failed for: r0v23, types: [X.17od] */
    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
        int i;
        String str;
        Drawable background;
        Drawable drawableMutate;
        Drawable drawableMutate2;
        ViewGroup.LayoutParams layoutParams;
        View viewFindViewById = findViewById(R.id.dkl);
        this.c = viewFindViewById;
        if (viewFindViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, new ACListenerS80S0100000_43(this, 114));
        }
        this.d = (FrameLayout) findViewById(R.id.yv9);
        this.e = (FrameLayout) findViewById(R.id.vkc);
        View viewFindViewById2 = findViewById(R.id.byu);
        this.h = viewFindViewById2;
        if (this.i && this.j > 0 && !this.a.w && viewFindViewById2 != null && (layoutParams = viewFindViewById2.getLayoutParams()) != null) {
            layoutParams.height = this.j;
            View view = this.h;
            if (view != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
            }
        }
        this.k = (LoadingStatusView) findViewById(R.id.uje);
        this.p = findViewById(R.id.vj7);
        this.r = (FrameLayout) findViewById(R.id.si7);
        this.f = (FrameLayout) findViewById(R.id.vj9);
        this.g = (FrameLayout) findViewById(R.id.vj5);
        Context context = this.context;
        String str2 = "";
        ViewTreeObserverOnGlobalLayoutListenerC21185217od viewTreeObserverOnGlobalLayoutListenerC21185217od = null;
        if (context != null) {
            View viewTh = th(context);
            View viewTh2 = th(context);
            View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d3e73, (ViewGroup) null);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewInflate, new ACListenerS80S0100000_43(this, BuildConfig.VERSION_CODE));
            View viewInflate2 = LayoutInflater.from(C1621630sBy.LJI()).inflate(R.layout.__res_0x7f0d22af, (ViewGroup) null);
            Intrinsics.checkNotNull(viewInflate2, "null cannot be cast to non-null type android.widget.TextView");
            TextView textView = (TextView) viewInflate2;
            textView.setText((String) C21160317kc.LJIIIIZZ(C21163017l3.LIZIZ()).LJJLIIIJLLLLLLLZ(RechargeConfigKey.KEY_RECHARGE_EMPTY_TEXT, ""));
            LoadingStatusView loadingStatusView = this.k;
            if (loadingStatusView != null) {
                C07IB c07ibLIZ = C07IB.LIZ(this.context);
                c07ibLIZ.LIZIZ = viewTh;
                c07ibLIZ.LIZLLL = viewInflate;
                c07ibLIZ.LIZJ = textView;
                loadingStatusView.setBuilder(c07ibLIZ);
            }
            viewTh2.setVisibility(0);
            Drawable background2 = viewTh2.getBackground();
            if (background2 != null && (drawableMutate2 = background2.mutate()) != null) {
                drawableMutate2.setAlpha(0);
            }
            viewTh2.setBackgroundResource(0);
            FrameLayout frameLayout = this.d;
            if (frameLayout != null) {
                frameLayout.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.context.getResources(), R.color.transparent));
            }
            FrameLayout frameLayout2 = this.d;
            if (frameLayout2 != null) {
                frameLayout2.addView(viewTh2);
            }
            View viewTh3 = th(context);
            viewTh3.setVisibility(0);
            viewTh3.setBackgroundResource(0);
            FrameLayout frameLayout3 = this.r;
            if (frameLayout3 != null && (background = frameLayout3.getBackground()) != null && (drawableMutate = background.mutate()) != null) {
                drawableMutate.setAlpha(0);
            }
            FrameLayout frameLayout4 = this.r;
            if (frameLayout4 != null) {
                frameLayout4.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.context.getResources(), R.color.transparent));
            }
            FrameLayout frameLayout5 = this.r;
            if (frameLayout5 != null) {
                frameLayout5.addView(viewTh3);
            }
        }
        this.s = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.17od
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                int height;
                RechargePanelWidgetComposite rechargePanelWidgetComposite = this.a;
                C21157217k7 c21157217k7 = rechargePanelWidgetComposite.a;
                View view2 = rechargePanelWidgetComposite.h;
                if (view2 != null) {
                    height = view2.getHeight();
                } else {
                    height = 0;
                }
                c21157217k7.o = height;
            }
        };
        ViewTreeObserver viewTreeObserver = this.containerView.getViewTreeObserver();
        ViewTreeObserverOnGlobalLayoutListenerC21185217od viewTreeObserverOnGlobalLayoutListenerC21185217od2 = this.s;
        if (viewTreeObserverOnGlobalLayoutListenerC21185217od2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLayoutListener");
        } else {
            viewTreeObserverOnGlobalLayoutListenerC21185217od = viewTreeObserverOnGlobalLayoutListenerC21185217od2;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(viewTreeObserver, viewTreeObserverOnGlobalLayoutListenerC21185217od);
        C21181417o1 c21181417o1 = this.a.n.LJIIJ;
        if (c21181417o1 != null) {
            i = c21181417o1.LIZ;
        } else {
            i = -1;
        }
        this.n = i;
        if (c21181417o1 != null && (str = c21181417o1.LIZIZ) != null) {
            str2 = str;
        }
        this.f6062m = str2;
    }

    public final void wh(Mode mode) {
        IRoom room;
        IMainGiftRoom iMainGiftRoom;
        IMainRoomOthersData others;
        final C2488609iL giftPanelTopperTray;
        String str;
        enableSubWidgetManager();
        if (C21172817md.LIZ[mode.ordinal()] == 1) {
            this.x = Mode.NO_PASSWORD;
            xh(true);
            this.f6063t = new C21164317lG(this.a);
            this.subWidgetManager.load(R.id.vkb, this.f6063t);
            View view = this.c;
            if (view != null) {
                view.setVisibility(8);
                return;
            }
            return;
        }
        this.x = Mode.NORMAL;
        xh(false);
        C21164317lG c21164317lG = this.f6063t;
        if (c21164317lG != null) {
            this.subWidgetManager.unload(c21164317lG);
        }
        RechargeBottomWidget rechargeBottomWidget = this.u;
        if (rechargeBottomWidget != null) {
            this.subWidgetManager.unload(rechargeBottomWidget);
        }
        this.u = new RechargeBottomWidget(this.a);
        this.subWidgetManager.load(R.id.vkk, new ViewOnClickListenerC21148017id(this.a));
        this.subWidgetManager.load(R.id.vj9, new ViewOnClickListenerC21159917kY(this.a));
        this.subWidgetManager.load(R.id.qab, new C17ZO(this.a));
        InterfaceC15980067j.LJJLIL.getClass();
        InterfaceC1642330sjM interfaceC1642330sjM = (InterfaceC1642330sjM) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1642330sjM.class);
        if (interfaceC1642330sjM != null && (room = interfaceC1642330sjM.k6()) != null && (iMainGiftRoom = (IMainGiftRoom) room.castToOrNull(IMainGiftRoom.class)) != null && (others = iMainGiftRoom.getOthers()) != null && (giftPanelTopperTray = others.getGiftPanelTopperTray()) != null && (str = giftPanelTopperTray.b) != null && (!StringsKt__StringsKt.isBlank(str))) {
            WidgetManager widgetManager = this.subWidgetManager;
            final C21157217k7 c21157217k7 = this.a;
            widgetManager.load(R.id._0zc_res_0x7f0aaf78, new AbstractC21160417kd(c21157217k7, giftPanelTopperTray) { // from class: X.17ZL
                public final C2488609iL i;
                public C17MI j;

                @Override // X.AbstractC21160417kd
                public final void Jg(InterfaceC21156717k2 dealSet) {
                    Intrinsics.checkNotNullParameter(dealSet, "dealSet");
                }

                @Override // X.AbstractC21160417kd
                public final void Kg(long j) {
                }

                @Override // com.bytedance.ies.sdk.widgets.Widget
                public final int getLayoutId() {
                    return R.layout.__res_0x7f0d40a7;
                }

                @Override // X.AbstractC21160417kd, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
                public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                    super.onStateChanged(lifecycleOwner, event);
                }

                @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
                public final void onUnload() {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this.containerView);
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // X.AbstractC21160417kd, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
                public final void onLoad(Object[] objArr) {
                    Map<String, ? extends Object> linkedHashMap;
                    JsonObject jsonObject;
                    C2488609iL c2488609iL = this.i;
                    if (c2488609iL != null) {
                        C21142717hm c21142717hm = null;
                        if (!StringsKt__StringsKt.isBlank(c2488609iL.b)) {
                            JsonElement jsonTree = GsonProtectorUtils.toJsonTree(C0E5W.LIZJ, c2488609iL);
                            if (!(jsonTree instanceof JsonObject) || (jsonObject = (JsonObject) jsonTree) == null || (linkedHashMap = MapsKt__MapsKt.toMutableMap(UtilsKt.LJIIIIZZ(jsonObject))) == null) {
                                linkedHashMap = new LinkedHashMap<>();
                            }
                            linkedHashMap.put("event_page", "recharge");
                            Uri uriCreateLynxSchemeByUrl = AnnieHelper.createLynxSchemeByUrl(c2488609iL.b);
                            C17AI c17ai = (C17AI) C1486800ogV.LIZ(C17AI.class);
                            Context context = this.context;
                            Intrinsics.checkNotNullExpressionValue(context, "context");
                            C21142717hm c21142717hmBD = c17ai.bD(context, uriCreateLynxSchemeByUrl, new AObjectS134S0000000_43(144));
                            if (c21142717hmBD != null) {
                                this.containerView.addView((View) c21142717hmBD.b);
                                C17NE<?> c17neM8 = c21142717hmBD.m8();
                                if (c17neM8 != null) {
                                    ((C1546310qEU) c17neM8).load(null, linkedHashMap);
                                }
                                c21142717hm = c21142717hmBD;
                            }
                            this.j = c21142717hm;
                        }
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(c21157217k7);
                    Intrinsics.checkNotNullParameter(c21157217k7, "context");
                    this.i = giftPanelTopperTray;
                }
            });
        } else {
            WidgetManager widgetManager2 = this.subWidgetManager;
            final C21157217k7 c21157217k72 = this.a;
            widgetManager2.load(R.id.vkc, new AbstractC21160417kd(c21157217k72) { // from class: X.17bM
                public static final /* synthetic */ int k = 0;
                public View i;
                public TextView j;

                @Override // X.AbstractC21160417kd
                public final void Jg(InterfaceC21156717k2 dealSet) {
                    Intrinsics.checkNotNullParameter(dealSet, "dealSet");
                }

                @Override // X.AbstractC21160417kd
                public final void Kg(long j) {
                }

                @Override // com.bytedance.ies.sdk.widgets.Widget
                public final int getLayoutId() {
                    return R.layout.__res_0x7f0d40ac;
                }

                @Override // X.AbstractC21160417kd, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
                public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                    super.onStateChanged(lifecycleOwner, event);
                }

                @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
                public final void onUnload() {
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(c21157217k72);
                    Intrinsics.checkNotNullParameter(c21157217k72, "context");
                }

                @Override // X.AbstractC21160417kd, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
                public final void onInit(Object[] objArr) throws Resources.NotFoundException {
                    String string;
                    View viewFindViewById = findViewById(R.id.dw2);
                    this.i = viewFindViewById;
                    Resources resources = this.context.getResources();
                    if (resources != null) {
                        string = resources.getString(R.string.__res_0x7f119f3d);
                    } else {
                        string = null;
                    }
                    LiveAccessibilityHelper.LIZIZ(viewFindViewById, string, true);
                    this.j = (TextView) findViewById(R.id.sda);
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Removed duplicated region for block: B:39:0x00e8  */
                @Override // X.AbstractC21160417kd, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void onLoad(java.lang.Object[] r18) {
                    /*
                        Method dump skipped, instructions count: 234
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C21102917bM.onLoad(java.lang.Object[]):void");
                }
            });
        }
        this.subWidgetManager.load(R.id.vj8, new C21148617ij(this.a));
        this.subWidgetManager.load(R.id.vj5, new ViewOnClickListenerC21183517oM(this.a));
        this.subWidgetManager.load(R.id.vj2, this.u);
    }

    public final void uh(JSONObject jSONObject, DialogInterface dialogInterface) {
        String string = JSONObjectProtectorUtils.getString(jSONObject, "Type");
        if (Intrinsics.areEqual(string, "cancel")) {
            dialogInterface.dismiss();
            return;
        }
        if (!Intrinsics.areEqual(string, "link")) {
            return;
        }
        InterfaceC824070WEg interfaceC824070WEg = (InterfaceC824070WEg) C1486800ogV.LIZ(InterfaceC824070WEg.class);
        Context context = this.context;
        Intrinsics.checkNotNullExpressionValue(context, "context");
        String string2 = JSONObjectProtectorUtils.getString(jSONObject, "LynxSchema");
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        interfaceC824070WEg.S(context, string2);
        dialogInterface.dismiss();
    }

    public final void vh(Order order, String str) {
        if (TextUtils.isEmpty(str)) {
            C21198317qk.LIZ(R.string.__res_0x7f11a9b0, 0);
        } else {
            C21198317qk.LIZIZ(str, 0);
        }
        C21155417jp.LJIIJ(order, this.a.n);
        this.a.g.onNext(Boolean.FALSE);
        FrameLayout frameLayout = this.d;
        if (frameLayout != null) {
            frameLayout.setVisibility(8);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public RechargePanelWidgetComposite(C21157217k7 dialogContext, RechargePanelScope rechargePanelScope) {
        Intrinsics.checkNotNullParameter(dialogContext, "dialogContext");
        this.a = dialogContext;
        this.b = rechargePanelScope;
        this.i = C21146617iP.LIZJ().getPanelHeightAdjust();
        C21179117ne c21179117ne = null;
        this.j = ((Number) C17N2.LJFF.getValue(null, C17N2.LIZ[4])).intValue();
        this.l = new CompositeDisposable();
        this.o = true;
        if (rechargePanelScope != null) {
            ScopeManager.LIZ.getClass();
            c21179117ne = (C21179117ne) ScopeManager.LJFF(rechargePanelScope, C21179117ne.class);
        }
        this.v = c21179117ne;
        this.x = Mode.NORMAL;
    }

    public static void Kg(RechargePanelWidgetComposite rechargePanelWidgetComposite, View view) {
        String simpleName;
        rechargePanelWidgetComposite.getClass();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(rechargePanelWidgetComposite.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.rec5.w.rec78", "com_bytedance_android_live_recharge_widget_RechargePanelWidgetComposite_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
