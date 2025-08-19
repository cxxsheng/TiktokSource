package com.bytedance.android.livesdk.link.model;

import X.C268290AWq;
import X.InterfaceC21248217yn;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public interface IBattleRecord extends FlexModel<IBattleRecord> {
    public static final C268290AWq Companion = C268290AWq.LIZ;

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    long getAllCount();

    String getBattleAttachedInfo();

    String getBattleId();

    int getBattleResultType();

    long getBattleStartTime();

    IBattleUserInfo getBattleUserInfo();

    long getChannelId();

    String getChannleIdStr();

    IFeedBackInfo getFeedbackInfo();

    int getFollowType();

    int getIncreaseOrDecreaseInvite();

    boolean getInviteRejectPermanent();

    Boolean getInviteRejectTemporary();

    long getLoseCount();

    long getMatchType();

    long getOwnHistoricRoomId();

    int getPlayMode();

    IRoom getRivalLivingRoom();

    long getRivalLivingRoomId();

    String getRivalSecUserId();

    IBattleRecordsSeasonInfo getSeasonInfo();

    String getSignExtra();

    long getWinCount();
}
