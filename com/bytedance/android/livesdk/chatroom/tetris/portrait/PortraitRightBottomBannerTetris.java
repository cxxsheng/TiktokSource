package com.bytedance.android.livesdk.chatroom.tetris.portrait;

import X.AbstractC1625090sHY;
import X.C04YG;
import X.C06AF;
import X.C06FN;
import X.C06H3;
import X.C06NU;
import X.C06NX;
import X.C06NY;
import X.C06TQ;
import X.C06XK;
import X.C079R;
import X.C07NN;
import X.C07PA;
import X.C07YC;
import X.C1483980obx;
import X.C1528505rs;
import X.C1534105sm;
import X.C1546005uh;
import X.C1567205y7;
import X.C1587250rIW;
import X.C1618306Fe;
import X.C1621630sBy;
import X.C1624910sHG;
import X.C1624930sHI;
import X.C1630906Ka;
import X.C1631206Kd;
import X.C1634230sWI;
import X.C1699506eM;
import X.C1718006hL;
import X.C1756906nc;
import X.C183P;
import X.C672110QHu;
import X.InterfaceC1162204Zt;
import X.InterfaceC1526005rT;
import X.InterfaceC1631406Kf;
import X.InterfaceC918970Zue;
import Y.ACListenerS41S0100000_3;
import Y.AConsumerS91S0100000_3;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.ScaleAnimation;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.arch.mvvm.PropertyOwner;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.performance.fwatchdog.WidgetFrameworkOptHelper;
import com.bytedance.android.live.core.tetris.layer.core.element.widget.WidgetElement;
import com.bytedance.android.live.core.tetris.layer.core.tetris.LiveTetris;
import com.bytedance.android.live.core.tetris.template.ITemplateContext;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.widget.layer.MiddlewareBaseLayerContext;
import com.bytedance.android.live.liveinteract.api.chatroom.event.LinkInRoomAudioEvent;
import com.bytedance.android.live.liveinteract.api.chatroom.interact.LiveInRoomVideoChangeEvent;
import com.bytedance.android.live.room.api.messagewindow.identity.CardTypeAndPriority;
import com.bytedance.android.live.room.api.messagewindow.service.IMsgWindowService;
import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.event.LinkCrossRoomEvent;
import com.bytedance.android.livesdk.chatroom.event.VisibilityChangeEvent;
import com.bytedance.android.livesdk.chatroom.progress.service.IPlayerProgressService;
import com.bytedance.android.livesdk.chatroom.viewmodule.BottomRightBannerContainerWidget;
import com.bytedance.android.livesdk.chatroom.viewmodule.BottomRightBannerWidget;
import com.bytedance.android.livesdk.chatroom.vsplayer.api.IVSPlayerService;
import com.bytedance.android.livesdk.chatroom.vsplayer.model.PlayerViewControl;
import com.bytedance.android.livesdk.config.LIVE_WELFARE_CONFIG;
import com.bytedance.android.livesdk.config.LIVE_WELFARE_USE_COMMON_CARD_ENABLE;
import com.bytedance.android.livesdk.vs.model.VSRoomAuthStatus;
import com.bytedance.android.livesdk.vscore_api.paid.PaidSceneEnum;
import com.bytedance.android.livesdk.widget.VisibilityFrameLayout;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomAuthStatus;
import com.bytedance.android.livesdkapi.depend.model.live.WelfareProjectInfo;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.ies.sdk.widgets.Widget;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Observable;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS476S0200000_3;
import kotlin.jvm.internal.ALambdaS528S0200000_3;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes34.dex */
public final class PortraitRightBottomBannerTetris extends LiveTetris implements InterfaceC1631406Kf, Observer, InterfaceC1526005rT {
    public DataCenter A;
    public RoomContext B;
    public FrameLayout C;
    public FrameLayout D;
    public WidgetElement E;
    public C06NU F;
    public BannerState G;
    public BannerState H;
    public AbstractC1625090sHY I;

    /* renamed from: J, reason: collision with root package name */
    public AbstractC1625090sHY f6333J;
    public View p;
    public LinearLayout q;
    public TextView r;
    public TextView s;

    /* renamed from: t, reason: collision with root package name */
    public FrameLayout f6334t;
    public RelativeLayout.LayoutParams u;
    public VisibilityFrameLayout v;
    public Room w;
    public C06FN x;
    public boolean y;
    public final float o = 84.0f;
    public boolean z = true;

    public enum BannerState {
        NORMAL,
        RADIO,
        RADIO_INTERACT,
        PK
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.tetris.LiveTetris, com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.InterfaceC1631406Kf
    public final List<Class<? extends C1528505rs>> Cc() {
        return CollectionsKt__CollectionsKt.arrayListOf(C1534105sm.class);
    }

    public PortraitRightBottomBannerTetris() {
        BannerState bannerState = BannerState.NORMAL;
        this.G = bannerState;
        this.H = bannerState;
    }

    public final void LJJJJIZL() {
        Integer numValueOf;
        DataCenter dataCenter = this.A;
        if (dataCenter != null) {
            numValueOf = Integer.valueOf(dataCenter.hashCode());
        } else {
            numValueOf = null;
        }
        C1631206Kd c1631206KdLIZ = C1630906Ka.LIZ(numValueOf);
        if (c1631206KdLIZ != null) {
            c1631206KdLIZ.LIZIZ(new C1587250rIW(true, true, "banner Tetris"));
        }
    }

    public final void LJJJIL() {
        RelativeLayout.LayoutParams layoutParams;
        FrameLayout frameLayout = this.f6334t;
        ViewGroup.LayoutParams layoutParams2 = null;
        if (frameLayout != null && frameLayout.getContext() != null) {
            FrameLayout frameLayout2 = this.f6334t;
            if (frameLayout2 != null) {
                layoutParams2 = frameLayout2.getLayoutParams();
            }
            if ((layoutParams2 instanceof RelativeLayout.LayoutParams) && (layoutParams = (RelativeLayout.LayoutParams) layoutParams2) != null) {
                layoutParams.width = C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070dc3);
                layoutParams.height = C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070dc1);
                FrameLayout frameLayout3 = this.f6334t;
                if (frameLayout3 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout3, layoutParams);
                }
            }
        }
    }

    public final void LJJJJJL() {
        Integer numValueOf;
        DataCenter dataCenter = this.A;
        if (dataCenter != null) {
            numValueOf = Integer.valueOf(dataCenter.hashCode());
        } else {
            numValueOf = null;
        }
        C1631206Kd c1631206KdLIZ = C1630906Ka.LIZ(numValueOf);
        if (c1631206KdLIZ != null) {
            c1631206KdLIZ.LIZIZ(new C1587250rIW(true, false, "banner Tetris"));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC1526005rT
    public final boolean LJI() {
        FrameLayout frameLayout;
        RoomContext roomContextLIZLLL;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtXn1;
        PropertyOwner propertyOwnerWe;
        if (C07YC.LIZIZ()) {
            AbstractC1625090sHY abstractC1625090sHY = this.I;
            if (abstractC1625090sHY != null && abstractC1625090sHY.isShowing()) {
                return true;
            }
            return false;
        }
        C06FN c06fn = this.x;
        if ((c06fn == null || (propertyOwnerWe = c06fn.we()) == null || !((Boolean) propertyOwnerWe.c).booleanValue()) && (frameLayout = this.f6334t) != null && frameLayout.getVisibility() == 0 && this.z) {
            if (this.y || ((roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, this.A, 0L, 2)) != null && (interfaceC1162204ZtXn1 = roomContextLIZLLL.xn1()) != null && interfaceC1162204ZtXn1.getValue().booleanValue())) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void LJJJJI() {
        boolean z;
        C06H3 c06h3LJIIL;
        Class<? extends Widget> clsLIZ;
        Room room;
        RoomAuthStatus roomAuthStatus;
        VSRoomAuthStatus vSRoomAuthStatus;
        ITemplateContext templateContext;
        ITemplateContext templateContext2 = LJJIJIIJI().getTemplateContext();
        if (templateContext2 != null && templateContext2.canUseTemplate()) {
            z = true;
        } else {
            z = false;
        }
        if (z && (templateContext = LJJIJIIJI().getTemplateContext()) != null && templateContext.needHideOldElement(((MiddlewareBaseLayerContext) LJJIJIIJI()).getElementList().getPortraitEpisodeInteractive())) {
            ALogger.i("LiveInteractive", "use template skip old attach");
            return;
        }
        DataCenter dataCenter = ((MiddlewareBaseLayerContext) LJJIJIIJI()).getDataCenter();
        if (dataCenter != null && (room = DataCenterExtensionsKt.room(dataCenter)) != null && (roomAuthStatus = room.getRoomAuthStatus()) != null && (vSRoomAuthStatus = (VSRoomAuthStatus) roomAuthStatus.castToOrNull(VSRoomAuthStatus.class)) != null && !vSRoomAuthStatus.isEnableEpisodeInteractive()) {
            ALogger.i("LiveInteractive", "canInteractiveComponentShow false, roomauth isEnableEpisodeInteractive is not enable");
            return;
        }
        FrameLayout frameLayout = this.D;
        if (frameLayout != null) {
            UtilityKotlinExtentionsKt.LJIL(frameLayout);
        }
        UIUtils.updateLayout(this.D, C1621630sBy.LIZJ(130.0f), C1621630sBy.LIZJ(175.0f));
        FrameLayout frameLayout2 = this.D;
        if (frameLayout2 != null && (c06h3LJIIL = C1756906nc.LJIIL()) != null && (clsLIZ = c06h3LJIIL.LIZ()) != null) {
            LJJIL(frameLayout2, clsLIZ, true, false, null);
        }
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris
    public final void LJJIJLIJ() {
        DataCenter dataCenter;
        IVSPlayerService iVSPlayerService;
        IPlayerProgressService iPlayerProgressServiceProvideVSProgressService;
        C1718006hL c1718006hLProvideContext;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtQl1;
        Observable<Boolean> observableOnValueChanged;
        InterfaceC918970Zue interfaceC918970Zue;
        InterfaceC1162204Zt<Room> room;
        Room value;
        WelfareProjectInfo welfareProjectInfo;
        VisibilityFrameLayout visibilityFrameLayout;
        C1624910sHG c1624910sHGLIZIZ;
        C06NX c06nxCardBuilder;
        C1624930sHI c1624930sHILIZ;
        LinearLayout linearLayout;
        TextView textView;
        TextView textView2;
        RoomAuthStatus roomAuthStatus;
        RoomAuthStatus roomAuthStatus2;
        Room room2;
        FrameLayout frameLayout;
        PropertyOwner propertyOwnerWe;
        InterfaceC918970Zue interfaceC918970Zue2;
        WidgetElement widgetElementLJJIL;
        DataCenter dataCenter2;
        DataCenter dataCenter3;
        this.A = ((MiddlewareBaseLayerContext) LJJIJIIJI()).getDataCenter();
        this.w = C1618306Fe.LJIJ((C1567205y7) LJJIJIIJI());
        C04YG c04yg = RoomContext.R9;
        this.B = C04YG.LIZLLL(c04yg, this.A, 0L, 2);
        MiddlewareRoomContext middlewareRoomContext = (MiddlewareRoomContext) C183P.LJ(RoomContext.class, RoomContext.class);
        if (middlewareRoomContext != null && this.A != null) {
            ((InterfaceC918970Zue) middlewareRoomContext.jm1().onValueChanged().as(C1634230sWI.LJFF(this))).LIZ(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 426), 220));
        }
        DataCenter dataCenter4 = this.A;
        if (dataCenter4 != null) {
            dataCenter4.observe("cmd_interact_player_view_change", this);
            dataCenter4.observe("cmd_interact_audio", this);
            dataCenter4.observe("cmd_live_radio", this);
            dataCenter4.observe("data_media_introduction_showing", this);
            dataCenter4.observe("cmd_multi_state_change", this);
            dataCenter4.observe("cmd_pk_state_change", this);
            dataCenter4.observe("cmd_video_orientation_changed", this);
            dataCenter4.observe("data_live_interactive_component_show", this);
            dataCenter4.observe("data_promotion_right_card_container_show", this);
        }
        C1546005uh c1546005uh = C1546005uh.LIZ;
        Integer value2 = c1546005uh.getValue();
        if (value2 != null && value2.intValue() == 1 && (dataCenter3 = this.A) != null) {
            dataCenter3.observe("data_right_bottom_banner_container_show", this);
        }
        Integer value3 = c1546005uh.getValue();
        if (value3 != null && value3.intValue() == 0 && (dataCenter2 = this.A) != null) {
            dataCenter2.observe("data_right_bottom_banner_show", this);
        }
        FrameLayout frameLayout2 = this.f6334t;
        if (frameLayout2 != null) {
            boolean zLIZ = WidgetFrameworkOptHelper.LIZ();
            Integer value4 = c1546005uh.getValue();
            if (value4 != null && value4.intValue() == 1) {
                widgetElementLJJIL = LJJIL(frameLayout2, BottomRightBannerContainerWidget.class, zLIZ, zLIZ, null);
            } else {
                widgetElementLJJIL = LJJIL(frameLayout2, BottomRightBannerWidget.class, zLIZ, zLIZ, null);
            }
            this.x = (C06FN) widgetElementLJJIL.LJFF(C06FN.class);
            if (C07YC.LIZIZ()) {
                this.I = ((IMsgWindowService) ServiceManager.LJIIJ(IMsgWindowService.class)).businessCards().LIZIZ(this.A, frameLayout2, CardTypeAndPriority.Banner);
            }
            if (C07YC.LIZIZ()) {
                UtilityKotlinExtentionsKt.LJIJI(frameLayout2);
            }
        }
        C06FN c06fn = this.x;
        if (c06fn != null && (propertyOwnerWe = c06fn.we()) != null && (interfaceC918970Zue2 = (InterfaceC918970Zue) propertyOwnerWe.as(C1634230sWI.LJFF(this))) != null) {
            interfaceC918970Zue2.LIZ(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 425), 220));
        }
        FrameLayout frameLayout3 = this.f6334t;
        if (frameLayout3 != null) {
            TimonTransmit.android_view_View_post(frameLayout3, new Runnable() { // from class: X.06FW
                public CallbackRunnable _d_p;

                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.lang.Runnable
                public final void run() {
                    boolean z;
                    C06FN c06fn2;
                    PropertyOwner propertyOwnerWe2;
                    RoomAuthStatus roomAuthStatus3;
                    Room room3;
                    boolean z2 = true;
                    if (LiveFlavorUtils.isDouyin && (room3 = this.a.w) != null && room3.isD3Room()) {
                        return;
                    }
                    Room room4 = this.a.w;
                    if (room4 != null && room4.mRoomAuthStatus != null && room4 != null && (roomAuthStatus3 = room4.mRoomAuthStatus) != null && roomAuthStatus3.enableBanner()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (C07YC.LIZIZ()) {
                        if (!z || (c06fn2 = this.a.x) == null || (propertyOwnerWe2 = c06fn2.we()) == null || ((Boolean) propertyOwnerWe2.c).booleanValue()) {
                            z2 = false;
                        }
                        z = z2;
                    }
                    this.a.LJJJJJ(z);
                }
            });
        }
        if (C06NY.LIZ.getValue().booleanValue() && (frameLayout = this.f6334t) != null) {
            frameLayout.bringToFront();
        }
        if (!C07YC.LIZIZ()) {
            Room room3 = this.w;
            if (room3 != null) {
                roomAuthStatus = room3.mRoomAuthStatus;
            } else {
                roomAuthStatus = null;
            }
            if (roomAuthStatus != null && room3 != null && (roomAuthStatus2 = room3.mRoomAuthStatus) != null && roomAuthStatus2.enableBanner()) {
                if (LiveFlavorUtils.isDouyin && (room2 = this.w) != null && room2.isD3Room()) {
                    UIUtils.setViewVisibility(this.f6334t, 8);
                } else {
                    UIUtils.setViewVisibility(this.f6334t, 0);
                }
            } else {
                UIUtils.setViewVisibility(this.f6334t, 8);
            }
        }
        LJJJJIZL();
        if (C06AF.LIZ((MiddlewareBaseLayerContext) LJJIJIIJI())) {
            View view = this.p;
            if (view != null) {
                linearLayout = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ylw);
            } else {
                linearLayout = null;
            }
            this.q = linearLayout;
            View view2 = this.p;
            if (view2 != null) {
                textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.ylx);
            } else {
                textView = null;
            }
            this.r = textView;
            View view3 = this.p;
            if (view3 != null) {
                textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.ylv);
            } else {
                textView2 = null;
            }
            this.s = textView2;
            LinearLayout linearLayout2 = this.q;
            if (linearLayout2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout2, new ACListenerS41S0100000_3(this, 138));
            }
        }
        FrameLayout frameLayout4 = this.f6334t;
        if (frameLayout4 != null) {
            LJJJJLI(frameLayout4, PlayerViewControl.KEY.RightBottomBanner);
        }
        C07PA c07paLIZLLL = C07NN.LIZLLL(this.A);
        PaidSceneEnum paidSceneEnum = PaidSceneEnum.PAID_ROOM;
        if (c07paLIZLLL.Dg(paidSceneEnum, null)) {
            RoomContext roomContextLIZLLL = C04YG.LIZLLL(c04yg, this.A, 0L, 2);
            if (roomContextLIZLLL != null && roomContextLIZLLL.LLFZ()) {
                LJJJJI();
                FrameLayout frameLayout5 = this.D;
                if (frameLayout5 != null) {
                    LJJJJLI(frameLayout5, PlayerViewControl.KEY.InteractiveWidget);
                }
            }
        } else {
            DataCenter dataCenter5 = this.A;
            if (dataCenter5 != null) {
                dataCenter5.observe("paid_live_paid_info_update", this);
            }
        }
        LJJJI(C1483980obx.class, new PortraitRightBottomBannerTetris$initEvent$1(this));
        LIVE_WELFARE_USE_COMMON_CARD_ENABLE live_welfare_use_common_card_enable = LIVE_WELFARE_USE_COMMON_CARD_ENABLE.INSTANCE;
        if (!Intrinsics.areEqual(live_welfare_use_common_card_enable.getValue(), Boolean.TRUE) && (visibilityFrameLayout = this.v) != null && C06TQ.LIZ().booleanValue() && !DataCenterExtensionsKt.isAnchor(this.A, false) && LIVE_WELFARE_CONFIG.INSTANCE.getValue().isWelfareCardBottomRight()) {
            if (C07YC.LIZJ()) {
                IMsgWindowService iMsgWindowService = (IMsgWindowService) ServiceManager.getService(IMsgWindowService.class);
                if (iMsgWindowService != null && (c06nxCardBuilder = iMsgWindowService.cardBuilder()) != null && (c1624930sHILIZ = c06nxCardBuilder.LIZ(new ALambdaS916S0100000_32(this, 186))) != null) {
                    c1624910sHGLIZIZ = c1624930sHILIZ.LIZIZ();
                } else {
                    c1624910sHGLIZIZ = null;
                }
                this.f6333J = c1624910sHGLIZIZ;
            }
            this.E = null;
            this.F = new C06NU(visibilityFrameLayout, new ALambdaS528S0200000_3(this, visibilityFrameLayout, 17), new ALambdaS834S0100000_3(this, 199));
        }
        RoomContext roomContext = this.B;
        if (roomContext != null && (room = roomContext.getRoom()) != null && (value = room.getValue()) != null && (welfareProjectInfo = value.welfareProjectInfo) != null && welfareProjectInfo.isValid() && this.E == null && C06TQ.LIZ().booleanValue() && !DataCenterExtensionsKt.isAnchor(this.A, false) && LIVE_WELFARE_CONFIG.INSTANCE.getValue().isWelfareCardBottomRight() && C07NN.LIZLLL(this.A).Dg(paidSceneEnum, null)) {
            if (live_welfare_use_common_card_enable.getValue().booleanValue()) {
                return;
            }
            C06NU c06nu = this.F;
            if (c06nu != null) {
                c06nu.LIZ(true);
            }
        }
        RoomContext roomContext2 = this.B;
        if (roomContext2 != null && roomContext2.LLFZ() && (dataCenter = this.A) != null && (iVSPlayerService = (IVSPlayerService) ServiceManager.getService(IVSPlayerService.class)) != null && (iPlayerProgressServiceProvideVSProgressService = iVSPlayerService.provideVSProgressService(dataCenter)) != null && (c1718006hLProvideContext = iPlayerProgressServiceProvideVSProgressService.provideContext(dataCenter)) != null && (interfaceC1162204ZtQl1 = c1718006hLProvideContext.ql1()) != null && (observableOnValueChanged = interfaceC1162204ZtQl1.onValueChanged()) != null && (interfaceC918970Zue = (InterfaceC918970Zue) observableOnValueChanged.as(C1634230sWI.LJFF(this))) != null) {
            interfaceC918970Zue.LIZ(new AConsumerS91S0100000_3((Function1) new ALambdaS476S0200000_3(this, dataCenter, 60), 220));
        }
    }

    @Override // X.InterfaceC1631406Kf
    public void onEvent(C1528505rs event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event instanceof C1534105sm) {
            LJJJJJ(((C1534105sm) event).LIZ);
        }
    }

    public final void LJJJJJ(boolean z) {
        int i;
        if (!C07YC.LIZIZ()) {
            FrameLayout frameLayout = this.f6334t;
            if (z) {
                i = 0;
            } else {
                i = 4;
            }
            UIUtils.setViewVisibility(frameLayout, i);
        } else {
            AbstractC1625090sHY abstractC1625090sHY = this.I;
            if (abstractC1625090sHY != null) {
                if (z) {
                    abstractC1625090sHY.show();
                } else if (abstractC1625090sHY.LJI()) {
                    abstractC1625090sHY.dismiss();
                }
            }
        }
        LJJJJIZL();
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris
    public final View LJJIIZ(C1699506eM inflater) {
        FrameLayout frameLayout;
        FrameLayout frameLayout2;
        FrameLayout frameLayout3;
        ViewGroup.LayoutParams layoutParams;
        RelativeLayout.LayoutParams layoutParams2;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewLIZJ = inflater.LIZJ(R.layout.__res_0x7f0d3ea0);
        this.p = viewLIZJ;
        VisibilityFrameLayout visibilityFrameLayout = null;
        if (viewLIZJ != null) {
            frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZJ, R.id.wn);
        } else {
            frameLayout = null;
        }
        this.C = frameLayout;
        View view = this.p;
        if (view != null) {
            frameLayout2 = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.hus);
        } else {
            frameLayout2 = null;
        }
        this.D = frameLayout2;
        View view2 = this.p;
        if (view2 != null) {
            frameLayout3 = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.b_c);
        } else {
            frameLayout3 = null;
        }
        this.f6334t = frameLayout3;
        if (frameLayout3 != null) {
            layoutParams = frameLayout3.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if (layoutParams instanceof RelativeLayout.LayoutParams) {
            layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
        } else {
            layoutParams2 = null;
        }
        this.u = layoutParams2;
        View view3 = this.p;
        if (view3 != null) {
            visibilityFrameLayout = (VisibilityFrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id._4_j_res_0x7f0aca98);
        }
        this.v = visibilityFrameLayout;
        View view4 = this.p;
        Intrinsics.checkNotNull(view4);
        return view4;
    }

    public final void LJJJJ(boolean z) {
        RelativeLayout.LayoutParams layoutParams;
        FrameLayout frameLayout = this.f6334t;
        ViewGroup.LayoutParams layoutParams2 = null;
        if (frameLayout != null) {
            layoutParams2 = frameLayout.getLayoutParams();
        }
        if ((layoutParams2 instanceof RelativeLayout.LayoutParams) && (layoutParams = (RelativeLayout.LayoutParams) layoutParams2) != null) {
            RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(layoutParams.width, layoutParams.height);
            if (z) {
                layoutParams3.addRule(12);
                layoutParams3.addRule(11);
                layoutParams3.addRule(21);
                DataCenter dataCenter = this.A;
                if (dataCenter != null) {
                    DataCenterExtensionsKt.isAnchor(dataCenter, false);
                }
                layoutParams3.rightMargin = C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070dbe);
            } else {
                layoutParams3.addRule(10);
                layoutParams3.addRule(11);
                layoutParams3.addRule(21);
                layoutParams3.topMargin = C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070dc0);
                layoutParams3.rightMargin = C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070dbd);
            }
            FrameLayout frameLayout2 = this.f6334t;
            if (frameLayout2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout2, layoutParams3);
            }
        }
    }

    public final void onWelfareProjectCardLoadEvent(C1483980obx c1483980obx) {
        if (Intrinsics.areEqual(LIVE_WELFARE_USE_COMMON_CARD_ENABLE.INSTANCE.getValue(), Boolean.TRUE)) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onWelfareBottomRightCardLoadEvent: ");
        sb.append(c1483980obx.LIZ);
        C06TQ.LIZIZ(StringBuilderCache.release(sb));
        if (c1483980obx.LIZ) {
            if (this.E == null) {
                if (!C07NN.LIZLLL(this.A).Dg(PaidSceneEnum.PAID_ROOM, null)) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("onWelfareProjectCardLoadEvent return due to paid live no right : ");
                    sb2.append(c1483980obx.LIZ);
                    C06TQ.LIZIZ(StringBuilderCache.release(sb2));
                    return;
                }
                C06NU c06nu = this.F;
                if (c06nu != null) {
                    c06nu.LIZ(c1483980obx.LIZIZ);
                    return;
                }
                return;
            }
            return;
        }
        final C06NU c06nu2 = this.F;
        if (c06nu2 != null) {
            boolean z = c1483980obx.LIZIZ;
            final View view = c06nu2.LIZ;
            if (view != null) {
                ScaleAnimation scaleAnimation = c06nu2.LIZLLL;
                if (scaleAnimation != null) {
                    scaleAnimation.cancel();
                }
                if (z) {
                    ScaleAnimation scaleAnimation2 = new ScaleAnimation(1.0f, 0.0f, 1.0f, 0.0f, 1, 0.0f, 1, 0.8f);
                    scaleAnimation2.setDuration(360L);
                    c06nu2.LIZLLL = scaleAnimation2;
                    scaleAnimation2.setAnimationListener(new Animation.AnimationListener() { // from class: X.06NT
                        @Override // android.view.animation.Animation.AnimationListener
                        public final void onAnimationRepeat(Animation animation) {
                        }

                        @Override // android.view.animation.Animation.AnimationListener
                        public final void onAnimationStart(Animation animation) {
                        }

                        @Override // android.view.animation.Animation.AnimationListener
                        public final void onAnimationEnd(Animation animation) {
                            view.setVisibility(8);
                            c06nu2.LIZJ.invoke();
                        }
                    });
                    view.startAnimation(c06nu2.LIZLLL);
                    return;
                }
                UtilityKotlinExtentionsKt.LJIJI(view);
                c06nu2.LIZJ.invoke();
            }
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        LinkInRoomAudioEvent linkInRoomAudioEvent;
        C079R c079r;
        BannerState bannerState;
        BannerState bannerState2;
        boolean zBooleanValue;
        Room room;
        RoomAuthStatus roomAuthStatus;
        LinkInRoomAudioEvent linkInRoomAudioEvent2;
        RoomContext roomContextLIZLLL;
        C672110QHu c672110QHu;
        LinkCrossRoomEvent linkCrossRoomEvent;
        KVData kVData = (KVData) obj;
        if (kVData != null && !TextUtils.isEmpty(kVData.getKey())) {
            String key = kVData.getKey();
            Integer numValueOf = null;
            Object obj2 = null;
            Object obj3 = null;
            Object obj4 = null;
            switch (key.hashCode()) {
                case -1540323875:
                    if (key.equals("cmd_pk_state_change")) {
                        Object data = kVData.getData();
                        if ((data instanceof LinkCrossRoomEvent) && (linkCrossRoomEvent = (LinkCrossRoomEvent) data) != null) {
                            int i = linkCrossRoomEvent.LIZ;
                            if (i == 0) {
                                BannerState bannerState3 = this.G;
                                BannerState bannerState4 = BannerState.PK;
                                if (bannerState3 != bannerState4) {
                                    this.H = bannerState3;
                                    this.G = bannerState4;
                                    break;
                                }
                            } else if (i == 1 && this.G != BannerState.NORMAL) {
                                this.G = this.H;
                                break;
                            }
                        }
                    }
                    break;
                case -1518101862:
                    if (key.equals("data_live_interactive_component_show")) {
                        Object data2 = kVData.getData();
                        if (data2 instanceof Boolean) {
                            obj2 = data2;
                        }
                        Boolean bool = (Boolean) obj2;
                        if (bool != null) {
                            boolean zBooleanValue2 = bool.booleanValue();
                            if (!C07YC.LIZLLL()) {
                                if (zBooleanValue2) {
                                    FrameLayout frameLayout = this.C;
                                    if (frameLayout != null) {
                                        UtilityKotlinExtentionsKt.LJIL(frameLayout);
                                    }
                                    FrameLayout frameLayout2 = this.D;
                                    if (frameLayout2 != null) {
                                        UtilityKotlinExtentionsKt.LJIL(frameLayout2);
                                    }
                                    FrameLayout frameLayout3 = this.f6334t;
                                    if (frameLayout3 != null) {
                                        UtilityKotlinExtentionsKt.LJIJI(frameLayout3);
                                        break;
                                    }
                                } else {
                                    FrameLayout frameLayout4 = this.f6334t;
                                    if (frameLayout4 != null) {
                                        UtilityKotlinExtentionsKt.LJIL(frameLayout4);
                                        break;
                                    }
                                }
                            }
                        }
                    }
                    break;
                case -1381247050:
                    if (key.equals("data_promotion_right_card_container_show")) {
                        Object data3 = kVData.getData();
                        if (data3 instanceof Boolean) {
                            obj3 = data3;
                        }
                        Boolean bool2 = (Boolean) obj3;
                        if (bool2 != null) {
                            if (bool2.booleanValue()) {
                                FrameLayout frameLayout5 = this.C;
                                if (frameLayout5 != null) {
                                    UtilityKotlinExtentionsKt.LJIJI(frameLayout5);
                                }
                                FrameLayout frameLayout6 = this.D;
                                if (frameLayout6 != null) {
                                    UtilityKotlinExtentionsKt.LJIJI(frameLayout6);
                                    break;
                                }
                            } else {
                                FrameLayout frameLayout7 = this.C;
                                if (frameLayout7 != null) {
                                    UtilityKotlinExtentionsKt.LJIL(frameLayout7);
                                }
                                FrameLayout frameLayout8 = this.D;
                                if (frameLayout8 != null) {
                                    UtilityKotlinExtentionsKt.LJIL(frameLayout8);
                                    break;
                                }
                            }
                        }
                    }
                    break;
                case -1130046128:
                    if (key.equals("cmd_interact_player_view_change")) {
                        Object data4 = kVData.getData();
                        if (data4 instanceof LiveInRoomVideoChangeEvent) {
                            LiveInRoomVideoChangeEvent liveInRoomVideoChangeEvent = (LiveInRoomVideoChangeEvent) data4;
                            this.z = !liveInRoomVideoChangeEvent.isOn();
                            LJJJJ(!liveInRoomVideoChangeEvent.isOn());
                            break;
                        }
                    }
                    break;
                case -1091008631:
                    if (key.equals("cmd_multi_state_change")) {
                        Object data5 = kVData.getData();
                        if ((data5 instanceof C672110QHu) && (c672110QHu = (C672110QHu) data5) != null) {
                            int i2 = c672110QHu.LJ;
                            if (i2 == 1) {
                                BannerState bannerState5 = this.G;
                                BannerState bannerState6 = BannerState.PK;
                                if (bannerState5 != bannerState6) {
                                    this.H = bannerState5;
                                    this.G = bannerState6;
                                    break;
                                }
                            } else if (i2 == 2 && this.G != BannerState.NORMAL) {
                                this.G = this.H;
                                break;
                            }
                        }
                    }
                    break;
                case -1060623801:
                    if (key.equals("paid_live_paid_info_update") && (roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, this.A, 0L, 2)) != null && roomContextLIZLLL.LLFZ()) {
                        LJJJJI();
                        break;
                    }
                    break;
                case -271145422:
                    if (key.equals("cmd_interact_audio")) {
                        Object data6 = kVData.getData();
                        if ((data6 instanceof LinkInRoomAudioEvent) && (linkInRoomAudioEvent2 = (LinkInRoomAudioEvent) data6) != null) {
                            boolean z = linkInRoomAudioEvent2.mInteractState;
                            if (!LiveFlavorUtils.isDouyin) {
                                LJJJJL(z, true);
                                break;
                            }
                        }
                    }
                    break;
                case 297505362:
                    if (key.equals("data_right_bottom_banner_container_show")) {
                        Object data7 = kVData.getData();
                        if (data7 instanceof Boolean) {
                            obj4 = data7;
                        }
                        Boolean bool3 = (Boolean) obj4;
                        if (bool3 != null) {
                            this.y = bool3.booleanValue();
                            LJJJJJL();
                            break;
                        }
                    }
                    break;
                case 309908432:
                    if (key.equals("data_media_introduction_showing")) {
                        Boolean bool4 = (Boolean) kVData.getData();
                        if (bool4 != null) {
                            zBooleanValue = bool4.booleanValue();
                        } else {
                            zBooleanValue = false;
                        }
                        if (this.f6334t != null && (room = this.w) != null && (roomAuthStatus = room.mRoomAuthStatus) != null && roomAuthStatus.enableBanner()) {
                            LJJJJJ(!zBooleanValue);
                            break;
                        }
                    }
                    break;
                case 1446063636:
                    if (key.equals("data_right_bottom_banner_show")) {
                        Object data8 = kVData.getData();
                        if (!(data8 instanceof VisibilityChangeEvent)) {
                            data8 = null;
                        }
                        VisibilityChangeEvent visibilityChangeEvent = (VisibilityChangeEvent) data8;
                        if (visibilityChangeEvent != null && visibilityChangeEvent.fromWho == 0) {
                            this.y = visibilityChangeEvent.show;
                            LJJJJJL();
                            break;
                        }
                    }
                    break;
                case 1631824572:
                    if (key.equals("cmd_video_orientation_changed")) {
                        Object data9 = kVData.getData();
                        if ((data9 instanceof C079R) && (c079r = (C079R) data9) != null) {
                            if (this.f6334t != null && c079r.LIZ && (bannerState = this.G) != (bannerState2 = BannerState.PK)) {
                                this.H = bannerState;
                                this.G = bannerState2;
                            }
                            DataCenter dataCenter = this.A;
                            if (dataCenter != null) {
                                numValueOf = Integer.valueOf(dataCenter.hashCode());
                            }
                            C1631206Kd c1631206KdLIZ = C1630906Ka.LIZ(numValueOf);
                            if (c1631206KdLIZ != null) {
                                c1631206KdLIZ.LIZIZ(new C1587250rIW(false, true, "CMD_VIDEO_ORIENTATION_CHANGED banner Tetris"));
                                break;
                            }
                        }
                    }
                    break;
                case 1896837901:
                    if (key.equals("cmd_live_radio")) {
                        Object data10 = kVData.getData();
                        if ((data10 instanceof LinkInRoomAudioEvent) && (linkInRoomAudioEvent = (LinkInRoomAudioEvent) data10) != null) {
                            LJJJJL(linkInRoomAudioEvent.mInteractState, false);
                            break;
                        }
                    }
                    break;
            }
        }
    }

    public final void LJJJJL(boolean z, boolean z2) {
        BannerState bannerState;
        RelativeLayout.LayoutParams layoutParams;
        int i;
        if (z) {
            if (!z2 ? this.G != BannerState.RADIO : this.G != BannerState.RADIO_INTERACT) {
                this.H = this.G;
                if (z2) {
                    bannerState = BannerState.RADIO_INTERACT;
                } else {
                    bannerState = BannerState.RADIO;
                }
                this.G = bannerState;
                FrameLayout frameLayout = this.f6334t;
                ViewGroup.LayoutParams layoutParams2 = null;
                if (frameLayout != null) {
                    layoutParams2 = frameLayout.getLayoutParams();
                }
                if ((layoutParams2 instanceof RelativeLayout.LayoutParams) && (layoutParams = (RelativeLayout.LayoutParams) layoutParams2) != null) {
                    if (z2) {
                        i = R.dimen.__res_0x7f070b0e;
                    } else {
                        DataCenterExtensionsKt.isAnchor(this.A, false);
                        i = R.dimen.__res_0x7f070dbb;
                    }
                    layoutParams.bottomMargin = C1621630sBy.LJIIIIZZ(i);
                    layoutParams.rightMargin = C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070b0f);
                    FrameLayout frameLayout2 = this.f6334t;
                    if (frameLayout2 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout2, layoutParams);
                    }
                    LJJJIL();
                } else {
                    return;
                }
            }
        } else {
            BannerState bannerState2 = this.G;
            BannerState bannerState3 = BannerState.NORMAL;
            if (bannerState2 != bannerState3) {
                BannerState bannerState4 = this.H;
                this.G = bannerState4;
                if (bannerState4 == bannerState3) {
                    FrameLayout frameLayout3 = this.f6334t;
                    if (frameLayout3 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout3, this.u);
                    }
                    LJJJIL();
                } else if (bannerState4 == BannerState.RADIO) {
                    this.G = bannerState3;
                    LJJJJL(true, false);
                }
            }
        }
        LJJJJJL();
    }

    public final void LJJJJLI(View view, PlayerViewControl.KEY key) {
        boolean zBooleanValue;
        boolean z;
        int iLJIIIIZZ;
        RoomContext roomContext;
        C06XK c06xkProvideVSPlayerViewControlService;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        RoomContext roomContext2;
        float f;
        IVSPlayerService iVSPlayerService;
        IPlayerProgressService iPlayerProgressServiceProvideVSProgressService;
        C1718006hL c1718006hLProvideContext;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtQl1;
        DataCenter dataCenter = this.A;
        int i = 0;
        if (dataCenter != null && (iVSPlayerService = (IVSPlayerService) ServiceManager.getService(IVSPlayerService.class)) != null && (iPlayerProgressServiceProvideVSProgressService = iVSPlayerService.provideVSProgressService(dataCenter)) != null && (c1718006hLProvideContext = iPlayerProgressServiceProvideVSProgressService.provideContext(dataCenter)) != null && (interfaceC1162204ZtQl1 = c1718006hLProvideContext.ql1()) != null) {
            zBooleanValue = interfaceC1162204ZtQl1.getValue().booleanValue();
        } else {
            zBooleanValue = false;
        }
        RoomContext roomContext3 = this.B;
        if (roomContext3 != null && roomContext3.LLFZ()) {
            z = true;
        } else {
            z = false;
        }
        float f2 = 0.0f;
        if (z && (roomContext2 = this.B) != null && roomContext2.LLJJIJIIJIL() && zBooleanValue) {
            int iLIZJ = C1621630sBy.LIZJ(this.o);
            RoomContext roomContext4 = this.B;
            if (roomContext4 != null) {
                f = roomContext4.P;
            } else {
                f = 0.0f;
            }
            iLJIIIIZZ = iLIZJ + C1621630sBy.LIZJ(f);
        } else {
            iLJIIIIZZ = C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070c3e);
        }
        UIUtils.updateLayoutMargin(view, -3, -3, -3, iLJIIIIZZ);
        RoomContext roomContext5 = this.B;
        if (roomContext5 != null && roomContext5.LLFZ() && (roomContext = this.B) != null && roomContext.LLJJIJIIJIL()) {
            IVSPlayerService iVSPlayerService2 = (IVSPlayerService) ServiceManager.getService(IVSPlayerService.class);
            ViewGroup.LayoutParams layoutParams = null;
            if (iVSPlayerService2 != null) {
                c06xkProvideVSPlayerViewControlService = iVSPlayerService2.provideVSPlayerViewControlService(this.A);
            } else {
                c06xkProvideVSPlayerViewControlService = null;
            }
            if (zBooleanValue) {
                if (c06xkProvideVSPlayerViewControlService != null) {
                    RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, this.A, 0L, 2);
                    FrameLayout frameLayout = this.D;
                    if (frameLayout != null) {
                        layoutParams = frameLayout.getLayoutParams();
                    }
                    if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                        i = marginLayoutParams.bottomMargin;
                    }
                    PlayerViewControl.Type type = PlayerViewControl.Type.BOTTOM;
                    PlayerViewControl.Style style = PlayerViewControl.Style.ATTACH;
                    float fLJJIJ = C1621630sBy.LJJIJ(i);
                    if (roomContextLIZLLL != null) {
                        f2 = roomContextLIZLLL.P;
                    }
                    c06xkProvideVSPlayerViewControlService.LIZLLL(fLJJIJ - f2, view, null, key, style, type, false, false, false);
                    return;
                }
                return;
            }
            if (c06xkProvideVSPlayerViewControlService == null) {
                return;
            }
            c06xkProvideVSPlayerViewControlService.LJ(key);
        }
    }

    @Override // X.InterfaceC1526005rT
    public final void updateSmallIllegalDialog(boolean z, CharSequence charSequence, CharSequence charSequence2) {
        RelativeLayout.LayoutParams layoutParams;
        if (z) {
            LinearLayout linearLayout = this.q;
            int id = 0;
            if (linearLayout != null) {
                linearLayout.setVisibility(0);
            }
            TextView textView = this.r;
            if (textView != null) {
                textView.setText(charSequence);
            }
            TextView textView2 = this.s;
            if (textView2 != null) {
                textView2.setText(charSequence2);
            }
            C06FN c06fn = this.x;
            if (c06fn != null && c06fn.u8() && this.q != null) {
                FrameLayout frameLayout = this.f6334t;
                ViewGroup.LayoutParams layoutParams2 = null;
                if (frameLayout != null) {
                    layoutParams2 = frameLayout.getLayoutParams();
                }
                if ((layoutParams2 instanceof RelativeLayout.LayoutParams) && (layoutParams = (RelativeLayout.LayoutParams) layoutParams2) != null) {
                    RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(layoutParams.width, layoutParams.height);
                    layoutParams3.addRule(11);
                    layoutParams3.rightMargin = C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070dbe);
                    LinearLayout linearLayout2 = this.q;
                    if (linearLayout2 != null) {
                        id = linearLayout2.getId();
                    }
                    layoutParams3.addRule(2, id);
                    layoutParams3.bottomMargin = C1621630sBy.LIZJ(8.0f);
                    FrameLayout frameLayout2 = this.f6334t;
                    if (frameLayout2 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout2, layoutParams3);
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        LJJJJ(true);
        LinearLayout linearLayout3 = this.q;
        if (linearLayout3 == null) {
            return;
        }
        linearLayout3.setVisibility(8);
    }
}
