package com.bytedance.android.livesdk.chatroom.interact.model;

import X.InterfaceC21248217yn;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public interface IRivalExtraInfo extends FlexModel<IRivalExtraInfo> {
    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    int getAnchorLayer();

    IAnchorLinkmicUserSettings getAnchorLinkmicUserSettings();

    IGameInfo getGameInfo();

    String getLabel();

    ILinkerInfo getLinkerInfo();

    String getRecommendInfo();

    int getServerInviteType();

    String getText();

    int getText_type();
}
