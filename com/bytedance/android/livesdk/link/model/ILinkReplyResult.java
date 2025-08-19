package com.bytedance.android.livesdk.link.model;

import X.C267500ATp;
import X.InterfaceC21248217yn;
import com.bytedance.android.livesdk.link.model.bridge.ILinkReplyResultBridge;
import com.bytedance.android.livesdk.link.model.bridge.IMultiRtcInfoBridge;
import com.bytedance.android.livesdk.link.model.bridge.IPreRtcInfo;
import com.bytedance.android.livesdk.link.model.bridge.IUserVersionInfo;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.List;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public interface ILinkReplyResult extends InterfaceC21248217yn<ILinkReplyResultBridge>, ILinkReplyResultBridge {
    public static final C267500ATp Companion = C267500ATp.LIZ;

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkReplyResultBridge, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkReplyResultBridge, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    String getAccessKey();

    boolean getBizJoinChannel();

    int getBizType();

    long getCurMaxInviteNum();

    String getEventTrackingInfo();

    @Override // X.InterfaceC21248217yn
    /* synthetic */ Object getFlexInstance();

    IUserVersionInfo getInviterVersionInfo();

    IAnchorLayoutInfo getLayoutInfo();

    List<IAnchorLinkUser> getLinkUsers();

    String getLynxData();

    IMultiLiveCoreInfo getMultiLiveCoreInfo();

    IMultiRtcInfoBridge getMultiRtcInfo();

    IPreRtcInfo getPreRtcInfo();

    int getSwitchToScene();

    int getToBizType();

    long getVersion();

    void setLinkUsers(List<? extends IAnchorLinkUser> list);

    void setPreRtcInfo(IPreRtcInfo iPreRtcInfo);
}
