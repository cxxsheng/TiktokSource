package com.bytedance.android.livesdk.chatroom.model.interact;

import X.InterfaceC21248217yn;
import com.bytedance.android.live.liveinteract.model.IChorusInfo;
import com.bytedance.android.live.liveinteract.multiscene.ILinkMicTeamFightInfo;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public interface IPlayModeInfoResponse extends FlexModel<IPlayModeInfoResponse> {
    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    IGuestBattleInfo getBattleInfo();

    IChorusInfo getChorusInfo();

    ILinkMicGameInfo getLinkMicGameInfo();

    ILinkMicStarWishInfo getLinkMicStarWishInfo();

    LinkmicPlayModeInfo getLinkmicPlayModeInfo();

    INormalPaidLinkmicInfo getNormalPaidLinkmicInfo();

    ILinkScreenCastInfo getScreenCastInfo();

    ISelfDisciplineInfo getSelfDisciplineInfo();

    ILinkMicTeamFightInfo getTeamFightInfo();

    IThemedCompetitionInfo getThemedCompetitionInfo();

    String getToast();
}
