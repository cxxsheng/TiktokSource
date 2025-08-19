package com.bytedance.android.livesdk.link.model;

import X.C2491109ik;
import X.InterfaceC21248217yn;
import com.bytedance.android.live.base.model.message.ICommonMessageData;
import com.bytedance.android.livesdk.link.model.bridge.IBattleStateSyncMessageBridge;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface IBattleStateSyncMessage extends InterfaceC21248217yn<IBattleStateSyncMessageBridge>, IBattleStateSyncMessageBridge {
    public static final C2491109ik Companion = C2491109ik.LIZ;

    @Override // com.bytedance.android.livesdk.link.model.bridge.IBattleStateSyncMessageBridge, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.android.livesdk.link.model.bridge.IBattleStateSyncMessageBridge, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    IBattleMessageSetting getBattleSettings();

    @Override // com.bytedance.android.livesdk.link.model.bridge.IBattleStateSyncMessageBridge, X.InterfaceC1638720sdX
    /* synthetic */ ICommonMessageData getCommonData();

    @Override // X.InterfaceC21248217yn
    /* synthetic */ Object getFlexInstance();

    Long getScoreVersion();

    ISurvivalInfo getSurvivalInfo();

    @Override // com.bytedance.android.livesdk.link.model.bridge.IBattleStateSyncMessageBridge
    /* synthetic */ void setCommonData(ICommonMessageData iCommonMessageData);
}
