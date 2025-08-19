package com.bytedance.android.live.profit.scoreboard.dto;

import X.C17YC;
import X.InterfaceC1638720sdX;
import X.InterfaceC21248217yn;
import com.bytedance.android.live.base.model.message.ICommonMessageData;
import com.bytedance.android.livesdk.message.model.IGameEntranceInfo;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.List;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public interface IGameToolRoundMessage extends FlexModel<IGameToolRoundMessage>, InterfaceC1638720sdX {
    public static final C17YC Companion = new Object() { // from class: X.17YC
    };

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    @Override // X.InterfaceC1638720sdX
    /* synthetic */ ICommonMessageData getCommonData();

    String getCreatorId();

    IGameEntranceInfo getEntrance();

    long getExpectFinishTime();

    String getExtra();

    int getMessageType();

    String getMiniAppId();

    String getNoticeSubtitle();

    String getNoticeTitle();

    List<GameToolRoundPlayer> getPlayers();

    long getRoundId();

    boolean getShouldShowAuth();

    long getStartTime();

    /* synthetic */ void setCommonData(ICommonMessageData iCommonMessageData);
}
