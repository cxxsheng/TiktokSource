package com.bytedance.android.livesdk.link.model;

import X.C267530ATs;
import X.InterfaceC21248217yn;
import com.bytedance.android.livesdk.link.model.bridge.IMultiRtcInfoBridge;
import com.bytedance.android.livesdk.link.model.bridge.IPreRtcInfo;
import com.bytedance.android.livesdk.link.model.bridge.IUserVersionInfo;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.List;
import java.util.Map;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public interface ILinkerReplyContent extends InterfaceC21248217yn<com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerReplyContent>, com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerReplyContent {
    public static final C267530ATs Companion = C267530ATs.LIZ;

    @Override // com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerReplyContent, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerReplyContent, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    String getBattleAttachedInfoStr();

    String getBattleConfigSettingStr();

    boolean getBizJoinChannel();

    int getBizType();

    String getClientAttachedInfoStr();

    String getEventTrackingInfo();

    @Override // X.InterfaceC21248217yn
    /* synthetic */ Object getFlexInstance();

    ILinkMicInfo getFromLinkmicInfo();

    long getFromRoomId();

    String getFromUid();

    String getKickedUsersniqueId();

    IAnchorLayoutInfo getLayoutInfo();

    long getLinkType();

    List<IAnchorLinkUser> getLinkUsers();

    Map<Long, IRoomLinkerContent> getLinkerContentMap();

    ILinkerSetting getLinkerSetting();

    long getMatchType();

    IMultiChannelInfo getMultiChannelInfo();

    IMultiLiveCoreInfo getMultiLiveCoreInfo();

    int getMultiPkMode();

    IMultiRtcInfoBridge getMultiRtcInfo();

    IPreRtcInfo getPreRtcInfo();

    long getReplyStatus();

    IUserVersionInfo getReplyVersionInfo();

    int getSwitchToScene();

    int getToBizType();

    ILinkMicInfo getToLinkmicInfo();

    String getToUid();

    String getToast();

    long getVersion();

    void setLinkUsers(List<? extends IAnchorLinkUser> list);

    void setPreRtcInfo(IPreRtcInfo iPreRtcInfo);
}
