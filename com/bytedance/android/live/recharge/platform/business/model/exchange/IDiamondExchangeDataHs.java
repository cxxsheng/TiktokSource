package com.bytedance.android.live.recharge.platform.business.model.exchange;

import X.C21176917nI;
import X.InterfaceC21194117q4;
import X.InterfaceC21248217yn;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public interface IDiamondExchangeDataHs extends FlexModel<IDiamondExchangeDataHs>, InterfaceC21194117q4 {
    public static final C21176917nI Companion = C21176917nI.LIZ;

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    @Override // X.InterfaceC21194117q4
    /* synthetic */ String getOrderId();

    String getPrompt();

    String getPromptBody();

    int getUserType();
}
