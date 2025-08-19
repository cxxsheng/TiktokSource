package com.bytedance.android.live.liveinteract.videotalk.dialog;

import X.AbstractC19783912Ly;
import X.C07KC;
import X.C0BP5;
import X.C0BSG;
import X.C0C5O;
import X.C0C7K;
import X.C0CB7;
import X.C0Q6W;
import X.C0XNL;
import X.C1295704vQ;
import X.C1472005il;
import X.C1621630sBy;
import X.C1637570sbg;
import X.C294320BYt;
import X.C294890BaO;
import X.C297630Beo;
import X.C297810Bf6;
import X.C302690Bmy;
import X.C306470Bt4;
import X.C306480Bt5;
import X.C306630BtK;
import X.C306940Btp;
import X.C307120Bu7;
import X.C307130Bu8;
import X.C308510BwM;
import X.C309360Bxj;
import X.C309430Bxq;
import X.C310040Byp;
import X.C312800C7v;
import X.C313420CAf;
import X.C313810CBs;
import X.C945080aal;
import X.InterfaceC1162204Zt;
import X.InterfaceC297550Beg;
import X.InterfaceC304590Bq2;
import X.InterfaceC306620BtJ;
import X.InterfaceC309910Byc;
import X.InterfaceC309940Byf;
import X.InterfaceC311130C1k;
import Y.ACListenerS535S0100000_6;
import Y.AConsumerS94S0100000_6;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.utils.DataCenterMiddlewareExKt;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.dialog.AdjustGuestPositionDialog;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.dialog.InputPositionNameDialog;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.dialog.TalkRoomFeedbackDialog;
import com.bytedance.android.live.liveinteract.plantform.api.LinkApi;
import com.bytedance.android.live.liveinteract.plantform.core.LinkUserInfoCenterV2;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils;
import com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomOperate;
import com.bytedance.android.live.liveinteract.revenue.fight.TeamFightContext;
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
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.schema.interfaces.IBaseLiveActionHandler;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.interact.data.LinkmicAIGuestType;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import io.reactivex.Single;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS35S0100100_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class VideoTalkRoomManageDialog extends BaseLiveDialog implements View.OnClickListener {
    public CompositeDisposable compositeDisposable;
    public final DataCenter dataCenter;
    public final LinkUserInfoCenterV2 infoCenter;
    public boolean isAdmin;
    public boolean isCameraOpen;
    public String mActiveName;
    public TextView mAddLinkTime;
    public TextView mAdjustGuestPosition;
    public TextView mAdjustTeamFight;
    public TextView mCancel;
    public TextView mCancelSilence;
    public TextView mDeletePositionName;
    public TextView mDisconnect;
    public TextView mEditPositionName;
    public TextView mHint;
    public final boolean mIsAnchor;
    public TextView mReport;
    public TextView mSendGift;
    public TextView mSetPositionName;
    public TextView mShowProfile;
    public TextView mSilence;
    public TextView mSwitchCamera;
    public ILinkPlayerInfoBridge mTargetUser;
    public int mTargetUserPosition;
    public String requestPage;
    public final IRoom room;
    public TextView setCPositionView;
    public int targetCamp;
    public ILinkPlayerInfoBridge targetUser;
    public int updateType;
    public final String userId;

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        com_bytedance_android_live_liveinteract_videotalk_dialog_VideoTalkRoomManageDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
    }

    public final CompositeDisposable getCompositeDisposable() {
        return this.compositeDisposable;
    }

    public final DataCenter getDataCenter() {
        return this.dataCenter;
    }

    public final LinkUserInfoCenterV2 getInfoCenter() {
        return this.infoCenter;
    }

    public final ILinkPlayerInfoBridge getTargetUser() {
        return this.targetUser;
    }

    public final String getUserId() {
        return this.userId;
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        CompositeDisposable compositeDisposable = this.compositeDisposable;
        if (compositeDisposable != null) {
            compositeDisposable.dispose();
        }
    }

    @Override // com.bytedance.android.livesdk.common.BaseLiveDialog, android.app.Dialog
    public void onStart() {
        INVOKESPECIAL_com_bytedance_android_live_liveinteract_videotalk_dialog_VideoTalkRoomManageDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
        C0BP5.LIZIZ(getWindow(), -2, 6);
    }

    private final boolean notEqualRoom() {
        if (!C309430Bxq.LJJIJIL() || C309430Bxq.LJIIZILJ()) {
            if (C309430Bxq.LJIILL() && !LinkMicPlayMode.isEqualOnVoice(this.room)) {
                return true;
            }
            return false;
        }
        return true;
    }

    private final void initTeamFightData() {
        String idString;
        int i;
        String strLJJIII;
        IBaseUser user;
        ILinkPlayerInfoBridge iLinkPlayerInfoBridge = this.targetUser;
        if (iLinkPlayerInfoBridge == null || (user = iLinkPlayerInfoBridge.getUser()) == null || (idString = user.getIdString()) == null) {
            idString = "";
        }
        int iLIZJ = C308510BwM.LIZJ(idString);
        if (iLIZJ == 1) {
            i = 2;
        } else {
            i = 1;
        }
        this.targetCamp = i;
        this.updateType = 1;
        TextView textView = (TextView) findViewById(R.id._7j_res_0x7f0a0592);
        if (iLIZJ == 1) {
            strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f119362);
        } else {
            strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f119363);
        }
        textView.setText(strLJJIII);
    }

    private final void showProfile() {
        IBaseUser user;
        dismiss();
        RxBus rxBusLIZJ = RxBus.LIZJ();
        ILinkPlayerInfoBridge iLinkPlayerInfoBridge = this.mTargetUser;
        if (iLinkPlayerInfoBridge != null) {
            user = iLinkPlayerInfoBridge.getUser();
        } else {
            user = null;
        }
        UserProfileEvent userProfileEvent = new UserProfileEvent(user);
        userProfileEvent.setClickUserPosition("pk_linked_audience");
        userProfileEvent.setReportSource("audience_audio");
        userProfileEvent.setReportType("data_card_linked_audience");
        userProfileEvent.setShowSendGift(true);
        rxBusLIZJ.LIZ(userProfileEvent);
    }

    private final boolean disableUpdateActionNameAsVerify() {
        String idString;
        IBaseUser user;
        Integer numValueOf;
        Integer numValueOf2;
        C307130Bu8.e.getClass();
        String ownerUserIdString = null;
        if (C307120Bu7.LJII()) {
            ILinkPlayerInfoBridge iLinkPlayerInfoBridge = this.targetUser;
            if (iLinkPlayerInfoBridge != null) {
                numValueOf = Integer.valueOf(iLinkPlayerInfoBridge.getUserPosition());
            } else {
                numValueOf = null;
            }
            LinkUserInfoCenterV2 linkUserInfoCenterV2 = this.infoCenter;
            if (linkUserInfoCenterV2 != null) {
                numValueOf2 = Integer.valueOf(linkUserInfoCenterV2.LJIIIZ());
            } else {
                numValueOf2 = null;
            }
            if (Intrinsics.areEqual(numValueOf, numValueOf2)) {
                return true;
            }
        }
        ILinkPlayerInfoBridge iLinkPlayerInfoBridge2 = this.targetUser;
        if (iLinkPlayerInfoBridge2 != null && (user = iLinkPlayerInfoBridge2.getUser()) != null) {
            idString = user.getIdString();
        } else {
            idString = null;
        }
        IRoom iRoom = this.room;
        if (iRoom != null) {
            ownerUserIdString = iRoom.getOwnerUserIdString();
        }
        boolean zAreEqual = Intrinsics.areEqual(idString, ownerUserIdString);
        if (C307120Bu7.LJII() && !zAreEqual) {
            return true;
        }
        return false;
    }

    private final void setPerformer() {
        Integer numValueOf;
        boolean z;
        String idString;
        IBaseUser user;
        ILinkPlayerInfoBridge iLinkPlayerInfoBridge = this.targetUser;
        if (iLinkPlayerInfoBridge != null) {
            numValueOf = Integer.valueOf(iLinkPlayerInfoBridge.getThemedCompetitionRole());
        } else {
            numValueOf = null;
        }
        int value = ThemedCompetitionRole.PERFORMER.getValue();
        if (numValueOf != null && numValueOf.intValue() == value) {
            z = false;
        } else {
            ThemedCompetitionRole.CONTESTANT.getValue();
            if (numValueOf != null) {
                numValueOf.intValue();
            }
            z = true;
        }
        C307130Bu8.e.getClass();
        InterfaceC311130C1k interfaceC311130C1kLIZLLL = C307120Bu7.LIZLLL();
        if (interfaceC311130C1kLIZLLL != null) {
            long id = this.room.getId();
            ILinkPlayerInfoBridge iLinkPlayerInfoBridge2 = this.targetUser;
            if (iLinkPlayerInfoBridge2 == null || (user = iLinkPlayerInfoBridge2.getUser()) == null || (idString = user.getIdString()) == null) {
                idString = "";
            }
            interfaceC311130C1kLIZLLL.U7(id, idString, z);
        }
    }

    private final void showAddLinkTimePanel() {
        IBaseUser user;
        String idString;
        String idString2;
        IBaseUser user2;
        String str = C0Q6W.LJIILIIL().addTimeSchema;
        ILinkPlayerInfoBridge iLinkPlayerInfoBridge = this.targetUser;
        if (iLinkPlayerInfoBridge != null && (user = iLinkPlayerInfoBridge.getUser()) != null && (idString = user.getIdString()) != null) {
            if (!TextUtils.isEmpty(str)) {
                ((IBaseLiveActionHandler) ServiceManager.LJIIJ(IBaseLiveActionHandler.class)).handle(getContext(), C1472005il.LIZIZ(str, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("to_user_id", idString))));
            }
            ILinkPlayerInfoBridge iLinkPlayerInfoBridge2 = this.targetUser;
            if (iLinkPlayerInfoBridge2 == null || (user2 = iLinkPlayerInfoBridge2.getUser()) == null || (idString2 = user2.getIdString()) == null) {
                idString2 = "";
            }
            C306940Btp.LIZ(idString2);
        }
    }

    private final void showAdjustGuestPositionPanel() {
        Integer numValueOf;
        int userPosition = this.mTargetUserPosition;
        if (userPosition == -1) {
            ILinkPlayerInfoBridge iLinkPlayerInfoBridge = this.targetUser;
            if (iLinkPlayerInfoBridge != null) {
                userPosition = iLinkPlayerInfoBridge.getUserPosition();
                numValueOf = Integer.valueOf(userPosition);
            } else {
                numValueOf = null;
            }
        } else {
            numValueOf = Integer.valueOf(userPosition);
        }
        Integer numLJI = C309430Bxq.LJI();
        if (numLJI != null) {
            int iIntValue = numLJI.intValue();
            if (numValueOf != null) {
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new AdjustGuestPositionDialog(context, C309430Bxq.LJ(), iIntValue, this.room, numValueOf.intValue()));
            }
            dismiss();
        }
        if (numValueOf != null) {
            int iIntValue2 = numValueOf.intValue();
            C294320BYt.LIZ("order", true, C294320BYt.LJFF(iIntValue2), this.isAdmin, iIntValue2);
        }
    }

    private final void showEditPositionNameDialog() {
        String idString;
        ILinkPlayerInfoBridge iLinkPlayerInfoBridge = this.targetUser;
        if (iLinkPlayerInfoBridge == null) {
            return;
        }
        Intrinsics.checkNotNull(iLinkPlayerInfoBridge);
        if (!iLinkPlayerInfoBridge.isEnlarged()) {
            ILinkPlayerInfoBridge iLinkPlayerInfoBridge2 = this.targetUser;
            Intrinsics.checkNotNull(iLinkPlayerInfoBridge2);
            IBaseUser user = iLinkPlayerInfoBridge2.getUser();
            if (user != null) {
                idString = user.getIdString();
            } else {
                idString = null;
            }
            if (C297810Bf6.LJI(idString) && C297810Bf6.LIZLLL()) {
                ToastUtil.centerToast(R.string.__res_0x7f11a0db);
                return;
            }
        }
        ILinkPlayerInfoBridge iLinkPlayerInfoBridge3 = this.targetUser;
        if (iLinkPlayerInfoBridge3 != null) {
            int userPosition = iLinkPlayerInfoBridge3.getUserPosition();
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new InputPositionNameDialog(context, userPosition, this.room, this.mActiveName, true, false));
        }
        dismiss();
        ILinkPlayerInfoBridge iLinkPlayerInfoBridge4 = this.targetUser;
        if (iLinkPlayerInfoBridge4 != null) {
            int userPosition2 = iLinkPlayerInfoBridge4.getUserPosition();
            C294320BYt.LIZ("name", true, C294320BYt.LJFF(userPosition2), this.isAdmin, userPosition2);
        }
    }

    private final void showReport() {
        IRoom value;
        IBaseUser user;
        dismiss();
        InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
        IBaseUser user2 = null;
        if (room != null) {
            value = room.getValue();
        } else {
            value = null;
        }
        IMiddlewareReportService iMiddlewareReportService = (IMiddlewareReportService) ServiceManager.LJIIJ(IMiddlewareReportService.class);
        ReportConstant$BusinessSource reportConstant$BusinessSource = ReportConstant$BusinessSource.NewProfile;
        ILinkPlayerInfoBridge iLinkPlayerInfoBridge = this.mTargetUser;
        if (iLinkPlayerInfoBridge != null) {
            user = iLinkPlayerInfoBridge.getUser();
        } else {
            user = null;
        }
        ILinkPlayerInfoBridge iLinkPlayerInfoBridge2 = this.mTargetUser;
        if (iLinkPlayerInfoBridge2 != null) {
            user2 = iLinkPlayerInfoBridge2.getUser();
        }
        UserProfileEvent userProfileEvent = new UserProfileEvent(user2);
        userProfileEvent.setClickUserPosition("pk_linked_audience");
        userProfileEvent.setReportSource("audience_audio");
        userProfileEvent.setReportType("data_card_linked_audience");
        iMiddlewareReportService.reportWithUserProfileEvent(reportConstant$BusinessSource, user, value, userProfileEvent);
    }

    private final void deletePositionName() {
        ILinkPlayerInfoBridge iLinkPlayerInfoBridge;
        LinkUserInfoCenterV2 linkUserInfoCenterV2;
        int userPosition;
        String idString;
        if (this.room == null || (iLinkPlayerInfoBridge = this.targetUser) == null) {
            return;
        }
        Intrinsics.checkNotNull(iLinkPlayerInfoBridge);
        if (!iLinkPlayerInfoBridge.isEnlarged()) {
            ILinkPlayerInfoBridge iLinkPlayerInfoBridge2 = this.targetUser;
            Intrinsics.checkNotNull(iLinkPlayerInfoBridge2);
            IBaseUser user = iLinkPlayerInfoBridge2.getUser();
            if (user != null) {
                idString = user.getIdString();
            } else {
                idString = null;
            }
            if (C297810Bf6.LJI(idString) && C297810Bf6.LIZLLL()) {
                ToastUtil.centerToast(R.string.__res_0x7f11a0db);
                return;
            }
        }
        if (!disableUpdateActionNameAsVerify() && (linkUserInfoCenterV2 = this.infoCenter) != null) {
            ILinkPlayerInfoBridge iLinkPlayerInfoBridge3 = this.targetUser;
            if (iLinkPlayerInfoBridge3 != null) {
                userPosition = iLinkPlayerInfoBridge3.getUserPosition();
            } else {
                userPosition = 0;
            }
            linkUserInfoCenterV2.LJJIIZI(userPosition);
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        ILinkPlayerInfoBridge iLinkPlayerInfoBridge4 = this.targetUser;
        if (iLinkPlayerInfoBridge4 != null) {
            Single<AbstractC19783912Ly> positionAttribute = ((LinkApi) LiveClient.get().getService(LinkApi.class)).setPositionAttribute(this.room.getId(), iLinkPlayerInfoBridge4.getUserPosition(), "");
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            this.compositeDisposable.add(positionAttribute.compose(new C945080aal()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS35S0100100_6(this, jCurrentTimeMillis, 60), 188), new AConsumerS94S0100000_6((Function1) new ALambdaS35S0100100_6(this, jCurrentTimeMillis, 61), 188)));
        }
    }

    private final void showAddPositionNameDialog() {
        Integer numValueOf;
        dismiss();
        int userPosition = this.mTargetUserPosition;
        String idString = null;
        if (userPosition == -1) {
            ILinkPlayerInfoBridge iLinkPlayerInfoBridge = this.targetUser;
            if (iLinkPlayerInfoBridge != null) {
                userPosition = iLinkPlayerInfoBridge.getUserPosition();
                numValueOf = Integer.valueOf(userPosition);
            } else {
                numValueOf = null;
            }
        } else {
            numValueOf = Integer.valueOf(userPosition);
        }
        if (!C309430Bxq.LJIILIIL() && !C309430Bxq.LJJIJIIJIL()) {
            UtilityKotlinExtentionsKt.LJIL(findViewById(R.id.xv9));
        }
        TeamFightContext.j.getClass();
        if (C306630BtK.LJIIIIZZ() && !C308510BwM.LJI(null)) {
            ToastUtil.centerToast(R.string.__res_0x7f11b0e0);
            return;
        }
        ILinkPlayerInfoBridge iLinkPlayerInfoBridge2 = this.targetUser;
        if (iLinkPlayerInfoBridge2 == null) {
            return;
        }
        Intrinsics.checkNotNull(iLinkPlayerInfoBridge2);
        if (!iLinkPlayerInfoBridge2.isEnlarged()) {
            ILinkPlayerInfoBridge iLinkPlayerInfoBridge3 = this.targetUser;
            Intrinsics.checkNotNull(iLinkPlayerInfoBridge3);
            IBaseUser user = iLinkPlayerInfoBridge3.getUser();
            if (user != null) {
                idString = user.getIdString();
            }
            if (C297810Bf6.LJI(idString) && C297810Bf6.LIZLLL()) {
                ToastUtil.centerToast(R.string.__res_0x7f11a0db);
                return;
            }
        }
        if (numValueOf == null) {
            return;
        }
        ILinkPlayerInfoBridge iLinkPlayerInfoBridge4 = this.targetUser;
        if (iLinkPlayerInfoBridge4 != null) {
            int userPosition2 = iLinkPlayerInfoBridge4.getUserPosition();
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new InputPositionNameDialog(context, userPosition2, this.room, "", true, true));
        }
        dismiss();
    }

    private final void wannaDisconnect() {
        String strLJJIII;
        ACListenerS535S0100000_6 aCListenerS535S0100000_6;
        IBaseUser user;
        IBaseUser user2;
        dismiss();
        String strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f11a1f1);
        String strLJJIII3 = C1621630sBy.LJJIII(R.string.__res_0x7f11921e);
        String nickName = null;
        if (this.mIsAnchor) {
            Object[] objArr = new Object[1];
            ILinkPlayerInfoBridge.Companion companion = ILinkPlayerInfoBridge.Companion;
            ILinkPlayerInfoBridge iLinkPlayerInfoBridge = this.mTargetUser;
            if (iLinkPlayerInfoBridge != null && (user2 = iLinkPlayerInfoBridge.getUser()) != null) {
                nickName = user2.getNickName();
            }
            objArr[0] = companion.getUserNameWithCut(nickName);
            strLJJIII = C1621630sBy.LJJIIJ(R.string.__res_0x7f11a412, objArr);
            Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
            aCListenerS535S0100000_6 = new ACListenerS535S0100000_6(this, 39);
        } else if (((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().isTalkRoomAdmin() && !isSelf(this.mTargetUser)) {
            Object[] objArr2 = new Object[1];
            ILinkPlayerInfoBridge.Companion companion2 = ILinkPlayerInfoBridge.Companion;
            ILinkPlayerInfoBridge iLinkPlayerInfoBridge2 = this.mTargetUser;
            if (iLinkPlayerInfoBridge2 != null && (user = iLinkPlayerInfoBridge2.getUser()) != null) {
                nickName = user.getNickName();
            }
            objArr2[0] = companion2.getUserNameWithCut(nickName);
            strLJJIII = C1621630sBy.LJJIIJ(R.string.__res_0x7f11a412, objArr2);
            Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
            aCListenerS535S0100000_6 = new ACListenerS535S0100000_6(this, 40);
        } else if (isSelf(this.mTargetUser)) {
            strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11a415);
            Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
            aCListenerS535S0100000_6 = new ACListenerS535S0100000_6(this, 41);
        } else {
            showAdminExceptionToast(TalkRoomOperate.DISCONNECT);
            return;
        }
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C07KC c07kc = new C07KC(context);
        c07kc.LIZIZ = strLJJIII;
        Intrinsics.checkNotNull(strLJJIII2);
        c07kc.LIZIZ(strLJJIII2, aCListenerS535S0100000_6);
        Intrinsics.checkNotNull(strLJJIII3);
        c07kc.LIZ(strLJJIII3, new DialogInterface.OnClickListener() { // from class: X.0Bq6
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                dialogInterface.dismiss();
            }
        });
        c07kc.LIZJ();
    }

    private final void silence() {
        InterfaceC304590Bq2 interfaceC304590Bq2MuteManager;
        IBaseUser user;
        String idString;
        IBaseUser user2;
        String idString2;
        IBaseUser user3;
        String idString3;
        IBaseUser user4;
        String idString4;
        dismiss();
        IVoiceChatAdminService.Companion.getClass();
        IVoiceChatAdminService iVoiceChatAdminServiceLIZ = C313810CBs.LIZ();
        if (iVoiceChatAdminServiceLIZ != null) {
            interfaceC304590Bq2MuteManager = iVoiceChatAdminServiceLIZ.muteManager();
        } else {
            interfaceC304590Bq2MuteManager = null;
        }
        String str = "";
        if (this.mIsAnchor) {
            ILinkPlayerInfoBridge iLinkPlayerInfoBridge = this.mTargetUser;
            if (iLinkPlayerInfoBridge != null && (user4 = iLinkPlayerInfoBridge.getUser()) != null && (idString4 = user4.getIdString()) != null) {
                if (this.room.isLiveTypeAudio()) {
                    if (interfaceC304590Bq2MuteManager != null) {
                        interfaceC304590Bq2MuteManager.LJIIIIZZ(idString4);
                    }
                } else {
                    InterfaceC309910Byc.n2.getClass();
                    InterfaceC309910Byc interfaceC309910BycLIZ = C313420CAf.LIZ();
                    if (interfaceC309910BycLIZ != null) {
                        interfaceC309910BycLIZ.Xe(idString4, false, null);
                    }
                }
            }
            String str2 = this.requestPage;
            ILinkPlayerInfoBridge iLinkPlayerInfoBridge2 = this.mTargetUser;
            if (iLinkPlayerInfoBridge2 != null && (user3 = iLinkPlayerInfoBridge2.getUser()) != null && (idString3 = user3.getIdString()) != null) {
                str = idString3;
            }
            TalkRoomLogUtils.LJJII(null, str2, str, null);
            return;
        }
        if (((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().isTalkRoomAdmin() && !isSelf(this.mTargetUser)) {
            ILinkPlayerInfoBridge iLinkPlayerInfoBridge3 = this.mTargetUser;
            if (iLinkPlayerInfoBridge3 != null && (user2 = iLinkPlayerInfoBridge3.getUser()) != null && (idString2 = user2.getIdString()) != null) {
                if (this.room.isLiveTypeAudio()) {
                    if (interfaceC304590Bq2MuteManager != null) {
                        ILinkPlayerInfoBridge iLinkPlayerInfoBridge4 = this.mTargetUser;
                        Intrinsics.checkNotNull(iLinkPlayerInfoBridge4);
                        IBaseUser user5 = iLinkPlayerInfoBridge4.getUser();
                        Intrinsics.checkNotNull(user5);
                        interfaceC304590Bq2MuteManager.LJIIIIZZ(user5.getIdString());
                    }
                } else {
                    InterfaceC297550Beg.U3.getClass();
                    InterfaceC297550Beg interfaceC297550BegLIZ = C297630Beo.LIZ();
                    if (interfaceC297550BegLIZ != null) {
                        interfaceC297550BegLIZ.kd(idString2, null);
                    }
                }
            }
            String str3 = this.requestPage;
            ILinkPlayerInfoBridge iLinkPlayerInfoBridge5 = this.mTargetUser;
            if (iLinkPlayerInfoBridge5 != null && (user = iLinkPlayerInfoBridge5.getUser()) != null && (idString = user.getIdString()) != null) {
                str = idString;
            }
            TalkRoomLogUtils.LJJII(null, str3, str, null);
            return;
        }
        if (isSelf(this.mTargetUser)) {
            if (this.room.isLiveTypeAudio()) {
                if (interfaceC304590Bq2MuteManager != null) {
                    interfaceC304590Bq2MuteManager.LJ("self_panel", null);
                }
            } else {
                InterfaceC309940Byf.o2.getClass();
                InterfaceC309940Byf interfaceC309940ByfLIZ = C312800C7v.LIZ();
                if (interfaceC309940ByfLIZ != null) {
                    interfaceC309940ByfLIZ.kd(((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUserIdStr(), null);
                }
            }
            String str4 = this.requestPage;
            String currentUserIdStr = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUserIdStr();
            Intrinsics.checkNotNullExpressionValue(currentUserIdStr, "getCurrentUserIdStr(...)");
            TalkRoomLogUtils.LJJII(null, str4, currentUserIdStr, null);
            return;
        }
        showAdminExceptionToast(TalkRoomOperate.SILENCE);
    }

    private final void unSilence() {
        InterfaceC304590Bq2 interfaceC304590Bq2MuteManager;
        IBaseUser user;
        String idString;
        IBaseUser user2;
        String idString2;
        IBaseUser user3;
        String idString3;
        IBaseUser user4;
        String idString4;
        dismiss();
        IVoiceChatAdminService.Companion.getClass();
        IVoiceChatAdminService iVoiceChatAdminServiceLIZ = C313810CBs.LIZ();
        if (iVoiceChatAdminServiceLIZ != null) {
            interfaceC304590Bq2MuteManager = iVoiceChatAdminServiceLIZ.muteManager();
        } else {
            interfaceC304590Bq2MuteManager = null;
        }
        String str = "";
        if (this.mIsAnchor) {
            ILinkPlayerInfoBridge iLinkPlayerInfoBridge = this.mTargetUser;
            if (iLinkPlayerInfoBridge != null && (user4 = iLinkPlayerInfoBridge.getUser()) != null && (idString4 = user4.getIdString()) != null) {
                if (this.room.isLiveTypeAudio()) {
                    if (interfaceC304590Bq2MuteManager != null) {
                        interfaceC304590Bq2MuteManager.LJI(idString4, null);
                    }
                } else {
                    InterfaceC309910Byc.n2.getClass();
                    InterfaceC309910Byc interfaceC309910BycLIZ = C313420CAf.LIZ();
                    if (interfaceC309910BycLIZ != null) {
                        interfaceC309910BycLIZ.X(idString4, false, null);
                    }
                }
            }
            String str2 = this.requestPage;
            ILinkPlayerInfoBridge iLinkPlayerInfoBridge2 = this.mTargetUser;
            if (iLinkPlayerInfoBridge2 != null && (user3 = iLinkPlayerInfoBridge2.getUser()) != null && (idString3 = user3.getIdString()) != null) {
                str = idString3;
            }
            TalkRoomLogUtils.LJJIFFI(str2, null, str);
            return;
        }
        if (((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().isTalkRoomAdmin() && !isSelf(this.mTargetUser)) {
            ILinkPlayerInfoBridge iLinkPlayerInfoBridge3 = this.mTargetUser;
            if (iLinkPlayerInfoBridge3 != null && (user2 = iLinkPlayerInfoBridge3.getUser()) != null && (idString2 = user2.getIdString()) != null) {
                if (this.room.isLiveTypeAudio()) {
                    if (interfaceC304590Bq2MuteManager != null) {
                        interfaceC304590Bq2MuteManager.LJI(idString2, null);
                    }
                } else {
                    InterfaceC297550Beg.U3.getClass();
                    InterfaceC297550Beg interfaceC297550BegLIZ = C297630Beo.LIZ();
                    if (interfaceC297550BegLIZ != null) {
                        interfaceC297550BegLIZ.R2(idString2, null);
                    }
                }
            }
            String str3 = this.requestPage;
            ILinkPlayerInfoBridge iLinkPlayerInfoBridge4 = this.mTargetUser;
            if (iLinkPlayerInfoBridge4 != null && (user = iLinkPlayerInfoBridge4.getUser()) != null && (idString = user.getIdString()) != null) {
                str = idString;
            }
            TalkRoomLogUtils.LJJIFFI(str3, null, str);
            return;
        }
        if (isSelf(this.mTargetUser)) {
            if (this.room.isLiveTypeAudio()) {
                if (interfaceC304590Bq2MuteManager != null) {
                    interfaceC304590Bq2MuteManager.LIZJ("self_panel", false, null, true);
                }
            } else {
                InterfaceC309940Byf.o2.getClass();
                InterfaceC309940Byf interfaceC309940ByfLIZ = C312800C7v.LIZ();
                if (interfaceC309940ByfLIZ != null) {
                    interfaceC309940ByfLIZ.R2(((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUserIdStr(), null);
                }
            }
            TalkRoomLogUtils.LJJIFFI(this.requestPage, null, C309430Bxq.LJJJJZI());
            return;
        }
        showAdminExceptionToast(TalkRoomOperate.UNSILENCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:113:0x022b  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0231  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x023f  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0254  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x025b  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x026c  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x02ba  */
    /* JADX WARN: Removed duplicated region for block: B:384:0x074c  */
    /* JADX WARN: Removed duplicated region for block: B:388:0x075b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void initViews() {
        /*
            Method dump skipped, instructions count: 2047
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.videotalk.dialog.VideoTalkRoomManageDialog.initViews():void");
    }

    public final VideoTalkRoomManageDialog setTargetPosition(int i) {
        this.mTargetUserPosition = i;
        return this;
    }

    public final void setTargetUser(ILinkPlayerInfoBridge iLinkPlayerInfoBridge) {
        this.targetUser = iLinkPlayerInfoBridge;
    }

    public final void setCompositeDisposable(CompositeDisposable compositeDisposable) {
        Intrinsics.checkNotNullParameter(compositeDisposable, "<set-?>");
        this.compositeDisposable = compositeDisposable;
    }

    public final VideoTalkRoomManageDialog setParams(String requestPage) {
        Intrinsics.checkNotNullParameter(requestPage, "requestPage");
        this.requestPage = requestPage;
        return this;
    }

    public static void INVOKESPECIAL_com_bytedance_android_live_liveinteract_videotalk_dialog_VideoTalkRoomManageDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(BaseLiveDialog baseLiveDialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(baseLiveDialog);
        }
        super.onStart();
    }

    public final boolean isAIGuest(ILinkPlayerInfoBridge iLinkPlayerInfoBridge) {
        int iOrdinal;
        if (iLinkPlayerInfoBridge != null) {
            iOrdinal = iLinkPlayerInfoBridge.getAiGuestType();
        } else {
            iOrdinal = LinkmicAIGuestType.None.ordinal();
        }
        if (iOrdinal > LinkmicAIGuestType.None.ordinal()) {
            return true;
        }
        return false;
    }

    private final void showAdminExceptionToast(TalkRoomOperate talkRoomOperate) {
        if (((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().isAdmin()) {
            ToastUtil.centerToast(R.string.__res_0x7f118dff);
        } else {
            ToastUtil.centerToast(R.string.__res_0x7f1199f6);
        }
        C0CB7.LJLLLL(talkRoomOperate);
    }

    public final boolean isSelf(ILinkPlayerInfoBridge iLinkPlayerInfoBridge) {
        String idString;
        IBaseUser user;
        if (iLinkPlayerInfoBridge != null && (user = iLinkPlayerInfoBridge.getUser()) != null) {
            idString = user.getIdString();
        } else {
            idString = null;
        }
        if (Intrinsics.areEqual(idString, ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUserIdStr())) {
            return true;
        }
        return false;
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d3ac8, (ViewGroup) null));
        Window window = getWindow();
        if (window != null) {
            window.setGravity(80);
            window.setLayout(-1, -2);
        }
        initViews();
    }

    public void com_bytedance_android_live_liveinteract_videotalk_dialog_VideoTalkRoomManageDialog__onClick$___twin___(View v) {
        IBaseUser user;
        IBaseUser user2;
        Boolean bool;
        Intrinsics.checkNotNullParameter(v, "v");
        int id = v.getId();
        if (id == R.id.ybx) {
            silence();
            return;
        }
        if (id == R.id.c2p) {
            unSilence();
            return;
        }
        if (id == R.id.f7l) {
            if (C302690Bmy.LIZJ(this.mIsAnchor) && isSelf(this.mTargetUser)) {
                dismiss();
                C0C7K c0c7k = TalkRoomFeedbackDialog.Companion;
                boolean z = this.mIsAnchor;
                String str = this.requestPage;
                c0c7k.getClass();
                TalkRoomFeedbackDialog talkRoomFeedbackDialogLIZ = C0C7K.LIZ(8, z, str, null, null, null, false, null, null, null);
                FragmentActivity fragmentActivityLIZIZ = C1295704vQ.LIZIZ(getContext());
                Intrinsics.checkNotNull(fragmentActivityLIZIZ);
                FragmentManager supportFragmentManager = fragmentActivityLIZIZ.getSupportFragmentManager();
                Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
                talkRoomFeedbackDialogLIZ.show(supportFragmentManager, TalkRoomFeedbackDialog.TAG);
                return;
            }
            wannaDisconnect();
            return;
        }
        if (id == R.id.x_9_res_0x7f0a9ecd) {
            showProfile();
            return;
        }
        if (id == R.id.v2z) {
            showReport();
            return;
        }
        if (id == R.id.b5b) {
            dismiss();
            return;
        }
        if (id == R.id._7f_res_0x7f0a058e) {
            showAdjustGuestPositionPanel();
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
        if (id == R.id._5e_res_0x7f0a053d) {
            showAddLinkTimePanel();
            dismiss();
            return;
        }
        String idString = null;
        if (id == R.id.xv4) {
            C306480Bt5.h.getClass();
            C0C5O c0c5oLJ = C306470Bt4.LJ();
            boolean zBooleanValue = false;
            if (c0c5oLJ != null && !c0c5oLJ.LJIILJJIL(3)) {
                return;
            }
            if (C309430Bxq.LJJIJIIJIL()) {
                ToastUtil.centerToast(R.string.__res_0x7f119faa);
                return;
            }
            if (C294890BaO.LJIIJJI() && !C0BSG.LIZ()) {
                ToastUtil.centerToast(R.string.__res_0x7f11a10f);
                return;
            }
            ILinkPlayerInfoBridge iLinkPlayerInfoBridge = this.mTargetUser;
            if (iLinkPlayerInfoBridge != null && (user2 = iLinkPlayerInfoBridge.getUser()) != null) {
                Object tag = v.getTag();
                if ((tag instanceof Boolean) && (bool = (Boolean) tag) != null) {
                    zBooleanValue = bool.booleanValue();
                }
                setCPosition(!zBooleanValue, user2.getIdString());
            }
            dismiss();
            return;
        }
        if (id == R.id.xv8) {
            setPerformer();
            dismiss();
            return;
        }
        if (id != R.id._7j_res_0x7f0a0592) {
            return;
        }
        TeamFightContext.j.getClass();
        if (C306630BtK.LJ()) {
            InterfaceC306620BtJ interfaceC306620BtJLIZLLL = C306630BtK.LIZLLL();
            if (interfaceC306620BtJLIZLLL != null) {
                int i = this.updateType;
                int i2 = this.targetCamp;
                long j = this.mTargetUserPosition;
                ILinkPlayerInfoBridge iLinkPlayerInfoBridge2 = this.targetUser;
                if (iLinkPlayerInfoBridge2 != null && (user = iLinkPlayerInfoBridge2.getUser()) != null) {
                    idString = user.getIdString();
                }
                interfaceC306620BtJLIZLLL.updateTeamFightCamp(i, i2, j, idString);
            }
        } else {
            ToastUtil.centerToast(C1621630sBy.LJJIII(R.string.__res_0x7f119364));
        }
        dismiss();
    }

    public static void com_bytedance_android_live_liveinteract_videotalk_dialog_VideoTalkRoomManageDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(VideoTalkRoomManageDialog videoTalkRoomManageDialog, View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            com_bytedance_android_live_liveinteract_videotalk_dialog_VideoTalkRoomManageDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(videoTalkRoomManageDialog, view);
        } else {
            OperateMonitor.onClick(view, videoTalkRoomManageDialog.getClass().getName());
            com_bytedance_android_live_liveinteract_videotalk_dialog_VideoTalkRoomManageDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(videoTalkRoomManageDialog, view);
        }
    }

    private final void setCPosition(boolean z, String str) {
        IRoom value;
        InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
        if (room != null && (value = room.getValue()) != null) {
            long roomId = value.getRoomId();
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            C310040Byp.LIZIZ(context, roomId, z, str);
        }
    }

    public static void com_bytedance_android_live_liveinteract_videotalk_dialog_VideoTalkRoomManageDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(VideoTalkRoomManageDialog videoTalkRoomManageDialog, View view) {
        String simpleName;
        videoTalkRoomManageDialog.com_bytedance_android_live_liveinteract_videotalk_dialog_VideoTalkRoomManageDialog__onClick$___twin___(view);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(videoTalkRoomManageDialog.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.vid5.di.VideoTalkRoomManageDialog", "com_bytedance_android_live_liveinteract_videotalk_dialog_VideoTalkRoomManageDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoTalkRoomManageDialog(Context mContext, ILinkPlayerInfoBridge iLinkPlayerInfoBridge, boolean z, String userId, DataCenter dataCenter) {
        super(mContext, true);
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.targetUser = iLinkPlayerInfoBridge;
        this.mIsAnchor = z;
        this.userId = userId;
        this.dataCenter = dataCenter;
        this.mTargetUser = iLinkPlayerInfoBridge;
        this.requestPage = "";
        this.mActiveName = "";
        this.compositeDisposable = new CompositeDisposable();
        this.infoCenter = (LinkUserInfoCenterV2) ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getLinkUserInfoCenter();
        this.room = DataCenterMiddlewareExKt.middlewareRoom(dataCenter);
        this.targetCamp = -1;
        this.mTargetUserPosition = -1;
    }
}
