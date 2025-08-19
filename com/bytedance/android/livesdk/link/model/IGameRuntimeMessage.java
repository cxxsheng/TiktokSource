package com.bytedance.android.livesdk.link.model;

import X.C2464909eW;
import X.InterfaceC21248217yn;
import com.bytedance.android.live.base.model.message.ICommonMessageData;
import com.bytedance.android.livesdk.link.model.bridge.IGameRuntimeMessageBridge;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface IGameRuntimeMessage extends InterfaceC21248217yn<IGameRuntimeMessageBridge>, IGameRuntimeMessageBridge {
    public static final C2464909eW Companion = C2464909eW.LIZ;

    @Override // com.bytedance.android.livesdk.link.model.bridge.IGameRuntimeMessageBridge, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.android.livesdk.link.model.bridge.IGameRuntimeMessageBridge, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    String getAppId();

    @Override // com.bytedance.android.livesdk.link.model.bridge.IGameRuntimeMessageBridge, X.InterfaceC1638720sdX
    /* synthetic */ ICommonMessageData getCommonData();

    @Override // X.InterfaceC21248217yn
    /* synthetic */ Object getFlexInstance();

    Long getGameId();

    Long getLinkGameId();

    int getRuntimeType();

    void setAppId(String str);

    @Override // com.bytedance.android.livesdk.link.model.bridge.IGameRuntimeMessageBridge
    /* synthetic */ void setCommonData(ICommonMessageData iCommonMessageData);

    void setGameId(Long l);

    void setLinkGameId(Long l);

    void setRuntimeType(int i);
}
