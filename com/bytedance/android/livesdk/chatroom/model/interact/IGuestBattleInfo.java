package com.bytedance.android.livesdk.chatroom.model.interact;

import X.C309100BxJ;
import X.C309120BxL;
import X.InterfaceC21248217yn;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkMicQuickInteract;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.List;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes52.dex */
public interface IGuestBattleInfo extends FlexModel<IGuestBattleInfo> {
    public static final C309100BxJ Companion = new Object() { // from class: X.0BxJ
    };

    @JsonAdapter(FlexModelTypeAdapterFactory.class)
    /* loaded from: classes51.dex */
    public interface IBattleBonusInfo extends FlexModel<IBattleBonusInfo> {
        @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
        /* synthetic */ InterfaceC21248217yn castTo(Class cls);

        @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
        /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

        long getGiftFromUserId();

        String getGiftFromUserOpenId();
    }

    @JsonAdapter(FlexModelTypeAdapterFactory.class)
    public interface IBattleResult extends FlexModel<IBattleResult> {
        public static final C309120BxL Companion = new Object() { // from class: X.0BxL
        };

        @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
        /* synthetic */ InterfaceC21248217yn castTo(Class cls);

        @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
        /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

        IBattleResult copy();

        IGuestBattleContributors getContributors();

        IGuestBattleContributors getContributorsFlex();

        boolean getCrown();

        IGuestBattleUserGradeInfo getCrownInfo();

        boolean getFirstCrown();

        boolean getFirstPoop();

        long getGuestIdFlex();

        String getGuestIdFlexStr();

        String getGuestIdStr();

        int getLevel();

        String getNickName();

        boolean getPoop();

        ILinkMicQuickInteract getQuickInteract();

        int getRank();

        boolean getRankFirst();

        boolean getRankLast();

        int getRole();

        String getScore();

        String getScoreFlex();

        String getScoreFuzzy();

        String getScoreFuzzyFlex();

        long getScoreNum();

        boolean getShowFirstEffect();

        boolean isRankNormal();

        void setContributors(IGuestBattleContributors iGuestBattleContributors);

        void setCrown(boolean z);

        void setCrownInfo(IGuestBattleUserGradeInfo iGuestBattleUserGradeInfo);

        void setFirstCrown(boolean z);

        void setFirstPoop(boolean z);

        void setGuestIdStr(String str);

        void setLevel(int i);

        void setNickName(String str);

        void setPoop(boolean z);

        void setQuickInteract(ILinkMicQuickInteract iLinkMicQuickInteract);

        void setRank(int i);

        void setRankFirst(boolean z);

        void setRankLast(boolean z);

        void setRole(int i);

        void setScore(String str);

        void setScoreFuzzy(String str);

        void setScoreNum(long j);

        void setShowFirstEffect(boolean z);
    }

    @JsonAdapter(FlexModelTypeAdapterFactory.class)
    /* loaded from: classes51.dex */
    public interface IGuestBattleContributors extends FlexModel<IGuestBattleContributors> {
        @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
        /* synthetic */ InterfaceC21248217yn castTo(Class cls);

        @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
        /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

        List<String> getUserIds();

        List<Long> getUserIdsFlex();
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    long getBattleId();

    int getBattleStage();

    int getBattleStatus();

    boolean getChestOn();

    long getCurrentTime();

    String getDressId();

    int getFinishReason();

    long getFinishTime();

    String getFinishToast();

    IGuestBattleUIInfo getGuestBattleUIInfo();

    long getLoserNum();

    List<IBattleResult> getRawResults();

    List<IBattleResult> getResults();

    List<IBattleResult> getResultsFlex();

    int getScoreType();

    long getShowDuration();

    String getSourceFrom();

    long getUiType();

    void setBattleStage(int i);

    void setDressId(String str);

    void setFinishReason(int i);

    void setFinishTime(long j);

    void setFinishToast(String str);

    void setLoserNum(long j);

    void setRawResults(List<? extends IBattleResult> list);

    void setResults(List<? extends IBattleResult> list);

    void setShowDuration(long j);

    void setSourceFrom(String str);

    void setUiType(long j);
}
