package com.bytedance.android.livesdk.link.model.bridge;

import X.C0AWT;
import X.C0C9G;
import X.C2435009Zh;
import X.C2566809ux;
import X.InterfaceC21248217yn;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.message.ICommonMessageData;
import com.bytedance.android.live.base.model.message.IText;
import com.bytedance.android.live.liveinteract.multianchor.model.LinkmicPositionItem;
import com.bytedance.android.live.liveinteract.plantform.model.GameInviteInfo;
import com.bytedance.android.live.liveinteract.plantform.model.IAudienceActionSource;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkerBaseInfo;
import com.bytedance.android.live.liveinteract.plantform.model.IMCUContent;
import com.bytedance.android.live.liveinteract.plantform.model.IMessageBoardInfo;
import com.bytedance.android.live.liveinteract.plantform.model.ITeamFightJoinTeamInfo;
import com.bytedance.android.live.liveinteract.plantform.model.JoinChannelData;
import com.bytedance.android.livesdk.link.model.ILinkerGame;
import com.bytedance.android.livesdk.message.linker.IAnchorLinkmicInfo;
import com.bytedance.android.livesdk.message.model.IInvitorInfo;
import com.bytedance.android.livesdkapi.depend.message.ClientUIInfo;
import com.bytedance.android.livesdkapi.depend.model.live.linker.IBanUser;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface ILinkMicMessageBridge extends FlexModel<ILinkMicMessageBridge>, C0C9G {
    public static final C0AWT Companion = new Object() { // from class: X.0AWT
    };

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    String getAckMessage();

    IAudienceActionSource getActionSource();

    String getAnchorLinkMicIdStr();

    IAnchorLinkmicInfo getBackupInfo();

    IBanUser getBanAnchorInfo();

    ICommonMessageData getBaseMessage();

    /* synthetic */ long getChannelId();

    C2435009Zh getChorusAccompanimentInfo();

    C2566809ux getChorusCDNInfo();

    ClientUIInfo getClientUIInfo();

    int getControlType();

    String getFromUserIdStr();

    String getFunctionType2();

    String getGameBarrageLinkerFinishReason();

    GameInviteInfo getGameInviteInfo();

    String getGetFromUserId();

    ILinkmicMediaInfoBridge getGuestLinkMicInfo();

    int getInitSource();

    IImageModel getInviteImage();

    IText getInviteMsg();

    String getInvitePrompt();

    String getInviteSubtitle();

    IInvitorInfo getInvitorInfo();

    JoinChannelData getJoinChannelData();

    ITeamFightJoinTeamInfo getJoinTeamFightInfo();

    int getKickOutSource();

    int getLayout();

    long getLinkDuration();

    ILinkerGame getLinkGameInfo();

    int getLinkType();

    List<IAnchorLinkUserBridge> getLinkedListUsers();

    ILinkerBaseInfo getLinkerBaseInfo();

    Map<Long, IRoomLinkerContentBridge> getLinkerContentMap();

    String getLinkerSessionId();

    String getLiveCoreExtInfo();

    List<LinkmicPositionItem> getLockedPositions();

    IMCUContent getMcuContent();

    IMessageBoardInfo getMessageBoardInfo();

    long getMessageId();

    IMultiLiveCoreInfoBridge getMultiLiveCoreInfo();

    IMultiRtcInfoBridge getMultiRtcInfo();

    String getOpenSource();

    long getPaidCount();

    List<Integer> getPlayModes();

    String getPrompts();

    int getPushRtcType();

    String getRemoteLinkerSessionId();

    String getReplyPrompts();

    int getReplyType();

    String getRivalLinkmicIdStr();

    String getRtcExtInfo();

    long getScene();

    String getSceneLayoutInfo();

    String getSecFromUserId();

    boolean getSwitchToSilence();

    String getToUserId();

    /* synthetic */ long getType();

    int getUiLayout();

    int getValidScene();

    long getVersion();

    String get_fromUserId();

    String get_guestId();

    boolean isFromUser(String str);

    boolean isSupportCamera();

    boolean isToUser(String str);

    void setChorusAccompanimentInfo(C2435009Zh c2435009Zh);

    void setChorusCDNInfo(C2566809ux c2566809ux);

    void setClientUIInfo(ClientUIInfo clientUIInfo);

    void setInviteImage(IImageModel iImageModel);

    void setInvitePrompt(String str);

    void setInviteSubtitle(String str);

    void setJoinChannelData(JoinChannelData joinChannelData);

    void setLinkerSessionId(String str);

    void setPushRtcType(int i);

    void setRemoteLinkerSessionId(String str);

    void setRivalLinkmicIdStr(String str);

    void setScene(long j);

    void setUiLayout(int i);

    public static final class DefaultImpls {
        public static boolean isFromUser(ILinkMicMessageBridge iLinkMicMessageBridge, String uid) {
            Intrinsics.checkNotNullParameter(uid, "uid");
            return Intrinsics.areEqual(iLinkMicMessageBridge.getToUserId(), uid);
        }

        public static boolean isToUser(ILinkMicMessageBridge iLinkMicMessageBridge, String uid) {
            Intrinsics.checkNotNullParameter(uid, "uid");
            return Intrinsics.areEqual(iLinkMicMessageBridge.getFromUserIdStr(), uid);
        }
    }
}
