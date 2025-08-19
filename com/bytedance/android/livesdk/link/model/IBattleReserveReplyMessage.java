package com.bytedance.android.livesdk.link.model;

import X.C2464709eU;
import X.InterfaceC21248217yn;
import com.bytedance.android.live.base.model.message.ICommonMessageData;
import com.bytedance.android.livesdk.link.model.bridge.IBattleReserveReplyMessageBridge;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface IBattleReserveReplyMessage extends InterfaceC21248217yn<IBattleReserveReplyMessageBridge>, IBattleReserveReplyMessageBridge {
    public static final C2464709eU Companion = C2464709eU.LIZ;

    @Override // com.bytedance.android.livesdk.link.model.bridge.IBattleReserveReplyMessageBridge, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.android.livesdk.link.model.bridge.IBattleReserveReplyMessageBridge, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    @Override // com.bytedance.android.livesdk.link.model.bridge.IBattleReserveReplyMessageBridge, X.InterfaceC1638720sdX
    /* synthetic */ ICommonMessageData getCommonData();

    @Override // X.InterfaceC21248217yn
    /* synthetic */ Object getFlexInstance();

    String getToast();

    @Override // com.bytedance.android.livesdk.link.model.bridge.IBattleReserveReplyMessageBridge
    /* synthetic */ void setCommonData(ICommonMessageData iCommonMessageData);
}
