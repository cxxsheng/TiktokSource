package com.bytedance.android.livesdk.link.model;

import X.C0AWQ;
import X.InterfaceC21248217yn;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.List;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public interface IBattleRival extends FlexModel<IBattleRival> {
    public static final C0AWQ Companion = C0AWQ.LIZ;

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    IBattleStarActivityGradeMedal getActivityMedal();

    IBattleActivityUser getActivityUser();

    String getBattleAttachedInfo();

    List<IBattleRivalTag> getBattleRivalTagList();

    String getCanReserve();

    IBattleRivalInviteButton getInviteButton();

    String getLinkText();

    List<IRoom> getParticipantRooms();

    String getPkStageDesc();

    IImageModel getPkStageMedal();

    IBattleRivalRankSeasonInfo getRankSeasonInfo();

    String getRecommendInfo();

    String getReserveDesc();

    IRivalExtraInfo getRivalExtraInfo();

    IRoom getRoom();

    int getRoomScene();

    String getRoomStatusDesc();

    List<IBattleRivalTag> getSemiFriendTags();

    int getServerInviteType();

    long getStatus();

    void setRankSeasonInfo(IBattleRivalRankSeasonInfo iBattleRivalRankSeasonInfo);

    void setReserveDesc(String str);
}
