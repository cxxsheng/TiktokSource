package com.bytedance.android.live.liveinteract.videotalk.dialog;

import X.AbstractC19783912Ly;
import X.C0BSG;
import X.C0BVB;
import X.C0C5O;
import X.C0XNL;
import X.C1621630sBy;
import X.C1637570sbg;
import X.C294320BYt;
import X.C294890BaO;
import X.C297810Bf6;
import X.C306470Bt4;
import X.C306480Bt5;
import X.C306630BtK;
import X.C307120Bu7;
import X.C307130Bu8;
import X.C308510BwM;
import X.C309360Bxj;
import X.C309430Bxq;
import X.C310040Byp;
import X.C945080aal;
import X.InterfaceC1162204Zt;
import X.InterfaceC306620BtJ;
import Y.AConsumerS94S0100000_6;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.utils.DataCenterMiddlewareExKt;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.dialog.AdjustGuestPositionDialog;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.dialog.InputPositionNameDialog;
import com.bytedance.android.live.liveinteract.multianchor.model.LinkmicPositionItem;
import com.bytedance.android.live.liveinteract.plantform.api.LinkApi;
import com.bytedance.android.live.liveinteract.plantform.core.LinkUserInfoCenterV2;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.liveinteract.revenue.fight.TeamFightContext;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.event.UserProfileEvent;
import com.bytedance.android.livesdk.chatroom.interact.model.LinkMicPlayMode;
import com.bytedance.android.livesdk.common.BaseLiveDialog;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import io.reactivex.Single;
import io.reactivex.disposables.CompositeDisposable;
import java.util.Iterator;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS35S0100100_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class VideoTalkCGuest2AnchorManageDialog extends BaseLiveDialog implements View.OnClickListener {
    public CompositeDisposable compositeDisposable;
    public final DataCenter dataCenter;
    public final LinkUserInfoCenterV2 infoCenter;
    public boolean isAdmin;
    public String mActiveName;
    public TextView mAdjustGuestPosition;
    public TextView mAdjustTeamFight;
    public TextView mCancel;
    public TextView mDeletePositionName;
    public TextView mEditPositionName;
    public TextView mHint;
    public TextView mSetPositionName;
    public TextView mShowProfile;
    public int mTargetUserPosition;
    public String requestPage;
    public final IRoom room;
    public TextView setCPositionView;
    public int targetCamp;
    public ILinkPlayerInfoBridge targetUser;
    public int updateType;

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        com_bytedance_android_live_liveinteract_videotalk_dialog_VideoTalkCGuest2AnchorManageDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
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

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        CompositeDisposable compositeDisposable = this.compositeDisposable;
        if (compositeDisposable != null) {
            compositeDisposable.dispose();
        }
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
        IBaseUser user = this.targetUser.getUser();
        if (user == null || (idString = user.getIdString()) == null) {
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
        dismiss();
        RxBus rxBusLIZJ = RxBus.LIZJ();
        UserProfileEvent userProfileEvent = new UserProfileEvent(this.targetUser.getUser());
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

    private final void showAdjustGuestPositionPanel() {
        int userPosition = this.mTargetUserPosition;
        if (userPosition == -1) {
            userPosition = this.targetUser.getUserPosition();
        }
        if (notEqualRoom()) {
            userPosition--;
        }
        Integer numLJI = C309430Bxq.LJI();
        if (numLJI != null) {
            int iIntValue = numLJI.intValue();
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new AdjustGuestPositionDialog(context, C309430Bxq.LJ(), iIntValue, this.room, userPosition));
            dismiss();
        }
        C294320BYt.LIZ("order", true, C294320BYt.LJFF(userPosition), this.isAdmin, userPosition);
    }

    private final void showEditPositionNameDialog() {
        String idString;
        if (!this.targetUser.isEnlarged()) {
            IBaseUser user = this.targetUser.getUser();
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
        if (this.mTargetUserPosition == -1) {
            this.targetUser.getUserPosition();
        }
        notEqualRoom();
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new InputPositionNameDialog(context, this.targetUser.getUserPosition(), this.room, this.mActiveName, true, false));
        dismiss();
        int userPosition = this.targetUser.getUserPosition();
        C294320BYt.LIZ("name", true, C294320BYt.LJFF(userPosition), this.isAdmin, userPosition);
    }

    private final void deletePositionName() {
        LinkUserInfoCenterV2 linkUserInfoCenterV2;
        String idString;
        if (this.room == null) {
            return;
        }
        if (!this.targetUser.isEnlarged()) {
            IBaseUser user = this.targetUser.getUser();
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
            linkUserInfoCenterV2.LJJIIZI(this.targetUser.getUserPosition());
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        Single<AbstractC19783912Ly> positionAttribute = ((LinkApi) LiveClient.get().getService(LinkApi.class)).setPositionAttribute(this.room.getId(), this.targetUser.getUserPosition(), "");
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        this.compositeDisposable.add(positionAttribute.compose(new C945080aal()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS35S0100100_6(this, jCurrentTimeMillis, 58), 186), new AConsumerS94S0100000_6((Function1) new ALambdaS35S0100100_6(this, jCurrentTimeMillis, 59), 186)));
    }

    private final void showAddPositionNameDialog() {
        String idString;
        ILinkPlayerInfoBridge iLinkPlayerInfoBridge;
        dismiss();
        if (this.mTargetUserPosition == -1 && (iLinkPlayerInfoBridge = this.targetUser) != null) {
            iLinkPlayerInfoBridge.getUserPosition();
        }
        if (!C309430Bxq.LJIILIIL() && !C309430Bxq.LJJIJIIJIL()) {
            UtilityKotlinExtentionsKt.LJIL(findViewById(R.id.xv9));
        }
        TeamFightContext.j.getClass();
        if (C306630BtK.LJIIIIZZ()) {
            ToastUtil.centerToast(R.string.__res_0x7f11b0e0);
            return;
        }
        if (!this.targetUser.isEnlarged()) {
            IBaseUser user = this.targetUser.getUser();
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
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new InputPositionNameDialog(context, this.targetUser.getUserPosition(), this.room, "", true, true));
        dismiss();
    }

    private final void initViews() {
        String idString;
        String ownerUserIdString;
        String idString2;
        IRoom value;
        LinkmicPositionItem next;
        String nickName;
        this.mShowProfile = (TextView) findViewById(R.id.x_9_res_0x7f0a9ecd);
        this.mCancel = (TextView) findViewById(R.id.b5b);
        this.mHint = (TextView) findViewById(R.id.hint);
        this.setCPositionView = (TextView) findViewById(R.id.xv4);
        this.mSetPositionName = (TextView) findViewById(R.id.xv9);
        this.mEditPositionName = (TextView) findViewById(R.id.hg9);
        this.mDeletePositionName = (TextView) findViewById(R.id.fvd);
        this.mAdjustGuestPosition = (TextView) findViewById(R.id._7f_res_0x7f0a058e);
        this.mAdjustTeamFight = (TextView) findViewById(R.id._7j_res_0x7f0a0592);
        TextView textView = this.mAdjustGuestPosition;
        if (textView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, this);
        }
        TextView textView2 = this.mShowProfile;
        if (textView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView2, this);
        }
        TextView textView3 = this.mCancel;
        if (textView3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView3, this);
        }
        TextView textView4 = this.setCPositionView;
        if (textView4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView4, this);
        }
        TextView textView5 = this.mSetPositionName;
        if (textView5 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView5, this);
        }
        TextView textView6 = this.mEditPositionName;
        if (textView6 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView6, this);
        }
        TextView textView7 = this.mDeletePositionName;
        if (textView7 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView7, this);
        }
        TextView textView8 = this.mAdjustTeamFight;
        if (textView8 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView8, this);
        }
        TextView textView9 = this.mHint;
        if (textView9 != null) {
            Object[] objArr = new Object[1];
            IBaseUser user = this.targetUser.getUser();
            if (user != null) {
                nickName = user.getNickName();
            } else {
                nickName = null;
            }
            objArr[0] = nickName;
            textView9.setText(C1621630sBy.LJJIIJ(R.string.__res_0x7f11a544, objArr));
        }
        LinkUserInfoCenterV2 linkUserInfoCenterV2 = this.infoCenter;
        if (linkUserInfoCenterV2 != null) {
            Iterator<LinkmicPositionItem> it = linkUserInfoCenterV2.g.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    LinkmicPositionItem linkmicPositionItem = next;
                    ILinkPlayerInfoBridge iLinkPlayerInfoBridge = this.targetUser;
                    if (iLinkPlayerInfoBridge != null && ((int) linkmicPositionItem.getPosition()) == iLinkPlayerInfoBridge.getUserPosition()) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            LinkmicPositionItem linkmicPositionItem2 = next;
            if (linkmicPositionItem2 != null) {
                this.mActiveName = linkmicPositionItem2.getActiveName();
            }
        }
        if (!TextUtils.isEmpty(this.mActiveName)) {
            UtilityKotlinExtentionsKt.LJIJI(findViewById(R.id.xv9));
            UtilityKotlinExtentionsKt.LJIJI(findViewById(R.id.ot6));
            UtilityKotlinExtentionsKt.LJIL(findViewById(R.id.hg9));
            UtilityKotlinExtentionsKt.LJIL(findViewById(R.id.otp));
            UtilityKotlinExtentionsKt.LJIL(findViewById(R.id.fvd));
            UtilityKotlinExtentionsKt.LJIL(findViewById(R.id.otj));
        }
        TeamFightContext.j.getClass();
        if (C306630BtK.LJIIIIZZ()) {
            UtilityKotlinExtentionsKt.LJIJI(findViewById(R.id.xv9));
            UtilityKotlinExtentionsKt.LJIJI(findViewById(R.id.ot6));
            UtilityKotlinExtentionsKt.LJIJI(findViewById(R.id.hg9));
            UtilityKotlinExtentionsKt.LJIJI(findViewById(R.id.otp));
            UtilityKotlinExtentionsKt.LJIJI(findViewById(R.id.fvd));
            UtilityKotlinExtentionsKt.LJIJI(findViewById(R.id.otj));
        }
        if (C309430Bxq.LJJIJIIJIL() || C309430Bxq.LJIILIIL()) {
            UtilityKotlinExtentionsKt.LJIJI(findViewById(R.id.xv9));
            UtilityKotlinExtentionsKt.LJIJI(findViewById(R.id.ot6));
            UtilityKotlinExtentionsKt.LJIJI(findViewById(R.id.hg9));
            UtilityKotlinExtentionsKt.LJIJI(findViewById(R.id.otp));
            UtilityKotlinExtentionsKt.LJIJI(findViewById(R.id.fvd));
            UtilityKotlinExtentionsKt.LJIJI(findViewById(R.id.otj));
        }
        if (C297810Bf6.LJFF()) {
            UtilityKotlinExtentionsKt.LJIJI(findViewById(R.id.xv9));
            UtilityKotlinExtentionsKt.LJIJI(findViewById(R.id.ot6));
            UtilityKotlinExtentionsKt.LJIJI(findViewById(R.id.hg9));
            UtilityKotlinExtentionsKt.LJIJI(findViewById(R.id.otp));
            UtilityKotlinExtentionsKt.LJIJI(findViewById(R.id.fvd));
            UtilityKotlinExtentionsKt.LJIJI(findViewById(R.id.otj));
        }
        IBaseUser user2 = this.targetUser.getUser();
        if (user2 != null) {
            idString = user2.getIdString();
        } else {
            idString = null;
        }
        InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
        if (room != null && (value = room.getValue()) != null) {
            ownerUserIdString = value.getOwnerUserIdString();
        } else {
            ownerUserIdString = null;
        }
        Intrinsics.areEqual(idString, ownerUserIdString);
        if (C297810Bf6.LJ() || this.targetUser.isEnlarged() || C297810Bf6.LIZIZ(this.mTargetUserPosition) || C0BVB.LIZ()) {
            View viewFindViewById = findViewById(R.id._7f_res_0x7f0a058e);
            if (viewFindViewById != null) {
                viewFindViewById.setVisibility(8);
            }
            View viewFindViewById2 = findViewById(R.id.os8);
            if (viewFindViewById2 != null) {
                viewFindViewById2.setVisibility(8);
            }
        }
        TextView textView10 = this.setCPositionView;
        if (textView10 != null) {
            UtilityKotlinExtentionsKt.LJIL(textView10);
        }
        TextView textView11 = this.setCPositionView;
        if (textView11 != null) {
            textView11.setTag(Boolean.valueOf(this.targetUser.isEnlarged()));
        }
        if (this.targetUser.isEnlarged()) {
            TextView textView12 = this.setCPositionView;
            if (textView12 != null) {
                textView12.setText(R.string.__res_0x7f11b0cb);
            }
        } else {
            TextView textView13 = this.setCPositionView;
            if (textView13 != null) {
                textView13.setText(R.string.__res_0x7f11b0c9);
            }
        }
        if (C306630BtK.LJ() && C308510BwM.LJI(null)) {
            IBaseUser user3 = this.targetUser.getUser();
            if (user3 == null || (idString2 = user3.getIdString()) == null) {
                idString2 = "";
            }
            if (C308510BwM.LIZJ(idString2) != -1) {
                View viewFindViewById3 = findViewById(R.id._7j_res_0x7f0a0592);
                if (viewFindViewById3 != null) {
                    UtilityKotlinExtentionsKt.LJIL(viewFindViewById3);
                }
                View viewFindViewById4 = findViewById(R.id.os9);
                if (viewFindViewById4 != null) {
                    UtilityKotlinExtentionsKt.LJIL(viewFindViewById4);
                }
            }
        }
    }

    public final VideoTalkCGuest2AnchorManageDialog setTargetPosition(int i) {
        this.mTargetUserPosition = i;
        return this;
    }

    public final void setCompositeDisposable(CompositeDisposable compositeDisposable) {
        Intrinsics.checkNotNullParameter(compositeDisposable, "<set-?>");
        this.compositeDisposable = compositeDisposable;
    }

    public final VideoTalkCGuest2AnchorManageDialog setParams(String requestPage) {
        Intrinsics.checkNotNullParameter(requestPage, "requestPage");
        this.requestPage = requestPage;
        return this;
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
        setContentView(LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d3ac4, (ViewGroup) null));
        Window window = getWindow();
        if (window != null) {
            window.setGravity(80);
            window.setLayout(-1, -2);
        }
        this.isAdmin = C309430Bxq.LJJJJLI();
        initViews();
        initTeamFightData();
    }

    public void com_bytedance_android_live_liveinteract_videotalk_dialog_VideoTalkCGuest2AnchorManageDialog__onClick$___twin___(View v) {
        Boolean bool;
        Intrinsics.checkNotNullParameter(v, "v");
        int id = v.getId();
        if (id == R.id.x_9_res_0x7f0a9ecd) {
            showProfile();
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
            IBaseUser user = this.targetUser.getUser();
            if (user != null) {
                Object tag = v.getTag();
                if ((tag instanceof Boolean) && (bool = (Boolean) tag) != null) {
                    zBooleanValue = bool.booleanValue();
                }
                setCPosition(!zBooleanValue, user.getIdString());
            }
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
                IBaseUser user2 = this.targetUser.getUser();
                if (user2 != null) {
                    idString = user2.getIdString();
                }
                interfaceC306620BtJLIZLLL.updateTeamFightCamp(i, i2, j, idString);
            }
        } else {
            ToastUtil.centerToast(C1621630sBy.LJJIII(R.string.__res_0x7f119364));
        }
        dismiss();
    }

    public static void com_bytedance_android_live_liveinteract_videotalk_dialog_VideoTalkCGuest2AnchorManageDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(VideoTalkCGuest2AnchorManageDialog videoTalkCGuest2AnchorManageDialog, View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            com_bytedance_android_live_liveinteract_videotalk_dialog_VideoTalkCGuest2AnchorManageDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(videoTalkCGuest2AnchorManageDialog, view);
        } else {
            OperateMonitor.onClick(view, videoTalkCGuest2AnchorManageDialog.getClass().getName());
            com_bytedance_android_live_liveinteract_videotalk_dialog_VideoTalkCGuest2AnchorManageDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(videoTalkCGuest2AnchorManageDialog, view);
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

    public static void com_bytedance_android_live_liveinteract_videotalk_dialog_VideoTalkCGuest2AnchorManageDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(VideoTalkCGuest2AnchorManageDialog videoTalkCGuest2AnchorManageDialog, View view) {
        String simpleName;
        videoTalkCGuest2AnchorManageDialog.com_bytedance_android_live_liveinteract_videotalk_dialog_VideoTalkCGuest2AnchorManageDialog__onClick$___twin___(view);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(videoTalkCGuest2AnchorManageDialog.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.vid5.di.VideoTalkCGuest2AnchorManageDialog", "com_bytedance_android_live_liveinteract_videotalk_dialog_VideoTalkCGuest2AnchorManageDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoTalkCGuest2AnchorManageDialog(Context mContext, ILinkPlayerInfoBridge targetUser, DataCenter dataCenter) {
        super(mContext, true);
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        Intrinsics.checkNotNullParameter(targetUser, "targetUser");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.targetUser = targetUser;
        this.dataCenter = dataCenter;
        this.requestPage = "";
        this.mActiveName = "";
        this.compositeDisposable = new CompositeDisposable();
        this.infoCenter = (LinkUserInfoCenterV2) ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getLinkUserInfoCenter();
        this.room = DataCenterMiddlewareExKt.middlewareRoom(dataCenter);
        this.targetCamp = -1;
        this.mTargetUserPosition = -1;
    }
}
