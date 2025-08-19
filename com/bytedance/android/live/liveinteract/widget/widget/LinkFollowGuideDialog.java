package com.bytedance.android.live.liveinteract.widget.widget;

import X.C07ED;
import X.C0C7G;
import X.C1254790ieI;
import X.C1621630sBy;
import X.C1634230sWI;
import X.C1637570sbg;
import X.C1752906my;
import X.C1865307Ce;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.C274780Aj3;
import X.C309360Bxj;
import X.C945080aal;
import X.InterfaceC1591810rPs;
import X.InterfaceC918970Zue;
import Y.ACListenerS41S0100000_3;
import Y.AConsumerS91S0100000_3;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.broadcastgame.api.InteractGameContext;
import com.bytedance.android.live.broadcastgame.api.interactgame.IAudienceGameDataService;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.setting.CoreSettingUtil;
import com.bytedance.android.live.core.setting.LiveInfraPluginProperties;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.link.IMultiLinkServiceExternal;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.chatroom.utils.LiveImageUtils;
import com.bytedance.android.livesdk.common.BaseLiveDialog;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdk.log.model.LiveAdLog;
import com.bytedance.android.livesdk.log.model.LiveEndPageLog;
import com.bytedance.android.livesdk.log.model.LiveShareLog;
import com.bytedance.android.livesdk.log.model.RecommendSourceLog;
import com.bytedance.android.livesdk.user.FollowParams;
import com.bytedance.android.livesdk.user.IMiddlewareUserCenter;
import com.bytedance.android.livesdk.user.LiveEmptyObserver;
import com.bytedance.android.livesdk.user.LiveFollowExtraInfoHelper;
import com.bytedance.android.livesdk.user.LiveFollowScene;
import com.bytedance.android.livesdk.user.MiddlewareLoginParams;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.follow.IFollowPair;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scalpel.scenemanager.lancet.common.DialogLancet;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManager;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManagerOp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.DialogTraceMonitorExp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.GlobalDialogMonitorOpt;
import com.ss.android.ugc.aweme.homepage.experiment.HomeGrayConfigMigrateExp;
import com.ss.android.ugc.aweme.juggle.log.ModalEventMonitor;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.teen.api.constant.DialogType;
import com.ss.android.ugc.aweme.teen.host.utils.TeenDialogMonitor;
import io.reactivex.Observable;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public class LinkFollowGuideDialog extends BaseLiveDialog {
    public HSImageView avatarIconView;
    public final C07ED callback;
    public TextView followBtn;
    public TextView followHintTv;
    public final boolean isAddSong;
    public boolean isAttached;
    public boolean isClickFollowBtn;
    public boolean isJoinChorus;
    public final LifecycleOwner lifecycleOwner;
    public TextView nameTv;
    public final IRoom room;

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
        if (this.callback != null && !this.isClickFollowBtn) {
            ALogger.e("ttlive_link", "dismiss dialog follow fail");
            this.callback.onFollowFail();
        }
    }

    @Override // com.bytedance.android.livesdk.common.BaseLiveDialog, android.app.Dialog
    public void onStart() {
        INVOKESPECIAL_com_bytedance_android_live_liveinteract_widget_widget_LinkFollowGuideDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
        if (getWindow() != null) {
            getWindow().setLayout(-1, -1);
        }
    }

    @Override // com.bytedance.android.livesdk.common.BaseLiveDialog, android.app.Dialog
    public void show() {
        if (((getContext() instanceof Activity) && ((Activity) getContext()).isFinishing()) || isShowing()) {
            return;
        }
        INVOKESPECIAL_com_bytedance_android_live_liveinteract_widget_widget_LinkFollowGuideDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
    }

    private void logLinkFollowCardShow() {
        HashMap map = new HashMap();
        int currentScene = ((IInteractService) ServiceManager.getService(IInteractService.class)).getCurrentScene();
        TalkRoomLogUtils.LJLIL(Integer.valueOf(currentScene), map);
        TalkRoomLogUtils.LJLJLLL(currentScene, map);
        MiddlewareLiveLogger.inst().sendLog("livesdk_fans_link_guide_show", map, IRoom.class, C274780Aj3.class);
    }

    private void logLinkFollowClick() {
        HashMap map = new HashMap();
        int currentScene = ((IInteractService) ServiceManager.getService(IInteractService.class)).getCurrentScene();
        TalkRoomLogUtils.LJLIL(Integer.valueOf(currentScene), map);
        TalkRoomLogUtils.LJLJLLL(currentScene, map);
        MiddlewareLiveLogger.inst().sendLog("livesdk_fans_link_guide_click", map, IRoom.class, C274780Aj3.class);
    }

    private void logFollow() {
        Object obj;
        Object obj2;
        HashMap map = new HashMap();
        map.put("follow_source", "fans_link");
        map.put("scene_id", String.valueOf(1003));
        map.put("request_page", "follow_card");
        map.put("request_id", this.room.getRequestId());
        map.put("to_user_id", String.valueOf(this.room.getOwnerUserIdString()));
        map.put("anchor_id", String.valueOf(this.room.getOwnerUserIdString()));
        map.put("room_id", String.valueOf(this.room.getId()));
        IRoom iRoom = this.room;
        if (iRoom != null) {
            map.put("live_type", C0C7G.LIZ(iRoom.getStreamType()));
        }
        TalkRoomLogUtils talkRoomLogUtils = TalkRoomLogUtils.LIZ;
        TalkRoomLogUtils.LJLIIL(Integer.valueOf(TalkRoomLogUtils.LJIILL()), null, map);
        map.putAll(C0C7G.LIZIZ(this.room));
        tryPutParam(map, "enter_from_merge", "enter_method", "action_type");
        InteractGameContext.o.getClass();
        boolean zLIZLLL = InteractGameContext.Companion.LIZLLL();
        String str = ProfileManager.VERSION;
        if (!zLIZLLL) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        map.put("is_gaming", obj);
        map.put("popup_reason", "");
        if (!LiveInfraPluginProperties.LIVE_IS_CLEAR_SCREEN_OPTIMIZE.LIZ().booleanValue()) {
            obj2 = "0";
        } else {
            obj2 = ProfileManager.VERSION;
        }
        map.put("is_screen_clear", obj2);
        IAudienceGameDataService iAudienceGameDataService = (IAudienceGameDataService) ServiceManager.getService(IAudienceGameDataService.class);
        if (iAudienceGameDataService != null) {
            map.put("game_id", String.valueOf(iAudienceGameDataService.getCurrentGameId()));
            map.put("game_name", String.valueOf(iAudienceGameDataService.getCurrentGameName()));
        }
        map.put("connection_type", ((IInteractService) ServiceManager.getService(IInteractService.class)).getLinkConnectionType());
        map.put("anchor_cnt", ((IMultiLinkServiceExternal) ServiceManager.getService(IMultiLinkServiceExternal.class)).getLinkAnchorCountString());
        InterfaceC1591810rPs interfaceC1591810rPsLJIIJ = C309360Bxj.LJIIJ();
        if (interfaceC1591810rPsLJIIJ != null && interfaceC1591810rPsLJIIJ.LJI() != null) {
            if (!interfaceC1591810rPsLJIIJ.LJI().getValue().booleanValue()) {
                str = "0";
            }
            map.put("if_clear_mode", str);
        } else {
            map.put("if_clear_mode", "0");
        }
        MiddlewareLiveLogger.inst().sendLog("livesdk_follow", map, IRoom.class, C274780Aj3.class, LiveShareLog.class, RecommendSourceLog.class, LiveAdLog.inst(), LiveEndPageLog.class);
    }

    public static void INVOKESPECIAL_com_bytedance_android_live_liveinteract_widget_widget_LinkFollowGuideDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(BaseLiveDialog baseLiveDialog) {
        super.show();
        DialogLancet.injectIfEnable(baseLiveDialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_live_liveinteract_widget_widget_LinkFollowGuideDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(BaseLiveDialog baseLiveDialog) {
        INVOKESPECIAL_com_bytedance_android_live_liveinteract_widget_widget_LinkFollowGuideDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(baseLiveDialog);
        C1254790ieI.LIZ(baseLiveDialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_live_liveinteract_widget_widget_LinkFollowGuideDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(BaseLiveDialog baseLiveDialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(baseLiveDialog);
        }
        super.onStart();
    }

    public static void INVOKESPECIAL_com_bytedance_android_live_liveinteract_widget_widget_LinkFollowGuideDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(BaseLiveDialog baseLiveDialog) {
        Intrinsics.checkNotNull(baseLiveDialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(baseLiveDialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(baseLiveDialog);
        }
        INVOKESPECIAL_com_bytedance_android_live_liveinteract_widget_widget_LinkFollowGuideDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(baseLiveDialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_live_liveinteract_widget_widget_LinkFollowGuideDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(BaseLiveDialog baseLiveDialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_bytedance_android_live_liveinteract_widget_widget_LinkFollowGuideDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(baseLiveDialog);
        } else {
            ModalEventMonitor.record(3, baseLiveDialog.getClass().getName());
            INVOKESPECIAL_com_bytedance_android_live_liveinteract_widget_widget_LinkFollowGuideDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(baseLiveDialog);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onClickFollow$1(IFollowPair iFollowPair) {
        if (this.callback != null) {
            ALogger.e("ttlive_link", "follow success");
            this.callback.LIZ();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onClickFollow$2(Throwable th) {
        if (this.callback != null) {
            ALogger.e("ttlive_link", "follow fail");
            this.callback.onFollowFail();
        }
        ALogger.e("ttlive_link", th);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreate$0(View view) {
        if (this.isAddSong) {
            ToastUtil.centerToast(R.string.__res_0x7f119f5e);
        } else if (this.isJoinChorus) {
            ToastUtil.centerToast(R.string.__res_0x7f119f7c);
        } else {
            ToastUtil.centerToast(R.string.__res_0x7f119f77);
        }
        dismiss();
    }

    public static void INVOKESPECIAL_com_bytedance_android_live_liveinteract_widget_widget_LinkFollowGuideDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(BaseLiveDialog baseLiveDialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_bytedance_android_live_liveinteract_widget_widget_LinkFollowGuideDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(baseLiveDialog);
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

    public static void INVOKESPECIAL_com_bytedance_android_live_liveinteract_widget_widget_LinkFollowGuideDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(BaseLiveDialog baseLiveDialog) {
        INVOKESPECIAL_com_bytedance_android_live_liveinteract_widget_widget_LinkFollowGuideDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(baseLiveDialog);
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

    private void bind(IRoom iRoom) {
        IImageModel avatarThumb;
        String nickName;
        if (iRoom != null && iRoom.getOwner() != null) {
            avatarThumb = iRoom.getOwner().getAvatarThumb();
            nickName = iRoom.getOwner().getNickName();
        } else {
            avatarThumb = null;
            nickName = "";
        }
        LiveImageUtils.LJJIFFI(this.avatarIconView, avatarThumb, R.drawable.__res_0x7f086c48, C1621630sBy.LJ(R.color.__res_0x7f060919), C1752906my.LIZ(getContext(), 2.0f));
        this.nameTv.setText(nickName);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.followBtn, new ACListenerS41S0100000_3(this, 73));
        if (this.isAddSong) {
            this.followHintTv.setText(R.string.__res_0x7f119f7e);
            this.followBtn.setText(R.string.__res_0x7f119f7d);
        } else {
            if (!this.isJoinChorus) {
                return;
            }
            this.followHintTv.setText(R.string.__res_0x7f119fba);
            this.followBtn.setText(R.string.__res_0x7f119fb9);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onClickFollow(View view) {
        this.isClickFollowBtn = true;
        logLinkFollowClick();
        if (!((IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class)).user().isLogin()) {
            IMiddlewareUserCenter iMiddlewareUserCenterUser = ((IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class)).user();
            Context context = getContext();
            MiddlewareLoginParams.Builder builder = MiddlewareLoginParams.builder();
            builder.setMsg(CoreSettingUtil.getLoginPromptForFollow());
            builder.setImageUrl(CoreSettingUtil.getLoginImageForFollow());
            builder.setEnterFrom("live_detail");
            builder.setActionType("follow");
            builder.setSource("live");
            builder.setFromType(1);
            iMiddlewareUserCenterUser.login(context, builder.build()).subscribe(new LiveEmptyObserver());
            if (this.callback != null) {
                ALogger.e("ttlive_link", "not login follow fail");
                this.callback.onFollowFail();
                return;
            }
            return;
        }
        IMiddlewareUserCenter iMiddlewareUserCenterUser2 = ((IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class)).user();
        FollowParams.Builder builderFollowParams = IMiddlewareUserCenter.CC.followParams();
        builderFollowParams.setUserId(this.room.getOwnerUserIdString());
        FollowParams.Builder builder2 = builderFollowParams;
        builder2.setRequestId(this.room.getRequestId());
        builder2.setEnterLiveSource("live_detail");
        builder2.setFromLabel("live");
        builder2.setRoomId(this.room.getId());
        builder2.setRoomLabels(this.room.getLabels());
        builder2.setExtraParams(LiveFollowExtraInfoHelper.getFollowExtraParamsMap(LiveFollowScene.FANS_MIC_FOLLOW_GUILD));
        Observable<? extends IFollowPair> observableFollow = iMiddlewareUserCenterUser2.follow(builder2.build());
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        ((InterfaceC918970Zue) observableFollow.compose(new C945080aal()).as(C1634230sWI.LJFF(this.lifecycleOwner))).LIZJ(new AConsumerS91S0100000_3(this, 41), new AConsumerS91S0100000_3(this, 42));
        logFollow();
        dismiss();
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setCanceledOnTouchOutside(true);
        FrameLayout frameLayout = new FrameLayout(getContext());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(frameLayout, new ACListenerS41S0100000_3(this, 72));
        View viewInflate = View.inflate(getContext(), R.layout.__res_0x7f0d39f3, frameLayout);
        this.avatarIconView = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.iv_avatar);
        this.nameTv = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._2r__res_0x7f0abaea);
        this.followBtn = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.ch8);
        this.followHintTv = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._1_7_res_0x7f0ab810);
        setContentView(viewInflate);
        bind(this.room);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LinkFollowGuideDialog onCreate isAddSong=");
        sb.append(this.isAddSong);
        sb.append("isJoinChorus=");
        sb.append(this.isJoinChorus);
        ALogger.w("ttlive_link", StringBuilderCache.release(sb));
        logLinkFollowCardShow();
        LiveAccessibilityHelper.LIZ(frameLayout, C1621630sBy.LJJIII(R.string.__res_0x7f119f76));
    }

    private void tryPutParam(Map<String, String> map, String... strArr) {
        ILiveLogFilter filter = MiddlewareLiveLogger.inst().getFilter(C274780Aj3.class);
        if (filter != null && strArr != null && strArr.length >= 1) {
            for (String str : strArr) {
                if (filter.getMap().containsKey(str)) {
                    map.put(str, filter.getMap().get(str));
                }
            }
        }
    }

    public LinkFollowGuideDialog(Context context, InterfaceC1591810rPs interfaceC1591810rPs, LifecycleOwner lifecycleOwner, boolean z, C07ED c07ed) {
        super(context, true);
        this.room = interfaceC1591810rPs.getCurrentRoom();
        this.lifecycleOwner = lifecycleOwner;
        this.callback = c07ed;
        this.isAddSong = z;
    }

    public LinkFollowGuideDialog(Context context, InterfaceC1591810rPs interfaceC1591810rPs, LifecycleOwner lifecycleOwner, boolean z, boolean z2, C07ED c07ed) {
        super(context, true);
        this.room = interfaceC1591810rPs.getCurrentRoom();
        this.lifecycleOwner = lifecycleOwner;
        this.callback = c07ed;
        this.isAddSong = z;
        this.isJoinChorus = z2;
    }
}
