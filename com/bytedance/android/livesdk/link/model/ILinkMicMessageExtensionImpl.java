package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C0AVB;
import X.C21248617yr;
import X.C2435009Zh;
import X.C2566809ux;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.message.ICommonMessageData;
import com.bytedance.android.live.base.model.message.IText;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.liveinteract.multianchor.model.LinkmicPositionItem;
import com.bytedance.android.live.liveinteract.plantform.model.GameInviteInfo;
import com.bytedance.android.live.liveinteract.plantform.model.IAudienceActionSource;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkerBaseInfo;
import com.bytedance.android.live.liveinteract.plantform.model.IMCUContent;
import com.bytedance.android.live.liveinteract.plantform.model.IMessageBoardInfo;
import com.bytedance.android.live.liveinteract.plantform.model.ITeamFightJoinTeamInfo;
import com.bytedance.android.live.liveinteract.plantform.model.JoinChannelData;
import com.bytedance.android.livesdk.link.model.IBattleAuxiliaryMessage;
import com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge;
import com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge;
import com.bytedance.android.livesdk.link.model.bridge.ILinkmicMediaInfoBridge;
import com.bytedance.android.livesdk.link.model.bridge.IMultiLiveCoreInfoBridge;
import com.bytedance.android.livesdk.link.model.bridge.IMultiRtcInfoBridge;
import com.bytedance.android.livesdk.link.model.bridge.IRoomLinkerContentBridge;
import com.bytedance.android.livesdk.message.linker.IAnchorLinkmicInfo;
import com.bytedance.android.livesdk.message.model.IInvitorInfo;
import com.bytedance.android.livesdkapi.depend.message.ClientUIInfo;
import com.bytedance.tools.kcp.modelx.runtime.CachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.ModelExtensionBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class ILinkMicMessageExtensionImpl extends ModelExtensionBase<ILinkMicMessageBridge, ILinkMicMessage> implements ILinkMicMessage, C07WH {
    public final Map<Long, IBattleAuxiliaryMessage.AuxiliaryScoreInfo> auxiliaryScoreInfo;
    public IBattleBarConfig battleBarConfig;
    public CachedModelProperty<IBattleBarConfig> battleBarConfigDelegate;
    public final IBreakthroughInfo breakthroughInfo;
    public NullableCachedModelProperty<IBreakthroughInfo> breakthroughInfoDelegate;
    public ICommonMessageData commonData;
    public NullableCachedModelProperty<ICommonMessageData> commonDataDelegate;
    public final IBaseUser fromUser;
    public CachedModelProperty<IBaseUser> fromUserDelegate;
    public final long matchType;
    public final String scoreUpdateLogId;
    public final int switchPlayMode;
    public final int updateMessageFrom;
    public final List<IBattleMessageScore> userScores;

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    public final String getAckMessage() {
        return getFlexInstance().getAckMessage();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    public final IAudienceActionSource getActionSource() {
        return getFlexInstance().getActionSource();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    public final String getAnchorLinkMicIdStr() {
        return getFlexInstance().getAnchorLinkMicIdStr();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    public final IAnchorLinkmicInfo getBackupInfo() {
        return getFlexInstance().getBackupInfo();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    public final com.bytedance.android.livesdkapi.depend.model.live.linker.IBanUser getBanAnchorInfo() {
        return getFlexInstance().getBanAnchorInfo();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    public final ICommonMessageData getBaseMessage() {
        return getFlexInstance().getBaseMessage();
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkMicMessage
    public IBattleBarConfig getBattleBarConfig() {
        return this.battleBarConfigDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkMicMessage
    public IBreakthroughInfo getBreakthroughInfo() {
        return this.breakthroughInfoDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkMicMessage, com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    public final long getChannelId() {
        return getFlexInstance().getChannelId();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    public final C2435009Zh getChorusAccompanimentInfo() {
        return getFlexInstance().getChorusAccompanimentInfo();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    public final C2566809ux getChorusCDNInfo() {
        return getFlexInstance().getChorusCDNInfo();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    public final ClientUIInfo getClientUIInfo() {
        return getFlexInstance().getClientUIInfo();
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkMicMessage, X.InterfaceC1638720sdX
    public ICommonMessageData getCommonData() {
        return this.commonDataDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    public final int getControlType() {
        return getFlexInstance().getControlType();
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkMicMessage
    public IBaseUser getFromUser() {
        return this.fromUserDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    public final String getFromUserIdStr() {
        return getFlexInstance().getFromUserIdStr();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    public final String getFunctionType2() {
        return getFlexInstance().getFunctionType2();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    public final String getGameBarrageLinkerFinishReason() {
        return getFlexInstance().getGameBarrageLinkerFinishReason();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    public final GameInviteInfo getGameInviteInfo() {
        return getFlexInstance().getGameInviteInfo();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    public final String getGetFromUserId() {
        return getFlexInstance().getGetFromUserId();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    public final ILinkmicMediaInfoBridge getGuestLinkMicInfo() {
        return getFlexInstance().getGuestLinkMicInfo();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    public final int getInitSource() {
        return getFlexInstance().getInitSource();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    public final IImageModel getInviteImage() {
        return getFlexInstance().getInviteImage();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    public final IText getInviteMsg() {
        return getFlexInstance().getInviteMsg();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    public final String getInvitePrompt() {
        return getFlexInstance().getInvitePrompt();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    public final String getInviteSubtitle() {
        return getFlexInstance().getInviteSubtitle();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    public final IInvitorInfo getInvitorInfo() {
        return getFlexInstance().getInvitorInfo();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    public final JoinChannelData getJoinChannelData() {
        return getFlexInstance().getJoinChannelData();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    public final ITeamFightJoinTeamInfo getJoinTeamFightInfo() {
        return getFlexInstance().getJoinTeamFightInfo();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    public final int getKickOutSource() {
        return getFlexInstance().getKickOutSource();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    public final int getLayout() {
        return getFlexInstance().getLayout();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    public final long getLinkDuration() {
        return getFlexInstance().getLinkDuration();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    public final ILinkerGame getLinkGameInfo() {
        return getFlexInstance().getLinkGameInfo();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    public final int getLinkType() {
        return getFlexInstance().getLinkType();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    public final List<IAnchorLinkUserBridge> getLinkedListUsers() {
        return getFlexInstance().getLinkedListUsers();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    public final ILinkerBaseInfo getLinkerBaseInfo() {
        return getFlexInstance().getLinkerBaseInfo();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    public final Map<Long, IRoomLinkerContentBridge> getLinkerContentMap() {
        return getFlexInstance().getLinkerContentMap();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    public final String getLinkerSessionId() {
        return getFlexInstance().getLinkerSessionId();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    public final String getLiveCoreExtInfo() {
        return getFlexInstance().getLiveCoreExtInfo();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    public final List<LinkmicPositionItem> getLockedPositions() {
        return getFlexInstance().getLockedPositions();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    public final IMCUContent getMcuContent() {
        return getFlexInstance().getMcuContent();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    public final IMessageBoardInfo getMessageBoardInfo() {
        return getFlexInstance().getMessageBoardInfo();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    public final long getMessageId() {
        return getFlexInstance().getMessageId();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    public final IMultiLiveCoreInfoBridge getMultiLiveCoreInfo() {
        return getFlexInstance().getMultiLiveCoreInfo();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    public final IMultiRtcInfoBridge getMultiRtcInfo() {
        return getFlexInstance().getMultiRtcInfo();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    public final String getOpenSource() {
        return getFlexInstance().getOpenSource();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    public final long getPaidCount() {
        return getFlexInstance().getPaidCount();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    public final List<Integer> getPlayModes() {
        return getFlexInstance().getPlayModes();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    public final String getPrompts() {
        return getFlexInstance().getPrompts();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    public final int getPushRtcType() {
        return getFlexInstance().getPushRtcType();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    public final String getRemoteLinkerSessionId() {
        return getFlexInstance().getRemoteLinkerSessionId();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    public final String getReplyPrompts() {
        return getFlexInstance().getReplyPrompts();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    public final int getReplyType() {
        return getFlexInstance().getReplyType();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    public final String getRivalLinkmicIdStr() {
        return getFlexInstance().getRivalLinkmicIdStr();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    public final String getRtcExtInfo() {
        return getFlexInstance().getRtcExtInfo();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    public final long getScene() {
        return getFlexInstance().getScene();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    public final String getSceneLayoutInfo() {
        return getFlexInstance().getSceneLayoutInfo();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    public final String getSecFromUserId() {
        return getFlexInstance().getSecFromUserId();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    public final boolean getSwitchToSilence() {
        return getFlexInstance().getSwitchToSilence();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    public final String getToUserId() {
        return getFlexInstance().getToUserId();
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkMicMessage, com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge, X.C0C9G
    public final long getType() {
        return getFlexInstance().getType();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    public final int getUiLayout() {
        return getFlexInstance().getUiLayout();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    public final int getValidScene() {
        return getFlexInstance().getValidScene();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    public final long getVersion() {
        return getFlexInstance().getVersion();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    public final String get_fromUserId() {
        return getFlexInstance().get_fromUserId();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    public final String get_guestId() {
        return getFlexInstance().get_guestId();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    public final boolean isFromUser(String uid) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        return getFlexInstance().isFromUser(uid);
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    public final boolean isSupportCamera() {
        return getFlexInstance().isSupportCamera();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    public final boolean isToUser(String uid) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        return getFlexInstance().isToUser(uid);
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkMicMessage
    public void setBattleBarConfig(IBattleBarConfig value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.battleBarConfigDelegate.setValue(value);
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    public final void setChorusAccompanimentInfo(C2435009Zh c2435009Zh) {
        getFlexInstance().setChorusAccompanimentInfo(c2435009Zh);
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    public final void setChorusCDNInfo(C2566809ux c2566809ux) {
        getFlexInstance().setChorusCDNInfo(c2566809ux);
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    public final void setClientUIInfo(ClientUIInfo value) {
        Intrinsics.checkNotNullParameter(value, "value");
        getFlexInstance().setClientUIInfo(value);
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkMicMessage
    public void setCommonData(ICommonMessageData iCommonMessageData) {
        this.commonDataDelegate.setValue(iCommonMessageData);
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    public final void setInviteImage(IImageModel iImageModel) {
        getFlexInstance().setInviteImage(iImageModel);
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    public final void setInvitePrompt(String str) {
        getFlexInstance().setInvitePrompt(str);
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    public final void setInviteSubtitle(String str) {
        getFlexInstance().setInviteSubtitle(str);
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    public final void setJoinChannelData(JoinChannelData joinChannelData) {
        getFlexInstance().setJoinChannelData(joinChannelData);
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    public final void setLinkerSessionId(String str) {
        getFlexInstance().setLinkerSessionId(str);
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    public final void setPushRtcType(int i) {
        getFlexInstance().setPushRtcType(i);
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    public final void setRemoteLinkerSessionId(String str) {
        getFlexInstance().setRemoteLinkerSessionId(str);
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    public final void setRivalLinkmicIdStr(String str) {
        getFlexInstance().setRivalLinkmicIdStr(str);
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    public final void setScene(long j) {
        getFlexInstance().setScene(j);
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    public final void setUiLayout(int i) {
        getFlexInstance().setUiLayout(i);
    }

    public ILinkMicMessageExtensionImpl() {
        this((ILinkMicMessageBridge) ((FlexModel) C21248617yr.LIZLLL(ILinkMicMessageBridge.class)));
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkMicMessage
    public Map<Long, IBattleAuxiliaryMessage.AuxiliaryScoreInfo> getAuxiliaryScoreInfo() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        FlexDataNode dataNode = getDataNode();
        ILinkMicMessage.Companion.getClass();
        return (Map) dataNode.get(C0AVB.LJIIIZ, linkedHashMap);
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkMicMessage
    public long getMatchType() {
        FlexDataNode dataNode = getDataNode();
        ILinkMicMessage.Companion.getClass();
        return ((Long) dataNode.get(C0AVB.LJI, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkMicMessage
    public String getScoreUpdateLogId() {
        FlexDataNode dataNode = getDataNode();
        ILinkMicMessage.Companion.getClass();
        return (String) dataNode.get(C0AVB.LIZJ, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkMicMessage
    public int getSwitchPlayMode() {
        FlexDataNode dataNode = getDataNode();
        ILinkMicMessage.Companion.getClass();
        return ((Integer) dataNode.get(C0AVB.LJFF, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkMicMessage
    public int getUpdateMessageFrom() {
        FlexDataNode dataNode = getDataNode();
        ILinkMicMessage.Companion.getClass();
        return ((Integer) dataNode.get(C0AVB.LIZLLL, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkMicMessage
    public List<IBattleMessageScore> getUserScores() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        ILinkMicMessage.Companion.getClass();
        return (List) dataNode.get(C0AVB.LIZIZ, arrayList);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ILinkMicMessageExtensionImpl(ILinkMicMessageBridge flexInstance) {
        super(flexInstance);
        Intrinsics.checkNotNullParameter(flexInstance, "flexInstance");
        ILinkMicMessage.Companion.getClass();
        this.breakthroughInfoDelegate = new NullableCachedModelProperty<>(this.rootInternal.getDataNode(), C0AVB.LJ, null);
        this.battleBarConfigDelegate = new CachedModelProperty<>(this.rootInternal.getDataNode(), C0AVB.LJII, null);
        this.fromUserDelegate = new CachedModelProperty<>(this.rootInternal.getDataNode(), C0AVB.LJIIIIZZ, null);
        this.commonDataDelegate = new NullableCachedModelProperty<>(this.rootInternal.getDataNode(), C0AVB.LJIIJ, null);
    }
}
