package com.bytedance.android.livesdk.link.model;

import X.C267560ATv;
import X.InterfaceC1638720sdX;
import X.InterfaceC21248217yn;
import com.bytedance.android.live.base.model.data.ILinkRoomFightUpdateContent;
import com.bytedance.android.live.base.model.message.ICommonMessageData;
import com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public interface ILinkerMessage extends InterfaceC21248217yn<ILinkerMessageBridge>, ILinkerMessageBridge, InterfaceC1638720sdX {
    public static final C267560ATv Companion = C267560ATv.LIZ;

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    IAnchorUpdateLayoutContent getAnchorUpdateLayoutContent();

    IAnchorUpdateLinkmicConfigContent getAnchorUpdateLinkMicConfigContent();

    ILinkerCancelContent getCancel();

    ILinkerCloseContent getClose();

    @Override // X.InterfaceC1638720sdX
    /* synthetic */ ICommonMessageData getCommonData();

    ICrossRoomRTCInfoContent getCrossRoomRTCInfoContent();

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge
    /* synthetic */ String getExtraStr();

    @Override // X.InterfaceC21248217yn
    /* synthetic */ Object getFlexInstance();

    ILinkerInviteContent getInvite();

    ILinkerLinkedListChangeContent getLinkedListChange();

    ILinkerBanContent getLinkerBanContent();

    ILinkerChangeMultiPkTabOrTeamInfoContent getLinkerChangeMultiPkTeamInfoContent();

    ILinkRoomFightUpdateContent getLinkerCrossRoomUpdateContent();

    String getLynxData();

    ILinkerReplyContent getReply();

    ILinkerSwitchChannelCancelContent getSwitchChannelCancelContent();

    ILinkerSwitchChannelInviteContent getSwitchChannelInviteContent();

    ILinkerSwitchChannelReplyContent getSwitchChannelReplyContent();

    ILinkerSwitchSceneContent getSwitchSceneContent();

    long getVersion();

    ILinkerWaitingListChangeContent getWaitingListChange();

    /* synthetic */ void setCommonData(ICommonMessageData iCommonMessageData);
}
