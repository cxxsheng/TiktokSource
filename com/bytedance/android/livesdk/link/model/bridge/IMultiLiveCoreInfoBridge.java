package com.bytedance.android.livesdk.link.model.bridge;

import X.InterfaceC21248217yn;
import com.bytedance.android.livesdk.chatroom.model.interact.IKTVLiveCoreInfo;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface IMultiLiveCoreInfoBridge extends FlexModel<IMultiLiveCoreInfoBridge> {
    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    IKTVLiveCoreInfo getKtvLiveCoreInfo();

    /* synthetic */ IMultiAnchorLinkmicLiveCoreInfoBridge getMultiAnchorLiveCoreInfo();

    ISingingChallengeLiveCoreInfoBridge getSingingChallengeLiveCoreInfo();

    IVideoEqualRoomLiveCoreInfoBridge getVideoEqualRoomLiveCoreInfo();

    IVideoPositionLiveCoreInfoBridge getVideoPositionLiveCoreInfo();

    void setKtvLiveCoreInfo(IKTVLiveCoreInfo iKTVLiveCoreInfo);
}
