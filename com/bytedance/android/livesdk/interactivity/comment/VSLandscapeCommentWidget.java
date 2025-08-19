package com.bytedance.android.livesdk.interactivity.comment;

import X.C06XK;
import X.C06YB;
import X.C06ZD;
import X.C07NN;
import X.C0XNL;
import X.C1621630sBy;
import X.C1728206iz;
import X.C289910BHu;
import X.InterfaceC1162204Zt;
import X.InterfaceC1584170rDY;
import X.InterfaceC1591810rPs;
import X.InterfaceC1702406ep;
import X.ViewOnClickListenerC1575330qzI;
import Y.AConsumerS91S0100000_3;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.chatroom.IRoomContextService;
import com.bytedance.android.livesdk.chatroom.ui.RedDotView;
import com.bytedance.android.livesdk.chatroom.vsplayer.api.IVSPlayerService;
import com.bytedance.android.livesdk.chatroom.vsplayer.model.PlayerViewControl;
import com.bytedance.android.livesdk.interactivity.api.IBarrageService;
import com.bytedance.android.livesdk.interactivity.api.IInteractivityInjectService;
import com.bytedance.android.livesdk.interactivity.comment.VSLandscapeCommentWidget;
import com.bytedance.android.livesdk.interactivity.comment.view.CommentWidgetAnimator;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdk.vscore_api.paid.PaidInteractEntry;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS355S0000000_3;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;

@PlayerViewControl(key = PlayerViewControl.KEY.LandscapeDanmakuSend, needDynamicControl = true, type = PlayerViewControl.Type.BOTTOM)
/* loaded from: classes34.dex */
public final class VSLandscapeCommentWidget extends ViewOnClickListenerC1575330qzI {
    public Disposable g2;
    public boolean p2;

    @Override // X.ViewOnClickListenerC1575330qzI, com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d421d;
    }

    @Override // X.ViewOnClickListenerC1575330qzI, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.android.logsdk.collect.data.ITrackData
    public final String getSpm() {
        return "a100.a100.a285";
    }

    @Override // X.ViewOnClickListenerC1575330qzI, com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.ViewOnClickListenerC1575330qzI
    public final int xh() {
        return UtilityKotlinExtentionsKt.LJIIJ(250);
    }

    @Override // X.ViewOnClickListenerC1575330qzI
    public final boolean Hh() {
        return !((Boolean) this.dataCenter.get("byte_cast_danmaku_mode", (String) Boolean.FALSE)).booleanValue();
    }

    @Override // X.ViewOnClickListenerC1575330qzI, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        Disposable disposable;
        super.onUnload();
        this.p2 = false;
        Disposable disposable2 = this.g2;
        if (disposable2 != null && !disposable2.isDisposed() && (disposable = this.g2) != null) {
            disposable.dispose();
        }
    }

    @Override // X.ViewOnClickListenerC1575330qzI
    public final CommentWidgetAnimator vh() {
        final View view = this.b;
        final View view2 = this.d;
        final TextView textView = this.a;
        final LottieAnimationView lottieAnimationView = this.n;
        final int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#33FFFFFF");
        CommentWidgetAnimator commentWidgetAnimator = new CommentWidgetAnimator(view, view2, textView, lottieAnimationView, iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor) { // from class: X.06ZC
            @Override // com.bytedance.android.livesdk.interactivity.comment.view.CommentWidgetAnimator
            public final void LIZIZ(boolean z) {
                String str;
                MiddlewareLiveLogger middlewareLiveLoggerInst = MiddlewareLiveLogger.inst();
                Pair[] pairArr = new Pair[3];
                pairArr[0] = TuplesKt.to("room_orientation", ProfileManager.VERSION);
                if (z) {
                    str = "close";
                } else {
                    str = "open";
                }
                pairArr[1] = TuplesKt.to("mute_barrage_type", str);
                pairArr[2] = TuplesKt.to("request_page", "bottom");
                Map<String, String> mapMapOf = MapsKt__MapsKt.mapOf(pairArr);
                C274780Aj3 c274780Aj3 = new C274780Aj3();
                c274780Aj3.LIZ = "live";
                c274780Aj3.LJFF = "click";
                c274780Aj3.LIZIZ = "live_detail";
                middlewareLiveLoggerInst.sendLog("livesdk_landscape_mute_gift_barrage_click", mapMapOf, IRoom.class, c274780Aj3);
            }

            @Override // com.bytedance.android.livesdk.interactivity.comment.view.CommentWidgetAnimator
            public final void LIZJ(boolean z, boolean z2) {
                IRoomContextService iRoomContextService;
                InterfaceC1591810rPs roomDataContext;
                InterfaceC1702406ep<C06ZD> interfaceC1702406epVb;
                super.LIZJ(z, z2);
                if (!z) {
                    VSLandscapeCommentWidget vSLandscapeCommentWidget = this.LJIIL;
                    if (!vSLandscapeCommentWidget.p2 && (iRoomContextService = (IRoomContextService) ServiceManager.getService(IRoomContextService.class)) != null && (roomDataContext = iRoomContextService.getRoomDataContext(vSLandscapeCommentWidget.dataCenter, 0L)) != null && (interfaceC1702406epVb = roomDataContext.vb()) != null) {
                        interfaceC1702406epVb.LIZ(new ALambdaS887S0100000_3(vSLandscapeCommentWidget, 771));
                    }
                }
            }
        };
        commentWidgetAnimator.LJIIJ = "vs_danmaku/vs_danmaku_close.json";
        commentWidgetAnimator.LJIIJJI = "vs_danmaku/vs_danmaku_open.json";
        return commentWidgetAnimator;
    }

    @Override // X.ViewOnClickListenerC1575330qzI
    public final Boolean Kg() {
        PluginProperty<C1728206iz> pluginProperty = InterfaceC1584170rDY.LJIJJLI;
        C1728206iz c1728206izLIZ = pluginProperty.LIZ();
        if (c1728206izLIZ.LIZ) {
            return Boolean.FALSE;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = c1728206izLIZ.LIZIZ;
        if (j > 0 && 2592000000L + j < jCurrentTimeMillis) {
            return Boolean.FALSE;
        }
        if (j <= 0) {
            C1728206iz c1728206iz = new C1728206iz();
            c1728206iz.LIZIZ = jCurrentTimeMillis;
            pluginProperty.getClass();
            C289910BHu.LJ(pluginProperty, c1728206iz);
        }
        return Boolean.TRUE;
    }

    @Override // X.ViewOnClickListenerC1575330qzI
    public final void Th() {
        ViewGroup.LayoutParams layoutParams;
        ViewGroup viewGroup = this.containerView;
        final ConstraintLayout.LayoutParams layoutParams2 = null;
        if (viewGroup != null) {
            layoutParams = viewGroup.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if (layoutParams instanceof ConstraintLayout.LayoutParams) {
            layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(this.contentView.getViewTreeObserver(), new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.06Ys
            /* JADX WARN: Removed duplicated region for block: B:40:0x00a0  */
            /* JADX WARN: Removed duplicated region for block: B:52:0x00c1  */
            /* JADX WARN: Removed duplicated region for block: B:55:0x00ce  */
            /* JADX WARN: Removed duplicated region for block: B:57:0x00d2  */
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onGlobalLayout() {
                /*
                    r8 = this;
                    java.lang.Class<com.bytedance.android.live.room.IMiddlewareRoomService> r0 = com.bytedance.android.live.room.IMiddlewareRoomService.class
                    com.bytedance.android.live.base.IService r0 = com.bytedance.android.live.utility.ServiceManager.getService(r0)
                    com.bytedance.android.live.room.IMiddlewareRoomService r0 = (com.bytedance.android.live.room.IMiddlewareRoomService) r0
                    if (r0 == 0) goto Lc0
                    java.lang.Class r1 = r0.getToolbarWidgetClass()
                    if (r1 == 0) goto Lc0
                    com.bytedance.android.livesdk.interactivity.comment.VSLandscapeCommentWidget r0 = r8.a
                    com.bytedance.ies.sdk.widgets.info.WidgetInfo r0 = r0.getWidgetInfo(r1)
                    if (r0 == 0) goto Lc0
                    android.graphics.Rect r3 = r0.getGlobalVisibleRect()
                    if (r3 == 0) goto Lc0
                    android.graphics.Rect r1 = new android.graphics.Rect
                    r1.<init>()
                    com.bytedance.android.livesdk.interactivity.comment.VSLandscapeCommentWidget r0 = r8.a
                    android.view.View r0 = r0.contentView
                    if (r0 == 0) goto L2c
                    r0.getGlobalVisibleRect(r1)
                L2c:
                    int r6 = r1.right
                    com.bytedance.android.livesdk.chatroom.replay_api.utils.VSScopeUtil r5 = com.bytedance.android.livesdk.chatroom.replay_api.utils.VSScopeUtil.INSTANCE
                    java.lang.Class<X.06FZ> r0 = X.C06FZ.class
                    java.lang.Object r1 = r5.provideService(r0)
                    X.06FZ r1 = (X.C06FZ) r1
                    r7 = 1
                    r2 = 0
                    if (r1 == 0) goto Ld2
                    com.bytedance.android.livesdk.interactivity.comment.VSLandscapeCommentWidget r0 = r8.a
                    com.bytedance.ies.sdk.widgets.DataCenter r0 = r0.dataCenter
                    boolean r0 = r1.LIZJ(r0)
                    if (r0 != r7) goto Ld2
                    com.bytedance.android.livesdk.interactivity.comment.VSLandscapeCommentWidget r4 = r8.a
                    r4.getClass()
                    java.lang.Class<com.bytedance.android.livesdk.chatroom.vsplayer.api.IVSPlayerService> r0 = com.bytedance.android.livesdk.chatroom.vsplayer.api.IVSPlayerService.class
                    com.bytedance.android.live.base.IService r1 = com.bytedance.android.live.utility.ServiceManager.getService(r0)
                    com.bytedance.android.livesdk.chatroom.vsplayer.api.IVSPlayerService r1 = (com.bytedance.android.livesdk.chatroom.vsplayer.api.IVSPlayerService) r1
                    if (r1 == 0) goto Ld2
                    com.bytedance.ies.sdk.widgets.DataCenter r0 = r4.dataCenter
                    X.06XK r0 = r1.provideVSPlayerViewControlService(r0)
                    if (r0 == 0) goto Ld2
                    X.06YB r0 = r0.provideContext()
                    if (r0 == 0) goto Ld2
                    X.04Zt r0 = r0.bl1()
                    if (r0 == 0) goto Ld2
                    java.lang.Object r0 = r0.getValue()
                    java.lang.Boolean r0 = (java.lang.Boolean) r0
                    boolean r0 = r0.booleanValue()
                    if (r0 != r7) goto Ld2
                    com.bytedance.android.livesdk.interactivity.comment.VSLandscapeCommentWidget r1 = r8.a
                    java.lang.Class<X.06FZ> r0 = X.C06FZ.class
                    java.lang.Object r0 = r5.provideService(r0)
                    X.06FZ r0 = (X.C06FZ) r0
                    if (r0 == 0) goto Ld0
                    java.lang.Class r0 = r0.LIZIZ()
                L85:
                    com.bytedance.ies.sdk.widgets.info.WidgetInfo r1 = r1.getWidgetInfo(r0)
                    if (r1 == 0) goto Lce
                    android.graphics.Rect r0 = r1.getGlobalVisibleRect()
                    if (r0 == 0) goto L94
                    r0.width()
                L94:
                    android.graphics.Rect r0 = r1.getGlobalVisibleRect()
                    if (r0 == 0) goto Lce
                    int r1 = r0.right
                L9c:
                    int r0 = r3.left
                    if (r1 <= r0) goto Lc1
                    androidx.constraintlayout.widget.ConstraintLayout$LayoutParams r0 = r2
                    if (r0 == 0) goto La6
                    r0.matchConstraintMaxWidth = r2
                La6:
                    com.bytedance.android.livesdk.interactivity.comment.VSLandscapeCommentWidget r0 = r8.a
                    android.view.ViewGroup r1 = r0.containerView
                    if (r1 == 0) goto Lb1
                    androidx.constraintlayout.widget.ConstraintLayout$LayoutParams r0 = r2
                    com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(r1, r0)
                Lb1:
                    com.bytedance.android.livesdk.interactivity.comment.VSLandscapeCommentWidget r0 = r8.a
                    android.view.View r0 = r0.contentView
                    if (r0 == 0) goto Lc0
                    android.view.ViewTreeObserver r0 = r0.getViewTreeObserver()
                    if (r0 == 0) goto Lc0
                    com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(r0, r8)
                Lc0:
                    return
                Lc1:
                    androidx.constraintlayout.widget.ConstraintLayout$LayoutParams r1 = r2
                    if (r1 == 0) goto La6
                    com.bytedance.android.livesdk.interactivity.comment.VSLandscapeCommentWidget r0 = r8.a
                    int r0 = r0.xh()
                    r1.matchConstraintMaxWidth = r0
                    goto La6
                Lce:
                    r1 = 0
                    goto L9c
                Ld0:
                    r0 = 0
                    goto L85
                Ld2:
                    int r0 = r3.left
                    if (r6 <= r0) goto Ldd
                    androidx.constraintlayout.widget.ConstraintLayout$LayoutParams r0 = r2
                    if (r0 == 0) goto La6
                    r0.matchConstraintMaxWidth = r2
                    goto La6
                Ldd:
                    androidx.constraintlayout.widget.ConstraintLayout$LayoutParams r1 = r2
                    if (r1 == 0) goto La6
                    com.bytedance.android.livesdk.interactivity.comment.VSLandscapeCommentWidget r0 = r8.a
                    int r0 = r0.xh()
                    r1.matchConstraintMaxWidth = r0
                    goto La6
                */
                throw new UnsupportedOperationException("Method not decompiled: X.ViewTreeObserverOnGlobalLayoutListenerC1669106Ys.onGlobalLayout():void");
            }
        });
    }

    @Override // X.ViewOnClickListenerC1575330qzI
    public final void Eh() {
        View view;
        super.Eh();
        IInteractivityInjectService iInteractivityInjectService = (IInteractivityInjectService) ServiceManager.getService(IInteractivityInjectService.class);
        int i = 0;
        if (iInteractivityInjectService != null && iInteractivityInjectService.canShowCastDanmakuBtn(this.dataCenter) && (view = this.d) != null) {
            if (((Boolean) this.dataCenter.get("byte_cast_danmaku_mode", (String) Boolean.FALSE)).booleanValue()) {
                i = 8;
            }
            view.setVisibility(i);
        }
        View view2 = this.b;
        if (view2 != null) {
            UIUtils.setLayoutParams(view2, Integer.MIN_VALUE, C1621630sBy.LIZJ(34.0f));
        }
        TextView textView = this.a;
        if (textView != null) {
            UIUtils.setLayoutParams(textView, Integer.MIN_VALUE, C1621630sBy.LIZJ(34.0f));
        }
    }

    @Override // X.ViewOnClickListenerC1575330qzI
    public final void Bh(KVData kvData) {
        int i;
        Intrinsics.checkNotNullParameter(kvData, "kvData");
        super.Bh(kvData);
        View view = this.d;
        if (view != null) {
            if (Intrinsics.areEqual(kvData.getData(Boolean.FALSE), Boolean.TRUE)) {
                i = 8;
            } else {
                i = 0;
            }
            view.setVisibility(i);
        }
    }

    @Override // X.ViewOnClickListenerC1575330qzI
    public final void oi(boolean z) {
        int i;
        if (new SettingKey<Boolean>() { // from class: X.06iy
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue().booleanValue()) {
            View view = this.b;
            if (view != null) {
                view.setBackgroundResource(R.drawable.__res_0x7f0861a7);
            }
            View view2 = this.b;
            if (view2 != null) {
                if (z) {
                    i = 8;
                } else {
                    i = 0;
                }
                view2.setVisibility(i);
            }
        }
    }

    @Override // X.ViewOnClickListenerC1575330qzI, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
        findViewById(R.id.mum);
        this.d = findViewById(R.id.xwu);
        this.e = (RedDotView) findViewById(R.id.vrk);
        super.onInit(objArr);
    }

    @Override // X.ViewOnClickListenerC1575330qzI, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        ViewGroup.LayoutParams layoutParams;
        ConstraintLayout.LayoutParams layoutParams2;
        C06XK c06xkProvideVSPlayerViewControlService;
        C06YB c06ybProvideContext;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtBl1;
        Observable<Boolean> observableOnValueChanged;
        super.onLoad(objArr);
        LottieAnimationView lottieAnimationView = this.n;
        if (lottieAnimationView != null) {
            lottieAnimationView.setImageAssetsFolder("vs_danmaku/images_landscape_opt");
        }
        View view = this.d;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new View.OnClickListener() { // from class: com.bytedance.android.livesdk.interactivity.comment.VSLandscapeCommentWidget.onLoad.1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    ViewEventTracker.onViewClick(view2);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view2);
                    } else {
                        OperateMonitor.onClick(view2, AnonymousClass1.class.getName());
                        LIZ(this, view2);
                    }
                }

                public static void LIZ(AnonymousClass1 anonymousClass1, View view2) {
                    InterfaceC1591810rPs roomDataContext;
                    InterfaceC1702406ep<C06ZD> interfaceC1702406epVb;
                    anonymousClass1.getClass();
                    if (view2.getAlpha() == 1.0f && C07NN.LIZLLL(VSLandscapeCommentWidget.this.dataCenter).hg(PaidInteractEntry.CONTROL_ENTRY_COMMENT)) {
                        DataCenter dataCenter = VSLandscapeCommentWidget.this.dataCenter;
                        if (dataCenter != null) {
                            dataCenter.lambda$put$1("cmd_change_landscape_visibility", Boolean.FALSE);
                        }
                        VSLandscapeCommentWidget vSLandscapeCommentWidget = VSLandscapeCommentWidget.this;
                        Context context = vSLandscapeCommentWidget.context;
                        DataCenter dataCenter2 = vSLandscapeCommentWidget.dataCenter;
                        if (context != null && dataCenter2 != null) {
                            ((IBarrageService) ServiceManager.LJIIJ(IBarrageService.class)).showVSLandscapeBarrageSettingDialog(context, dataCenter2, "bottom");
                        }
                        IRoomContextService iRoomContextService = (IRoomContextService) ServiceManager.getService(IRoomContextService.class);
                        if (iRoomContextService != null && (roomDataContext = iRoomContextService.getRoomDataContext(VSLandscapeCommentWidget.this.dataCenter, 0L)) != null && (interfaceC1702406epVb = roomDataContext.vb()) != null) {
                            interfaceC1702406epVb.LIZ(AFLambdaS355S0000000_3.get$arr$(471));
                        }
                        RedDotView redDotView = VSLandscapeCommentWidget.this.e;
                        if (redDotView != null) {
                            UtilityKotlinExtentionsKt.LJIJI(redDotView);
                        }
                        PluginProperty<C1728206iz> pluginProperty = InterfaceC1584170rDY.LJIJJLI;
                        C1728206iz c1728206izLIZ = pluginProperty.LIZ();
                        if (!c1728206izLIZ.LIZ) {
                            c1728206izLIZ.LIZ = true;
                            C289910BHu.LJ(pluginProperty, c1728206izLIZ);
                        }
                    }
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + anonymousClass1.toString() + ',' + view2.getClass().getSimpleName() + ',' + v2.LIZ());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.li.int.com4.VSLandscapeCommentWidget$onLoad$1", "com_bytedance_android_livesdk_interactivity_comment_VSLandscapeCommentWidget$onLoad$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
        if (Kg().booleanValue()) {
            RedDotView redDotView = this.e;
            if (redDotView != null) {
                UtilityKotlinExtentionsKt.LJIL(redDotView);
            }
        } else {
            RedDotView redDotView2 = this.e;
            if (redDotView2 != null) {
                UtilityKotlinExtentionsKt.LJIJI(redDotView2);
            }
        }
        LiveAccessibilityHelper.LIZIZ(this.d, "弹幕设置", true);
        ViewGroup viewGroup = this.containerView;
        Disposable disposableSubscribe = null;
        if (viewGroup != null) {
            layoutParams = viewGroup.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if (layoutParams instanceof ConstraintLayout.LayoutParams) {
            layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
            if (layoutParams2 != null) {
                layoutParams2.horizontalChainStyle = 2;
                layoutParams2.horizontalBias = 0.0f;
                layoutParams2.constrainedWidth = true;
                layoutParams2.matchConstraintMaxWidth = xh();
            }
        } else {
            layoutParams2 = null;
        }
        ViewGroup viewGroup2 = this.containerView;
        if (viewGroup2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup2, layoutParams2);
        }
        IVSPlayerService iVSPlayerService = (IVSPlayerService) ServiceManager.getService(IVSPlayerService.class);
        if (iVSPlayerService != null && (c06xkProvideVSPlayerViewControlService = iVSPlayerService.provideVSPlayerViewControlService(this.dataCenter)) != null && (c06ybProvideContext = c06xkProvideVSPlayerViewControlService.provideContext()) != null && (interfaceC1162204ZtBl1 = c06ybProvideContext.bl1()) != null && (observableOnValueChanged = interfaceC1162204ZtBl1.onValueChanged()) != null) {
            disposableSubscribe = observableOnValueChanged.subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 772), 509));
        }
        this.g2 = disposableSubscribe;
    }
}
