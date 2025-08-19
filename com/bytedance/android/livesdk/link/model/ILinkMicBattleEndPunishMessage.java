package com.bytedance.android.livesdk.link.model;

import X.C2489309iS;
import X.InterfaceC21248217yn;
import com.bytedance.android.live.base.model.message.ICommonMessageData;
import com.bytedance.android.livesdk.message.model.ILinkMicBattleEndPunishMessageBridge;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface ILinkMicBattleEndPunishMessage extends InterfaceC21248217yn<ILinkMicBattleEndPunishMessageBridge>, ILinkMicBattleEndPunishMessageBridge {
    public static final C2489309iS Companion = C2489309iS.LIZ;

    @Override // com.bytedance.android.livesdk.message.model.ILinkMicBattleEndPunishMessageBridge, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.android.livesdk.message.model.ILinkMicBattleEndPunishMessageBridge, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    IBattleMessageSetting getBattleSetting();

    @Override // com.bytedance.android.livesdk.message.model.ILinkMicBattleEndPunishMessageBridge, X.InterfaceC1638720sdX
    /* synthetic */ ICommonMessageData getCommonData();

    int getEndReason();

    @Override // X.InterfaceC21248217yn
    /* synthetic */ Object getFlexInstance();

    @Override // com.bytedance.android.livesdk.message.model.ILinkMicBattleEndPunishMessageBridge
    /* synthetic */ void setCommonData(ICommonMessageData iCommonMessageData);
}
