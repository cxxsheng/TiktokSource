package com.bytedance.android.livesdk.link.model;

import X.C2485509hq;
import X.InterfaceC21248217yn;
import com.bytedance.android.live.base.model.message.ICommonMessageData;
import com.bytedance.android.livesdk.link.model.bridge.IBattleNotifyPointMessageBridge;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface IBattleNotifyPointMessage extends InterfaceC21248217yn<IBattleNotifyPointMessageBridge>, IBattleNotifyPointMessageBridge {
    public static final C2485509hq Companion = C2485509hq.LIZ;

    @Override // com.bytedance.android.livesdk.link.model.bridge.IBattleNotifyPointMessageBridge, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.android.livesdk.link.model.bridge.IBattleNotifyPointMessageBridge, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    String getBattleAttachedInfoStr();

    String getBizExtraStr();

    @Override // com.bytedance.android.livesdk.link.model.bridge.IBattleNotifyPointMessageBridge, X.InterfaceC1638720sdX
    /* synthetic */ ICommonMessageData getCommonData();

    @Override // X.InterfaceC21248217yn
    /* synthetic */ Object getFlexInstance();

    long getType();

    @Override // com.bytedance.android.livesdk.link.model.bridge.IBattleNotifyPointMessageBridge
    /* synthetic */ void setCommonData(ICommonMessageData iCommonMessageData);
}
