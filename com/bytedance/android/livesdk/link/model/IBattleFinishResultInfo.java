package com.bytedance.android.livesdk.link.model;

import X.C0ACW;
import X.InterfaceC21248217yn;
import X.InterfaceC2479609gt;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.List;
import java.util.Map;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface IBattleFinishResultInfo extends FlexModel<IBattleFinishResultInfo>, InterfaceC2479609gt {
    public static final C0ACW Companion = C0ACW.LIZ;

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    /* synthetic */ List<IBattleDataScore> getBattleScorePairList();

    /* synthetic */ IBattleMessageSetting getBattleSetting();

    /* synthetic */ Map<String, IBattleUserInfo> getBattleUserInfoMap();

    /* synthetic */ IBreakthroughInfo getBreakthroughInfo();

    /* synthetic */ int getEndReason();

    /* synthetic */ String getEventTrackingInfo();

    /* synthetic */ ILinkMicBattleFinishExtra getFinishExtra();

    /* synthetic */ Map<String, IBattleStarActivityGradeChange> getGradeChanges();

    /* synthetic */ IBattleSkinConfig getSkinConfig();

    /* synthetic */ int getSkinType();

    /* synthetic */ ISurvivalInfo getSurvivalInfo();
}
