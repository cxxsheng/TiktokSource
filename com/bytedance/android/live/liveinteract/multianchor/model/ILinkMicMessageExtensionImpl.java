package com.bytedance.android.live.liveinteract.multianchor.model;

import X.C07WH;
import X.C21248617yr;
import X.C2435009Zh;
import X.C2566809ux;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.message.ICommonMessageData;
import com.bytedance.android.live.base.model.message.IText;
import com.bytedance.android.live.liveinteract.multianchor.model.ILinkMicMessage;
import com.bytedance.android.live.liveinteract.plantform.model.GameInviteInfo;
import com.bytedance.android.live.liveinteract.plantform.model.IAudienceActionSource;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkerBaseInfo;
import com.bytedance.android.live.liveinteract.plantform.model.IMCUContent;
import com.bytedance.android.live.liveinteract.plantform.model.IMessageBoardInfo;
import com.bytedance.android.live.liveinteract.plantform.model.ITeamFightJoinTeamInfo;
import com.bytedance.android.live.liveinteract.plantform.model.JoinChannelData;
import com.bytedance.android.livesdk.chatroom.model.interact.IMultiRtcInfo;
import com.bytedance.android.livesdk.link.model.ILinkerGame;
import com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge;
import com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge;
import com.bytedance.android.livesdk.link.model.bridge.ILinkmicMediaInfoBridge;
import com.bytedance.android.livesdk.link.model.bridge.IMultiLiveCoreInfoBridge;
import com.bytedance.android.livesdk.link.model.bridge.IRoomLinkerContentBridge;
import com.bytedance.android.livesdk.message.linker.IAnchorLinkmicInfo;
import com.bytedance.android.livesdk.message.model.IInvitorInfo;
import com.bytedance.android.livesdkapi.depend.message.ClientUIInfo;
import com.bytedance.android.livesdkapi.depend.model.live.linker.IBanUser;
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
    public final long anchorLinkMicId;
    public final String anchorLinkMicIdStr;
    public C2566809ux chorusCDNInfo;
    public NullableCachedModelProperty<C2566809ux> chorusCDNInfoDelegate;
    public final String functionType2;
    public final ILinkmicMediaInfoBridge guestLinkMicInfo;
    public NullableCachedModelProperty<ILinkmicMediaInfoBridge> guestLinkMicInfoDelegate;
    public IImageModel inviteImage;
    public NullableCachedModelProperty<IImageModel> inviteImageDelegate;
    public String invitePrompt;
    public String inviteSubtitle;
    public JoinChannelData joinChannelData;
    public NullableCachedModelProperty<JoinChannelData> joinChannelDataDelegate;
    public final ILinkerGame linkGameInfo;
    public NullableCachedModelProperty<ILinkerGame> linkGameInfoDelegate;
    public List<IAnchorLinkUserBridge> linkedListUsers;
    public Map<Long, ? extends IRoomLinkerContentBridge> linkerContentMap;
    public String linkerSessionId;
    public final String liveCoreExtInfo;
    public final long matchType;
    public final IMCUContent mcuContent;
    public CachedModelProperty<IMCUContent> mcuContentDelegate;
    public final IMultiLiveCoreInfoBridge multiLiveCoreInfo;
    public NullableCachedModelProperty<IMultiLiveCoreInfoBridge> multiLiveCoreInfoDelegate;
    public final IMultiRtcInfo multiRtcInfo;
    public CachedModelProperty<IMultiRtcInfo> multiRtcInfoDelegate;
    public final List<Integer> playModes;
    public int pushRtcType;
    public String remoteLinkerSessionId;
    public final String replyPrompts;
    public final int replyType;
    public String rivalLinkmicIdStr;
    public final String rtcExtInfo;
    public long scene;
    public final String scoreUpdateLogId;
    public final int switchPlayMode;
    public int uiLayout;
    public final int updateMessageFrom;
    public final long version;

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    public final String getAckMessage() {
        return getFlexInstance().getAckMessage();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    public final IAudienceActionSource getActionSource() {
        return getFlexInstance().getActionSource();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    public final IAnchorLinkmicInfo getBackupInfo() {
        return getFlexInstance().getBackupInfo();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    public final IBanUser getBanAnchorInfo() {
        return getFlexInstance().getBanAnchorInfo();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    public final ICommonMessageData getBaseMessage() {
        return getFlexInstance().getBaseMessage();
    }

    @Override // com.bytedance.android.live.liveinteract.multianchor.model.ILinkMicMessage, com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    public final long getChannelId() {
        return getFlexInstance().getChannelId();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    public final C2435009Zh getChorusAccompanimentInfo() {
        return getFlexInstance().getChorusAccompanimentInfo();
    }

    @Override // com.bytedance.android.live.liveinteract.multianchor.model.ILinkMicMessage, com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    public C2566809ux getChorusCDNInfo() {
        return this.chorusCDNInfoDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    public final ClientUIInfo getClientUIInfo() {
        return getFlexInstance().getClientUIInfo();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    public final int getControlType() {
        return getFlexInstance().getControlType();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    public final String getFromUserIdStr() {
        return getFlexInstance().getFromUserIdStr();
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

    @Override // com.bytedance.android.live.liveinteract.multianchor.model.ILinkMicMessage, com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    public ILinkmicMediaInfoBridge getGuestLinkMicInfo() {
        return this.guestLinkMicInfoDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    public final int getInitSource() {
        return getFlexInstance().getInitSource();
    }

    @Override // com.bytedance.android.live.liveinteract.multianchor.model.ILinkMicMessage, com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    public IImageModel getInviteImage() {
        return this.inviteImageDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    public final IText getInviteMsg() {
        return getFlexInstance().getInviteMsg();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    public final IInvitorInfo getInvitorInfo() {
        return getFlexInstance().getInvitorInfo();
    }

    @Override // com.bytedance.android.live.liveinteract.multianchor.model.ILinkMicMessage, com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    public JoinChannelData getJoinChannelData() {
        return this.joinChannelDataDelegate.getValue();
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

    @Override // com.bytedance.android.live.liveinteract.multianchor.model.ILinkMicMessage, com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    public ILinkerGame getLinkGameInfo() {
        return this.linkGameInfoDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    public final int getLinkType() {
        return getFlexInstance().getLinkType();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    public final ILinkerBaseInfo getLinkerBaseInfo() {
        return getFlexInstance().getLinkerBaseInfo();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    public final List<LinkmicPositionItem> getLockedPositions() {
        return getFlexInstance().getLockedPositions();
    }

    @Override // com.bytedance.android.live.liveinteract.multianchor.model.ILinkMicMessage, com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    public IMCUContent getMcuContent() {
        return this.mcuContentDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    public final IMessageBoardInfo getMessageBoardInfo() {
        return getFlexInstance().getMessageBoardInfo();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    public final long getMessageId() {
        return getFlexInstance().getMessageId();
    }

    @Override // com.bytedance.android.live.liveinteract.multianchor.model.ILinkMicMessage, com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    public IMultiLiveCoreInfoBridge getMultiLiveCoreInfo() {
        return this.multiLiveCoreInfoDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    public IMultiRtcInfo getMultiRtcInfo() {
        return this.multiRtcInfoDelegate.getValue();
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
    public final String getPrompts() {
        return getFlexInstance().getPrompts();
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

    @Override // com.bytedance.android.live.liveinteract.multianchor.model.ILinkMicMessage, com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge, X.C0C9G
    public final long getType() {
        return getFlexInstance().getType();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    public final int getValidScene() {
        return getFlexInstance().getValidScene();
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

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    public final void setChorusAccompanimentInfo(C2435009Zh c2435009Zh) {
        getFlexInstance().setChorusAccompanimentInfo(c2435009Zh);
    }

    @Override // com.bytedance.android.live.liveinteract.multianchor.model.ILinkMicMessage, com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    public void setChorusCDNInfo(C2566809ux c2566809ux) {
        this.chorusCDNInfoDelegate.setValue(c2566809ux);
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    public final void setClientUIInfo(ClientUIInfo value) {
        Intrinsics.checkNotNullParameter(value, "value");
        getFlexInstance().setClientUIInfo(value);
    }

    @Override // com.bytedance.android.live.liveinteract.multianchor.model.ILinkMicMessage, com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    public void setInviteImage(IImageModel iImageModel) {
        this.inviteImageDelegate.setValue(iImageModel);
    }

    @Override // com.bytedance.android.live.liveinteract.multianchor.model.ILinkMicMessage, com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    public void setJoinChannelData(JoinChannelData joinChannelData) {
        this.joinChannelDataDelegate.setValue(joinChannelData);
    }

    public ILinkMicMessageExtensionImpl() {
        this((ILinkMicMessageBridge) ((FlexModel) C21248617yr.LIZLLL(ILinkMicMessageBridge.class)));
    }

    @Override // com.bytedance.android.live.liveinteract.multianchor.model.ILinkMicMessage
    public long getAnchorLinkMicId() {
        FlexDataNode dataNode = getDataNode();
        ILinkMicMessage.Companion.getClass();
        return ((Long) dataNode.get(ILinkMicMessage.Companion.LJI, 0L)).longValue();
    }

    @Override // com.bytedance.android.live.liveinteract.multianchor.model.ILinkMicMessage, com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    public String getAnchorLinkMicIdStr() {
        FlexDataNode dataNode = getDataNode();
        ILinkMicMessage.Companion.getClass();
        return (String) dataNode.get(ILinkMicMessage.Companion.LJFF, "");
    }

    @Override // com.bytedance.android.live.liveinteract.multianchor.model.ILinkMicMessage, com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    public String getFunctionType2() {
        FlexDataNode dataNode = getDataNode();
        ILinkMicMessage.Companion.getClass();
        return (String) dataNode.get(ILinkMicMessage.Companion.LJIJJLI, "");
    }

    @Override // com.bytedance.android.live.liveinteract.multianchor.model.ILinkMicMessage, com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    public String getInvitePrompt() {
        FlexDataNode dataNode = getDataNode();
        ILinkMicMessage.Companion.getClass();
        return (String) dataNode.get(ILinkMicMessage.Companion.LJJIII, null);
    }

    @Override // com.bytedance.android.live.liveinteract.multianchor.model.ILinkMicMessage, com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    public String getInviteSubtitle() {
        FlexDataNode dataNode = getDataNode();
        ILinkMicMessage.Companion.getClass();
        return (String) dataNode.get(ILinkMicMessage.Companion.LJJIIJ, null);
    }

    @Override // com.bytedance.android.live.liveinteract.multianchor.model.ILinkMicMessage, com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    public List<IAnchorLinkUserBridge> getLinkedListUsers() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        ILinkMicMessage.Companion.getClass();
        List<IAnchorLinkUserBridge> list = (List) dataNode.get(ILinkMicMessage.Companion.LJIJ, arrayList);
        if (list == null) {
            return null;
        }
        return list;
    }

    @Override // com.bytedance.android.live.liveinteract.multianchor.model.ILinkMicMessage, com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    public Map<Long, IRoomLinkerContentBridge> getLinkerContentMap() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        FlexDataNode dataNode = getDataNode();
        ILinkMicMessage.Companion.getClass();
        return (Map) dataNode.get(ILinkMicMessage.Companion.LJIJJ, linkedHashMap);
    }

    @Override // com.bytedance.android.live.liveinteract.multianchor.model.ILinkMicMessage, com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    public String getLinkerSessionId() {
        FlexDataNode dataNode = getDataNode();
        ILinkMicMessage.Companion.getClass();
        return (String) dataNode.get(ILinkMicMessage.Companion.LJJ, null);
    }

    @Override // com.bytedance.android.live.liveinteract.multianchor.model.ILinkMicMessage, com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    public String getLiveCoreExtInfo() {
        FlexDataNode dataNode = getDataNode();
        ILinkMicMessage.Companion.getClass();
        return (String) dataNode.get(ILinkMicMessage.Companion.LJII, "");
    }

    @Override // com.bytedance.android.live.liveinteract.multianchor.model.ILinkMicMessage
    public long getMatchType() {
        FlexDataNode dataNode = getDataNode();
        ILinkMicMessage.Companion.getClass();
        return ((Long) dataNode.get(ILinkMicMessage.Companion.LJ, 0L)).longValue();
    }

    @Override // com.bytedance.android.live.liveinteract.multianchor.model.ILinkMicMessage, com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    public List<Integer> getPlayModes() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        ILinkMicMessage.Companion.getClass();
        List<Integer> list = (List) dataNode.get(ILinkMicMessage.Companion.LJIIZILJ, arrayList);
        if (list == null) {
            return null;
        }
        return list;
    }

    @Override // com.bytedance.android.live.liveinteract.multianchor.model.ILinkMicMessage, com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    public int getPushRtcType() {
        FlexDataNode dataNode = getDataNode();
        ILinkMicMessage.Companion.getClass();
        return ((Integer) dataNode.get(ILinkMicMessage.Companion.LJJIIZI, 0)).intValue();
    }

    @Override // com.bytedance.android.live.liveinteract.multianchor.model.ILinkMicMessage, com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    public String getRemoteLinkerSessionId() {
        FlexDataNode dataNode = getDataNode();
        ILinkMicMessage.Companion.getClass();
        return (String) dataNode.get(ILinkMicMessage.Companion.LJJI, null);
    }

    @Override // com.bytedance.android.live.liveinteract.multianchor.model.ILinkMicMessage, com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    public String getReplyPrompts() {
        FlexDataNode dataNode = getDataNode();
        ILinkMicMessage.Companion.getClass();
        return (String) dataNode.get(ILinkMicMessage.Companion.LJIIIZ, null);
    }

    @Override // com.bytedance.android.live.liveinteract.multianchor.model.ILinkMicMessage, com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    public int getReplyType() {
        FlexDataNode dataNode = getDataNode();
        ILinkMicMessage.Companion.getClass();
        return ((Integer) dataNode.get(ILinkMicMessage.Companion.LJIIJJI, 0)).intValue();
    }

    @Override // com.bytedance.android.live.liveinteract.multianchor.model.ILinkMicMessage, com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    public String getRivalLinkmicIdStr() {
        FlexDataNode dataNode = getDataNode();
        ILinkMicMessage.Companion.getClass();
        return (String) dataNode.get(ILinkMicMessage.Companion.LJIL, null);
    }

    @Override // com.bytedance.android.live.liveinteract.multianchor.model.ILinkMicMessage, com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    public String getRtcExtInfo() {
        FlexDataNode dataNode = getDataNode();
        ILinkMicMessage.Companion.getClass();
        return (String) dataNode.get(ILinkMicMessage.Companion.LJIILJJIL, "");
    }

    @Override // com.bytedance.android.live.liveinteract.multianchor.model.ILinkMicMessage, com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    public long getScene() {
        FlexDataNode dataNode = getDataNode();
        ILinkMicMessage.Companion.getClass();
        return ((Long) dataNode.get(ILinkMicMessage.Companion.LJIIJ, 0L)).longValue();
    }

    @Override // com.bytedance.android.live.liveinteract.multianchor.model.ILinkMicMessage
    public String getScoreUpdateLogId() {
        FlexDataNode dataNode = getDataNode();
        ILinkMicMessage.Companion.getClass();
        return (String) dataNode.get(ILinkMicMessage.Companion.LIZIZ, "");
    }

    @Override // com.bytedance.android.live.liveinteract.multianchor.model.ILinkMicMessage
    public int getSwitchPlayMode() {
        FlexDataNode dataNode = getDataNode();
        ILinkMicMessage.Companion.getClass();
        return ((Integer) dataNode.get(ILinkMicMessage.Companion.LIZLLL, 0)).intValue();
    }

    @Override // com.bytedance.android.live.liveinteract.multianchor.model.ILinkMicMessage, com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    public int getUiLayout() {
        FlexDataNode dataNode = getDataNode();
        ILinkMicMessage.Companion.getClass();
        return ((Integer) dataNode.get(ILinkMicMessage.Companion.LJIIIIZZ, 0)).intValue();
    }

    @Override // com.bytedance.android.live.liveinteract.multianchor.model.ILinkMicMessage
    public int getUpdateMessageFrom() {
        FlexDataNode dataNode = getDataNode();
        ILinkMicMessage.Companion.getClass();
        return ((Integer) dataNode.get(ILinkMicMessage.Companion.LIZJ, 0)).intValue();
    }

    @Override // com.bytedance.android.live.liveinteract.multianchor.model.ILinkMicMessage, com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    public long getVersion() {
        FlexDataNode dataNode = getDataNode();
        ILinkMicMessage.Companion.getClass();
        return ((Long) dataNode.get(ILinkMicMessage.Companion.LJIJI, 0L)).longValue();
    }

    @Override // com.bytedance.android.live.liveinteract.multianchor.model.ILinkMicMessage, com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    public void setInvitePrompt(String str) {
        FlexDataNode dataNode = getDataNode();
        ILinkMicMessage.Companion.getClass();
        dataNode.set(ILinkMicMessage.Companion.LJJIII, str);
    }

    @Override // com.bytedance.android.live.liveinteract.multianchor.model.ILinkMicMessage, com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    public void setInviteSubtitle(String str) {
        FlexDataNode dataNode = getDataNode();
        ILinkMicMessage.Companion.getClass();
        dataNode.set(ILinkMicMessage.Companion.LJJIIJ, str);
    }

    @Override // com.bytedance.android.live.liveinteract.multianchor.model.ILinkMicMessage
    public void setLinkerContentMap(Map<Long, ? extends IRoomLinkerContentBridge> map) {
        FlexDataNode dataNode = getDataNode();
        ILinkMicMessage.Companion.getClass();
        dataNode.set(ILinkMicMessage.Companion.LJIJJ, map);
    }

    @Override // com.bytedance.android.live.liveinteract.multianchor.model.ILinkMicMessage, com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    public void setLinkerSessionId(String str) {
        FlexDataNode dataNode = getDataNode();
        ILinkMicMessage.Companion.getClass();
        dataNode.set(ILinkMicMessage.Companion.LJJ, str);
    }

    @Override // com.bytedance.android.live.liveinteract.multianchor.model.ILinkMicMessage, com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    public void setRemoteLinkerSessionId(String str) {
        FlexDataNode dataNode = getDataNode();
        ILinkMicMessage.Companion.getClass();
        dataNode.set(ILinkMicMessage.Companion.LJJI, str);
    }

    @Override // com.bytedance.android.live.liveinteract.multianchor.model.ILinkMicMessage, com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    public void setRivalLinkmicIdStr(String str) {
        FlexDataNode dataNode = getDataNode();
        ILinkMicMessage.Companion.getClass();
        dataNode.set(ILinkMicMessage.Companion.LJIL, str);
    }

    @Override // com.bytedance.android.live.liveinteract.multianchor.model.ILinkMicMessage
    public void setLinkedListUsers(List<IAnchorLinkUserBridge> list) {
        if (list == null) {
            list = null;
        }
        FlexDataNode dataNode = getDataNode();
        ILinkMicMessage.Companion.getClass();
        dataNode.set(ILinkMicMessage.Companion.LJIJ, list);
    }

    @Override // com.bytedance.android.live.liveinteract.multianchor.model.ILinkMicMessage, com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    public void setPushRtcType(int i) {
        FlexDataNode dataNode = getDataNode();
        ILinkMicMessage.Companion.getClass();
        dataNode.set(ILinkMicMessage.Companion.LJJIIZI, Integer.valueOf(i));
    }

    @Override // com.bytedance.android.live.liveinteract.multianchor.model.ILinkMicMessage, com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    public void setScene(long j) {
        FlexDataNode dataNode = getDataNode();
        ILinkMicMessage.Companion.getClass();
        dataNode.set(ILinkMicMessage.Companion.LJIIJ, Long.valueOf(j));
    }

    @Override // com.bytedance.android.live.liveinteract.multianchor.model.ILinkMicMessage, com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    public void setUiLayout(int i) {
        FlexDataNode dataNode = getDataNode();
        ILinkMicMessage.Companion.getClass();
        dataNode.set(ILinkMicMessage.Companion.LJIIIIZZ, Integer.valueOf(i));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ILinkMicMessageExtensionImpl(ILinkMicMessageBridge flexInstance) {
        super(flexInstance);
        Intrinsics.checkNotNullParameter(flexInstance, "flexInstance");
        ILinkMicMessage.Companion.getClass();
        this.mcuContentDelegate = new CachedModelProperty<>(this.rootInternal.getDataNode(), ILinkMicMessage.Companion.LJIIL, null);
        this.multiRtcInfoDelegate = new CachedModelProperty<>(this.rootInternal.getDataNode(), ILinkMicMessage.Companion.LJIILIIL, null);
        this.guestLinkMicInfoDelegate = new NullableCachedModelProperty<>(this.rootInternal.getDataNode(), ILinkMicMessage.Companion.LJIILL, null);
        this.multiLiveCoreInfoDelegate = new NullableCachedModelProperty<>(this.rootInternal.getDataNode(), ILinkMicMessage.Companion.LJIILLIIL, null);
        this.linkGameInfoDelegate = new NullableCachedModelProperty<>(this.rootInternal.getDataNode(), ILinkMicMessage.Companion.LJJIFFI, null);
        this.inviteImageDelegate = new NullableCachedModelProperty<>(this.rootInternal.getDataNode(), ILinkMicMessage.Companion.LJJII, null);
        this.joinChannelDataDelegate = new NullableCachedModelProperty<>(this.rootInternal.getDataNode(), ILinkMicMessage.Companion.LJJIIJZLJL, null);
        this.chorusCDNInfoDelegate = new NullableCachedModelProperty<>(this.rootInternal.getDataNode(), ILinkMicMessage.Companion.LJJIIZ, null);
    }
}
