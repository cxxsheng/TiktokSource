package X;

import Y.ACListenerS531S0100000_2;
import Y.ACListenerS554S0100000_30;
import Y.AConsumerS117S0100000_30;
import Y.ADListenerS714S0100000_30;
import Y.AObjectS167S0100000_30;
import Y.AObjectS64S0200000_2;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Build;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.DisplayCutout;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.api.monitor.game.CoreLinkTrace;
import com.bytedance.android.live.broadcast.api.monitor.game.FloatWindowTrace;
import com.bytedance.android.live.broadcast.bgbroadcast.game.Command;
import com.bytedance.android.live.broadcast.bgbroadcast.game.audiofocus.AccessibilityController;
import com.bytedance.android.live.broadcast.bgbroadcast.game.audioplayback.AudioPlayBackCaptureManager;
import com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.log.FloatWindowDebugLog;
import com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.setting.FloatWindowSetting;
import com.bytedance.android.live.broadcast.bgbroadcast.game.headset.HeadsetController;
import com.bytedance.android.live.broadcast.bgbroadcast.game.projection.GameLiveErrorInterceptor;
import com.bytedance.android.live.broadcast.bgbroadcast.game.volume.VolumeController;
import com.bytedance.android.live.broadcast.bgbroadcast.game.window.LiveGameMsgFloatWindow;
import com.bytedance.android.live.broadcast.dialog.AutoReplySettingDialog;
import com.bytedance.android.live.broadcast.dialog.LiveMessagePushDialog;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.BaseMonitor;
import com.bytedance.android.live.core.monitor.LiveTracingMonitor;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.MainThreadPostUtils;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.widget.bubble.LiveBubbleView;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.HostAppMonitorService;
import com.bytedance.android.livesdk.chatroom.event.BroadcastPauseEvent;
import com.bytedance.android.livesdk.chatroom.event.LiveAnchorAccessibilityOnEvent;
import com.bytedance.android.livesdk.chatroom.event.LiveEvent;
import com.bytedance.android.livesdk.chatroom.ui.RoomCenterDialog;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ExtendedToolbarButton;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.IToolbarManager$IToolbarBehavior$CC;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.floatwindow.LiveFloatWindow;
import com.bytedance.android.livesdk.floatwindow.PermissionUtil;
import com.bytedance.android.livesdk.reddot.RedDot;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdk.utils.SPHelper;
import com.bytedance.android.livesdk.widget.LiveDialog;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet;
import com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Predicate;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;
import t.TimonTransmit;

/* renamed from: X.0nmO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1452010nmO extends AbstractC1450760nkN {
    public final InterfaceC1452000nmN A;
    public final DataCenter B;
    public GameLiveErrorInterceptor C;
    public LiveGameMsgFloatWindow D;
    public C1456440ntX E;
    public C1452200nmh F;
    public final C910020ZgD G;
    public C1452020nmP H;
    public LiveDialog e;
    public final boolean f;
    public AutoReplySettingDialog g;
    public boolean h;
    public Disposable i;
    public Disposable j;
    public Disposable k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public final boolean f3357m;
    public LiveMessagePushDialog n;
    public boolean o;
    public C1452540nnF p;
    public C1452250nmm q;
    public int r;
    public int s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f3358t;
    public final TransmitHandler u;
    public final C1451610nlk v;
    public final HeadsetController w;
    public final AccessibilityController x;
    public VolumeController y;
    public final C1148870ftS z;

    @Override // X.AbstractC1450760nkN
    public final boolean LIZ() {
        return true;
    }

    @Override // X.AbstractC1450760nkN
    public final boolean LIZLLL() {
        return this.f;
    }

    @Override // X.AbstractC1450760nkN
    public final void LIZIZ() {
        LiveDialog liveDialog = this.e;
        if (liveDialog != null && liveDialog.isShowing()) {
            this.e.dismiss();
        }
        LiveMessagePushDialog liveMessagePushDialog = this.n;
        if (liveMessagePushDialog != null && liveMessagePushDialog.isShowing()) {
            this.n.dismiss();
        }
    }

    @Override // X.AbstractC1450760nkN
    public final void LJIIIZ() {
        this.v.onCleared();
        LJIJ(Command.CMD_TRANSITION_TO_DESTROY);
        C1456440ntX c1456440ntX = this.E;
        if (c1456440ntX != null) {
            c1456440ntX.LIZ();
        }
    }

    public final void LJIIJJI() {
        this.e = new C1452040nmR().LIZ(this.c, new ACListenerS554S0100000_30(this, 8), new ADListenerS714S0100000_30(this, 2));
    }

    public final void LJIIL() {
        Disposable disposable = this.i;
        if (disposable != null) {
            disposable.dispose();
            this.i = null;
        }
        Disposable disposable2 = this.j;
        if (disposable2 != null) {
            disposable2.dispose();
            this.j = null;
        }
    }

    public final void LJIILIIL() {
        if (Build.VERSION.SDK_INT >= 30 && !this.f3358t) {
            return;
        }
        if (PermissionUtil.hasOverlayPermission(this.c)) {
            this.h = true;
            LJIILJJIL();
        } else {
            if (this.l) {
                return;
            }
            this.h = false;
            LJIIJJI();
            if (this.e.isShowing()) {
                return;
            }
            this.v.Yk1(3, (Fragment) this.b, new AObjectS167S0100000_30(this, 2));
        }
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [X.0nmP] */
    @Override // X.AbstractC1450760nkN
    public final void LJ() throws Exception {
        super.LJ();
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.CONFIGURATION_CHANGED");
        if (Build.VERSION.SDK_INT >= 34) {
            GlobalProxyLancet.com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(this.c, this.G, intentFilter, 2);
        } else {
            GlobalProxyLancet.com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(this.c, this.G, intentFilter);
        }
        C1673506aA.LIZJ().LIZJ(new C078W() { // from class: X.0nj3
            @Override // X.C078W
            public final /* synthetic */ void Fq(C1888507Lc c1888507Lc) {
                IToolbarManager$IToolbarBehavior$CC.$default$onShow(c1888507Lc, this);
            }

            @Override // X.C078W
            public final /* synthetic */ void KC(C1888507Lc c1888507Lc) {
                IToolbarManager$IToolbarBehavior$CC.$default$onBehaviorUpdate(c1888507Lc, this);
            }

            @Override // X.C078W
            public final /* synthetic */ void LLLLLLIL(View view, DataCenter dataCenter) {
                IToolbarManager$IToolbarBehavior$CC.$default$onLoad(this, view, dataCenter);
            }

            @Override // X.C078W
            public final /* synthetic */ void j0(View view, DataCenter dataCenter) {
                IToolbarManager$IToolbarBehavior$CC.$default$onUnload(this, view, dataCenter);
            }

            @Override // X.C078W
            public final /* synthetic */ void onDialogClose() {
                IToolbarManager$IToolbarBehavior$CC.$default$onDialogClose(this);
            }

            @Override // X.C078W
            public final /* synthetic */ void onHide(boolean z) {
                IToolbarManager$IToolbarBehavior$CC.$default$onHide(this, z);
            }

            @Override // X.C078W
            public final /* synthetic */ RedDot q() {
                return IToolbarManager$IToolbarBehavior$CC.$default$configRedDot(this);
            }

            @Override // X.C078W
            public final /* synthetic */ void qd(AbstractC1128204Mr abstractC1128204Mr) {
                IToolbarManager$IToolbarBehavior$CC.$default$onCommand(this, abstractC1128204Mr);
            }

            @Override // X.C078W
            public final /* synthetic */ void ry(ToolbarButton toolbarButton) {
                IToolbarManager$IToolbarBehavior$CC.$default$setCurToolbarButton(this, toolbarButton);
            }

            @Override // X.C078W
            public final /* synthetic */ void setAlpha(float f) {
                IToolbarManager$IToolbarBehavior$CC.$default$setAlpha(this, f);
            }

            @Override // X.C078W
            public final /* synthetic */ boolean showRedDot() {
                return IToolbarManager$IToolbarBehavior$CC.$default$showRedDot(this);
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, C1449940nj3.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(C1449940nj3 c1449940nj3, View view) {
                C1452010nmO c1452010nmO = c1449940nj3.a;
                LiveMessagePushDialog liveMessagePushDialog = c1452010nmO.n;
                String simpleName = null;
                if (liveMessagePushDialog != null) {
                    liveMessagePushDialog.dismiss();
                    c1452010nmO.n = null;
                }
                LiveMessagePushDialog liveMessagePushDialog2 = new LiveMessagePushDialog(c1452010nmO.c, LivePluginProperties.LIVE_GAME_COMMENT_MSG_PUSH.LIZ().booleanValue(), LivePluginProperties.LIVE_GAME_GIFT_MSG_PUSH.LIZ().booleanValue(), LivePluginProperties.LIVE_GAME_ENTER_MSG_PUSH.LIZ().booleanValue());
                c1452010nmO.n = liveMessagePushDialog2;
                liveMessagePushDialog2.setOnSettingChangedListener(new C1449950nj4(c1452010nmO));
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(c1452010nmO.n);
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(c1449940nj3.toString());
                        sb.append(',');
                        if (view != null) {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.l.bro.bg.gam.GameUiStrategy$ToolbarMessagePushBehavior", "com_bytedance_android_live_broadcast_bgbroadcast_game_GameUiStrategy$ToolbarMessagePushBehavior_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        }, ToolbarButton.MESSAGE_PUSH);
        if (this.c != null) {
            if (this.H == null) {
                this.H = new C18567078w() { // from class: X.0nmP
                    @Override // X.C18567078w, X.InterfaceC1269100j1N
                    public final void LJ(boolean z, boolean z2) {
                        InterfaceC1452000nmN interfaceC1452000nmN;
                        C1450730nkK c1450730nkK;
                        Disposable disposable;
                        InterfaceC1452000nmN interfaceC1452000nmN2;
                        if (z2) {
                            return;
                        }
                        C1452090nmW c1452090nmW = new SettingKey<C471710IVa>() { // from class: X.0nmW
                            {
                                new C471710IVa(false, 10L);
                                new C471710IVa(false, 10L);
                            }
                        };
                        C471710IVa value = c1452090nmW.getValue();
                        if (z) {
                            C1452010nmO c1452010nmO = this.a;
                            c1452010nmO.getClass();
                            FloatWindowDebugLog.LIZIZ("GameUIStrategy", "delayShowFloatBall");
                            c1452010nmO.LJIIL();
                            c1452010nmO.i = Observable.timer(500L, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS117S0100000_30(c1452010nmO, 67), new C694602gf());
                            if (value.LIZ() && (interfaceC1452000nmN2 = this.a.b) != null) {
                                final C1450730nkK c1450730nkK2 = (C1450730nkK) interfaceC1452000nmN2;
                                c1450730nkK2.getClass();
                                C471710IVa value2 = c1452090nmW.getValue();
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("check poll config switch:pollSwitch = ");
                                sb.append(value2.LIZ());
                                sb.append(", pollInternal = ");
                                sb.append(value2.LIZJ());
                                ALogger.i("BgBroadcastFragment", StringBuilderCache.release(sb));
                                if (value2.LIZ()) {
                                    ALogger.i("BgBroadcastFragment", "start process importance poll");
                                    Disposable disposable2 = c1450730nkK2.A;
                                    if (disposable2 != null) {
                                        disposable2.dispose();
                                        c1450730nkK2.A = null;
                                    }
                                    c1450730nkK2.A = C1631590sS2.LIZIZ(5L, value2.LIZJ(), TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer() { // from class: X.0nkM
                                        /* JADX WARN: Removed duplicated region for block: B:39:0x0152  */
                                        @Override // io.reactivex.functions.Consumer
                                        /*
                                            Code decompiled incorrectly, please refer to instructions dump.
                                            To view partially-correct add '--show-bad-code' argument
                                        */
                                        public final void accept(java.lang.Object r23) {
                                            /*
                                                Method dump skipped, instructions count: 399
                                                To view this dump add '--comments-level debug' option
                                            */
                                            throw new UnsupportedOperationException("Method not decompiled: X.C1450750nkM.accept(java.lang.Object):void");
                                        }
                                    });
                                    return;
                                }
                                Disposable disposable3 = c1450730nkK2.A;
                                if (disposable3 == null) {
                                    return;
                                }
                                disposable3.dispose();
                                c1450730nkK2.A = null;
                                return;
                            }
                            return;
                        }
                        C1452010nmO c1452010nmO2 = this.a;
                        c1452010nmO2.LJIIL();
                        c1452010nmO2.j = Observable.timer(100L, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS117S0100000_30(c1452010nmO2, 52), new C694602gf());
                        if (!value.LIZ() || (interfaceC1452000nmN = this.a.b) == null || (disposable = (c1450730nkK = (C1450730nkK) interfaceC1452000nmN).A) == null) {
                            return;
                        }
                        disposable.dispose();
                        c1450730nkK.A = null;
                    }
                };
            }
            Lazy<HostAppMonitorService> lazy = HostAppMonitorService.LIZLLL;
            C1887107Ko.LIZ().LIZ(this.H);
        }
    }

    @Override // X.AbstractC1450760nkN
    public final void LJI() {
        C1457430nv8 c1457430nv8;
        if (!this.f3358t) {
            return;
        }
        LiveGameMsgFloatWindow liveGameMsgFloatWindow = this.D;
        if (liveGameMsgFloatWindow != null && (c1457430nv8 = liveGameMsgFloatWindow.i) != null) {
            c1457430nv8.LJFF();
        }
        if (this.o) {
            Disposable disposable = this.k;
            if (disposable != null) {
                disposable.dispose();
                this.k = null;
            }
            this.k = Observable.timer(5, TimeUnit.SECONDS).repeat(20).filter(new Predicate() { // from class: X.0nmS
                @Override // io.reactivex.functions.Predicate
                public final boolean test(Object obj) {
                    return PermissionUtil.hasOverlayPermission(this.a.c);
                }
            }).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS117S0100000_30(this, 57), RxUtil.LIZIZ);
        }
    }

    @Override // X.AbstractC1450760nkN
    public final void LJFF() {
        C1457430nv8 c1457430nv8;
        LiveDialog liveDialog;
        super.LJFF();
        LJIJ(Command.CMD_TRANSITION_TO_DESTROY);
        LiveMessagePushDialog liveMessagePushDialog = this.n;
        if (liveMessagePushDialog != null) {
            liveMessagePushDialog.dismiss();
        }
        if (!LivePluginProperties.LIVE_GAME_QUIT_CLICKED.LIZ().booleanValue() && (liveDialog = this.e) != null && liveDialog.isShowing()) {
            this.e.dismiss();
        }
        LJIIL();
        LiveGameMsgFloatWindow liveGameMsgFloatWindow = this.D;
        if (liveGameMsgFloatWindow != null && (c1457430nv8 = liveGameMsgFloatWindow.i) != null) {
            c1457430nv8.LJFF();
        }
        GlobalProxyLancet.com_bytedance_sysoptimizer_ReceiverRegisterLancet_unregisterReceiver(this.c, this.G);
        if (this.H != null) {
            Lazy<HostAppMonitorService> lazy = HostAppMonitorService.LIZLLL;
            C1887107Ko.LIZ().LIZIZ(this.H);
        }
        VolumeController volumeController = this.y;
        if (volumeController != null) {
            Disposable disposable = volumeController.LJI;
            if (disposable != null) {
                disposable.dispose();
            }
            volumeController.LJI = null;
            Disposable disposable2 = volumeController.LJII;
            if (disposable2 != null) {
                disposable2.dispose();
            }
            volumeController.LJII = null;
            Disposable disposable3 = volumeController.LJIIIIZZ;
            if (disposable3 != null) {
                disposable3.dispose();
            }
            volumeController.LJIIIIZZ = null;
            this.y = null;
        }
        C1452200nmh c1452200nmh = this.F;
        if (c1452200nmh != null) {
            Disposable disposable4 = c1452200nmh.LJ;
            if (disposable4 != null) {
                disposable4.dispose();
            }
            c1452200nmh.LJ = null;
            this.F = null;
        }
        C1456440ntX c1456440ntX = this.E;
        if (c1456440ntX != null) {
            c1456440ntX.LIZ();
        }
        Disposable disposable5 = this.k;
        if (disposable5 != null) {
            disposable5.dispose();
            this.k = null;
        }
    }

    @Override // X.AbstractC1450760nkN
    public final void LJII() {
        Disposable disposable = this.k;
        if (disposable != null) {
            disposable.dispose();
            this.k = null;
        }
        AccessibilityController accessibilityController = this.x;
        accessibilityController.getClass();
        if (C1452080nmV.LIZ.getValue().booleanValue()) {
            RxBus.LIZJ().LIZ(new LiveAnchorAccessibilityOnEvent(C0HHZ.LIZ(accessibilityController.LIZ)));
        }
        if ((accessibilityController.LJIIIIZZ && C0HHZ.LIZ(accessibilityController.LIZ)) || (C1451190nl4.LIZ.getValue().booleanValue() && accessibilityController.LJIIIZ)) {
            accessibilityController.LJIIIIZZ = false;
            CoreLinkTrace.LJIIIIZZ(LiveMode.SCREEN_RECORD, "game_broadcast_core_trace_on_mic_audio_relaunch");
            AccessibilityController.LIZ("mic_audio_relaunch");
            RoomCenterDialog roomCenterDialog = accessibilityController.LJ;
            if (roomCenterDialog != null) {
                roomCenterDialog.dismiss();
            }
            accessibilityController.LIZJ.al1(5);
            HashMap map = new HashMap();
            map.put("anchor_id", accessibilityController.LIZLLL.getOwnerUserIdString());
            map.put("room_id", accessibilityController.LIZLLL.getIdStr());
            C2359291HGy.LIZLLL().sendLog("livesdk_microphone_accessibility_authorize", map, new Object[0]);
        }
        if (LivePluginProperties.LIVE_GAME_QUIT_CLICKED.LIZ().booleanValue()) {
            return;
        }
        if ((Build.VERSION.SDK_INT >= 30 && !this.f3358t) || this.h) {
            return;
        }
        boolean zHasOverlayPermission = PermissionUtil.hasOverlayPermission(this.c);
        if (this.o) {
            this.o = false;
            LiveMessagePushDialog liveMessagePushDialog = this.n;
            if (liveMessagePushDialog != null) {
                liveMessagePushDialog.dismiss();
                this.n = null;
            }
            LJIIZILJ(zHasOverlayPermission);
            if (!zHasOverlayPermission) {
                LJIIJ();
            }
            LJIILL();
        }
        if (zHasOverlayPermission) {
            LiveMessagePushDialog liveMessagePushDialog2 = this.n;
            if (liveMessagePushDialog2 != null) {
                liveMessagePushDialog2.refreshCheckStatus();
            }
            LJIILJJIL();
            return;
        }
        LiveDialog liveDialog = this.e;
        if (liveDialog == null || liveDialog.isShowing() || this.f3357m) {
            return;
        }
        this.v.Yk1(3, (Fragment) this.b, new AObjectS167S0100000_30(this, 4));
    }

    @Override // X.AbstractC1450760nkN
    public final void LJIIIIZZ() {
        LJIILIIL();
        AccessibilityController accessibilityController = this.x;
        accessibilityController.LJI = false;
        accessibilityController.LJIIIIZZ = false;
        if (!C1452080nmV.LIZ.getValue().booleanValue() && C1451200nl5.LIZ.getValue().booleanValue() && SPHelper.getSp().getBoolean("audio_record_focus_lost", false) && !C0HHZ.LIZ(accessibilityController.LIZ)) {
            accessibilityController.LIZIZ();
        }
        HeadsetController headsetController = this.w;
        headsetController.getClass();
        C1452170nme listener = headsetController.LJIIJ;
        Intrinsics.checkNotNullParameter(listener, "listener");
        C438610H1s.LJII.remove(listener);
        C438610H1s.LIZIZ(headsetController.LJIIJ);
        LJIILL();
        C1148870ftS c1148870ftS = this.z;
        c1148870ftS.getClass();
        if (!Intrinsics.areEqual(LivePluginProperties.LIVE_SCREENSHOT_NOT_SHOW_SECURITY_DIALOG.LIZ(), Boolean.TRUE) && !c1148870ftS.LIZIZ.getIntent().getBooleanExtra("hotsoon.intent.extra.ROOM_CONTINUE", false)) {
            View viewInflate = LayoutInflater.from(c1148870ftS.LIZIZ).inflate(R.layout.__res_0x7f0d3aac, (ViewGroup) null);
            LiveDialog.Builder builder = new LiveDialog.Builder(c1148870ftS.LIZIZ, 4);
            C297850BfA c297850BfA = builder.LIZ;
            c297850BfA.LJIIJ = false;
            c297850BfA.LJFF = viewInflate;
            builder.LIZIZ(0, R.string.__res_0x7f11aecd, new ACListenerS531S0100000_2(c1148870ftS, 43));
            builder.LIZIZ(1, R.string.__res_0x7f11921e, new ACListenerS531S0100000_2(c1148870ftS, 44));
            builder.LIZ.LJIIIIZZ = new ADListenerS714S0100000_30(c1148870ftS, 25);
            c1148870ftS.LIZLLL.Yk1(4, c1148870ftS.LIZJ, new AObjectS64S0200000_2(c1148870ftS, builder.LIZ(), 9));
        }
    }

    public final void LJIIJ() {
        LiveBubbleView.Builder builder = new LiveBubbleView.Builder(this.c);
        builder.LJI = true;
        builder.LJIIJJI = R.string.__res_0x7f11a636;
        builder.LJIIL = 300.0f;
        builder.LIZ((int) UIUtils.dip2Px(this.c, 300.0f));
        builder.LJIIIZ = ((int) UIUtils.dip2Px(this.c, 40.0f)) + ((int) UIUtils.dip2Px(builder.LIZ, 14.0f));
        builder.LJFF = PageSessionHandleDelay.DEFAULT;
        builder.LIZJ = false;
        builder.LJIJI = true;
        builder.LJ = (int) (-UIUtils.dip2Px(this.c, 5.0f));
        LiveBubbleView liveBubbleView = new LiveBubbleView(builder);
        liveBubbleView.LJII();
        for (Map.Entry entry : ((HashMap) C1673506aA.LJFF().LIZJ).entrySet()) {
            if (TextUtils.equals(((ExtendedToolbarButton) entry.getKey()).LJFF(), ToolbarButton.MORE.name())) {
                liveBubbleView.LJIIJ((View) entry.getValue(), 48, liveBubbleView.LJI() - UIUtils.dip2Px(this.c, 20.0f), ((View) entry.getValue()).getMeasuredWidth() - liveBubbleView.LJI());
                return;
            }
        }
    }

    public final void LJIILL() {
        String str;
        int i;
        int i2;
        if (this.a == null) {
            return;
        }
        HashMap map = new HashMap();
        map.put("anchor_id", this.a.getOwnerUserIdString());
        map.put("room_id", this.a.getIdStr());
        if (this.a.isMediaRoom()) {
            str = "media";
        } else {
            str = LiveAudienceAvatarConfig.DEFAULT;
        }
        map.put("room_layout", str);
        boolean zHasOverlayPermission = PermissionUtil.hasOverlayPermission(C1621630sBy.LJI());
        int i3 = 1;
        if (zHasOverlayPermission && LivePluginProperties.LIVE_GAME_COMMENT_MSG_PUSH.LIZ().booleanValue()) {
            i = 1;
        } else {
            i = 0;
        }
        map.put("is_comment_push", String.valueOf(i));
        if (zHasOverlayPermission && LivePluginProperties.LIVE_GAME_GIFT_MSG_PUSH.LIZ().booleanValue()) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        map.put("is_gift_push", String.valueOf(i2));
        if (!zHasOverlayPermission || !LivePluginProperties.LIVE_GAME_ENTER_MSG_PUSH.LIZ().booleanValue()) {
            i3 = 0;
        }
        map.put("is_live_play_push", String.valueOf(i3));
        C2359291HGy.LIZLLL().sendLog("livesdk_message_notice_setting", map, new Object[0]);
        String currentUserIdStr = ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUserIdStr();
        JSONObject jSONObject = new JSONObject();
        BaseMonitor.LJIILJJIL(jSONObject, "uid", currentUserIdStr);
        int i4 = !zHasOverlayPermission ? 1 : 0;
        C936910aNa.LJIIIIZZ("ttlive_anchor_screenshot_float_permission_all", i4, jSONObject);
        String currentUserIdStr2 = ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUserIdStr();
        JSONObject jSONObject2 = new JSONObject();
        BaseMonitor.LJIILJJIL(jSONObject2, "uid", currentUserIdStr2);
        LiveTracingMonitor.LJIIIIZZ("ttlive_anchor_gamelive_float_permission_all", C1451120nkx.LIZ, i4, 0L, jSONObject2);
        FloatWindowTrace.LJII(zHasOverlayPermission ? 1 : 0, "game_float_window_float_permission", "");
    }

    public final void LJIILJJIL() {
        String idStr;
        String idStr2;
        FragmentActivity fragmentActivity = this.c;
        if (fragmentActivity == null || fragmentActivity.isDestroyed() || this.l) {
            return;
        }
        this.l = true;
        C1448770nhA.LJIIIIZZ = SystemClock.uptimeMillis();
        C1448580ngr.LJIIIZ = SystemClock.uptimeMillis();
        C1452540nnF c1452540nnF = this.p;
        if (c1452540nnF != null) {
            Iterator<Map.Entry<String, InterfaceC1452640nnP>> it = c1452540nnF.LJI.entrySet().iterator();
            while (it.hasNext()) {
                LiveFloatWindow liveFloatWindowLJIIJ = it.next().getValue().LJIIJ();
                if (liveFloatWindowLJIIJ != null) {
                    liveFloatWindowLJIIJ.dismiss();
                }
            }
            c1452540nnF.LJI.clear();
        }
        if (FloatWindowSetting.LJ().LIZJ()) {
            this.E = new C1456440ntX(this.c, this.A, this.B);
            return;
        }
        C1452540nnF c1452540nnF2 = new C1452540nnF();
        this.p = c1452540nnF2;
        c1452540nnF2.LJIIIIZZ("control_view", new C1452290nmq(this.c, this.A, this.a, c1452540nnF2));
        LiveGameMsgFloatWindow liveGameMsgFloatWindow = new LiveGameMsgFloatWindow(this.c, this.A, this.p, this.w, this.y, this.C);
        this.D = liveGameMsgFloatWindow;
        this.p.LJIIIIZZ("msg_view", liveGameMsgFloatWindow);
        C1452540nnF c1452540nnF3 = this.p;
        c1452540nnF3.LJIIIIZZ("tray_view", new C1452410nn2(this.c, c1452540nnF3));
        C1452540nnF c1452540nnF4 = this.p;
        c1452540nnF4.LJIIIIZZ("link_mic_view", new C1458040nw7(this.c, c1452540nnF4, this.B));
        C1452250nmm c1452250nmm = new C1452250nmm();
        this.q = c1452250nmm;
        this.p.LIZ(c1452250nmm);
        LJIJ(Command.CMD_TRANSITION_TO_INIT);
        LJIJ(Command.CMD_TRANSITION_TO_HIDDEN);
        HeadsetController headsetController = this.w;
        C1457430nv8 c1457430nv8 = this.D.i;
        headsetController.LJ = c1457430nv8;
        this.x.LJFF = c1457430nv8;
        this.y.LJ = c1457430nv8;
        this.F.LIZLLL = c1457430nv8;
        Room room = this.a;
        if (room != null && (idStr2 = room.getIdStr()) != null) {
            JSONObject jSONObject = new JSONObject();
            BaseMonitor.LJIILJJIL(jSONObject, "room_id", idStr2);
            BaseMonitor.LJIILIIL(jSONObject, "continue_room", C1448770nhA.LJIILJJIL);
            BaseMonitor.LJIILIIL(jSONObject, "broadcast_times", C1448770nhA.LJIILL);
            C936910aNa.LJIIJ("ttlive_anchor_screenshot_track", 1001, SystemClock.uptimeMillis() - C1448770nhA.LJIIIIZZ, jSONObject);
        }
        Room room2 = this.a;
        if (room2 != null && (idStr = room2.getIdStr()) != null) {
            JSONObject jSONObject2 = new JSONObject();
            BaseMonitor.LJIILJJIL(jSONObject2, "room_id", idStr);
            BaseMonitor.LJIILIIL(jSONObject2, "continue_room", C1448580ngr.LJIILL);
            BaseMonitor.LJIILIIL(jSONObject2, "broadcast_times", C1448580ngr.LJIILLIIL);
            LiveTracingMonitor.LJIIIIZZ("ttlive_anchor_gamelive_track", C1448580ngr.LIZ, 1001, SystemClock.uptimeMillis() - C1448580ngr.LJIIIZ, jSONObject2);
        }
    }

    public final void LJIJ(Command command) {
        C1452540nnF c1452540nnF = this.p;
        if (c1452540nnF != null) {
            c1452540nnF.LJIIJ(command);
        }
    }

    public static void LJIIZILJ(boolean z) {
        if (!z) {
            return;
        }
        PluginProperty<Boolean> pluginProperty = LivePluginProperties.LIVE_GAME_COMMENT_MSG_PUSH;
        Boolean bool = Boolean.TRUE;
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, bool);
        PluginProperty<Boolean> pluginProperty2 = LivePluginProperties.LIVE_GAME_GIFT_MSG_PUSH;
        pluginProperty2.getClass();
        C289910BHu.LJ(pluginProperty2, bool);
        PluginProperty<Boolean> pluginProperty3 = LivePluginProperties.LIVE_GAME_ENTER_MSG_PUSH;
        pluginProperty3.getClass();
        C289910BHu.LJ(pluginProperty3, bool);
    }

    @Override // X.AbstractC1450760nkN
    public void onEvent(LiveEvent liveEvent) {
        if (liveEvent.getAction() == 27) {
            if (this.g == null) {
                this.g = new AutoReplySettingDialog(this.c);
            }
            if (!this.g.isShowing()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(this.g);
            }
        }
    }

    public final void LJIILLIIL(boolean z) {
        int i;
        Command command = Command.CMD_ORIENTATION_CHANGED;
        command.setParam(new C1452100nmX(z, this.r));
        LJIJ(command);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onOrientationChanged isLandscape:");
        sb.append(z);
        sb.append(",safeInsetTop:");
        sb.append(this.r);
        FloatWindowDebugLog.LIZIZ("GameUIStrategy", StringBuilderCache.release(sb));
        int i2 = this.s;
        int i3 = this.r;
        C1458830nxO.LJIIL = i2;
        C1458830nxO.LJI = i3;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("setRotation rotation:");
        sb2.append(i2);
        sb2.append(" safeInset:");
        sb2.append(C1458830nxO.LJI);
        sb2.append(' ');
        FloatWindowTrace.LJII(0, "game_float_window_window_safe_border", StringBuilderCache.release(sb2));
        if (z) {
            i = 3;
        } else {
            i = 4;
        }
        MainThreadPostUtils.LJ(new RunnableC1452030nmQ(i));
    }

    public final void LJIJI(BroadcastPauseEvent broadcastPauseEvent) {
        View view;
        InterfaceC1452640nnP interfaceC1452640nnP;
        C1452540nnF c1452540nnF = this.p;
        if (c1452540nnF != null && c1452540nnF.LJI.containsKey("control_view") && this.p.LJI.get("control_view") != null && (interfaceC1452640nnP = this.p.LJI.get("control_view")) != null && interfaceC1452640nnP.LJIIJ() != null && interfaceC1452640nnP.LJIIJ().getView() != null) {
            view = interfaceC1452640nnP.LJIIJ().getView();
        } else {
            view = null;
        }
        if (view instanceof C1451960nmJ) {
            C1451960nmJ c1451960nmJ = (C1451960nmJ) view;
            c1451960nmJ.getClass();
            if (broadcastPauseEvent != null) {
                if (broadcastPauseEvent.LIZ == 2 && !TextUtils.isEmpty(broadcastPauseEvent.LIZIZ)) {
                    c1451960nmJ.d.setVisibility(0);
                    c1451960nmJ.d.setText(broadcastPauseEvent.LIZIZ);
                    c1451960nmJ.e = Long.valueOf(broadcastPauseEvent.LIZJ);
                    C08U8 c08u8 = c1451960nmJ.k;
                    if (c08u8 != null) {
                        c08u8.LLLLLIL(new C08UB(4, false));
                        return;
                    }
                    return;
                }
                if (broadcastPauseEvent.LIZ != 3) {
                    return;
                }
                c1451960nmJ.d.setVisibility(8);
                C08U8 c08u82 = c1451960nmJ.k;
                if (c08u82 == null) {
                    return;
                }
                c08u82.LLLLLIL(new C08UB(4, true));
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.0ZgD] */
    public C1452010nmO(Room room, InterfaceC1452000nmN interfaceC1452000nmN) {
        super(room, interfaceC1452000nmN);
        this.f = true;
        this.f3357m = true;
        TransmitHandler transmitHandler = new TransmitHandler();
        QmiHandler.setName2(transmitHandler, "GameUiStrategy_<init>_mHandler");
        this.u = transmitHandler;
        this.G = new BroadcastReceiver() { // from class: X.0ZgD
            public AsyncContext _async_context;

            @Override // android.content.BroadcastReceiver
            public final void onReceive(Context context, Intent intent) {
                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                try {
                    LIZ(context, intent);
                } finally {
                    CallbackContextCarrier.restore(zReplay);
                }
            }

            public final void LIZ(Context context, Intent intent) {
                int rotation;
                boolean z;
                AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
                LocationManagerLancet.dealWithLocationEnableChanged(intent);
                if (!AppMonitor.INSTANCE.isAppBackground() && intent != null && !JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
                    PlayerJatoHelper.onReceiverReceive();
                }
                if (TextUtils.equals(intent.getAction(), "android.intent.action.CONFIGURATION_CHANGED")) {
                    int screenWidth = UIUtils.getScreenWidth(context);
                    int screenHeight = UIUtils.getScreenHeight(context);
                    WindowManager windowManager = (WindowManager) context.getApplicationContext().getSystemService("window");
                    Point point = new Point();
                    try {
                        windowManager.getDefaultDisplay().getSize(point);
                        screenWidth = point.x;
                        screenHeight = point.y;
                        rotation = windowManager.getDefaultDisplay().getRotation();
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.l.bro.bg.gam.GameUiStrategy$1", "com_bytedance_android_live_broadcast_bgbroadcast_game_GameUiStrategy$1__onReceive$___twin___", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        rotation = 0;
                    }
                    boolean z2 = true;
                    if (screenWidth > screenHeight) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (rotation != 1 && rotation != 3) {
                        z2 = false;
                    }
                    this.LIZ.s = rotation;
                    FloatWindowDebugLog.LIZIZ("BroadcastReceiver", "isLandscape:" + z + ",isCounterClockwise:" + rotation);
                    if (z && z2 && Build.VERSION.SDK_INT >= 28) {
                        final C1452010nmO c1452010nmO = this.LIZ;
                        final View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(((Fragment) c1452010nmO.b).getActivity().getWindow());
                        TimonTransmit.android_view_View_post(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, new Runnable() { // from class: X.0oZ0
                            @Override // java.lang.Runnable
                            public final void run() {
                                int safeInsetTop;
                                int safeInsetBottom;
                                C1452010nmO c1452010nmO2 = c1452010nmO;
                                View view = viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
                                c1452010nmO2.getClass();
                                if (view.getRootWindowInsets() != null) {
                                    DisplayCutout displayCutout = view.getRootWindowInsets().getDisplayCutout();
                                    if (displayCutout == null) {
                                        safeInsetTop = 0;
                                    } else {
                                        safeInsetTop = displayCutout.getSafeInsetTop();
                                    }
                                    c1452010nmO2.r = safeInsetTop;
                                    if (displayCutout == null) {
                                        safeInsetBottom = 0;
                                    } else {
                                        safeInsetBottom = displayCutout.getSafeInsetBottom();
                                    }
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("new version safeInsetTop:");
                                    sb.append(c1452010nmO2.r);
                                    sb.append(",safeInsetBottom:");
                                    sb.append(safeInsetBottom);
                                    FloatWindowDebugLog.LIZIZ("onCutoutHandled", StringBuilderCache.release(sb));
                                }
                                Rect rect = new Rect();
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_IpcLancet_getWindowVisibleDisplayFrame(view, rect);
                                if (rect.top == 0) {
                                    c1452010nmO2.r = 0;
                                }
                                c1452010nmO2.LJIILLIIL(true);
                            }
                        });
                    } else {
                        C1452010nmO c1452010nmO2 = this.LIZ;
                        c1452010nmO2.r = 0;
                        c1452010nmO2.LJIILLIIL(false);
                    }
                }
            }
        };
        this.A = interfaceC1452000nmN;
        boolean booleanExtra = this.c.getIntent().getBooleanExtra("hotsoon.intent.extra.IS_LANDSCAPE", true);
        this.f = booleanExtra;
        PluginProperty<Boolean> pluginProperty = LivePluginProperties.LJJIJIL;
        Boolean boolValueOf = Boolean.valueOf(booleanExtra);
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, boolValueOf);
        Fragment fragment = (Fragment) interfaceC1452000nmN;
        C1451610nlk c1451610nlk = (C1451610nlk) ViewModelProviders.of(fragment).get(C1451610nlk.class);
        this.v = c1451610nlk;
        HeadsetController headsetController = new HeadsetController(this.c, fragment, c1451610nlk, room);
        this.w = headsetController;
        AudioPlayBackCaptureManager audioBackSilenceDetector = AudioPlayBackCaptureManager.LIZ;
        Intrinsics.checkNotNullParameter(audioBackSilenceDetector, "audioBackSilenceDetector");
        headsetController.LJIIIIZZ = audioBackSilenceDetector;
        this.z = new C1148870ftS(room, this.c, fragment, c1451610nlk);
        this.x = new AccessibilityController(this.c, fragment, c1451610nlk, room);
        this.y = new VolumeController(this.c, fragment, c1451610nlk);
        this.F = new C1452200nmh(this.c, interfaceC1452000nmN, c1451610nlk, room);
        if (C1452080nmV.LIZ.getValue().booleanValue()) {
            this.y.LIZ();
        }
        if (interfaceC1452000nmN instanceof Fragment) {
            this.B = DataCenter.create(ViewModelProviders.of(fragment), fragment);
        }
    }
}
