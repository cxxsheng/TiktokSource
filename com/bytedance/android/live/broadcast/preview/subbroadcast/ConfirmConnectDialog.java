package com.bytedance.android.live.broadcast.preview.subbroadcast;

import X.AbstractC1430105c0;
import X.C04YG;
import X.C0XNL;
import X.C1408520meF;
import X.C1444870nas;
import X.C1446110ncs;
import X.C1448440ngd;
import X.C1448450nge;
import X.C1539540q3Z;
import X.C1713006gX;
import X.C2359291HGy;
import X.C289910BHu;
import X.C291130BMm;
import X.C297850BfA;
import X.C301660BlJ;
import X.InterfaceC1162204Zt;
import X.InterfaceC1429805bx;
import X.InterfaceC1445080nbD;
import X.InterfaceC1447630nfK;
import X.InterfaceC312150C5i;
import Y.ACListenerS242S0200000_6;
import Y.ACListenerS40S0100000_2;
import Y.AConsumerS94S0100000_6;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LifecycleRegistry;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.api.LiveSubBroadcastApi;
import com.bytedance.android.live.broadcast.api.model.multicamera.RTCInfo;
import com.bytedance.android.live.broadcast.api.monitor.game.CoreLinkTrace;
import com.bytedance.android.live.broadcast.preview.PreviewWidgetContext;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.room.IExternalFunctionInjector;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IHostApp;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.config.setting.NewShellFragmentConfig;
import com.bytedance.android.livesdk.config.setting.NewStartLiveFragmentConfig;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdk.utils.LiveWindowController;
import com.bytedance.android.livesdk.widget.CommonBottomDialog;
import com.bytedance.android.livesdk.widget.LiveDialog;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.StreamUrl;
import com.bytedance.android.livesdkapi.room.controller.IStartLivePreviewControllerExtend;
import com.bytedance.android.livesdkapi.util.InfraKotlinExtsKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.network.ext.RxExtKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS837S0100000_6;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class ConfirmConnectDialog extends CommonBottomDialog implements InterfaceC1429805bx {
    public final Function1<Boolean, Unit> callBack;
    public boolean canShowPermissionToast;
    public final PreviewWidgetContext dataContext;
    public final C1448440ngd deviceInfo;
    public Lifecycle dialogLifecycle;
    public LifecycleRegistry lifecycleRegistry;
    public final Lazy loadingDialog$delegate;
    public final InterfaceC1445080nbD scene;

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog
    public int getLayoutId() {
        return R.layout.__res_0x7f0d384e;
    }

    public final Function1<Boolean, Unit> getCallBack() {
        return this.callBack;
    }

    public final PreviewWidgetContext getDataContext() {
        return this.dataContext;
    }

    public final C1448440ngd getDeviceInfo() {
        return this.deviceInfo;
    }

    @Override // X.InterfaceC1429805bx
    public Lifecycle getLifecycleCompat() {
        return this.dialogLifecycle;
    }

    public final InterfaceC1445080nbD getScene() {
        return this.scene;
    }

    @Override // androidx.lifecycle.LifecycleOwner
    public Lifecycle getLifecycle() {
        return getLifecycleCompat();
    }

    private final void mobDialogPageShow() {
        C2359291HGy.LIZLLL().sendLog("connect_invite_page_show");
    }

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog, com.bytedance.android.livesdk.widget.LiveBottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        this.lifecycleRegistry.handleLifecycleEvent(Lifecycle.Event.ON_DESTROY);
    }

    public final Dialog getLoadingDialog() {
        return (Dialog) this.loadingDialog$delegate.getValue();
    }

    public final void initView() {
        TextView textView = (TextView) findViewById(R.id.qef);
        if (textView != null) {
            textView.setText(this.deviceInfo.LIZ());
        }
        View viewFindViewById = findViewById(R.id.cancel_btn);
        if (viewFindViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, new ACListenerS40S0100000_2(this, 235));
        }
        View viewFindViewById2 = findViewById(R.id.c_b);
        if (viewFindViewById2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById2, new View.OnClickListener() { // from class: com.bytedance.android.live.broadcast.preview.subbroadcast.ConfirmConnectDialog.initView.2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, AnonymousClass2.class.getName());
                        LIZ(this, view);
                    }
                }

                public static void LIZ(AnonymousClass2 anonymousClass2, View view) {
                    ConfirmConnectDialog confirmConnectDialog;
                    LiveDialog permissionDialog;
                    String simpleName;
                    anonymousClass2.getClass();
                    InterfaceC312150C5i interfaceC312150C5i = (InterfaceC312150C5i) ServiceManager.getService(InterfaceC312150C5i.class);
                    if (interfaceC312150C5i != null && interfaceC312150C5i.isConnected()) {
                        ToastUtil.centerToast("相机连接过程中暂不支持设置");
                    } else {
                        TokenCert tokenCert = C301660BlJ.LIZ;
                        Context context = ConfirmConnectDialog.this.getContext();
                        LiveMode liveMode = LiveMode.VIDEO;
                        if (!C301660BlJ.LIZJ(liveMode, context)) {
                            Activity activityCastActivity = LiveWindowController.castActivity(ConfirmConnectDialog.this.getContext());
                            if (activityCastActivity != null && (permissionDialog = (confirmConnectDialog = ConfirmConnectDialog.this).getPermissionDialog(activityCastActivity)) != null) {
                                C301660BlJ.LJFF(permissionDialog, confirmConnectDialog.getContext(), liveMode);
                            }
                        } else {
                            Dialog loadingDialog = ConfirmConnectDialog.this.getLoadingDialog();
                            if (loadingDialog != null) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(loadingDialog);
                            }
                            C1713006gX.LIZLLL().getClass();
                            Disposable disposableSubscribe = ((LiveSubBroadcastApi) LiveClient.get().getService(LiveSubBroadcastApi.class)).confirmConnect().timeout(10L, TimeUnit.SECONDS, Observable.error(new RuntimeException("load time out"))).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(ConfirmConnectDialog.this, 31), 11), new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(ConfirmConnectDialog.this, 32), 11));
                            Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
                            RxExtKt.lifecycle(disposableSubscribe, ConfirmConnectDialog.this);
                            ConfirmConnectDialog.this.mobDialogClick("confirm");
                        }
                    }
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(anonymousClass2.toString());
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
                        CatcherTrace.reportThrowable(e, "c.b.a.l.bro.pre2.subbroadcast.ConfirmConnectDialog$initView$2", "com_bytedance_android_live_broadcast_preview_subbroadcast_ConfirmConnectDialog$initView$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
    }

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog, com.bytedance.android.livesdk.widget.LiveBottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.lifecycleRegistry.handleLifecycleEvent(Lifecycle.Event.ON_CREATE);
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C291130BMm.LIZ(this, context, this.lifecycleRegistry, getLifecycle());
        setCanceledOnTouchOutside(true);
        initView();
        mobDialogPageShow();
    }

    public final LiveDialog getPermissionDialog(Context context) {
        if (context == null) {
            return null;
        }
        LiveDialog.Builder builder = new LiveDialog.Builder(context, 10);
        builder.LJI(R.string.__res_0x7f11ab71);
        builder.LJFF(R.string.__res_0x7f11ab70);
        C297850BfA c297850BfA = builder.LIZ;
        c297850BfA.LJIIJ = false;
        c297850BfA.LJIIJJI = false;
        builder.LIZIZ(0, R.string.__res_0x7f11ab79, new ACListenerS242S0200000_6(this, context, 1));
        builder.LIZLLL(0, true);
        builder.LIZIZ(1, R.string.__res_0x7f11ab78, new ACListenerS242S0200000_6(this, context, 2));
        LiveDialog liveDialogLIZ = builder.LIZ();
        Intrinsics.checkNotNull(liveDialogLIZ, "null cannot be cast to non-null type com.bytedance.android.livesdk.widget.LiveDialog");
        return liveDialogLIZ;
    }

    public final void mobDialogClick(String str) {
        InterfaceC1162204Zt<Room> room;
        Room value;
        Pair[] pairArr = new Pair[3];
        Long lValueOf = null;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (room = roomContextLIZLLL.getRoom()) != null && (value = room.getValue()) != null) {
            lValueOf = Long.valueOf(value.getRoomId());
        }
        pairArr[0] = TuplesKt.to("room_id", String.valueOf(lValueOf));
        pairArr[1] = TuplesKt.to("click_name", str);
        pairArr[2] = TuplesKt.to("connect_type", "passive");
        C2359291HGy.LIZLLL().sendLog("connect_invite_page_click", MapsKt__MapsKt.mapOf(pairArr), new Object[0]);
    }

    public final void startSubBroadcast(C1448450nge c1448450nge) {
        C1444870nas c1444870nas;
        IExternalFunctionInjector iExternalFunctionInjector;
        IStartLivePreviewControllerExtend iStartLivePreviewControllerExtend;
        Intent intent = new Intent(getContext(), (Class<?>) ((IHostApp) ServiceManager.LJIIJ(IHostApp.class)).getHostActivity(37));
        PluginProperty<String> pluginProperty = LivePluginProperties.LIVE_START_LIVE_MODE_NAME;
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, "VIDEO");
        intent.putExtra("extra_start_live_mode_intent", "VIDEO");
        intent.putExtra("extra_start_live_stream_width", C1539540q3Z.LJI());
        if (c1448450nge != null) {
            intent.putExtra("extra_rtc_view_id", c1448450nge.LIZLLL());
            intent.putExtra("extra_rtc_room_id", c1448450nge.LIZ());
            RTCInfo rTCInfoLIZIZ = c1448450nge.LIZIZ();
            if (rTCInfoLIZIZ != null) {
                intent.putExtra("extra_rtc_user_info", rTCInfoLIZIZ.getUserId());
                intent.putExtra("extra_rtc_extra_info", rTCInfoLIZIZ.getRtcExtraInfo());
            }
            StreamUrl streamUrlLIZJ = c1448450nge.LIZJ();
            if (streamUrlLIZJ != null) {
                intent.putExtra("extra_live_core_extra_info", streamUrlLIZJ.getPushSdkParams());
                intent.putExtra("extra_start_live_sdk_params", streamUrlLIZJ.getPushSdkParams());
            }
        }
        Long lValueOf = null;
        if (C1408520meF.LIZ.getValue().booleanValue() && (iExternalFunctionInjector = (IExternalFunctionInjector) ServiceManager.getService(IExternalFunctionInjector.class)) != null) {
            InterfaceC1447630nfK startLivePreviewController = iExternalFunctionInjector.getStartLivePreviewController();
            if ((startLivePreviewController instanceof IStartLivePreviewControllerExtend) && (iStartLivePreviewControllerExtend = (IStartLivePreviewControllerExtend) startLivePreviewController) != null) {
                iStartLivePreviewControllerExtend.onRecycler();
            }
        }
        RxBus.LIZJ().LIZ(new C1446110ncs());
        CoreLinkTrace.LJIIIIZZ(this.dataContext.gl1().getValue(), "game_broadcast_core_trace_start_sub_live_activity");
        Lazy lazy = NewStartLiveFragmentConfig.LIZ;
        if (NewStartLiveFragmentConfig.LIZ(null) || NewShellFragmentConfig.LIZ()) {
            this.dataContext.ql1().setValue(Boolean.TRUE);
            InterfaceC1445080nbD interfaceC1445080nbD = this.scene;
            if (interfaceC1445080nbD != null && (c1444870nas = (C1444870nas) interfaceC1445080nbD.LIZJ()) != null) {
                lValueOf = Long.valueOf(c1444870nas.LIZJ);
            }
            intent.putExtra("extra_live_start_session_code", lValueOf);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(getContext(), intent);
        this.callBack.invoke(Boolean.TRUE);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ConfirmConnectDialog(Context context, PreviewWidgetContext dataContext, C1448440ngd deviceInfo, InterfaceC1445080nbD interfaceC1445080nbD, Function1<? super Boolean, Unit> callBack) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dataContext, "dataContext");
        Intrinsics.checkNotNullParameter(deviceInfo, "deviceInfo");
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        this.dataContext = dataContext;
        this.deviceInfo = deviceInfo;
        this.scene = interfaceC1445080nbD;
        this.callBack = callBack;
        this.lifecycleRegistry = new LifecycleRegistry(this);
        this.loadingDialog$delegate = InfraKotlinExtsKt.mainThreadLazy(new ALambdaS837S0100000_6(context, 51));
        this.dialogLifecycle = new AbstractC1430105c0() { // from class: X.05bz
            @Override // X.AbstractC1430105c0
            public final Lifecycle.State LIZLLL() {
                return this.a.lifecycleRegistry.getCurrentState();
            }

            @Override // androidx.lifecycle.Lifecycle
            public final void addObserver(LifecycleObserver observer) {
                Intrinsics.checkNotNullParameter(observer, "observer");
                this.a.lifecycleRegistry.addObserver(observer);
            }

            @Override // androidx.lifecycle.Lifecycle
            public final void removeObserver(LifecycleObserver observer) {
                Intrinsics.checkNotNullParameter(observer, "observer");
                this.a.lifecycleRegistry.removeObserver(observer);
            }
        };
    }
}
