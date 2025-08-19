package com.bytedance.android.livesdk.chatroom.model.interact;

import X.InterfaceC21248217yn;
import com.bytedance.android.live.liveinteract.plantform.model.IEarlyJoinChannelData;
import com.bytedance.android.live.liveinteract.plantform.model.IMCUContent;
import com.bytedance.android.livesdk.link.model.bridge.IMultiChannelInfoBridge;
import com.bytedance.android.livesdk.link.model.bridge.IMultiLiveCoreInfoBridge;
import com.bytedance.android.livesdk.link.model.bridge.IMultiRtcInfoBridge;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes52.dex */
public interface IAudienceLinkReplyResult extends FlexModel<IAudienceLinkReplyResult> {
    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    String getAccessKey();

    String getAnchorLinkMicIdStr();

    int getConfluenceType();

    IEarlyJoinChannelData getEarlyJoinChannelData();

    int getLinkMicId();

    String getLinkMicIdStr();

    IMCUContent getMcuContent();

    IMultiChannelInfoBridge getMultiChannelInfo();

    IMultiLiveCoreInfoBridge getMultiLiveCoreInfo();

    IMultiRtcInfoBridge getMultiRtcInfo();

    long getRivalLinkmicId();

    String getRivalLinkmicIdStr();

    String getRtcAppId();

    String getRtcAppSign();

    String getRtcExtInfo();

    int getVendor();

    boolean isCanJoinChannelDirectly();
}
