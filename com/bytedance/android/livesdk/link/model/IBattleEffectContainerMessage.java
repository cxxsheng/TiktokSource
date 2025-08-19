package com.bytedance.android.livesdk.link.model;

import X.C2465009eX;
import X.InterfaceC21248217yn;
import com.bytedance.android.live.base.model.message.ICommonMessageData;
import com.bytedance.android.livesdk.link.model.bridge.IBattleEffectContainerMessageBridget;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface IBattleEffectContainerMessage extends InterfaceC21248217yn<IBattleEffectContainerMessageBridget>, IBattleEffectContainerMessageBridget {
    public static final C2465009eX Companion = C2465009eX.LIZ;

    @Override // com.bytedance.android.livesdk.link.model.bridge.IBattleEffectContainerMessageBridget, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.android.livesdk.link.model.bridge.IBattleEffectContainerMessageBridget, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    String getBattleEffectInfo();

    long getBattleId();

    long getChannelId();

    @Override // com.bytedance.android.livesdk.link.model.bridge.IBattleEffectContainerMessageBridget, X.InterfaceC1638720sdX
    /* synthetic */ ICommonMessageData getCommonData();

    @Override // X.InterfaceC21248217yn
    /* synthetic */ Object getFlexInstance();

    @Override // com.bytedance.android.livesdk.link.model.bridge.IBattleEffectContainerMessageBridget
    /* synthetic */ void setCommonData(ICommonMessageData iCommonMessageData);
}
