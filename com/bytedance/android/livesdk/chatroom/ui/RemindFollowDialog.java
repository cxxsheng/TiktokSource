package com.bytedance.android.livesdk.chatroom.ui;

import X.C0C7G;
import X.C0XNL;
import X.C1254790ieI;
import X.C1485210odw;
import X.C1486070ofK;
import X.C1534005sl;
import X.C1621630sBy;
import X.C1752906my;
import X.C1865307Ce;
import X.C1929207aJ;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.C2359291HGy;
import X.C274780Aj3;
import X.C919930ZwC;
import X.InterfaceC1448280ngN;
import X.InterfaceC1485280oe3;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.broadcast.api.IMiddlewareBroadcastService;
import com.bytedance.android.live.core.setting.CoreSettingUtil;
import com.bytedance.android.live.core.utils.ExceptionUtils;
import com.bytedance.android.live.link.ILinkServiceExternal;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.ui.RemindFollowDialog;
import com.bytedance.android.livesdk.chatroom.utils.LiveImageUtils;
import com.bytedance.android.livesdk.common.BaseLiveDialog;
import com.bytedance.android.livesdk.log.ILiveLogger;
import com.bytedance.android.livesdk.log.model.FollowLog;
import com.bytedance.android.livesdk.log.model.LiveAdLog;
import com.bytedance.android.livesdk.log.model.LiveEndPageLog;
import com.bytedance.android.livesdk.log.model.LiveShareLog;
import com.bytedance.android.livesdk.log.model.RecommendSourceLog;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.user.FollowWithVerifyParams;
import com.bytedance.android.livesdk.user.LiveEmptyObserver;
import com.bytedance.android.livesdk.user.LiveFollowExtraInfoHelper;
import com.bytedance.android.livesdk.user.LiveFollowScene;
import com.bytedance.android.livesdk.user.MiddlewareLoginParams;
import com.bytedance.android.livesdk.user.UserCenter;
import com.bytedance.android.livesdk.utils.DouPlusUtil;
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
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public class RemindFollowDialog extends BaseLiveDialog implements View.OnClickListener {
    public static final String TAG = "RemindFollowDialog";
    public DataCenter dataCenter;
    public Activity mActivity;
    public User mAnchor;
    public ConstraintLayout mContainer;
    public String mEnterLiveSource;
    public TextView mFollowView;
    public boolean mIsFollowing;
    public boolean mIsViewValid;
    public Room mRoom;

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        com_bytedance_android_livesdk_chatroom_ui_RemindFollowDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
    }

    @Override // com.bytedance.android.livesdk.common.BaseLiveDialog, android.app.Dialog
    public void show() {
        INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_ui_RemindFollowDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.mIsViewValid = true;
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onDetachedFromWindow() {
        this.mIsViewValid = false;
        super.onDetachedFromWindow();
    }

    private void adReportForDouyin() {
        if (DouPlusUtil.LIZJ(this.dataCenter)) {
            ((ILiveDouPlusService) ServiceManager.getService(ILiveDouPlusService.class)).logEvent(true, "live_ad", "follow", DouPlusUtil.LJ(this.dataCenter));
        }
    }

    @Override // com.bytedance.android.livesdk.common.BaseLiveDialog, android.app.Dialog
    public void onStart() {
        INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_ui_RemindFollowDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
        if (getWindow() != null) {
            getWindow().setLayout(-1, -1);
        }
    }

    private void adReportForSaaS() {
        DataCenter dataCenter = this.dataCenter;
        String anchorId = this.mRoom.getAnchorId();
        String strValueOf = String.valueOf(this.mRoom.getId());
        HashMap map = new HashMap();
        map.put("anchor_id", anchorId);
        map.put("room_id", String.valueOf(strValueOf));
        C1534005sl.LIZ(dataCenter, "live_ad", "follow", map);
        C919930ZwC c919930ZwCLIZ = C919930ZwC.LIZ();
        Long lValueOf = Long.valueOf(this.mRoom.getId());
        c919930ZwCLIZ.getClass();
        if (lValueOf != null) {
            lValueOf.longValue();
        }
        C919930ZwC c919930ZwCLIZ2 = C919930ZwC.LIZ();
        Long lValueOf2 = Long.valueOf(this.mRoom.getId());
        c919930ZwCLIZ2.getClass();
        if (lValueOf2 != null) {
            lValueOf2.longValue();
            if (-1 == lValueOf2.longValue()) {
                DataCenter dataCenter2 = this.dataCenter;
                String anchorId2 = this.mRoom.getAnchorId();
                String strValueOf2 = String.valueOf(this.mRoom.getId());
                HashMap map2 = new HashMap();
                map2.put("anchor_id", anchorId2);
                map2.put("room_id", String.valueOf(strValueOf2));
                C1534005sl.LIZ(dataCenter2, "draw_ad", "click", map2);
            }
        }
    }

    private void onClickFollow() {
        Object obj;
        Object obj2;
        if (!((C1486070ofK) TTLiveSDKContext.getHostService()).LJIIIIZZ().isLogin()) {
            Bundle bundle = new Bundle();
            bundle.putString("enter_from", "live_detail");
            bundle.putString("action_type", "follow");
            bundle.putString("source", "live");
            bundle.putString("v1_source", "follow");
            InterfaceC1485280oe3 interfaceC1485280oe3LJIIIIZZ = ((C1486070ofK) TTLiveSDKContext.getHostService()).LJIIIIZZ();
            Context context = getContext();
            MiddlewareLoginParams.Builder builder = MiddlewareLoginParams.builder();
            builder.setMsg(CoreSettingUtil.getLoginPromptForFollow());
            builder.setImageUrl(CoreSettingUtil.getLoginImageForFollow());
            builder.setEnterFrom("live_detail");
            builder.setActionType("follow");
            builder.setSource("live");
            builder.setFromType(-1);
            ((UserCenter) interfaceC1485280oe3LJIIIIZZ).login(context, builder.build()).subscribe(new LiveEmptyObserver());
            return;
        }
        if (this.mIsFollowing) {
            return;
        }
        adReportForDouyin();
        InterfaceC1485280oe3 interfaceC1485280oe3LJIIIIZZ2 = ((C1486070ofK) TTLiveSDKContext.getHostService()).LJIIIIZZ();
        FollowWithVerifyParams.Builder builder2 = new FollowWithVerifyParams.Builder();
        builder2.setUserId(this.mAnchor.getIdStr());
        FollowWithVerifyParams.Builder builder3 = builder2;
        builder3.setRequestId(this.mRoom.getRequestId());
        builder3.setEnterLiveSource("live_detail");
        builder3.setFromLabel("live_follow_popup");
        builder3.setRoomId(this.mRoom.getId());
        builder3.setRoomLabels(this.mRoom.getLabels());
        FollowWithVerifyParams.Builder builder4 = builder3;
        builder4.setActivity(this.mActivity);
        FollowWithVerifyParams.Builder builder5 = builder4;
        builder5.setPage("live_detail");
        FollowWithVerifyParams.Builder builder6 = builder5;
        builder6.setScene("follow");
        builder6.setExtraParams(LiveFollowExtraInfoHelper.getFollowExtraParamsMap(LiveFollowScene.REMIND_DIALOG));
        ((UserCenter) interfaceC1485280oe3LJIIIIZZ2).followWithRobotVerify(builder6.build()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<C1485210odw>() { // from class: X.07Bq
            @Override // io.reactivex.Observer
            public final void onComplete() {
            }

            @Override // io.reactivex.Observer
            public final void onSubscribe(Disposable disposable) {
            }

            @Override // io.reactivex.Observer
            public final void onError(Throwable th) {
                RemindFollowDialog remindFollowDialog = this.a;
                if (!remindFollowDialog.mIsViewValid) {
                    return;
                }
                remindFollowDialog.mIsFollowing = false;
                ExceptionUtils.handleException(remindFollowDialog.getContext(), th);
            }

            @Override // io.reactivex.Observer
            public final void onNext(C1485210odw c1485210odw) {
                RemindFollowDialog remindFollowDialog = this.a;
                if (remindFollowDialog.mIsViewValid) {
                    remindFollowDialog.mIsFollowing = false;
                    remindFollowDialog.mFollowView.setText(R.string.__res_0x7f119a11);
                    this.a.dismiss();
                }
            }
        });
        this.mIsFollowing = true;
        long jIntValue = InterfaceC1448280ngN.LIZIZ.getValue().intValue();
        HashMap map = new HashMap();
        map.put("follow_notice_duration", String.valueOf(jIntValue));
        map.put("growth_deepevent", String.valueOf(1));
        map.put("live_type", C0C7G.LIZ(this.mRoom.getStreamType()));
        map.putAll(C0C7G.LIZIZ(this.mRoom));
        boolean zIsPlayingGame = ((IMiddlewareBroadcastService) ServiceManager.getService(IBroadcastService.class)).isPlayingGame();
        String str = ProfileManager.VERSION;
        if (!zIsPlayingGame) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        map.put("is_gaming", obj);
        if (!LivePluginProperties.LIVE_IS_CLEAR_SCREEN_OPTIMIZE.LIZ().booleanValue()) {
            obj2 = "0";
        } else {
            obj2 = ProfileManager.VERSION;
        }
        map.put("is_screen_clear", obj2);
        C1929207aJ c1929207aJKl1 = C1929207aJ.kl1();
        if (c1929207aJKl1 != null && c1929207aJKl1.jl1().getValue() != null) {
            map.put("game_id", String.valueOf(c1929207aJKl1.jl1().getValue().LJIILL()));
            map.put("game_name", String.valueOf(c1929207aJKl1.jl1().getValue().LJIILLIIL()));
        }
        map.put("connection_type", ((IInteractService) ServiceManager.getService(IInteractService.class)).getLinkConnectionType());
        map.put("anchor_cnt", ((ILinkServiceExternal) ServiceManager.getService(ILinkServiceExternal.class)).getLinkAnchorCount());
        if (RoomContext.vo1() == null) {
            map.put("if_clear_mode", "0");
        } else {
            if (!RoomContext.vo1().LJI().getValue().booleanValue()) {
                str = "0";
            }
            map.put("if_clear_mode", str);
        }
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        C274780Aj3 c274780Aj3 = new C274780Aj3();
        c274780Aj3.LIZ = "live_interact";
        c274780Aj3.LIZIZ = "live_detail";
        iLiveLoggerLIZLLL.sendLog("livesdk_follow", map, LiveShareLog.class, new FollowLog("live_follow_popup", this.mAnchor.getIdString()), c274780Aj3, Room.class, RecommendSourceLog.class, LiveAdLog.inst(), LiveEndPageLog.class);
    }

    public void setDataCenter(DataCenter dataCenter) {
        this.dataCenter = dataCenter;
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_ui_RemindFollowDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(BaseLiveDialog baseLiveDialog) {
        super.show();
        DialogLancet.injectIfEnable(baseLiveDialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_ui_RemindFollowDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(BaseLiveDialog baseLiveDialog) {
        INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_ui_RemindFollowDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(baseLiveDialog);
        C1254790ieI.LIZ(baseLiveDialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_ui_RemindFollowDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(BaseLiveDialog baseLiveDialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(baseLiveDialog);
        }
        super.onStart();
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_ui_RemindFollowDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(BaseLiveDialog baseLiveDialog) {
        Intrinsics.checkNotNull(baseLiveDialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(baseLiveDialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(baseLiveDialog);
        }
        INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_ui_RemindFollowDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(baseLiveDialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_ui_RemindFollowDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(BaseLiveDialog baseLiveDialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_ui_RemindFollowDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(baseLiveDialog);
        } else {
            ModalEventMonitor.record(3, baseLiveDialog.getClass().getName());
            INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_ui_RemindFollowDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(baseLiveDialog);
        }
    }

    public void com_bytedance_android_livesdk_chatroom_ui_RemindFollowDialog__onClick$___twin___(View view) {
        if (view.getId() == R.id.jbj) {
            onClickFollow();
        } else {
            if (view.getId() != R.id.f8__res_0x7f0a2c3e) {
                return;
            }
            dismiss();
        }
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_ui_RemindFollowDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(BaseLiveDialog baseLiveDialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_ui_RemindFollowDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(baseLiveDialog);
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

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_ui_RemindFollowDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(BaseLiveDialog baseLiveDialog) {
        INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_ui_RemindFollowDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(baseLiveDialog);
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

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        boolean zBooleanValue;
        Window window;
        super.onCreate(bundle);
        setContentView(R.layout.__res_0x7f0d3a82);
        DataCenter dataCenter = this.dataCenter;
        Boolean bool = Boolean.TRUE;
        if (dataCenter.get("data_is_portrait", (String) bool) != null) {
            zBooleanValue = ((Boolean) this.dataCenter.get("data_is_portrait", (String) bool)).booleanValue();
        } else {
            zBooleanValue = true;
        }
        if ((!zBooleanValue) && (window = getWindow()) != null) {
            window.setDimAmount(0.0f);
            window.setGravity(8388693);
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.verticalMargin = C1621630sBy.LIZJ(20.0f) / C1752906my.LIZJ(getContext());
            attributes.horizontalMargin = C1621630sBy.LIZJ(34.0f) / C1752906my.LIZIZ(getContext());
            window.setAttributes(attributes);
        }
        this.mContainer = (ConstraintLayout) findViewById(R.id.jcg);
        ImageView imageView = (ImageView) findViewById(R.id.avatar);
        TextView textView = (TextView) findViewById(R.id.ob2);
        ((ImageView) findViewById(R.id.amr)).setVisibility(8);
        TextView textView2 = (TextView) findViewById(R.id.ehv);
        TextView textView3 = (TextView) findViewById(R.id.jbj);
        this.mFollowView = textView3;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView3, this);
        LiveImageUtils.LJIJJLI(imageView, this.mAnchor.getAvatarThumb(), R.drawable.__res_0x7f086d28);
        LiveAccessibilityHelper.LIZIZ(imageView, this.mAnchor.getNickName(), false);
        textView.setText(this.mAnchor.getNickName());
        textView2.setText(R.string.__res_0x7f119733);
        textView2.setVisibility(0);
        this.mFollowView.setVisibility(0);
        View viewFindViewById = findViewById(R.id.f8__res_0x7f0a2c3e);
        if (viewFindViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, this);
            LiveAccessibilityHelper.LIZIZ(viewFindViewById, C1621630sBy.LJJIII(R.string.__res_0x7f119f3d), true);
        }
    }

    public static void com_bytedance_android_livesdk_chatroom_ui_RemindFollowDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(RemindFollowDialog remindFollowDialog, View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            com_bytedance_android_livesdk_chatroom_ui_RemindFollowDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(remindFollowDialog, view);
        } else {
            OperateMonitor.onClick(view, remindFollowDialog.getClass().getName());
            com_bytedance_android_livesdk_chatroom_ui_RemindFollowDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(remindFollowDialog, view);
        }
    }

    public static void com_bytedance_android_livesdk_chatroom_ui_RemindFollowDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(RemindFollowDialog remindFollowDialog, View view) {
        String simpleName;
        remindFollowDialog.com_bytedance_android_livesdk_chatroom_ui_RemindFollowDialog__onClick$___twin___(view);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(remindFollowDialog.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.ui.rem19", "com_bytedance_android_livesdk_chatroom_ui_RemindFollowDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public RemindFollowDialog(Activity activity, boolean z, Room room, String str) {
        super(activity, z);
        this.mActivity = activity;
        this.mRoom = room;
        this.mAnchor = room.getOwner();
        this.mEnterLiveSource = str;
    }
}
