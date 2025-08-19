package com.bytedance.android.livesdk.link.model;

import X.C0AVB;
import X.InterfaceC1638720sdX;
import X.InterfaceC21248217yn;
import com.bytedance.android.live.base.model.message.ICommonMessageData;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livesdk.link.model.IBattleAuxiliaryMessage;
import com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.List;
import java.util.Map;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface ILinkMicMessage extends InterfaceC21248217yn<ILinkMicMessageBridge>, ILinkMicMessageBridge, InterfaceC1638720sdX {
    public static final C0AVB Companion = C0AVB.LIZ;

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    Map<Long, IBattleAuxiliaryMessage.AuxiliaryScoreInfo> getAuxiliaryScoreInfo();

    IBattleBarConfig getBattleBarConfig();

    IBreakthroughInfo getBreakthroughInfo();

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    /* synthetic */ long getChannelId();

    @Override // X.InterfaceC1638720sdX
    /* synthetic */ ICommonMessageData getCommonData();

    @Override // X.InterfaceC21248217yn
    /* synthetic */ Object getFlexInstance();

    IBaseUser getFromUser();

    long getMatchType();

    String getScoreUpdateLogId();

    int getSwitchPlayMode();

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge, X.C0C9G
    /* synthetic */ long getType();

    int getUpdateMessageFrom();

    List<IBattleMessageScore> getUserScores();

    void setBattleBarConfig(IBattleBarConfig iBattleBarConfig);

    /* synthetic */ void setCommonData(ICommonMessageData iCommonMessageData);
}
