package com.bytedance.android.livesdk.link.model;

import X.C267550ATu;
import X.InterfaceC21248217yn;
import com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge;
import com.bytedance.android.livesdk.link.model.bridge.ILinkerInviteContentBridge;
import com.bytedance.android.livesdk.link.model.bridge.IMultiRtcInfoBridge;
import com.bytedance.android.livesdk.link.model.bridge.IPreRtcInfo;
import com.bytedance.android.livesdk.link.model.bridge.IUserVersionInfo;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.List;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public interface ILinkerInviteContent extends InterfaceC21248217yn<ILinkerInviteContentBridge>, ILinkerInviteContentBridge {
    public static final C267550ATu Companion = C267550ATu.LIZ;

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerInviteContentBridge, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerInviteContentBridge, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    IAnchorLinkUser getAppliedUser();

    String getBattleAttachedInfoStr();

    int getBizType();

    String getClientAttachedInfoStr();

    long getCurInviteNum();

    String getEventTrackingInfo();

    @Override // X.InterfaceC21248217yn
    /* synthetic */ Object getFlexInstance();

    ILinkMicInfo getFromLinkMicInfo();

    long getFromRoomId();

    String getGameAppId();

    String getInviteRejectTemporaryText();

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerInviteContentBridge
    /* synthetic */ int getInviteSource();

    IAnchorLinkUser getInviteUser();

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerInviteContentBridge
    /* synthetic */ List<IAnchorLinkUserBridge> getInviteeFollowUsers();

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerInviteContentBridge
    /* synthetic */ List<IAnchorLinkUserBridge> getInviterUsers();

    IUserVersionInfo getInviterVersionInfo();

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerInviteContentBridge
    /* synthetic */ boolean getInviterWithAudience();

    IMultiChannelInfo getMultiChannelInfo();

    IMultiLiveCoreInfo getMultiLiveCoreInfo();

    int getMultiPkMode();

    IMultiRtcInfoBridge getMultiRtcInfo();

    String getPeerDesc();

    IPreRtcInfo getPreRtcInfo();

    boolean getSupportMultiInvite();

    boolean getSupportMultiPkTeamMode();

    List<IBattleRivalTag> getTags();

    long getToJoinChannelId();

    String getToLinkMicIdStr();

    long getToRoomId();

    String getToRtcExtInfo();

    long getWaitSec();

    void setPreRtcInfo(IPreRtcInfo iPreRtcInfo);
}
