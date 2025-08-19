package com.bytedance.android.livesdk.link.model;

import X.C267510ATq;
import X.InterfaceC21248217yn;
import com.bytedance.android.livesdk.link.model.bridge.ILinkInviteResultBridge;
import com.bytedance.android.livesdk.link.model.bridge.IMultiRtcInfoBridge;
import com.bytedance.android.livesdk.link.model.bridge.IPreRtcInfo;
import com.bytedance.android.livesdk.link.model.bridge.IUserVersionInfo;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public interface ILinkInviteResult extends InterfaceC21248217yn<ILinkInviteResultBridge>, ILinkInviteResultBridge {
    public static final C267510ATq Companion = C267510ATq.LIZ;

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkInviteResultBridge, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkInviteResultBridge, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    String getBattleAttachedInfo();

    int getBizType();

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkInviteResultBridge
    /* synthetic */ long getChannelId();

    String getEventTrackingInfo();

    @Override // X.InterfaceC21248217yn
    /* synthetic */ Object getFlexInstance();

    IRoom getInviteeRoom();

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkInviteResultBridge
    /* synthetic */ boolean getInviteeWithAudience();

    String getLinkMicIdStr();

    String getLynxData();

    IMultiChannelInfo getMultiChannelInfo();

    IMultiLiveCoreInfo getMultiLiveCoreInfo();

    IMultiRtcInfoBridge getMultiRtcInfo();

    int getPkCheckState();

    IPreRtcInfo getPreRtcInfo();

    String getRtcExtInfo();

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkInviteResultBridge
    /* synthetic */ long getScene();

    boolean getSupportMultiInvite();

    int getSwitchPlayMode();

    String getToast();

    int getVendor();

    IUserVersionInfo getVersionInfo();

    IVoteSetting getVoteSetting();

    long getWaitSec();
}
