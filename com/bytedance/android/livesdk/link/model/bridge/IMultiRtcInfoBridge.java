package com.bytedance.android.livesdk.link.model.bridge;

import X.InterfaceC21248217yn;
import com.bytedance.android.livesdk.chatroom.model.interact.GameBarrageRtcInfo;
import com.bytedance.android.livesdk.chatroom.model.interact.ICrossRoomLinkmicRtcInfo;
import com.bytedance.android.livesdk.chatroom.model.interact.IVideoEqualRoomRtcInfo;
import com.bytedance.android.livesdk.chatroom.model.interact.IVideoPositionRtcInfo;
import com.bytedance.android.livesdk.link.model.ISingingChallengeRtcInfo;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface IMultiRtcInfoBridge extends FlexModel<IMultiRtcInfoBridge> {
    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    ICrossRoomLinkmicRtcInfo getCrossRoomLinkmicRtcInfo();

    GameBarrageRtcInfo getGameBarrageRtcInfo();

    /* synthetic */ IMultiAnchorLinkMicRtcInfoBridge getMultiAnchorLinkMicRtcInfo();

    ISingingChallengeRtcInfo getSingingChallengeRtcInfo();

    IVideoEqualRoomRtcInfo getVideoEqualRoomRtcInfo();

    IVideoPositionRtcInfo getVideoPositionRtcInfo();
}
