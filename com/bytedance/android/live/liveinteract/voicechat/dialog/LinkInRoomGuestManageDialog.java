package com.bytedance.android.live.liveinteract.voicechat.dialog;

import X.AbstractC19783912Ly;
import X.C07KC;
import X.C0C62;
import X.C0C7H;
import X.C0CB7;
import X.C0XNL;
import X.C1295704vQ;
import X.C1621630sBy;
import X.C1637570sbg;
import X.C294320BYt;
import X.C297810Bf6;
import X.C297850BfA;
import X.C302690Bmy;
import X.C304610Bq4;
import X.C306630BtK;
import X.C307120Bu7;
import X.C307130Bu8;
import X.C308510BwM;
import X.C309360Bxj;
import X.C309430Bxq;
import X.C310040Byp;
import X.C313810CBs;
import X.C945080aal;
import X.InterfaceC1702506eq;
import X.InterfaceC287750B9m;
import X.InterfaceC304590Bq2;
import X.InterfaceC306620BtJ;
import X.InterfaceC313970CCi;
import Y.ACListenerS201S0000000_6;
import Y.ACListenerS535S0100000_6;
import Y.AConsumerS3S0100100_6;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.exception.ApiException;
import com.bytedance.android.live.base.exception.ApiServerException;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.gift.IMiddlewareGiftCoreService;
import com.bytedance.android.live.core.utils.ExceptionUtils;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.api.fulllink.TalkRoomBusinessFullLinkMonitor;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.dialog.AdjustGuestPositionDialog;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.dialog.EditLinkmicPositionDialog;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.dialog.InputPositionNameDialog;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.dialog.TalkRoomFeedbackDialog;
import com.bytedance.android.live.liveinteract.plantform.api.LinkApi;
import com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfoCenter;
import com.bytedance.android.live.liveinteract.plantform.core.LinkUserInfoCenterV2;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridgeKt;
import com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils;
import com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomOperate;
import com.bytedance.android.live.liveinteract.revenue.fight.TeamFightContext;
import com.bytedance.android.live.liveinteract.videotalk.utils.EnlargeCPositionHelper;
import com.bytedance.android.live.liveinteract.voicechat.IVoiceChatAdminService;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.room.api.report.IMiddlewareReportService;
import com.bytedance.android.live.room.api.userinfo.event.ReportConstant$BusinessSource;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.event.UserProfileEvent;
import com.bytedance.android.livesdk.chatroom.interact.model.LinkMicPlayMode;
import com.bytedance.android.livesdk.chatroom.model.interact.ThemedCompetitionRole;
import com.bytedance.android.livesdk.common.BaseLiveDialog;
import com.bytedance.android.livesdk.ktvapi.IKtvService;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.widget.LiveDialog;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import io.reactivex.Single;
import io.reactivex.disposables.CompositeDisposable;
import java.util.Objects;
import org.json.JSONException;

/* loaded from: classes52.dex */
public class LinkInRoomGuestManageDialog extends BaseLiveDialog implements View.OnClickListener, InterfaceC313970CCi {
    public CompositeDisposable compositeDisposable;
    public LinkUserInfoCenterV2 infoCenter;
    public Boolean isAdmin;
    public View lineAdjustPosition;
    public View lineDeletePosition;
    public View lineEditPosition;
    public View lineSetPosition;
    public String mActiveName;
    public TextView mAdjustPosition;
    public TextView mAdjustTeamFightCamp;
    public TextView mCPositionView;
    public TextView mCameraSwitch;
    public TextView mCancel;
    public TextView mCancelSilence;
    public Context mContext;
    public DataCenter mDataCenter;
    public TextView mDeletePositionName;
    public TextView mDisconnect;
    public TextView mEditPositionName;
    public TextView mEnlargeCPositionView;
    public TextView mHint;
    public boolean mIsAnchor;
    public View mLineAdjustTeamFightCamp;
    public View mLineSetPerformer;
    public InterfaceC304590Bq2 mMuteManager;
    public LiveDialog mProgressDialog;
    public TextView mReport;
    public IRoom mRoom;
    public TextView mSendGift;
    public TextView mSetPerformer;
    public TextView mSetPositionName;
    public TextView mShowProfile;
    public TextView mSilence;
    public ILinkPlayerInfoBridge mTargetUser;
    public int mTargetUserPosition;
    public String requestPage;
    public int targetCamp;
    public int updateType;

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        com_bytedance_android_live_liveinteract_voicechat_dialog_LinkInRoomGuestManageDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
    }

    private void cameraOperation() {
        dismiss();
    }

    private void hideProgressDialog() {
        LiveDialog liveDialog = this.mProgressDialog;
        if (liveDialog != null && liveDialog.isShowing()) {
            this.mProgressDialog.dismiss();
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        InterfaceC304590Bq2 interfaceC304590Bq2 = this.mMuteManager;
        if (interfaceC304590Bq2 != null) {
            interfaceC304590Bq2.LIZ(this);
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.compositeDisposable.dispose();
        InterfaceC304590Bq2 interfaceC304590Bq2 = this.mMuteManager;
        if (interfaceC304590Bq2 != null) {
            interfaceC304590Bq2.LJII(this);
        }
    }

    private boolean isKtvOn() {
        IVoiceChatAdminService.Companion.getClass();
        if ((C313810CBs.LIZ() == null || !C313810CBs.LIZ().isKtvOn()) && !C309430Bxq.LJIJI()) {
            return false;
        }
        return true;
    }

    private void wannaSendGift() {
        dismiss();
        if (this.mDataCenter != null) {
            ((IMiddlewareGiftCoreService) ServiceManager.getService(IMiddlewareGiftCoreService.class)).openGiftDialog(this.mTargetUser.getUser());
        }
    }

    private void initTeamFightData() {
        int iLIZIZ = C308510BwM.LIZIZ(this.mTargetUserPosition);
        if (iLIZIZ == 1) {
            this.targetCamp = 2;
        } else {
            this.targetCamp = 1;
        }
        if (this.mTargetUser == null) {
            this.updateType = 2;
        } else {
            this.updateType = 1;
        }
        if (iLIZIZ == 1) {
            this.mAdjustTeamFightCamp.setText(C1621630sBy.LJJIII(R.string.__res_0x7f119362));
        } else {
            this.mAdjustTeamFightCamp.setText(C1621630sBy.LJJIII(R.string.__res_0x7f119363));
        }
    }

    private Boolean notEqualRoom() {
        boolean z;
        if ((C309430Bxq.LJJIJIL() && !C309430Bxq.LJIIZILJ()) || (C309430Bxq.LJIILL() && !LinkMicPlayMode.isEqualOnVoice(this.mRoom))) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    private void showAdjustPositionDialog() {
        C294320BYt.LIZ("order", C0C7H.LJIIJ().LJIIL(), false, this.isAdmin.booleanValue(), this.mTargetUserPosition);
        if (C309430Bxq.LJI() != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new AdjustGuestPositionDialog(this.mContext, C309430Bxq.LJ(), C309430Bxq.LJI().intValue(), this.mRoom, this.mTargetUserPosition));
        }
        dismiss();
    }

    private void showProfile() {
        dismiss();
        RxBus rxBusLIZJ = RxBus.LIZJ();
        UserProfileEvent userProfileEvent = new UserProfileEvent(this.mTargetUser.getUser());
        userProfileEvent.setClickUserPosition("pk_linked_audience");
        userProfileEvent.setReportSource("audience_audio");
        userProfileEvent.setReportType("data_card_linked_audience");
        userProfileEvent.setShowSendGift(true);
        rxBusLIZJ.LIZ(userProfileEvent);
    }

    private void showReport() {
        dismiss();
        ILinkPlayerInfoBridge iLinkPlayerInfoBridge = this.mTargetUser;
        if (iLinkPlayerInfoBridge != null && iLinkPlayerInfoBridge.getUser() != null) {
            IMiddlewareReportService iMiddlewareReportService = (IMiddlewareReportService) ServiceManager.getService(IMiddlewareReportService.class);
            ReportConstant$BusinessSource reportConstant$BusinessSource = ReportConstant$BusinessSource.NewProfile;
            IBaseUser user = this.mTargetUser.getUser();
            IRoom iRoom = this.mRoom;
            UserProfileEvent userProfileEvent = new UserProfileEvent(this.mTargetUser.getUser());
            userProfileEvent.setClickUserPosition("pk_linked_audience");
            userProfileEvent.setReportSource("audience_audio");
            userProfileEvent.setReportType("data_card_linked_audience");
            iMiddlewareReportService.reportWithUserProfileEvent(reportConstant$BusinessSource, user, iRoom, userProfileEvent);
        }
    }

    private Boolean disableUpdateActionNameAsVerfiy() {
        boolean z;
        C307130Bu8.e.getClass();
        if (C307120Bu7.LJII() && this.mTargetUserPosition == this.infoCenter.LJIIIZ()) {
            return Boolean.TRUE;
        }
        ILinkPlayerInfoBridge iLinkPlayerInfoBridge = this.mTargetUser;
        if (iLinkPlayerInfoBridge != null && iLinkPlayerInfoBridge.getUser() != null && this.mRoom != null && TextUtils.equals(this.mTargetUser.getUser().getIdString(), this.mRoom.getOwnerUserIdString())) {
            z = true;
        } else {
            z = false;
        }
        if (C307120Bu7.LJII() && this.mTargetUser != null && !z) {
            return Boolean.TRUE;
        }
        return Boolean.FALSE;
    }

    private void setPerformer() {
        boolean z;
        ILinkPlayerInfoBridge iLinkPlayerInfoBridge = this.mTargetUser;
        if (iLinkPlayerInfoBridge != null && iLinkPlayerInfoBridge.getUser() != null && this.mRoom != null) {
            if (this.mTargetUser.getThemedCompetitionRole() == ThemedCompetitionRole.PERFORMER.getValue()) {
                z = false;
            } else {
                z = true;
            }
            C307130Bu8.e.getClass();
            if (C307120Bu7.LIZLLL() != null) {
                C307120Bu7.LIZLLL().U7(this.mRoom.getRoomId(), this.mTargetUser.getUser().getIdString(), z);
            }
            dismiss();
        }
    }

    private void showAddPositionNameDialog() {
        dismiss();
        int userPosition = this.mTargetUserPosition;
        if (userPosition == -1) {
            userPosition = this.mTargetUser.getUserPosition();
        }
        TeamFightContext.j.getClass();
        if (C306630BtK.LJIIIIZZ()) {
            ToastUtil.centerToast(R.string.__res_0x7f11b0e0);
            return;
        }
        if (!this.mTargetUser.isEnlarged() && C297810Bf6.LJI(this.mTargetUser.getUser().getIdString()) && C297810Bf6.LIZLLL()) {
            ToastUtil.centerToast(R.string.__res_0x7f11a0db);
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new InputPositionNameDialog(this.mContext, userPosition, this.mRoom, "", true, true));
        dismiss();
        C294320BYt.LIZ("name", C0C7H.LJIIJ().LJIIL(), false, this.isAdmin.booleanValue(), this.mTargetUserPosition);
    }

    private void showEditPositionNameDialog() {
        if (!this.mTargetUser.isEnlarged() && C297810Bf6.LJI(this.mTargetUser.getUser().getIdString()) && C297810Bf6.LIZLLL()) {
            ToastUtil.centerToast(R.string.__res_0x7f11a0db);
            return;
        }
        int userPosition = this.mTargetUserPosition;
        if (userPosition == -1) {
            userPosition = this.mTargetUser.getUserPosition();
        }
        notEqualRoom().booleanValue();
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new EditLinkmicPositionDialog(this.mContext, this.mIsAnchor, this.mTargetUser.getUserPosition(), this.mRoom, true, Boolean.valueOf(this.mTargetUser.isEnlarged()), Boolean.FALSE));
        C294320BYt.LIZJ(userPosition, false, false, this.isAdmin.booleanValue());
        dismiss();
    }

    private void showEnlargeCPositionItem() {
        boolean z;
        String idString;
        if (this.mContext == null) {
            return;
        }
        if (C309430Bxq.LJI().intValue() == 27) {
            z = true;
        } else {
            z = false;
        }
        Boolean boolValueOf = Boolean.valueOf(z);
        ILinkPlayerInfoBridge iLinkPlayerInfoBridge = this.mTargetUser;
        if (iLinkPlayerInfoBridge != null && iLinkPlayerInfoBridge.getUser() != null && this.mTargetUser.getUser().getIdString() != null) {
            idString = this.mTargetUser.getUser().getIdString();
        } else {
            idString = null;
        }
        EnlargeCPositionHelper.LIZIZ(this.mContext, boolValueOf.booleanValue(), this.mRoom, idString, this.compositeDisposable, new InterfaceC287750B9m() { // from class: X.0Bq3
            @Override // X.InterfaceC287750B9m
            public final void onFinish() {
                this.LIZ.dismiss();
            }
        });
    }

    private void updateTeamFightCamp() {
        InterfaceC306620BtJ interfaceC306620BtJ;
        InterfaceC1702506eq interfaceC1702506eq;
        C306630BtK c306630BtK = TeamFightContext.j;
        c306630BtK.getClass();
        if (C306630BtK.LJ()) {
            c306630BtK.getClass();
            TeamFightContext teamFightContextLIZJ = C306630BtK.LIZJ();
            if (teamFightContextLIZJ != null && (interfaceC1702506eq = (InterfaceC1702506eq) teamFightContextLIZJ.c.LIZ(teamFightContextLIZJ, TeamFightContext.k[0])) != null) {
                interfaceC306620BtJ = (InterfaceC306620BtJ) interfaceC1702506eq.getValue();
            } else {
                interfaceC306620BtJ = null;
            }
            Objects.requireNonNull(interfaceC306620BtJ);
            interfaceC306620BtJ.updateTeamFightCamp(this.updateType, this.targetCamp, this.mTargetUserPosition, this.mTargetUser.getUser().getIdString());
        } else {
            ToastUtil.centerToast(C1621630sBy.LJJIII(R.string.__res_0x7f119364));
        }
        dismiss();
    }

    private void adjustSendGift4DH() {
        if (this.mTargetUser == null) {
            return;
        }
        UIUtils.setViewVisibility(this.mSendGift, 8);
        if (!this.mIsAnchor && !((IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class)).user().isTalkRoomAdmin() && TextUtils.equals(this.mTargetUser.getUser().getIdString(), ((IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class)).user().getCurrentUser().getIdString())) {
            UIUtils.setViewVisibility(this.mShowProfile, 8);
            UIUtils.setViewVisibility(this.mHint, 8);
            return;
        }
        UIUtils.setViewVisibility(this.mHint, 0);
        if (TextUtils.equals(this.mTargetUser.getUser().getIdString(), ((IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class)).user().getCurrentUser().getIdString())) {
            UIUtils.setText(this.mHint, C1621630sBy.LJJIII(R.string.__res_0x7f11a21a));
        } else {
            UIUtils.setText(this.mHint, C1621630sBy.LJJIIJ(R.string.__res_0x7f11a219, ILinkPlayerInfoBridgeKt.getUserNameWithCut(this.mTargetUser.getUser().getNickName())));
        }
    }

    private void deletePositionName() {
        if (!this.mTargetUser.isEnlarged() && C297810Bf6.LJI(this.mTargetUser.getUser().getIdString()) && C297810Bf6.LIZLLL()) {
            ToastUtil.centerToast(R.string.__res_0x7f11a0db);
            return;
        }
        if (this.mRoom == null) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        String str = this.mActiveName;
        if (str == null) {
            str = "";
        }
        if (!disableUpdateActionNameAsVerfiy().booleanValue()) {
            this.infoCenter.LJJIIZI(this.mTargetUserPosition);
        }
        C294320BYt.LJ(this.mTargetUserPosition, str, false, this.isAdmin.booleanValue());
        Single<AbstractC19783912Ly> positionAttribute = ((LinkApi) LiveClient.get().getService(LinkApi.class)).setPositionAttribute(this.mRoom.getId(), this.mTargetUserPosition, "");
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        this.compositeDisposable.add(positionAttribute.compose(new C945080aal()).subscribe(new AConsumerS3S0100100_6(this, jCurrentTimeMillis, 3), new AConsumerS3S0100100_6(this, jCurrentTimeMillis, 4)));
    }

    private void silence() {
        if (this.mMuteManager == null) {
            dismiss();
            return;
        }
        if (this.mIsAnchor) {
            showProgressDialog(R.string.__res_0x7f11a41e);
            TalkRoomLogUtils.LJJII(null, this.requestPage, "", C309430Bxq.LJJLIIIJJI(this.mTargetUser.getUser().getIdString()));
            this.mMuteManager.LJIIIIZZ(this.mTargetUser.getUser().getIdString());
            return;
        }
        if (((IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class)).user().isTalkRoomAdmin() && !TextUtils.equals(this.mTargetUser.getUser().getIdString(), ((IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class)).user().getCurrentUserIdStr())) {
            showProgressDialog(R.string.__res_0x7f11a41e);
            TalkRoomLogUtils.LJJII(null, this.requestPage, "", C309430Bxq.LJJLIIIJJI(this.mTargetUser.getUser().getIdString()));
            this.mMuteManager.LJIIIIZZ(this.mTargetUser.getUser().getIdString());
        } else {
            if (TextUtils.equals(this.mTargetUser.getUser().getIdString(), ((IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class)).user().getCurrentUserIdStr())) {
                TalkRoomLogUtils.LJJII(null, this.requestPage, "", C309430Bxq.LJJLIIIJJI(this.mTargetUser.getUser().getIdString()));
                if (!this.mMuteManager.LIZLLL()) {
                    ToastUtil.centerToast(R.string.__res_0x7f11a210);
                    return;
                } else {
                    if (!this.mMuteManager.LJFF(false)) {
                        return;
                    }
                    showProgressDialog(R.string.__res_0x7f11a41e);
                    this.mMuteManager.LJ("self_panel", null);
                    return;
                }
            }
            showAdminExceptionToast(TalkRoomOperate.SILENCE);
        }
    }

    private void unsilence() {
        String currentUserIdStr = ((IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class)).user().getCurrentUserIdStr();
        if (this.mMuteManager == null) {
            dismiss();
            return;
        }
        if (this.mIsAnchor) {
            showProgressDialog(R.string.__res_0x7f11a421);
            String str = this.requestPage;
            isKtvOn();
            TalkRoomLogUtils.LJJIFFI(str, C309430Bxq.LJJLIIIJJI(this.mTargetUser.getUser().getIdString()), "");
            this.mMuteManager.LJI(this.mTargetUser.getUser().getIdString(), null);
            return;
        }
        if (((IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class)).user().isTalkRoomAdmin() && !TextUtils.equals(this.mTargetUser.getUser().getIdString(), currentUserIdStr)) {
            showProgressDialog(R.string.__res_0x7f11a421);
            String str2 = this.requestPage;
            isKtvOn();
            TalkRoomLogUtils.LJJIFFI(str2, C309430Bxq.LJJLIIIJJI(this.mTargetUser.getUser().getIdString()), "");
            this.mMuteManager.LJI(this.mTargetUser.getUser().getIdString(), null);
            return;
        }
        if (TextUtils.equals(this.mTargetUser.getUser().getIdString(), currentUserIdStr)) {
            String str3 = this.requestPage;
            isKtvOn();
            TalkRoomLogUtils.LJJIFFI(str3, C309430Bxq.LJJLIIIJJI(this.mTargetUser.getUser().getIdString()), "");
            if (!this.mMuteManager.LIZLLL()) {
                ToastUtil.centerToast(R.string.__res_0x7f11a210);
                return;
            } else if (this.mMuteManager.LJFF(true)) {
                showProgressDialog(R.string.__res_0x7f11a421);
                this.mMuteManager.LIZJ("self_panel", false, null, true);
                return;
            } else {
                ToastUtil.centerToast(R.string.__res_0x7f119ad3);
                return;
            }
        }
        showAdminExceptionToast(TalkRoomOperate.UNSILENCE);
    }

    private void wannaDisconnect() {
        String strLJJIII;
        ACListenerS535S0100000_6 aCListenerS535S0100000_6;
        String strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f11a1f1);
        String strLJJIII3 = C1621630sBy.LJJIII(R.string.__res_0x7f11921e);
        String strLJJIII4 = null;
        if (this.mIsAnchor) {
            strLJJIII = C1621630sBy.LJJIIJ(R.string.__res_0x7f11a412, ILinkPlayerInfoBridgeKt.getUserNameWithCut(this.mTargetUser.getUser().getNickName()));
            if (isKtvOn()) {
                strLJJIII4 = C1621630sBy.LJJIII(R.string.__res_0x7f11a2bc);
            }
            aCListenerS535S0100000_6 = new ACListenerS535S0100000_6(this, 47);
        } else if (!TextUtils.equals(((IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class)).user().getCurrentUserIdStr(), this.mTargetUser.getUser().getIdString()) && ((IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class)).user().isTalkRoomAdmin()) {
            strLJJIII = C1621630sBy.LJJIIJ(R.string.__res_0x7f11a412, ILinkPlayerInfoBridgeKt.getUserNameWithCut(this.mTargetUser.getUser().getNickName()));
            if (isKtvOn()) {
                strLJJIII4 = C1621630sBy.LJJIII(R.string.__res_0x7f11a2bc);
            }
            aCListenerS535S0100000_6 = new ACListenerS535S0100000_6(this, 48);
        } else if (TextUtils.equals(((IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class)).user().getCurrentUserIdStr(), this.mTargetUser.getUser().getIdString())) {
            if (isKtvOn()) {
                strLJJIII4 = C1621630sBy.LJJIII(R.string.__res_0x7f11a2c9);
            }
            strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11a415);
            aCListenerS535S0100000_6 = new ACListenerS535S0100000_6(this, 49);
        } else {
            showAdminExceptionToast(TalkRoomOperate.DISCONNECT);
            return;
        }
        if (isKtvOn() && !TextUtils.isEmpty(strLJJIII4)) {
            LiveDialog.Builder builder = new LiveDialog.Builder(getContext(), 0);
            C297850BfA c297850BfA = builder.LIZ;
            c297850BfA.LIZ = 5;
            c297850BfA.LJIIJ = false;
            c297850BfA.LIZJ = strLJJIII;
            c297850BfA.LIZLLL = strLJJIII4;
            builder.LIZJ(0, strLJJIII2, aCListenerS535S0100000_6);
            builder.LIZJ(1, strLJJIII3, new ACListenerS201S0000000_6(7));
            builder.LJII();
            return;
        }
        C07KC c07kc = new C07KC(getContext());
        c07kc.LIZIZ = strLJJIII;
        c07kc.LIZ(strLJJIII2, aCListenerS535S0100000_6);
        c07kc.LIZIZ(strLJJIII3, new ACListenerS201S0000000_6(8));
        c07kc.LIZJ();
    }

    /* JADX WARN: Removed duplicated region for block: B:132:0x03fd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void initViews() {
        /*
            Method dump skipped, instructions count: 1090
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.voicechat.dialog.LinkInRoomGuestManageDialog.initViews():void");
    }

    public LinkInRoomGuestManageDialog setParams(String str) {
        this.requestPage = str;
        return this;
    }

    private boolean addCPositionItemIfNeeded(boolean z) {
        boolean z2;
        if (this.mTargetUser == null || ((!(z2 = this.mIsAnchor) && !z) || !C309430Bxq.LJJIIZ(z2, z) || C309430Bxq.LJ() != 5)) {
            return false;
        }
        if (!LinkMicPlayMode.isEqualOnVoice(this.mRoom) && TextUtils.equals(this.mTargetUser.getUser().getIdString(), this.mRoom.getOwnerUserIdString()) && C309430Bxq.LIZIZ() == null) {
            return false;
        }
        return true;
    }

    private void showAdminExceptionToast(TalkRoomOperate talkRoomOperate) {
        if (((IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class)).user().isAdmin()) {
            ToastUtil.centerToast(R.string.__res_0x7f118dff);
        } else {
            ToastUtil.centerToast(R.string.__res_0x7f1199f6);
        }
        C0CB7.LJLLLL(talkRoomOperate);
    }

    private void showProgressDialog(int i) {
        if (this.mProgressDialog == null) {
            LiveDialog.Builder builder = new LiveDialog.Builder(getContext(), 2);
            builder.LJFF(i);
            builder.LIZ.LJIIJ = false;
            this.mProgressDialog = builder.LIZ();
        }
        if (!this.mProgressDialog.isShowing()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(this.mProgressDialog);
        }
    }

    private void tryKickOut(IBaseUser iBaseUser) {
        IVoiceChatAdminService.Companion.getClass();
        IVoiceChatAdminService iVoiceChatAdminServiceLIZ = C313810CBs.LIZ();
        if (iVoiceChatAdminServiceLIZ != null && iBaseUser != null) {
            iVoiceChatAdminServiceLIZ.kickOut(iBaseUser);
        } else {
            if (!C309430Bxq.LJIJI() || iBaseUser == null || ServiceManager.getService(IKtvService.class) == null) {
                return;
            }
            ((IKtvService) ServiceManager.getService(IKtvService.class)).kickOut(iBaseUser);
        }
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d39b6, (ViewGroup) null));
        Window window = getWindow();
        if (window != null) {
            window.setGravity(80);
            window.setLayout(-1, -2);
        }
        this.isAdmin = Boolean.valueOf(((IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class)).user().isTalkRoomAdmin());
        initViews();
        initTeamFightData();
    }

    @Override // X.InterfaceC313970CCi
    public void onMuteSuccess(String str) {
        if (TextUtils.equals(str, ((IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class)).user().getCurrentUserIdStr())) {
            ToastUtil.centerToast(C1621630sBy.LJJIII(R.string.__res_0x7f11b257));
        } else {
            String userSimpleNameById = getUserSimpleNameById(str, 10);
            if (!TextUtils.isEmpty(userSimpleNameById)) {
                ToastUtil.centerToast(C1621630sBy.LJJIIJ(R.string.__res_0x7f11b256, userSimpleNameById));
            }
        }
        hideProgressDialog();
        dismiss();
    }

    @Override // X.InterfaceC313970CCi
    public void onUnMuteSuccess(String str) {
        if (TextUtils.equals(str, ((IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class)).user().getCurrentUserIdStr())) {
            ToastUtil.centerToast(C1621630sBy.LJJIII(R.string.__res_0x7f11b25e));
        } else {
            String userSimpleNameById = getUserSimpleNameById(str, 10);
            if (!TextUtils.isEmpty(userSimpleNameById)) {
                ToastUtil.centerToast(C1621630sBy.LJJIIJ(R.string.__res_0x7f11b25d, userSimpleNameById));
            }
        }
        hideProgressDialog();
        dismiss();
    }

    public void com_bytedance_android_live_liveinteract_voicechat_dialog_LinkInRoomGuestManageDialog__onClick$___twin___(View view) {
        int i;
        int id = view.getId();
        if (id == R.id.ybx) {
            silence();
            return;
        }
        if (id == R.id.c2p) {
            unsilence();
            return;
        }
        if (id == R.id.f7l) {
            if (TextUtils.equals(((IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class)).user().getCurrentUserIdStr(), this.mTargetUser.getUser().getIdString()) && C302690Bmy.LIZJ(this.mIsAnchor)) {
                dismiss();
                C0C62 c0c62LJIIIIZZ = C309360Bxj.LJIIIIZZ(0L, this.mDataCenter);
                if (c0c62LJIIIIZZ != null && c0c62LJIIIIZZ.LJJ().getValue() != null) {
                    i = c0c62LJIIIIZZ.LJJ().getValue().LJJIII().LIZ;
                } else {
                    i = 5;
                }
                TalkRoomFeedbackDialog.newInstance(i, this.mIsAnchor, this.requestPage).show(C1295704vQ.LIZIZ(getContext()).getSupportFragmentManager(), TalkRoomFeedbackDialog.TAG);
                return;
            }
            wannaDisconnect();
            return;
        }
        if (id == R.id.xsb) {
            wannaSendGift();
            return;
        }
        if (id == R.id.v2z) {
            showReport();
            return;
        }
        if (id == R.id.x_9_res_0x7f0a9ecd) {
            showProfile();
            return;
        }
        if (id == R.id.b5b) {
            dismiss();
            return;
        }
        if (id == R.id.c1a) {
            cameraOperation();
            return;
        }
        if (id == R.id.xv4) {
            ILinkPlayerInfoBridge iLinkPlayerInfoBridge = this.mTargetUser;
            if (iLinkPlayerInfoBridge != null && iLinkPlayerInfoBridge.getUser() != null) {
                setCPosition(!((Boolean) view.getTag()).booleanValue(), this.mTargetUser.getUser().getIdString());
            }
            dismiss();
            return;
        }
        if (id == R.id.hqt) {
            showEnlargeCPositionItem();
            return;
        }
        if (id == R.id.xv9) {
            showAddPositionNameDialog();
            return;
        }
        if (id == R.id.hg9) {
            showEditPositionNameDialog();
            return;
        }
        if (id == R.id.fvd) {
            deletePositionName();
            return;
        }
        if (id == R.id._7f_res_0x7f0a058e) {
            showAdjustPositionDialog();
        } else if (id == R.id.xv8) {
            setPerformer();
        } else {
            if (id != R.id._7j_res_0x7f0a0592) {
                return;
            }
            updateTeamFightCamp();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$wannaDisconnect$2(DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        tryKickOut(this.mTargetUser.getUser());
        dismiss();
    }

    public static void com_bytedance_android_live_liveinteract_voicechat_dialog_LinkInRoomGuestManageDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(LinkInRoomGuestManageDialog linkInRoomGuestManageDialog, View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            com_bytedance_android_live_liveinteract_voicechat_dialog_LinkInRoomGuestManageDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(linkInRoomGuestManageDialog, view);
        } else {
            OperateMonitor.onClick(view, linkInRoomGuestManageDialog.getClass().getName());
            com_bytedance_android_live_liveinteract_voicechat_dialog_LinkInRoomGuestManageDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(linkInRoomGuestManageDialog, view);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$deletePositionName$0(long j, AbstractC19783912Ly abstractC19783912Ly) throws JSONException {
        TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
        long j2 = this.mTargetUserPosition;
        String str = abstractC19783912Ly.logId;
        talkRoomBusinessFullLinkMonitor.getClass();
        TalkRoomBusinessFullLinkMonitor.LJLLI(j2, j, "", str);
        ToastUtil.centerToast(R.string.__res_0x7f11a0da);
        dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$deletePositionName$1(long j, Throwable th) throws JSONException {
        TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
        long j2 = this.mTargetUserPosition;
        talkRoomBusinessFullLinkMonitor.getClass();
        TalkRoomBusinessFullLinkMonitor.LJLL(j2, j, "", th);
        ExceptionUtils.handleException(this.mContext, th);
    }

    private void setCPosition(boolean z, String str) {
        IRoom iRoom = this.mRoom;
        if (iRoom == null) {
            return;
        }
        C310040Byp.LIZIZ(getContext(), iRoom.getRoomId(), z, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$wannaDisconnect$3(DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        if (((IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class)).user().isTalkRoomAdmin()) {
            tryKickOut(this.mTargetUser.getUser());
            dismiss();
        } else {
            showAdminExceptionToast(TalkRoomOperate.DISCONNECT);
        }
    }

    @Override // X.InterfaceC313970CCi
    public void onMuteFailed(String str, Throwable th) throws Resources.NotFoundException {
        hideProgressDialog();
        if (th instanceof ApiServerException) {
            String prompt = ((ApiServerException) th).getPrompt();
            if (!TextUtils.isEmpty(prompt)) {
                ToastUtil.centerToast(prompt);
                return;
            }
        }
        ExceptionUtils.handleException(getContext(), th, R.string.__res_0x7f11a233);
    }

    @Override // X.InterfaceC313970CCi
    public void onUnMuteFailed(String str, Throwable th) throws Resources.NotFoundException {
        hideProgressDialog();
        if (th instanceof ApiServerException) {
            String prompt = ((ApiServerException) th).getPrompt();
            if (!TextUtils.isEmpty(prompt)) {
                ToastUtil.centerToast(prompt);
                return;
            }
        }
        if (th != null && (th instanceof ApiServerException) && ((ApiException) th).getErrorCode() == 4004468) {
            return;
        }
        ExceptionUtils.handleException(getContext(), th, R.string.__res_0x7f11a235);
    }

    public static void com_bytedance_android_live_liveinteract_voicechat_dialog_LinkInRoomGuestManageDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(LinkInRoomGuestManageDialog linkInRoomGuestManageDialog, View view) {
        String simpleName;
        linkInRoomGuestManageDialog.com_bytedance_android_live_liveinteract_voicechat_dialog_LinkInRoomGuestManageDialog__onClick$___twin___(view);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(linkInRoomGuestManageDialog.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.voi1.di.LinkInRoomGuestManageDialog", "com_bytedance_android_live_liveinteract_voicechat_dialog_LinkInRoomGuestManageDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    private String getUserSimpleNameById(String str, int i) {
        ILinkUserInfoCenter<ILinkPlayerInfoBridge> linkUserInfoCenter;
        IBaseUser iBaseUserH;
        IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
        if (iInteractService == null || (linkUserInfoCenter = iInteractService.getLinkUserInfoCenter()) == null || (iBaseUserH = linkUserInfoCenter.H(str)) == null) {
            return "";
        }
        if (iBaseUserH.getNickName().length() > i) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(iBaseUserH.getNickName().substring(0, i));
            sb.append("...");
            return StringBuilderCache.release(sb);
        }
        return iBaseUserH.getNickName();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$wannaDisconnect$4(DialogInterface dialogInterface, int i) {
        String str = this.requestPage;
        isKtvOn();
        TalkRoomLogUtils.LJJIII(str, C309430Bxq.LJJLIIIJJI(this.mTargetUser.getUser().getIdString()));
        dialogInterface.dismiss();
        if (this.mDataCenter != null) {
            C304610Bq4 c304610Bq4 = new C304610Bq4(5);
            if ("seat".equals(this.requestPage)) {
                c304610Bq4.LIZIZ = 201;
            } else if ("bottom".equals(this.requestPage)) {
                c304610Bq4.LIZIZ = 202;
            }
            this.mDataCenter.lambda$put$1("cmd_interact_state_change", c304610Bq4);
        }
        dismiss();
    }

    public LinkInRoomGuestManageDialog(Context context, DataCenter dataCenter, ILinkPlayerInfoBridge iLinkPlayerInfoBridge, boolean z) {
        super(context, true);
        this.mActiveName = "";
        this.mTargetUserPosition = -1;
        this.requestPage = "";
        this.isAdmin = Boolean.FALSE;
        this.targetCamp = -1;
        this.updateType = 0;
        this.compositeDisposable = new CompositeDisposable();
        this.infoCenter = (LinkUserInfoCenterV2) ((IInteractService) ServiceManager.getService(IInteractService.class)).getLinkUserInfoCenter();
        this.mDataCenter = dataCenter;
        this.mIsAnchor = z;
        this.mContext = context;
        this.mRoom = (IRoom) dataCenter.get("data_room");
        this.mTargetUser = iLinkPlayerInfoBridge;
        this.mTargetUserPosition = iLinkPlayerInfoBridge.getUserPosition();
        IVoiceChatAdminService.Companion.getClass();
        if (C313810CBs.LIZ() != null) {
            this.mMuteManager = C313810CBs.LIZ().muteManager();
        } else {
            if (!C309430Bxq.LJIJI() || ServiceManager.getService(IKtvService.class) == null || !(((IKtvService) ServiceManager.getService(IKtvService.class)).muteManager() instanceof InterfaceC304590Bq2)) {
                return;
            }
            this.mMuteManager = (InterfaceC304590Bq2) ((IKtvService) ServiceManager.getService(IKtvService.class)).muteManager();
        }
    }
}
