package com.bytedance.android.livesdk.link.model;

import X.C2465609ed;
import X.InterfaceC21248217yn;
import com.bytedance.android.live.base.model.message.ICommonMessageData;
import com.bytedance.android.livesdk.link.model.bridge.ILinkMicBattleRejectMessageBridge;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface ILinkMicBattleRejectMessage extends InterfaceC21248217yn<ILinkMicBattleRejectMessageBridge>, ILinkMicBattleRejectMessageBridge {
    public static final C2465609ed Companion = C2465609ed.LIZ;

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicBattleRejectMessageBridge, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicBattleRejectMessageBridge, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    long getBattleId();

    long getChannelId();

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicBattleRejectMessageBridge, X.InterfaceC1638720sdX
    /* synthetic */ ICommonMessageData getCommonData();

    @Override // X.InterfaceC21248217yn
    /* synthetic */ Object getFlexInstance();

    int getInviteType();

    String getPrompt();

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicBattleRejectMessageBridge
    /* synthetic */ void setCommonData(ICommonMessageData iCommonMessageData);
}
