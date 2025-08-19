package com.bytedance.android.livesdk.link.model;

import X.C0AXH;
import X.InterfaceC20899116ja;
import X.InterfaceC21248217yn;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface IBattleMessageScore extends FlexModel<IBattleMessageScore>, InterfaceC20899116ja {
    public static final C0AXH Companion = C0AXH.LIZ;

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    @Override // X.InterfaceC20899116ja
    long getBattleRank();

    long getBuffScoreRatio();

    String getCurAddScoreText();

    @Override // X.InterfaceC20899116ja
    long getMultiPkTeamRank();

    @Override // X.InterfaceC20899116ja
    long getMultiPkTeamScore();

    @Override // X.InterfaceC20899116ja
    String getMultiPkTeamScoreText();

    @Override // X.InterfaceC20899116ja
    boolean getNewScoreOpen();

    boolean getRoomLikeTrigger();

    long getScore();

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

    void setScore(long j);

    void setScoreRelativeText(String str);

    void setScoreText(String str);
}
