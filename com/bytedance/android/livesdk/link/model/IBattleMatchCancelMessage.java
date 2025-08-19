package com.bytedance.android.livesdk.link.model;

import X.C0AUN;
import X.InterfaceC21248217yn;
import com.bytedance.android.live.base.model.message.ICommonMessageData;
import com.bytedance.android.livesdk.link.model.bridge.IBattleMatchCancelBridge;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface IBattleMatchCancelMessage extends InterfaceC21248217yn<IBattleMatchCancelBridge>, IBattleMatchCancelBridge {
    public static final C0AUN Companion = C0AUN.LIZ;

    @Override // com.bytedance.android.livesdk.link.model.bridge.IBattleMatchCancelBridge, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.android.livesdk.link.model.bridge.IBattleMatchCancelBridge, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    long getCancelType();

    String getClientInfo();

    @Override // com.bytedance.android.livesdk.link.model.bridge.IBattleMatchCancelBridge, X.InterfaceC1638720sdX
    /* synthetic */ ICommonMessageData getCommonData();

    @Override // X.InterfaceC21248217yn
    /* synthetic */ Object getFlexInstance();

    String getToast();

    @Override // com.bytedance.android.livesdk.link.model.bridge.IBattleMatchCancelBridge
    /* synthetic */ void setCommonData(ICommonMessageData iCommonMessageData);
}
