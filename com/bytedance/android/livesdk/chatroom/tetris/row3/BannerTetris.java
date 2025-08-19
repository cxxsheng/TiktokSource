package com.bytedance.android.livesdk.chatroom.tetris.row3;

import X.C04YG;
import X.C06H6;
import X.C06HS;
import X.C07M8;
import X.C0AOU;
import X.C1461740o25;
import X.C1528505rs;
import X.C1534105sm;
import X.C1553705vw;
import X.C1567205y7;
import X.C1567305y8;
import X.C1611020rur;
import X.C1614890s16;
import X.C1618306Fe;
import X.C1623106Ha;
import X.C1623306Hc;
import X.C1623706Hg;
import X.C1623806Hh;
import X.C1634230sWI;
import X.C1699506eM;
import X.C183P;
import X.C2479209gp;
import X.InterfaceC1162204Zt;
import X.InterfaceC1631406Kf;
import X.InterfaceC1698006e7;
import X.InterfaceC918970Zue;
import X.ViewOnClickListenerC1771206pv;
import Y.AConsumerS91S0100000_3;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.browser.jsbridge.event.RoomTopRightBannerEvent;
import com.bytedance.android.live.core.tetris.layer.core.element.widget.WidgetElement;
import com.bytedance.android.live.core.tetris.layer.core.tetris.LiveTetris;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.core.widget.layer.MiddlewareBaseLayerContext;
import com.bytedance.android.live.room.api.experience.service.ILiveExpMiddlewareService;
import com.bytedance.android.live.room.api.experience.service.ILiveExpOptService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.event.HideShortTouchAreaEvent;
import com.bytedance.android.livesdk.chatroom.event.VrLandscapeEnterImmersedMode;
import com.bytedance.android.livesdk.chatroom.event.WidgetVisibilityChangeEvent;
import com.bytedance.android.livesdk.chatroom.tetris.row3.BannerTetris;
import com.bytedance.android.livesdk.chatroom.utils.VrUtils;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.depend.model.live.GameKind;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.ALambdaS936S0100000_52;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes34.dex */
public final class BannerTetris extends LiveTetris implements InterfaceC1631406Kf {
    public ViewGroup o;
    public ViewGroup p;
    public WidgetElement q;
    public C1623306Hc s;

    /* renamed from: t, reason: collision with root package name */
    public C1623106Ha f6337t;
    public final Lazy r = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 201));
    public final CompositeDisposable u = new CompositeDisposable();

    @Override // com.bytedance.android.live.core.tetris.layer.core.tetris.LiveTetris, com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final C06HS LJJJIL() {
        return (C06HS) this.r.getValue();
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris
    public final void onDestroy() {
        super.onDestroy();
        this.u.clear();
    }

    @Override // X.InterfaceC1631406Kf
    public final List<Class<? extends C1528505rs>> Cc() {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new Class[]{C1534105sm.class, C1623806Hh.class, C1623706Hg.class, HideShortTouchAreaEvent.class});
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris
    public final void LJJIJLIJ() {
        Boolean value;
        Disposable disposableRegisterExpBizListener;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtKn1;
        Integer numValueOf;
        C0AOU c0aou;
        final BannerTetris bannerTetris = this;
        final C1567305y8 c1567305y8 = (C1567305y8) bannerTetris.LJJIJIIJI();
        if (C1618306Fe.LJIIJ(c1567305y8)) {
            value = InterfaceC1698006e7.LIZ.getValue();
        } else {
            value = Boolean.TRUE;
        }
        ViewGroup viewGroup = bannerTetris.o;
        DataCenter dataCenter = null;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mActivityBannerView");
            viewGroup = null;
        }
        Intrinsics.checkNotNull(value);
        boolean z = false;
        bannerTetris.q = bannerTetris.LJJIL(viewGroup, C1614890s16.class, value.booleanValue(), false, null);
        ViewGroup viewGroup2 = bannerTetris.o;
        if (viewGroup2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mActivityBannerView");
            viewGroup2 = null;
        }
        TimonTransmit.android_view_View_post(viewGroup2, new Runnable() { // from class: X.067n
            public CallbackRunnable _d_p;

            /* JADX WARN: Removed duplicated region for block: B:21:0x004d  */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void run() {
                /*
                    r5 = this;
                    com.bytedance.android.livesdk.chatroom.tetris.row3.BannerTetris r0 = r5.a
                    android.view.ViewGroup r4 = r0.o
                    r1 = 0
                    if (r4 != 0) goto Ld
                    java.lang.String r0 = "mActivityBannerView"
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
                    r4 = r1
                Ld:
                    com.bytedance.android.livesdk.chatroom.tetris.row3.BannerTetris r2 = r5.a
                    X.05y8 r0 = r2
                    com.bytedance.android.livesdkapi.depend.model.live.Room r1 = X.C1618306Fe.LJIJ(r0)
                    r2.getClass()
                    if (r1 == 0) goto L4d
                    com.bytedance.android.livesdkapi.depend.model.live.RoomAuthStatus r0 = r1.mRoomAuthStatus
                    r3 = 0
                    if (r0 == 0) goto L4d
                    com.bytedance.android.livesdkapi.depend.model.live.RoomAuthStatus r0 = r1.mRoomAuthStatus
                    boolean r0 = r0.enableBanner()
                    if (r0 == 0) goto L4d
                    com.bytedance.android.live.core.tetris.layer.LayerContext r0 = r2.LJJIJIIJI()
                    com.bytedance.android.live.core.widget.layer.MiddlewareBaseLayerContext r0 = (com.bytedance.android.live.core.widget.layer.MiddlewareBaseLayerContext) r0
                    if (r0 == 0) goto L4d
                    com.bytedance.ies.sdk.widgets.DataCenter r2 = r0.getDataCenter()
                    if (r2 == 0) goto L4d
                    java.lang.String r1 = "data_activity_banner_number"
                    java.lang.Integer r0 = java.lang.Integer.valueOf(r3)
                    java.lang.Object r0 = r2.get(r1, r0)
                    java.lang.Integer r0 = (java.lang.Integer) r0
                    if (r0 == 0) goto L4d
                    int r0 = r0.intValue()
                    if (r0 <= 0) goto L4d
                L49:
                    r4.setVisibility(r3)
                    return
                L4d:
                    r3 = 8
                    goto L49
                */
                throw new UnsupportedOperationException("Method not decompiled: X.RunnableC15984067n.run():void");
            }
        });
        bannerTetris.LJJJJ(RoomTopRightBannerEvent.class, new AConsumerS91S0100000_3(bannerTetris, 224));
        boolean z2 = false;
        if (!C1618306Fe.LIZJ((C1567205y7) bannerTetris.LJJIJIIJI())) {
            C1567205y7 c1567205y7 = (C1567205y7) bannerTetris.LJJIJIIJI();
            if (C1618306Fe.LJIIJ(c1567205y7)) {
                DataCenter dataCenter2 = c1567205y7.getDataCenter();
                if (dataCenter2 != null) {
                    numValueOf = Integer.valueOf(dataCenter2.hashCode());
                } else {
                    numValueOf = null;
                }
                MiddlewareRoomContext middlewareRoomContext = (MiddlewareRoomContext) C183P.LJFF(numValueOf);
                if (middlewareRoomContext != null) {
                    boolean zLIZ = C1553705vw.LIZ(C1618306Fe.LJIJ(c1567205y7), middlewareRoomContext);
                    Room value2 = middlewareRoomContext.getRoom().getValue();
                    if (zLIZ && (c0aou = value2.gameExtraInfo) != null && c0aou.LJFF == GameKind.WGAMEX.type) {
                        IMessageManager iMessageManagerLIZLLL = C1461740o25.LIZLLL(middlewareRoomContext);
                        if (iMessageManagerLIZLLL != null) {
                            C2479209gp c2479209gp = new C2479209gp();
                            c2479209gp.g = c0aou.LIZIZ;
                            c2479209gp.c = c0aou.LIZJ;
                            c2479209gp.d = c0aou.LJFF;
                            c2479209gp.e = c0aou.LJ;
                            c2479209gp.i = c0aou.LIZ;
                            iMessageManagerLIZLLL.insertMessage(c2479209gp, true);
                        }
                        value2.gameExtraInfo = null;
                    }
                    if (C07M8.LIZIZ(value2)) {
                        ViewGroup viewGroup3 = bannerTetris.p;
                        if (viewGroup3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mPredictorContainer");
                            viewGroup3 = null;
                        }
                        viewGroup3.setVisibility(0);
                        ViewGroup viewGroup4 = bannerTetris.p;
                        if (viewGroup4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mPredictorContainer");
                            viewGroup4 = null;
                        }
                        bannerTetris.LJJIL(viewGroup4, ViewOnClickListenerC1771206pv.class, false, false, null);
                    }
                }
            } else if (C07M8.LIZIZ(C1618306Fe.LJIJ(c1567205y7))) {
                ViewGroup viewGroup5 = bannerTetris.p;
                if (viewGroup5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mPredictorContainer");
                    viewGroup5 = null;
                }
                bannerTetris = bannerTetris;
                z = false;
                dataCenter = null;
                bannerTetris.LJJIL(viewGroup5, ViewOnClickListenerC1771206pv.class, true, false, null);
            }
        }
        if (C1618306Fe.LIZJ((C1567205y7) bannerTetris.LJJIJIIJI())) {
            bannerTetris.u.add(RxBus.LIZJ().LIZIZ(WidgetVisibilityChangeEvent.class).subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS936S0100000_52(bannerTetris, 62), 226)));
        }
        if (VrUtils.LJIILLIIL(((MiddlewareBaseLayerContext) bannerTetris.LJJIJIIJI()).getDataCenter(), z)) {
            bannerTetris.LJJJJ(VrLandscapeEnterImmersedMode.class, new AConsumerS91S0100000_3(bannerTetris, 225));
            RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, dataCenter, 0L, 3);
            if (roomContextLIZLLL != null && (interfaceC1162204ZtKn1 = roomContextLIZLLL.kn1()) != null && interfaceC1162204ZtKn1.getValue().booleanValue()) {
                z2 = true;
            }
            bannerTetris.LJJJJI(!z2);
        }
        ILiveExpMiddlewareService iLiveExpMiddlewareService = (ILiveExpMiddlewareService) ServiceManager.getService(ILiveExpOptService.class);
        if (iLiveExpMiddlewareService != null && (disposableRegisterExpBizListener = iLiveExpMiddlewareService.registerExpBizListener(C1611020rur.LJ, new C06H6() { // from class: X.06Hd
            @Override // X.C06H6, X.InterfaceC1620800sAd
            public final boolean LIZ() {
                return super.LIZ();
            }

            @Override // X.C06H6, X.InterfaceC1620800sAd
            public final boolean LIZJ() {
                this.LIZ.LJJJJI(false);
                return super.LIZJ();
            }
        })) != null) {
            RxUtilKt.LIZIZ(disposableRegisterExpBizListener, bannerTetris.u);
        }
    }

    public final void LJJJJI(boolean z) {
        int i;
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        ViewGroup viewGroup = this.o;
        ViewGroup viewGroup2 = null;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mActivityBannerView");
            viewGroup = null;
        }
        viewGroup.setVisibility(i);
        ViewGroup viewGroup3 = this.p;
        if (viewGroup3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPredictorContainer");
        } else {
            viewGroup2 = viewGroup3;
        }
        viewGroup2.setVisibility(i);
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris
    public final View LJJIIZ(C1699506eM inflater) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        ViewGroup viewGroup = null;
        if (C1618306Fe.LJIIJ((C1567205y7) LJJIJIIJI())) {
            View viewLIZJ = inflater.LIZJ(R.layout.__res_0x7f0d3e9e);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZJ, R.id.ucf);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
            this.o = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZJ, R.id.uc1);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
            this.p = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
            ViewGroup viewGroup2 = this.o;
            if (viewGroup2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mActivityBannerView");
                viewGroup2 = null;
            }
            this.f6337t = new C1623106Ha(null, viewGroup2, null);
            return viewLIZJ;
        }
        View viewLIZJ2 = inflater.LIZJ(R.layout.__res_0x7f0d3e52);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZJ2, R.id.n9b);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.o = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZJ2, R.id.n86);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.p = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        ViewGroup viewGroup3 = this.o;
        if (viewGroup3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mActivityBannerView");
        } else {
            viewGroup = viewGroup3;
        }
        this.s = new C1623306Hc(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.w9));
        return viewLIZJ2;
    }

    @Override // X.InterfaceC1631406Kf
    public void onEvent(C1528505rs event) {
        float f;
        int i;
        Intrinsics.checkNotNullParameter(event, "event");
        ViewGroup viewGroup = null;
        if (event instanceof C1534105sm) {
            ViewGroup viewGroup2 = this.o;
            if (viewGroup2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mActivityBannerView");
            } else {
                viewGroup = viewGroup2;
            }
            if (((C1534105sm) event).LIZ) {
                i = 0;
            } else {
                i = 4;
            }
            viewGroup.setVisibility(i);
            return;
        }
        if (event instanceof C1623806Hh) {
            if (C1618306Fe.LJIIJ((C1567205y7) LJJIJIIJI())) {
                ViewGroup viewGroup3 = this.o;
                if (viewGroup3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mActivityBannerView");
                } else {
                    viewGroup = viewGroup3;
                }
                TimonTransmit.android_view_View_post(viewGroup, new Runnable() { // from class: X.06HV
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        BannerTetris bannerTetris = this.a;
                        bannerTetris.getClass();
                        try {
                            if (bannerTetris.f6337t != null && bannerTetris.LJJJIL() != null) {
                                C1623106Ha c1623106Ha = bannerTetris.f6337t;
                                Intrinsics.checkNotNull(c1623106Ha);
                                C06HS c06hsLJJJIL = bannerTetris.LJJJIL();
                                Intrinsics.checkNotNull(c06hsLJJJIL);
                                C1623206Hb.LIZLLL(c1623106Ha, c06hsLJJJIL, C1618306Fe.LIZJ((C1567205y7) bannerTetris.LJJIJIIJI()));
                            }
                            Result.m1866constructorimpl(Unit.INSTANCE);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.a.li.ch.tet.row.ban3", "res6porspa2", "java/lang/Throwable", ProfileManager.VERSION);
                            Result.m1866constructorimpl(ResultKt.createFailure(th));
                        }
                    }
                });
                return;
            }
            ViewGroup viewGroup4 = this.o;
            if (viewGroup4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mActivityBannerView");
            } else {
                viewGroup = viewGroup4;
            }
            TimonTransmit.android_view_View_post(viewGroup, new Runnable() { // from class: X.06HT
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    BannerTetris bannerTetris = this.a;
                    bannerTetris.getClass();
                    try {
                        C1623306Hc c1623306Hc = bannerTetris.s;
                        if (c1623306Hc != null && c1623306Hc.LIZ != null && bannerTetris.LJJJIL() != null) {
                            C1623306Hc c1623306Hc2 = bannerTetris.s;
                            Intrinsics.checkNotNull(c1623306Hc2);
                            C06HS c06hsLJJJIL = bannerTetris.LJJJIL();
                            Intrinsics.checkNotNull(c06hsLJJJIL);
                            boolean zLIZJ = C1618306Fe.LIZJ((C1567205y7) bannerTetris.LJJIJIIJI());
                            c06hsLJJJIL.b2(8);
                            RoomTopRightBannerEvent roomTopRightBannerEvent = new RoomTopRightBannerEvent();
                            roomTopRightBannerEvent.setStatus(1);
                            roomTopRightBannerEvent.setAnimationTime(250L);
                            C1623206Hb.LJ(roomTopRightBannerEvent, c1623306Hc2, c06hsLJJJIL, zLIZJ);
                        }
                        Result.m1866constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.a.li.ch.tet.row.ban3", "res6lan2spa2", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                    }
                }
            });
            return;
        }
        if (event instanceof C1623706Hg) {
            if (C1618306Fe.LJIIJ((C1567205y7) LJJIJIIJI())) {
                ViewGroup viewGroup5 = this.o;
                if (viewGroup5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mActivityBannerView");
                } else {
                    viewGroup = viewGroup5;
                }
                TimonTransmit.android_view_View_post(viewGroup, new Runnable() { // from class: X.06HW
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        BannerTetris bannerTetris = this.a;
                        bannerTetris.getClass();
                        try {
                            if (bannerTetris.f6337t != null && bannerTetris.LJJJIL() != null) {
                                C1623206Hb.LIZJ(bannerTetris.f6337t, bannerTetris.LJJJIL(), C1618306Fe.LIZJ((C1567205y7) bannerTetris.LJJIJIIJI()));
                            }
                            Result.m1866constructorimpl(Unit.INSTANCE);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.a.li.ch.tet.row.ban3", "inroporani", "java/lang/Throwable", ProfileManager.VERSION);
                            Result.m1866constructorimpl(ResultKt.createFailure(th));
                        }
                    }
                });
                return;
            }
            ViewGroup viewGroup6 = this.o;
            if (viewGroup6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mActivityBannerView");
            } else {
                viewGroup = viewGroup6;
            }
            TimonTransmit.android_view_View_post(viewGroup, new Runnable() { // from class: X.06HU
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    BannerTetris bannerTetris = this.a;
                    bannerTetris.getClass();
                    try {
                        C1623306Hc c1623306Hc = bannerTetris.s;
                        if (c1623306Hc != null && c1623306Hc.LIZ != null && bannerTetris.LJJJIL() != null) {
                            C1623206Hb.LIZIZ(bannerTetris.s, bannerTetris.LJJJIL(), C1618306Fe.LIZJ((C1567205y7) bannerTetris.LJJIJIIJI()));
                        }
                        Result.m1866constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.a.li.ch.tet.row.ban3", "inrolan2ani", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                    }
                }
            });
            return;
        }
        if (!(event instanceof HideShortTouchAreaEvent) || !C1618306Fe.LJIIJ((C1567205y7) LJJIJIIJI())) {
            return;
        }
        boolean shouldHideShortTouchAreaEvent = ((HideShortTouchAreaEvent) event).getShouldHideShortTouchAreaEvent();
        View viewLJJIJIIJIL = LJJIJIIJIL();
        if (shouldHideShortTouchAreaEvent) {
            f = 0.0f;
        } else {
            f = 1.0f;
        }
        viewLJJIJIIJIL.setAlpha(f);
    }

    public final <T> void LJJJJ(Class<T> cls, Consumer<T> consumer) {
        ((InterfaceC918970Zue) RxBus.LIZJ().LIZIZ(cls).observeOn(AndroidSchedulers.mainThread()).as(C1634230sWI.LJFF(this))).LIZ(consumer);
    }
}
