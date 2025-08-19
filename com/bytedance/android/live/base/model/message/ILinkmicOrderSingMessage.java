package com.bytedance.android.live.base.model.message;

import X.InterfaceC21248217yn;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface ILinkmicOrderSingMessage extends FlexModel<ILinkmicOrderSingMessage> {
    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    long getMessageId();

    int getMessageType();

    ILinkmicOrderSingActionContent getOrderSingActionContent();

    ILinkmicOrderSingActionToastContent getOrderSingActionToastContent();

    ILinkmicOrderSingCreateContent getOrderSingCreateContent();

    ILinkmicOrderSingFinishContent getOrderSingFinishContent();

    ILinkmicOrderSingMVActionContent getOrderSingMVActionContent();
}
