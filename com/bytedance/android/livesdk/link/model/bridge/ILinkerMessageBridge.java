package com.bytedance.android.livesdk.link.model.bridge;

import X.C0A1S;
import X.C2496209jZ;
import X.C268370AWy;
import X.InterfaceC21248217yn;
import com.bytedance.android.live.base.model.data.ILinkRoomFightCancelInviteContent;
import com.bytedance.android.live.base.model.data.ILinkRoomFightInviteContent;
import com.bytedance.android.live.base.model.data.ILinkRoomFightUpdateContent;
import com.bytedance.android.live.base.model.data.LinkerGuestInviteContent;
import com.bytedance.android.live.base.model.message.IPublicScreenMessage;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkerBaseInfo;
import com.bytedance.android.livesdk.chatroom.model.LinkerConfirmUnsilenceContent;
import com.bytedance.android.livesdk.chatroom.model.LinkerPrepareInviteContent;
import com.bytedance.android.livesdk.chatroom.model.LinkerPrepareReplyContent;
import com.bytedance.android.livesdk.link.model.ILinkerAnchorStreamSwitchContent;
import com.bytedance.android.livesdk.link.model.ILinkerResumeAudienceContent;
import com.bytedance.android.livesdk.link.model.ILinkerUpdateLinkTypeApplyContent;
import com.bytedance.android.livesdk.message.linker.ILinkerChangePlayModeContent;
import com.bytedance.android.livesdk.message.linker.ILinkerEnlargeGuestApplyContent;
import com.bytedance.android.livesdk.message.linker.ILinkerEnlargeGuestReplyContent;
import com.bytedance.android.livesdk.message.linker.LinkerApplyStrongReminderContent;
import com.bytedance.android.livesdk.message.linker.LinkerDegradeAlertContent;
import com.bytedance.android.livesdk.message.linker.LinkerEnlargeGuestInviteContent;
import com.bytedance.android.livesdk.message.linker.LinkerLockPositionContent;
import com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkRoomFightReplyContent;
import com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerBattleConnectContent;
import com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerChangeMediaInfoContent;
import com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerClientUIInfoChangeContent;
import com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerFollowStrongGuideContent;
import com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerInvitePrepareContent;
import com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerKickOutContent;
import com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerLeaveContentBridge;
import com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerLinkedListChangeContent;
import com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerLowBalanceForPaidLinkmicContent;
import com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerRTCActionContent;
import com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerUILayoutChangeContent;
import com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerUpdateLinkTypeForceOpenCameraContent;
import com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerUpdateLinkTypeReplyContent;
import com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerUpdateUserContent;
import com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerAudienceWaitingListChangeContent;
import com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerAvatarAuditContent;
import com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerRemoveWaitingUserContent;
import com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerSysKickOutContent;
import com.bytedance.android.livesdkapi.message.IPublicAreaCommon;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface ILinkerMessageBridge extends FlexModel<ILinkerMessageBridge>, IPublicScreenMessage {
    public static final C268370AWy Companion = new Object() { // from class: X.0AWy
    };

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    ILinkerAnchorStreamSwitchContent getAnchorStreamSwitchContent();

    LinkerApplyStrongReminderContent getApplyStrongReminderContent();

    LinkerAudienceWaitingListChangeContent getAudienceWaitingListChangeContent();

    LinkerAvatarAuditContent getAvatarAuditContent();

    ILinkerEnterContentBridge getEnter();

    /* synthetic */ String getExtraStr();

    int getFromChannelFlex();

    LinkerGuestInviteContent getGuestInviteContent();

    ILinkerLeaveContentBridge getLeave();

    ILinkRoomFightCancelInviteContent getLinkRoomFightCancelInviteContent();

    ILinkRoomFightInviteContent getLinkRoomFightInviteContent();

    ILinkRoomFightReplyContent getLinkRoomFightReplyContent();

    ILinkerBaseInfo getLinkerBaseInfo();

    ILinkerBattleConnectContent getLinkerBattleConnectContent();

    ILinkerChangeMediaInfoContent getLinkerChangeMediaInfoContent();

    ILinkerClientUIInfoChangeContent getLinkerClientUIInfoChangeContent();

    LinkerConfirmUnsilenceContent getLinkerConfirmUnsilenceContent();

    ILinkRoomFightUpdateContent getLinkerCrossRoomUpdateContentExt();

    LinkerDegradeAlertContent getLinkerDegradeAlertContent();

    ILinkerEnlargeGuestApplyContent getLinkerEnlargeGuestApplyContent();

    LinkerEnlargeGuestInviteContent getLinkerEnlargeGuestInviteContent();

    ILinkerEnlargeGuestReplyContent getLinkerEnlargeGuestReplyContent();

    C2496209jZ getLinkerEnlargeUpdateContent();

    long getLinkerId();

    C0A1S getLinkerInitChatRoomContent();

    ILinkerInvitePrepareContent getLinkerInvitePrepareContent();

    LinkerPrepareInviteContent getLinkerPrepareInviteContent();

    LinkerPrepareReplyContent getLinkerPrepareReplyContent();

    LinkerRemoveWaitingUserContent getLinkerRemoveWaitingUserContent();

    ILinkerResumeAudienceContent getLinkerResumeAudienceContent();

    ILinkerUILayoutChangeContent getLinkerUILayoutChangeContent();

    LinkerLockPositionContent getLockPositionContent();

    ILinkerChangePlayModeContent getMChangePlayModeContent();

    ILinkerFollowStrongGuideContent getMFollowStrongGuideContent();

    ILinkerKickOutContent getMKickOut();

    ILinkerLinkedListChangeContent getMLinkedListChange();

    LinkerSysKickOutContent getMLinkerSysKickOutContent();

    ILinkerLowBalanceForPaidLinkmicContent getMLowBalanceForPaidLinkContent();

    int getMType();

    ILinkerUpdateUserContent getMUpdateUser();

    long getMessageId();

    IPublicAreaCommon getPublicAreaCommon();

    long getReceiveNtpTimeFlex(long j);

    ILinkerRTCActionContent getRtcActionContent();

    long getScene();

    long getTimestampFlex();

    long getType();

    ILinkerUpdateLinkTypeApplyContent getUpdateLinkTypeApplyContent();

    ILinkerUpdateLinkTypeForceOpenCameraContent getUpdateLinkTypeForceOpenCameraContent();

    ILinkerUpdateLinkTypeReplyContent getUpdateLinkTypeReplyContent();

    void setLinkRoomFightCancelInviteContent(ILinkRoomFightCancelInviteContent iLinkRoomFightCancelInviteContent);

    void setLinkRoomFightInviteContent(ILinkRoomFightInviteContent iLinkRoomFightInviteContent);

    void setLinkRoomFightReplyContent(ILinkRoomFightReplyContent iLinkRoomFightReplyContent);

    void setLinkerCrossRoomUpdateContentExt(ILinkRoomFightUpdateContent iLinkRoomFightUpdateContent);
}
