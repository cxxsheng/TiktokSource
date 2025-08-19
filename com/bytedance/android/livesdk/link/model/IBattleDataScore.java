package com.bytedance.android.livesdk.link.model;

import X.C0AXG;
import X.InterfaceC20899116ja;
import X.InterfaceC21248217yn;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public interface IBattleDataScore extends FlexModel<IBattleDataScore>, InterfaceC20899116ja {
    public static final C0AXG Companion = C0AXG.LIZ;

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    @Override // X.InterfaceC20899116ja
    long getBattleRank();

    int getBonus();

    IBattleStarActivityGrade getGrade();

    @Override // X.InterfaceC20899116ja
    long getMultiPkTeamRank();

    @Override // X.InterfaceC20899116ja
    long getMultiPkTeamScore();

    @Override // X.InterfaceC20899116ja
    String getMultiPkTeamScoreText();

    @Override // X.InterfaceC20899116ja
    boolean getNewScoreOpen();

    int getRank();

    boolean getRoomLikeTrigger();

    int getScore();

    boolean getScoreRelative();

    @Override // X.InterfaceC20899116ja
    String getScoreRelativeText();

    @Override // X.InterfaceC20899116ja
    String getScoreText();

    Long getScoreVersion();

    String getUserId();

    @Override // X.InterfaceC20899116ja
    boolean isHugeRewardPk();

    @Override // X.InterfaceC20899116ja
    boolean isMultiPkTeamRelativeText();

    void setScore(int i);

    void setScoreRelativeText(String str);

    void setScoreText(String str);
}
