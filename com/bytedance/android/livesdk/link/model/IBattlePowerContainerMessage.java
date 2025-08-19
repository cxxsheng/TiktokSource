package com.bytedance.android.livesdk.link.model;

import X.C2465109eY;
import X.InterfaceC21248217yn;
import com.bytedance.android.live.base.model.message.ICommonMessageData;
import com.bytedance.android.livesdk.link.model.bridge.IBattlePowerContainerBridget;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface IBattlePowerContainerMessage extends InterfaceC21248217yn<IBattlePowerContainerBridget>, IBattlePowerContainerBridget {
    public static final C2465109eY Companion = C2465109eY.LIZ;

    @Override // com.bytedance.android.livesdk.link.model.bridge.IBattlePowerContainerBridget, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.android.livesdk.link.model.bridge.IBattlePowerContainerBridget, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    long getBattleId();

    String getBattlePowerContainerInfo();

    long getChannelId();

    @Override // com.bytedance.android.livesdk.link.model.bridge.IBattlePowerContainerBridget, X.InterfaceC1638720sdX
    /* synthetic */ ICommonMessageData getCommonData();

    @Override // X.InterfaceC21248217yn
    /* synthetic */ Object getFlexInstance();

    String getReverseInfo();

    void setBattleId(long j);

    void setBattlePowerContainerInfo(String str);

    void setChannelId(long j);

    @Override // com.bytedance.android.livesdk.link.model.bridge.IBattlePowerContainerBridget
    /* synthetic */ void setCommonData(ICommonMessageData iCommonMessageData);

    void setReverseInfo(String str);
}
