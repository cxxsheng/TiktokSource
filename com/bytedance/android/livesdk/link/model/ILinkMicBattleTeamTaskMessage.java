package com.bytedance.android.livesdk.link.model;

import X.C2514309mU;
import X.InterfaceC21248217yn;
import com.bytedance.android.live.base.model.message.ICommonMessageData;
import com.bytedance.android.livesdk.link.model.bridge.ILinkMicBattleTeamTaskMessageBridge;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface ILinkMicBattleTeamTaskMessage extends InterfaceC21248217yn<ILinkMicBattleTeamTaskMessageBridge>, ILinkMicBattleTeamTaskMessageBridge {
    public static final C2514309mU Companion = C2514309mU.LIZ;

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicBattleTeamTaskMessageBridge, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicBattleTeamTaskMessageBridge, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicBattleTeamTaskMessageBridge, X.InterfaceC1638720sdX
    /* synthetic */ ICommonMessageData getCommonData();

    @Override // X.InterfaceC21248217yn
    /* synthetic */ Object getFlexInstance();

    ITeamTask getTeamTask();

    String getTeamTaskJson();

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicBattleTeamTaskMessageBridge
    /* synthetic */ void setCommonData(ICommonMessageData iCommonMessageData);
}
