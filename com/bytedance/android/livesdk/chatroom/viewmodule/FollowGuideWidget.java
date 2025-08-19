package com.bytedance.android.livesdk.chatroom.viewmodule;

import X.AbstractC1816306xC;
import X.C068O;
import X.C07F3;
import X.C0C7G;
import X.C0XNL;
import X.C1254790ieI;
import X.C1485210odw;
import X.C1486070ofK;
import X.C1531805sP;
import X.C1534205sn;
import X.C1572805z1;
import X.C1621630sBy;
import X.C1633706Lc;
import X.C1709406fx;
import X.C1709906g2;
import X.C1752906my;
import X.C18452074l;
import X.C18490075x;
import X.C1865307Ce;
import X.C1929207aJ;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.C2359291HGy;
import X.C2536209q1;
import X.C274780Aj3;
import X.InterfaceC1162304Zu;
import X.InterfaceC1485280oe3;
import X.InterfaceC1542805uB;
import X.ViewOnAttachStateChangeListenerC1685306c4;
import Y.ACListenerS41S0100000_3;
import Y.AConsumerS174S0000000_3;
import Y.AConsumerS91S0100000_3;
import Y.ADListenerS697S0100000_3;
import Y.ARunnableS342S0100000_3;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.user.IUser;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.broadcast.api.IMiddlewareBroadcastService;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.setting.CoreSettingUtil;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.link.ILinkServiceExternal;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.VSDataContext;
import com.bytedance.android.livesdk.chatroom.bl.PlatformMessageHelper;
import com.bytedance.android.livesdk.chatroom.utils.LiveImageUtils;
import com.bytedance.android.livesdk.common.BaseLiveDialog;
import com.bytedance.android.livesdk.log.Mob;
import com.bytedance.android.livesdk.log.model.LiveAdLog;
import com.bytedance.android.livesdk.log.model.LiveEndPageLog;
import com.bytedance.android.livesdk.log.model.LiveShareLog;
import com.bytedance.android.livesdk.log.model.RecommendSourceLog;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.user.FollowParams;
import com.bytedance.android.livesdk.user.LiveEmptyObserver;
import com.bytedance.android.livesdk.user.LiveFollowExtraInfoHelper;
import com.bytedance.android.livesdk.user.LiveFollowScene;
import com.bytedance.android.livesdk.user.MiddlewareLoginParams;
import com.bytedance.android.livesdk.user.UserCenter;
import com.bytedance.android.livesdk.utils.DouPlusUtil;
import com.bytedance.android.livesdk.utils.LiveAdTrackUtil;
import com.bytedance.android.livesdkapi.business.ILiveDouPlusService;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.lancet.common.DialogLancet;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManager;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManagerOp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.DialogTraceMonitorExp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.GlobalDialogMonitorOpt;
import com.ss.android.ugc.aweme.homepage.experiment.HomeGrayConfigMigrateExp;
import com.ss.android.ugc.aweme.juggle.log.ModalEventMonitor;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.teen.api.constant.DialogType;
import com.ss.android.ugc.aweme.teen.host.utils.TeenDialogMonitor;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import io.reactivex.Observable;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes34.dex */
public final class FollowGuideWidget extends C068O implements View.OnClickListener, InterfaceC1542805uB {
    public boolean b;
    public Room c;
    public IUser d;
    public String e;
    public FollowGuideDialog f;
    public View g;
    public TextView h;
    public TextView i;
    public TextView j;
    public TextView k;
    public HSImageView l;

    /* renamed from: m, reason: collision with root package name */
    public String f6377m;
    public final Boolean n = Boolean.FALSE;
    public final ViewOnAttachStateChangeListenerC1685306c4 o = new View.OnAttachStateChangeListener() { // from class: X.06c4
        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewAttachedToWindow(View view) {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewDetachedFromWindow(View view) {
            PlatformMessageHelper.INSTANCE.onMessageFinish();
        }
    };

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.android.logsdk.collect.data.ITrackData
    public final String getSpm() {
        return "a100.a100.a267";
    }

    @Override // X.C068O, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.InterfaceC1445020nb7
    public final /* synthetic */ void qh1() {
    }

    public static final class FollowGuideDialog extends BaseLiveDialog {
        public View contentView;
        public boolean isAttached;

        @Override // android.app.Dialog, android.view.Window.Callback
        public void onAttachedToWindow() {
            super.onAttachedToWindow();
            this.isAttached = true;
        }

        @Override // android.app.Dialog, android.view.Window.Callback
        public void onDetachedFromWindow() {
            super.onDetachedFromWindow();
            this.isAttached = false;
        }

        @Override // com.bytedance.android.livesdk.common.BaseLiveDialog, android.app.Dialog, android.content.DialogInterface
        public void dismiss() {
            if (!this.isAttached) {
                return;
            }
            super.dismiss();
        }

        @Override // com.bytedance.android.livesdk.common.BaseLiveDialog, android.app.Dialog
        public void onStart() {
            INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_viewmodule_FollowGuideWidget$FollowGuideDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
            if (getWindow() != null) {
                getWindow().setLayout(-1, -1);
            }
        }

        @Override // com.bytedance.android.livesdk.common.BaseLiveDialog, android.app.Dialog
        public void show() {
            if (((getContext() instanceof Activity) && ((Activity) getContext()).isFinishing()) || isShowing()) {
                return;
            }
            INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_viewmodule_FollowGuideWidget$FollowGuideDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
        }

        public static void INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_viewmodule_FollowGuideWidget$FollowGuideDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(BaseLiveDialog baseLiveDialog) {
            super.show();
            DialogLancet.injectIfEnable(baseLiveDialog);
        }

        public static void INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_viewmodule_FollowGuideWidget$FollowGuideDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(BaseLiveDialog baseLiveDialog) {
            INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_viewmodule_FollowGuideWidget$FollowGuideDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(baseLiveDialog);
            C1254790ieI.LIZ(baseLiveDialog);
        }

        public static void INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_viewmodule_FollowGuideWidget$FollowGuideDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(BaseLiveDialog baseLiveDialog) {
            if (EnableUIActionAddFeMsgSetting.enable) {
                UIActionUtil.INSTANCE.callStartDialog(baseLiveDialog);
            }
            super.onStart();
        }

        @Override // android.app.Dialog
        public void onCreate(Bundle bundle) {
            super.onCreate(bundle);
            setContentView(this.contentView);
            setCanceledOnTouchOutside(true);
        }

        public static void INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_viewmodule_FollowGuideWidget$FollowGuideDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(BaseLiveDialog baseLiveDialog) {
            Intrinsics.checkNotNull(baseLiveDialog, "null cannot be cast to non-null type android.app.Dialog");
            if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
                GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(baseLiveDialog);
            } else {
                GlobalGrayManager.INSTANCE.tryApplyToDialog(baseLiveDialog);
            }
            INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_viewmodule_FollowGuideWidget$FollowGuideDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(baseLiveDialog);
        }

        public static void INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_viewmodule_FollowGuideWidget$FollowGuideDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(BaseLiveDialog baseLiveDialog) {
            if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_viewmodule_FollowGuideWidget$FollowGuideDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(baseLiveDialog);
            } else {
                ModalEventMonitor.record(3, baseLiveDialog.getClass().getName());
                INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_viewmodule_FollowGuideWidget$FollowGuideDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(baseLiveDialog);
            }
        }

        public static void INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_viewmodule_FollowGuideWidget$FollowGuideDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(BaseLiveDialog baseLiveDialog) {
            DialogType dialogType;
            INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_viewmodule_FollowGuideWidget$FollowGuideDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(baseLiveDialog);
            if (baseLiveDialog instanceof AlertDialog) {
                dialogType = DialogType.INTERNAL_ALERT;
            } else if ((baseLiveDialog instanceof BottomSheetDialog) || (baseLiveDialog instanceof com.bytedance.dux.panel.BottomSheetDialog)) {
                dialogType = DialogType.BOTTOM_SHEET;
            } else if (baseLiveDialog.getClass().getSimpleName().equals("AwemeCancelableProgressDialog")) {
                dialogType = DialogType.CANCELABLE_PROGRESS_DIALOG;
            } else {
                dialogType = null;
            }
            com.ss.android.ugc.aweme.teen.host.lancet.DialogLancet.addEyeProtectionMaskView(baseLiveDialog, dialogType);
            TeenDialogMonitor.INSTANCE.monitorDialogShow(baseLiveDialog);
        }

        public static void INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_viewmodule_FollowGuideWidget$FollowGuideDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(BaseLiveDialog baseLiveDialog) {
            INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_viewmodule_FollowGuideWidget$FollowGuideDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(baseLiveDialog);
            if (GlobalDialogMonitorOpt.LIZ()) {
                if ((baseLiveDialog instanceof Dialog) && baseLiveDialog != null) {
                    C2252541CzJ.LIZIZ.LIZJ(baseLiveDialog);
                }
            } else {
                C2252541CzJ c2252541CzJ = C2252541CzJ.LIZIZ;
                if (c2252541CzJ.LIZIZ() && (baseLiveDialog instanceof Dialog) && baseLiveDialog != null) {
                    c2252541CzJ.LJIIIIZZ(baseLiveDialog);
                }
            }
            if (DialogTraceMonitorExp.LIZ() && (baseLiveDialog instanceof Dialog) && baseLiveDialog != null) {
                C2252541CzJ.LIZIZ.LJIIJJI(baseLiveDialog);
            }
            C2252511CzG c2252511CzG = C2252511CzG.LIZIZ;
            if (c2252511CzG.enable() && (baseLiveDialog instanceof Dialog) && baseLiveDialog != null) {
                c2252511CzG.LIZIZ(new C1865307Ce(baseLiveDialog));
            }
        }

        public FollowGuideDialog(Context context, boolean z, View view) {
            super(context, z);
            this.contentView = view;
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        super.onDestroy();
        C1633706Lc.LIZLLL(this);
        C1572805z1.LJIILL(getComponentContext(), InterfaceC1542805uB.class);
    }

    public final boolean J3() {
        C1709906g2.k.getClass();
        if (C1709406fx.LIZ() == null || C1709406fx.LIZ().al1().getValue() == null) {
            return false;
        }
        return C1709406fx.LIZ().al1().getValue().J3();
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        super.onCreate();
        C1633706Lc.LIZJ(this);
        if (this.g == null) {
            FrameLayout frameLayout = new FrameLayout(this.context);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(frameLayout, new ACListenerS41S0100000_3(this, 152));
            LiveAccessibilityHelper.LIZ(frameLayout, C1621630sBy.LJJIII(R.string.__res_0x7f119f3d));
            View viewInflate = View.inflate(this.context, R.layout.__res_0x7f0d397a, frameLayout);
            this.g = viewInflate;
            viewInflate.removeOnAttachStateChangeListener(this.o);
            this.g.addOnAttachStateChangeListener(this.o);
            this.l = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.g, R.id.iv_avatar);
            this.h = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.g, R.id._2r__res_0x7f0abaea);
            this.k = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.g, R.id._1_7_res_0x7f0ab810);
            this.i = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.g, R.id._2fz_res_0x7f0ab8f8);
            this.j = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.g, R.id.ch8);
            this.f = new FollowGuideDialog(this.context, this.b, frameLayout);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.j, this);
        if (C1572805z1.LJIILIIL(getComponentContext())) {
            C1572805z1.LJIILJJIL(getComponentContext(), InterfaceC1542805uB.class, this);
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.06c4] */
    public FollowGuideWidget(boolean z) {
        this.b = z;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            Ig(this, view);
        } else {
            OperateMonitor.onClick(view, FollowGuideWidget.class.getName());
            Ig(this, view);
        }
    }

    public static void Jg(Map map, String... strArr) {
        AbstractC1816306xC abstractC1816306xC = (AbstractC1816306xC) C2359291HGy.LIZLLL().getFilter(C274780Aj3.class);
        if (abstractC1816306xC != null && strArr.length >= 1) {
            for (String str : strArr) {
                if (abstractC1816306xC.LIZ.containsKey(str)) {
                    ((HashMap) map).put(str, abstractC1816306xC.LIZ.get(str));
                }
            }
        }
    }

    public static void Ig(FollowGuideWidget followGuideWidget, View view) throws JSONException {
        String simpleName;
        Observable<C1485210odw> observableFollow;
        Object obj;
        Object obj2;
        if (followGuideWidget.d != null && followGuideWidget.context != null) {
            if (view.equals(followGuideWidget.j)) {
                if (!((C1486070ofK) TTLiveSDKContext.getHostService()).LJIIIIZZ().isLogin()) {
                    InterfaceC1485280oe3 interfaceC1485280oe3LJIIIIZZ = ((C1486070ofK) TTLiveSDKContext.getHostService()).LJIIIIZZ();
                    Context context = followGuideWidget.context;
                    MiddlewareLoginParams.Builder builder = MiddlewareLoginParams.builder();
                    builder.setMsg(CoreSettingUtil.getLoginPromptForFollow());
                    builder.setImageUrl(CoreSettingUtil.getLoginImageForFollow());
                    builder.setEnterFrom("live_detail");
                    builder.setActionType("follow");
                    builder.setSource("live");
                    builder.setFromType(1);
                    ((UserCenter) interfaceC1485280oe3LJIIIIZZ).login(context, builder.build()).subscribe(new LiveEmptyObserver());
                } else {
                    if (followGuideWidget.c == null) {
                        InterfaceC1485280oe3 interfaceC1485280oe3LJIIIIZZ2 = ((C1486070ofK) TTLiveSDKContext.getHostService()).LJIIIIZZ();
                        FollowParams.Builder builder2 = new FollowParams.Builder();
                        builder2.setUserId(followGuideWidget.d.getIdString());
                        FollowParams.Builder builder3 = builder2;
                        builder3.setRequestId(followGuideWidget.e);
                        builder3.setEnterLiveSource("live_detail");
                        builder3.setFromLabel("live");
                        builder3.setExtraParams(LiveFollowExtraInfoHelper.getFollowExtraParamsMap(LiveFollowScene.FOLLOW_GUIDE));
                        observableFollow = ((UserCenter) interfaceC1485280oe3LJIIIIZZ2).follow(builder3.build());
                    } else {
                        InterfaceC1485280oe3 interfaceC1485280oe3LJIIIIZZ3 = ((C1486070ofK) TTLiveSDKContext.getHostService()).LJIIIIZZ();
                        FollowParams.Builder builder4 = new FollowParams.Builder();
                        builder4.setUserId(followGuideWidget.d.getIdString());
                        FollowParams.Builder builder5 = builder4;
                        builder5.setRequestId(followGuideWidget.e);
                        builder5.setEnterLiveSource("live_detail");
                        builder5.setFromLabel("live");
                        builder5.setRoomId(followGuideWidget.c.getId());
                        builder5.setRoomLabels(followGuideWidget.c.getLabels());
                        builder5.setExtraParams(LiveFollowExtraInfoHelper.getFollowExtraParamsMap(LiveFollowScene.FOLLOW_GUIDE));
                        observableFollow = ((UserCenter) interfaceC1485280oe3LJIIIIZZ3).follow(builder5.build());
                    }
                    observableFollow.subscribe(new AConsumerS174S0000000_3(17), new AConsumerS91S0100000_3(followGuideWidget, 368));
                    if (followGuideWidget.n.booleanValue()) {
                        C18490075x c18490075xLIZ = C18490075x.LIZJ;
                        DataCenter dataCenter = followGuideWidget.dataCenter;
                        if (dataCenter != null) {
                            c18490075xLIZ = C18490075x.LIZ(dataCenter);
                        }
                        HashMap map = new HashMap();
                        map.put("to_user_id", followGuideWidget.d.getIdString());
                        map.put("vs_follow_position", "follow_card");
                        map.put("vs_click_relation_type", "audience_to_official_account");
                        if (VSDataContext.Zk1(followGuideWidget.dataCenter) != null) {
                            VSDataContext.Zk1(followGuideWidget.dataCenter).bl1().getValue().booleanValue();
                        }
                        c18490075xLIZ.LIZJ("follow", map, new Object[0]);
                    } else {
                        HashMap map2 = new HashMap();
                        map2.put("scene_id", String.valueOf(1003));
                        map2.put("request_page", "follow_card");
                        map2.put("request_id", followGuideWidget.e);
                        map2.put("to_user_id", followGuideWidget.d.getIdString());
                        map2.put("anchor_id", followGuideWidget.d.getIdString());
                        Room room = followGuideWidget.c;
                        if (room != null) {
                            map2.put("live_type", C0C7G.LIZ(room.getStreamType()));
                            map2.put("room_id", String.valueOf(followGuideWidget.c.getId()));
                        }
                        map2.putAll(C0C7G.LIZIZ(followGuideWidget.c));
                        Jg(map2, "enter_from_merge", "enter_method", "action_type");
                        String str = "0";
                        if (!((IMiddlewareBroadcastService) ServiceManager.getService(IBroadcastService.class)).isPlayingGame()) {
                            obj = "0";
                        } else {
                            obj = ProfileManager.VERSION;
                        }
                        map2.put("is_gaming", obj);
                        map2.put("popup_reason", followGuideWidget.f6377m);
                        if (!LivePluginProperties.LIVE_IS_CLEAR_SCREEN_OPTIMIZE.LIZ().booleanValue()) {
                            obj2 = "0";
                        } else {
                            obj2 = ProfileManager.VERSION;
                        }
                        map2.put("is_screen_clear", obj2);
                        C1929207aJ c1929207aJKl1 = C1929207aJ.kl1();
                        if (c1929207aJKl1 != null && c1929207aJKl1.jl1().getValue() != null) {
                            map2.put("game_id", String.valueOf(c1929207aJKl1.jl1().getValue().LJIILL()));
                            map2.put("game_name", String.valueOf(c1929207aJKl1.jl1().getValue().LJIILLIIL()));
                        }
                        map2.put("connection_type", ((IInteractService) ServiceManager.getService(IInteractService.class)).getLinkConnectionType());
                        map2.put("anchor_cnt", ((ILinkServiceExternal) ServiceManager.getService(ILinkServiceExternal.class)).getLinkAnchorCount());
                        if (RoomContext.vo1() == null) {
                            map2.put("if_clear_mode", "0");
                        } else {
                            if (RoomContext.vo1().LJI().getValue().booleanValue()) {
                                str = ProfileManager.VERSION;
                            }
                            map2.put("if_clear_mode", str);
                        }
                        C2359291HGy.LIZLLL().sendLog("livesdk_follow", map2, Room.class, C274780Aj3.class, LiveShareLog.class, RecommendSourceLog.class, LiveAdLog.inst(), LiveEndPageLog.class);
                        if (DouPlusUtil.LIZJ(followGuideWidget.dataCenter)) {
                            JSONObject jSONObject = new JSONObject();
                            try {
                                jSONObject.put("anchor_id", followGuideWidget.d.getIdString());
                                Room room2 = followGuideWidget.c;
                                if (room2 != null) {
                                    jSONObject.put("room_id", String.valueOf(room2.getId()));
                                }
                            } catch (JSONException e) {
                                CatcherTrace.reportThrowable(e, "c.b.a.li.ch.vie2.fol28", "lfol", "org/json/JSONException", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                            }
                            C18452074l.LJFF(jSONObject);
                            ILiveDouPlusService iLiveDouPlusService = (ILiveDouPlusService) ServiceManager.getService(ILiveDouPlusService.class);
                            Mob.Extra extraObtain = Mob.Extra.obtain();
                            extraObtain.putAdExtra(jSONObject);
                            extraObtain.putAll(DouPlusUtil.LJ(followGuideWidget.dataCenter));
                            iLiveDouPlusService.logEvent(true, "live_ad", "follow", extraObtain.map());
                        }
                        if (DouPlusUtil.LIZLLL(followGuideWidget.dataCenter)) {
                            JSONObject jSONObject2 = new JSONObject();
                            try {
                                jSONObject2.put("anchor_id", followGuideWidget.d.getIdString());
                                Room room3 = followGuideWidget.c;
                                if (room3 != null) {
                                    jSONObject2.put("room_id", String.valueOf(room3.getId()));
                                }
                            } catch (JSONException e2) {
                                CatcherTrace.reportThrowable(e2, "c.b.a.li.ch.vie2.fol28", "lfol", "org/json/JSONException", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                            }
                            C18452074l.LJFF(jSONObject2);
                            ILiveDouPlusService iLiveDouPlusService2 = (ILiveDouPlusService) ServiceManager.getService(ILiveDouPlusService.class);
                            Mob.Extra extraObtain2 = Mob.Extra.obtain();
                            extraObtain2.putAdExtra(jSONObject2);
                            extraObtain2.putAll(DouPlusUtil.LJFF(followGuideWidget.dataCenter));
                            iLiveDouPlusService2.logEvent(true, "live_ad", "follow", extraObtain2.map());
                            LiveAdTrackUtil.trackAutoEnterAdClickEvent(followGuideWidget.dataCenter, jSONObject2);
                        }
                    }
                    followGuideWidget.f.dismiss();
                }
            }
        } else {
            followGuideWidget.f.dismiss();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(followGuideWidget.toString());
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
        } catch (Exception e3) {
            CatcherTrace.reportThrowable(e3, "c.b.a.li.ch.vie2.fol28", "com_bytedance_android_livesdk_chatroom_viewmodule_FollowGuideWidget_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // X.InterfaceC1542805uB
    public final void DI(Room room, C2536209q1 c2536209q1, DataCenter dataCenter) {
        ImageModel imageModelLJIILJJIL;
        String str;
        if (room != null && isViewValid()) {
            String str2 = C1534205sn.LIZ;
            if (!C1531805sP.LIZIZ() || LiveFlavorUtils.isDylite || (VSDataContext.Zk1(this.dataCenter) != null && VSDataContext.Zk1(this.dataCenter).LLFZ())) {
                if (J3()) {
                    PlatformMessageHelper.INSTANCE.onMessageFinish();
                    return;
                }
                RoomContext roomContext = this.a;
                if (roomContext != null && roomContext.Ql1().getValue().booleanValue()) {
                    ALogger.i("follow_guide", "intercept since hasShownLinkFollowGuide");
                    PlatformMessageHelper.INSTANCE.onMessageFinish();
                    return;
                }
                this.c = room;
                IUser iUserAuthor = room.author();
                String requestId = room.getRequestId();
                this.d = iUserAuthor;
                this.e = requestId;
                IUser iUserAuthor2 = room.author();
                User owner = room.getOwner();
                if (isViewValid()) {
                    if (J3()) {
                        PlatformMessageHelper.INSTANCE.onMessageFinish();
                        return;
                    }
                    String content = c2536209q1.getContent();
                    long followStatus = owner.getFollowInfo().getFollowStatus();
                    if (!TextUtils.isEmpty(content) && followStatus != 1 && followStatus != 2) {
                        HSImageView hSImageView = this.l;
                        if (c2536209q1.LJIILJJIL() == null) {
                            imageModelLJIILJJIL = owner.getAvatarThumb();
                        } else {
                            imageModelLJIILJJIL = c2536209q1.LJIILJJIL();
                        }
                        LiveImageUtils.LJJIFFI(hSImageView, imageModelLJIILJJIL, R.drawable.__res_0x7f086c48, C1621630sBy.LJ(R.color.__res_0x7f060919), C1752906my.LIZ(this.context, 2.0f));
                        this.h.setText(iUserAuthor2.getNickName());
                        if (TextUtils.isEmpty(c2536209q1.e)) {
                            this.i.setVisibility(8);
                        } else {
                            this.i.setText(c2536209q1.e);
                            this.i.setVisibility(0);
                        }
                        this.k.setText(c2536209q1.getContent());
                        String str3 = c2536209q1.f;
                        if (str3 == null) {
                            str3 = "no_reason_from_server";
                        }
                        this.f6377m = str3;
                        if (this.f.getWindow() != null && LiveFlavorUtils.isDouyin) {
                            this.f.getWindow().setDimAmount(0.0f);
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(this.f);
                        RoomContext roomContext2 = this.a;
                        if (roomContext2 != null) {
                            ((InterfaceC1162304Zu) roomContext2.d5.LIZ(roomContext2, MiddlewareRoomContext.z8[124])).setValue(Boolean.TRUE);
                        }
                        C07F3.LIZLLL().LIZ();
                        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(this.f, new ADListenerS697S0100000_3(dataCenter, 15));
                        long j = c2536209q1.a;
                        if (j > 0) {
                            TimonTransmit.android_view_View_postDelayed(this.g, new ARunnableS342S0100000_3(this, 31), j);
                        }
                        if (this.n.booleanValue()) {
                            C18490075x c18490075xLIZ = C18490075x.LIZJ;
                            DataCenter dataCenter2 = this.dataCenter;
                            if (dataCenter2 != null) {
                                c18490075xLIZ = C18490075x.LIZ(dataCenter2);
                            }
                            HashMap map = new HashMap();
                            boolean zBooleanValue = ((Boolean) this.dataCenter.get("data_is_portrait", (String) Boolean.TRUE)).booleanValue();
                            this.b = zBooleanValue;
                            if (zBooleanValue) {
                                map.put("vs_screen_type", "portrait");
                            } else {
                                map.put("vs_screen_type", "landscape");
                            }
                            map.put("popup_reason", this.f6377m);
                            if (VSDataContext.Zk1(this.dataCenter) != null) {
                                VSDataContext.Zk1(this.dataCenter).bl1().getValue().booleanValue();
                            }
                            c18490075xLIZ.LIZJ("follow_card_show", map, new Object[0]);
                            return;
                        }
                        HashMap map2 = new HashMap();
                        Room room2 = this.c;
                        if (room2 != null) {
                            map2.put("room_id", String.valueOf(room2.getId()));
                        }
                        map2.put("anchor_id", this.d.getIdString());
                        map2.put("request_id", this.e);
                        map2.put("popup_reason", this.f6377m);
                        if (LivePluginProperties.LIVE_IS_CLEAR_SCREEN_OPTIMIZE.LIZ().booleanValue()) {
                            str = ProfileManager.VERSION;
                        } else {
                            str = "0";
                        }
                        map2.put("is_screen_clear", str);
                        Jg(map2, "enter_from_merge", "enter_method");
                        C2359291HGy.LIZLLL().sendLog("livesdk_follow_card_show", map2, new Object[0]);
                        return;
                    }
                    PlatformMessageHelper.INSTANCE.onMessageFinish();
                    return;
                }
                PlatformMessageHelper.INSTANCE.onMessageFinish();
                return;
            }
            PlatformMessageHelper.INSTANCE.onMessageFinish();
            return;
        }
        PlatformMessageHelper.INSTANCE.onMessageFinish();
    }
}
