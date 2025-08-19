package com.bytedance.android.livesdk.chatroom.model.interact;

import X.C2592609z7;
import X.InterfaceC21248217yn;
import com.bytedance.android.live.liveinteract.model.IChorusInfo;
import com.bytedance.android.live.liveinteract.multiscene.ILinkMicTeamFightInfo;
import com.bytedance.android.livesdkapi.depend.message.IOrderSingInfoV2;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface LinkmicPlayModeInfo extends FlexModel<LinkmicPlayModeInfo> {
    public static final C2592609z7 Companion = C2592609z7.LIZ;

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    IGuestBattleInfo getBattleInfo();

    IChorusInfo getChorusInfo();

    EnlargeGuestInfo getEnlargeGuestInfo();

    ILinkMicGameInfo getLinkMicGameInfo();

    INormalPaidLinkmicInfo getNormalPaidLinkmicInfo();

    IOrderSingInfoV2 getOrderSingInfo();

    ILinkScreenCastInfo getScreenCastInfo();

    ISelfDisciplineInfo getSelfDisciplineInfo();

    ILinkMicStarWishInfo getStartWishInfo();

    ILinkMicTeamFightInfo getTeamFightInfo();

    IThemedCompetitionInfo getThemedCompetitionInfo();

    String getToast();

    void setBattleInfo(IGuestBattleInfo iGuestBattleInfo);

    void setEnlargeGuestInfo(EnlargeGuestInfo enlargeGuestInfo);

    void setLinkMicGameInfo(ILinkMicGameInfo iLinkMicGameInfo);

    void setStartWishInfo(ILinkMicStarWishInfo iLinkMicStarWishInfo);

    void setTeamFightInfo(ILinkMicTeamFightInfo iLinkMicTeamFightInfo);
}
