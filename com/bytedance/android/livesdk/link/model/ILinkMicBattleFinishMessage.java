package com.bytedance.android.livesdk.link.model;

import X.C0ACU;
import X.InterfaceC20923516nW;
import X.InterfaceC21248217yn;
import X.InterfaceC2479609gt;
import com.bytedance.android.live.base.model.message.ICommonMessageData;
import com.bytedance.android.livesdk.message.model.ILinkMicBattleFinishMessageBridge;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.List;
import java.util.Map;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public interface ILinkMicBattleFinishMessage extends InterfaceC21248217yn<ILinkMicBattleFinishMessageBridge>, ILinkMicBattleFinishMessageBridge, InterfaceC20923516nW, InterfaceC2479609gt {
    public static final C0ACU Companion = C0ACU.LIZ;

    @Override // com.bytedance.android.livesdk.message.model.ILinkMicBattleFinishMessageBridge, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.android.livesdk.message.model.ILinkMicBattleFinishMessageBridge, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    /* synthetic */ ILinkMicBattleFinishExtra getBattleFinishExtra();

    /* synthetic */ List<IBattleDataScore> getBattleScorePairList();

    /* synthetic */ IBattleMessageSetting getBattleSetting();

    /* synthetic */ Map<String, IBattleUserInfo> getBattleUserInfoMap();

    /* synthetic */ IBreakthroughInfo getBreakthroughInfo();

    @Override // com.bytedance.android.livesdk.message.model.ILinkMicBattleFinishMessageBridge, X.InterfaceC1638720sdX
    /* synthetic */ ICommonMessageData getCommonData();

    /* synthetic */ String getCutShortPrompt();

    /* synthetic */ boolean getCutShortWin();

    @Override // X.InterfaceC20923516nW
    /* synthetic */ int getEndReason();

    /* synthetic */ String getEventTrackingInfo();

    @Override // X.InterfaceC21248217yn
    /* synthetic */ Object getFlexInstance();

    /* synthetic */ Map<String, IBattleStarActivityGradeChange> getGradeChanges();

    /* synthetic */ int getKillFinishType();

    /* synthetic */ IBattleSkinConfig getSkinConfig();

    /* synthetic */ int getSkinType();

    /* synthetic */ ISurvivalInfo getSurvivalInfo();

    @Override // com.bytedance.android.livesdk.message.model.ILinkMicBattleFinishMessageBridge
    /* synthetic */ void setCommonData(ICommonMessageData iCommonMessageData);
}
