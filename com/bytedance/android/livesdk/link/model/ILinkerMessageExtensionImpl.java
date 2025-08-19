package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C0A1S;
import X.C21248617yr;
import X.C2496209jZ;
import X.C267560ATv;
import com.bytedance.android.live.base.model.data.ILinkRoomFightCancelInviteContent;
import com.bytedance.android.live.base.model.data.ILinkRoomFightInviteContent;
import com.bytedance.android.live.base.model.data.ILinkRoomFightUpdateContent;
import com.bytedance.android.live.base.model.data.LinkerGuestInviteContent;
import com.bytedance.android.live.base.model.message.ICommonMessageData;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkerBaseInfo;
import com.bytedance.android.livesdk.chatroom.model.LinkerConfirmUnsilenceContent;
import com.bytedance.android.livesdk.chatroom.model.LinkerPrepareInviteContent;
import com.bytedance.android.livesdk.chatroom.model.LinkerPrepareReplyContent;
import com.bytedance.android.livesdk.link.model.bridge.ILinkerEnterContentBridge;
import com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge;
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
import com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerLeaveContentBridge;
import com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerLowBalanceForPaidLinkmicContent;
import com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerRTCActionContent;
import com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerUILayoutChangeContent;
import com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerUpdateLinkTypeForceOpenCameraContent;
import com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerUpdateLinkTypeReplyContent;
import com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerAudienceWaitingListChangeContent;
import com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerAvatarAuditContent;
import com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerRemoveWaitingUserContent;
import com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerSysKickOutContent;
import com.bytedance.android.livesdkapi.message.IPublicAreaCommon;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.ModelExtensionBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class ILinkerMessageExtensionImpl extends ModelExtensionBase<ILinkerMessageBridge, ILinkerMessage> implements ILinkerMessage, C07WH {
    public final IAnchorUpdateLayoutContent anchorUpdateLayoutContent;
    public NullableCachedModelProperty<IAnchorUpdateLayoutContent> anchorUpdateLayoutContentDelegate;
    public final IAnchorUpdateLinkmicConfigContent anchorUpdateLinkMicConfigContent;
    public NullableCachedModelProperty<IAnchorUpdateLinkmicConfigContent> anchorUpdateLinkMicConfigContentDelegate;
    public final ILinkerCancelContent cancel;
    public NullableCachedModelProperty<ILinkerCancelContent> cancelDelegate;
    public final ILinkerCloseContent close;
    public NullableCachedModelProperty<ILinkerCloseContent> closeDelegate;
    public ICommonMessageData commonData;
    public NullableCachedModelProperty<ICommonMessageData> commonDataDelegate;
    public final ICrossRoomRTCInfoContent crossRoomRTCInfoContent;
    public NullableCachedModelProperty<ICrossRoomRTCInfoContent> crossRoomRTCInfoContentDelegate;
    public final ILinkerInviteContent invite;
    public NullableCachedModelProperty<ILinkerInviteContent> inviteDelegate;
    public final ILinkerLinkedListChangeContent linkedListChange;
    public NullableCachedModelProperty<ILinkerLinkedListChangeContent> linkedListChangeDelegate;
    public final ILinkerBanContent linkerBanContent;
    public NullableCachedModelProperty<ILinkerBanContent> linkerBanContentDelegate;
    public final ILinkerChangeMultiPkTabOrTeamInfoContent linkerChangeMultiPkTeamInfoContent;
    public NullableCachedModelProperty<ILinkerChangeMultiPkTabOrTeamInfoContent> linkerChangeMultiPkTeamInfoContentDelegate;
    public final ILinkRoomFightUpdateContent linkerCrossRoomUpdateContent;
    public NullableCachedModelProperty<ILinkRoomFightUpdateContent> linkerCrossRoomUpdateContentDelegate;
    public final String lynxData;
    public final ILinkerReplyContent reply;
    public NullableCachedModelProperty<ILinkerReplyContent> replyDelegate;
    public final ILinkerSwitchChannelCancelContent switchChannelCancelContent;
    public NullableCachedModelProperty<ILinkerSwitchChannelCancelContent> switchChannelCancelContentDelegate;
    public final ILinkerSwitchChannelInviteContent switchChannelInviteContent;
    public NullableCachedModelProperty<ILinkerSwitchChannelInviteContent> switchChannelInviteContentDelegate;
    public final ILinkerSwitchChannelReplyContent switchChannelReplyContent;
    public NullableCachedModelProperty<ILinkerSwitchChannelReplyContent> switchChannelReplyContentDelegate;
    public final ILinkerSwitchSceneContent switchSceneContent;
    public NullableCachedModelProperty<ILinkerSwitchSceneContent> switchSceneContentDelegate;
    public final long version;
    public final ILinkerWaitingListChangeContent waitingListChange;
    public NullableCachedModelProperty<ILinkerWaitingListChangeContent> waitingListChangeDelegate;

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge
    public final ILinkerAnchorStreamSwitchContent getAnchorStreamSwitchContent() {
        return getFlexInstance().getAnchorStreamSwitchContent();
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkerMessage
    public IAnchorUpdateLayoutContent getAnchorUpdateLayoutContent() {
        return this.anchorUpdateLayoutContentDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkerMessage
    public IAnchorUpdateLinkmicConfigContent getAnchorUpdateLinkMicConfigContent() {
        return this.anchorUpdateLinkMicConfigContentDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge
    public final LinkerApplyStrongReminderContent getApplyStrongReminderContent() {
        return getFlexInstance().getApplyStrongReminderContent();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge
    public final LinkerAudienceWaitingListChangeContent getAudienceWaitingListChangeContent() {
        return getFlexInstance().getAudienceWaitingListChangeContent();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge
    public final LinkerAvatarAuditContent getAvatarAuditContent() {
        return getFlexInstance().getAvatarAuditContent();
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkerMessage
    public ILinkerCancelContent getCancel() {
        return this.cancelDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkerMessage
    public ILinkerCloseContent getClose() {
        return this.closeDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkerMessage, X.InterfaceC1638720sdX
    public ICommonMessageData getCommonData() {
        return this.commonDataDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkerMessage
    public ICrossRoomRTCInfoContent getCrossRoomRTCInfoContent() {
        return this.crossRoomRTCInfoContentDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge
    public final ILinkerEnterContentBridge getEnter() {
        return getFlexInstance().getEnter();
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkerMessage, com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge
    public final String getExtraStr() {
        return getFlexInstance().getExtraStr();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge
    public final int getFromChannelFlex() {
        return getFlexInstance().getFromChannelFlex();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge
    public final LinkerGuestInviteContent getGuestInviteContent() {
        return getFlexInstance().getGuestInviteContent();
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkerMessage
    public ILinkerInviteContent getInvite() {
        return this.inviteDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge
    public final ILinkerLeaveContentBridge getLeave() {
        return getFlexInstance().getLeave();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge
    public final ILinkRoomFightCancelInviteContent getLinkRoomFightCancelInviteContent() {
        return getFlexInstance().getLinkRoomFightCancelInviteContent();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge
    public final ILinkRoomFightInviteContent getLinkRoomFightInviteContent() {
        return getFlexInstance().getLinkRoomFightInviteContent();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge
    public final ILinkRoomFightReplyContent getLinkRoomFightReplyContent() {
        return getFlexInstance().getLinkRoomFightReplyContent();
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkerMessage
    public ILinkerLinkedListChangeContent getLinkedListChange() {
        return this.linkedListChangeDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkerMessage
    public ILinkerBanContent getLinkerBanContent() {
        return this.linkerBanContentDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge
    public final ILinkerBaseInfo getLinkerBaseInfo() {
        return getFlexInstance().getLinkerBaseInfo();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge
    public final ILinkerBattleConnectContent getLinkerBattleConnectContent() {
        return getFlexInstance().getLinkerBattleConnectContent();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge
    public final ILinkerChangeMediaInfoContent getLinkerChangeMediaInfoContent() {
        return getFlexInstance().getLinkerChangeMediaInfoContent();
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkerMessage
    public ILinkerChangeMultiPkTabOrTeamInfoContent getLinkerChangeMultiPkTeamInfoContent() {
        return this.linkerChangeMultiPkTeamInfoContentDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge
    public final ILinkerClientUIInfoChangeContent getLinkerClientUIInfoChangeContent() {
        return getFlexInstance().getLinkerClientUIInfoChangeContent();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge
    public final LinkerConfirmUnsilenceContent getLinkerConfirmUnsilenceContent() {
        return getFlexInstance().getLinkerConfirmUnsilenceContent();
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkerMessage
    public ILinkRoomFightUpdateContent getLinkerCrossRoomUpdateContent() {
        return this.linkerCrossRoomUpdateContentDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge
    public final ILinkRoomFightUpdateContent getLinkerCrossRoomUpdateContentExt() {
        return getFlexInstance().getLinkerCrossRoomUpdateContentExt();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge
    public final LinkerDegradeAlertContent getLinkerDegradeAlertContent() {
        return getFlexInstance().getLinkerDegradeAlertContent();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge
    public final ILinkerEnlargeGuestApplyContent getLinkerEnlargeGuestApplyContent() {
        return getFlexInstance().getLinkerEnlargeGuestApplyContent();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge
    public final LinkerEnlargeGuestInviteContent getLinkerEnlargeGuestInviteContent() {
        return getFlexInstance().getLinkerEnlargeGuestInviteContent();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge
    public final ILinkerEnlargeGuestReplyContent getLinkerEnlargeGuestReplyContent() {
        return getFlexInstance().getLinkerEnlargeGuestReplyContent();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge
    public final C2496209jZ getLinkerEnlargeUpdateContent() {
        return getFlexInstance().getLinkerEnlargeUpdateContent();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge
    public final long getLinkerId() {
        return getFlexInstance().getLinkerId();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge
    public final C0A1S getLinkerInitChatRoomContent() {
        return getFlexInstance().getLinkerInitChatRoomContent();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge
    public final ILinkerInvitePrepareContent getLinkerInvitePrepareContent() {
        return getFlexInstance().getLinkerInvitePrepareContent();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge
    public final LinkerPrepareInviteContent getLinkerPrepareInviteContent() {
        return getFlexInstance().getLinkerPrepareInviteContent();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge
    public final LinkerPrepareReplyContent getLinkerPrepareReplyContent() {
        return getFlexInstance().getLinkerPrepareReplyContent();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge
    public final LinkerRemoveWaitingUserContent getLinkerRemoveWaitingUserContent() {
        return getFlexInstance().getLinkerRemoveWaitingUserContent();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge
    public final ILinkerResumeAudienceContent getLinkerResumeAudienceContent() {
        return getFlexInstance().getLinkerResumeAudienceContent();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge
    public final ILinkerUILayoutChangeContent getLinkerUILayoutChangeContent() {
        return getFlexInstance().getLinkerUILayoutChangeContent();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge
    public final LinkerLockPositionContent getLockPositionContent() {
        return getFlexInstance().getLockPositionContent();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge
    public final ILinkerChangePlayModeContent getMChangePlayModeContent() {
        return getFlexInstance().getMChangePlayModeContent();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge
    public final ILinkerFollowStrongGuideContent getMFollowStrongGuideContent() {
        return getFlexInstance().getMFollowStrongGuideContent();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge
    public final com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerKickOutContent getMKickOut() {
        return getFlexInstance().getMKickOut();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge
    public final com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerLinkedListChangeContent getMLinkedListChange() {
        return getFlexInstance().getMLinkedListChange();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge
    public final LinkerSysKickOutContent getMLinkerSysKickOutContent() {
        return getFlexInstance().getMLinkerSysKickOutContent();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge
    public final ILinkerLowBalanceForPaidLinkmicContent getMLowBalanceForPaidLinkContent() {
        return getFlexInstance().getMLowBalanceForPaidLinkContent();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge
    public final int getMType() {
        return getFlexInstance().getMType();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge
    public final com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerUpdateUserContent getMUpdateUser() {
        return getFlexInstance().getMUpdateUser();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge
    public final long getMessageId() {
        return getFlexInstance().getMessageId();
    }

    @Override // com.bytedance.android.live.base.model.message.IPublicScreenMessage
    public final IPublicAreaCommon getOrInitPublicAreaCommon() {
        return getFlexInstance().getOrInitPublicAreaCommon();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge
    public final IPublicAreaCommon getPublicAreaCommon() {
        return getFlexInstance().getPublicAreaCommon();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge
    public final long getReceiveNtpTimeFlex(long j) {
        return getFlexInstance().getReceiveNtpTimeFlex(j);
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkerMessage
    public ILinkerReplyContent getReply() {
        return this.replyDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge
    public final ILinkerRTCActionContent getRtcActionContent() {
        return getFlexInstance().getRtcActionContent();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge
    public final long getScene() {
        return getFlexInstance().getScene();
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkerMessage
    public ILinkerSwitchChannelCancelContent getSwitchChannelCancelContent() {
        return this.switchChannelCancelContentDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkerMessage
    public ILinkerSwitchChannelInviteContent getSwitchChannelInviteContent() {
        return this.switchChannelInviteContentDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkerMessage
    public ILinkerSwitchChannelReplyContent getSwitchChannelReplyContent() {
        return this.switchChannelReplyContentDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkerMessage
    public ILinkerSwitchSceneContent getSwitchSceneContent() {
        return this.switchSceneContentDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge
    public final long getTimestampFlex() {
        return getFlexInstance().getTimestampFlex();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge
    public final long getType() {
        return getFlexInstance().getType();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge
    public final ILinkerUpdateLinkTypeApplyContent getUpdateLinkTypeApplyContent() {
        return getFlexInstance().getUpdateLinkTypeApplyContent();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge
    public final ILinkerUpdateLinkTypeForceOpenCameraContent getUpdateLinkTypeForceOpenCameraContent() {
        return getFlexInstance().getUpdateLinkTypeForceOpenCameraContent();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge
    public final ILinkerUpdateLinkTypeReplyContent getUpdateLinkTypeReplyContent() {
        return getFlexInstance().getUpdateLinkTypeReplyContent();
    }

    @Override // com.bytedance.android.live.base.model.message.IPublicScreenMessage
    public final IBaseUser getUserInMessage() {
        return getFlexInstance().getUserInMessage();
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkerMessage
    public ILinkerWaitingListChangeContent getWaitingListChange() {
        return this.waitingListChangeDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkerMessage
    public void setCommonData(ICommonMessageData iCommonMessageData) {
        this.commonDataDelegate.setValue(iCommonMessageData);
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge
    public final void setLinkRoomFightCancelInviteContent(ILinkRoomFightCancelInviteContent iLinkRoomFightCancelInviteContent) {
        getFlexInstance().setLinkRoomFightCancelInviteContent(iLinkRoomFightCancelInviteContent);
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge
    public final void setLinkRoomFightInviteContent(ILinkRoomFightInviteContent iLinkRoomFightInviteContent) {
        getFlexInstance().setLinkRoomFightInviteContent(iLinkRoomFightInviteContent);
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge
    public final void setLinkRoomFightReplyContent(ILinkRoomFightReplyContent iLinkRoomFightReplyContent) {
        getFlexInstance().setLinkRoomFightReplyContent(iLinkRoomFightReplyContent);
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge
    public final void setLinkerCrossRoomUpdateContentExt(ILinkRoomFightUpdateContent iLinkRoomFightUpdateContent) {
        getFlexInstance().setLinkerCrossRoomUpdateContentExt(iLinkRoomFightUpdateContent);
    }

    public ILinkerMessageExtensionImpl() {
        this((ILinkerMessageBridge) ((FlexModel) C21248617yr.LIZLLL(ILinkerMessageBridge.class)));
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkerMessage
    public String getLynxData() {
        FlexDataNode dataNode = getDataNode();
        ILinkerMessage.Companion.getClass();
        return (String) dataNode.get(C267560ATv.LJIJ, null);
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkerMessage
    public long getVersion() {
        FlexDataNode dataNode = getDataNode();
        ILinkerMessage.Companion.getClass();
        return ((Long) dataNode.get(C267560ATv.LJIIZILJ, 0L)).longValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ILinkerMessageExtensionImpl(ILinkerMessageBridge flexInstance) {
        super(flexInstance);
        Intrinsics.checkNotNullParameter(flexInstance, "flexInstance");
        ILinkerMessage.Companion.getClass();
        this.linkedListChangeDelegate = new NullableCachedModelProperty<>(this.rootInternal.getDataNode(), C267560ATv.LIZIZ, null);
        this.waitingListChangeDelegate = new NullableCachedModelProperty<>(this.rootInternal.getDataNode(), C267560ATv.LIZJ, null);
        this.cancelDelegate = new NullableCachedModelProperty<>(this.rootInternal.getDataNode(), C267560ATv.LIZLLL, null);
        this.inviteDelegate = new NullableCachedModelProperty<>(this.rootInternal.getDataNode(), C267560ATv.LJ, null);
        this.replyDelegate = new NullableCachedModelProperty<>(this.rootInternal.getDataNode(), C267560ATv.LJFF, null);
        this.crossRoomRTCInfoContentDelegate = new NullableCachedModelProperty<>(this.rootInternal.getDataNode(), C267560ATv.LJI, null);
        this.switchSceneContentDelegate = new NullableCachedModelProperty<>(this.rootInternal.getDataNode(), C267560ATv.LJII, null);
        this.closeDelegate = new NullableCachedModelProperty<>(this.rootInternal.getDataNode(), C267560ATv.LJIIIIZZ, null);
        this.linkerBanContentDelegate = new NullableCachedModelProperty<>(this.rootInternal.getDataNode(), C267560ATv.LJIIIZ, null);
        this.anchorUpdateLayoutContentDelegate = new NullableCachedModelProperty<>(this.rootInternal.getDataNode(), C267560ATv.LJIIJ, null);
        this.linkerChangeMultiPkTeamInfoContentDelegate = new NullableCachedModelProperty<>(this.rootInternal.getDataNode(), C267560ATv.LJIIJJI, null);
        this.linkerCrossRoomUpdateContentDelegate = new NullableCachedModelProperty<>(this.rootInternal.getDataNode(), C267560ATv.LJIIL, null);
        this.anchorUpdateLinkMicConfigContentDelegate = new NullableCachedModelProperty<>(this.rootInternal.getDataNode(), C267560ATv.LJIILIIL, null);
        this.switchChannelInviteContentDelegate = new NullableCachedModelProperty<>(this.rootInternal.getDataNode(), C267560ATv.LJIILJJIL, null);
        this.switchChannelReplyContentDelegate = new NullableCachedModelProperty<>(this.rootInternal.getDataNode(), C267560ATv.LJIILL, null);
        this.switchChannelCancelContentDelegate = new NullableCachedModelProperty<>(this.rootInternal.getDataNode(), C267560ATv.LJIILLIIL, null);
        this.commonDataDelegate = new NullableCachedModelProperty<>(this.rootInternal.getDataNode(), C267560ATv.LJIJI, null);
    }
}
