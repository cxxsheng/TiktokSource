package com.bytedance.android.livesdk.link.model;

import X.C2479709gu;
import X.InterfaceC21248217yn;
import com.bytedance.android.live.base.model.message.ICommonMessageData;
import com.bytedance.android.livesdk.link.model.bridge.IProfitInteractionScoreMessageBridge;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.Map;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface IProfitInteractionScoreMessage extends InterfaceC21248217yn<IProfitInteractionScoreMessageBridge>, IProfitInteractionScoreMessageBridge {
    public static final C2479709gu Companion = C2479709gu.LIZ;

    @Override // com.bytedance.android.livesdk.link.model.bridge.IProfitInteractionScoreMessageBridge, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.android.livesdk.link.model.bridge.IProfitInteractionScoreMessageBridge, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    Map<String, IProfitInteractionScoreAnchorInfo> getAnchorInfoMap();

    long getChannelId();

    @Override // com.bytedance.android.livesdk.link.model.bridge.IProfitInteractionScoreMessageBridge, X.InterfaceC1638720sdX
    /* synthetic */ ICommonMessageData getCommonData();

    String getExtraJson();

    @Override // X.InterfaceC21248217yn
    /* synthetic */ Object getFlexInstance();

    String getGameExtraJson();

    int getInteractionScoreStatus();

    long getLinkStartTime();

    int getScoreUpdateType();

    @Override // com.bytedance.android.livesdk.link.model.bridge.IProfitInteractionScoreMessageBridge
    /* synthetic */ void setCommonData(ICommonMessageData iCommonMessageData);
}
