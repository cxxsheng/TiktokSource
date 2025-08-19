package com.bytedance.android.livesdk.link.model;

import X.C2489409iT;
import X.InterfaceC21248217yn;
import com.bytedance.android.live.base.model.message.ICommonMessageData;
import com.bytedance.android.livesdk.link.model.bridge.ILinkMicBattlePrecisionMatchMessageBridge;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface ILinkMicBattlePrecisionMatchMessage extends InterfaceC21248217yn<ILinkMicBattlePrecisionMatchMessageBridge>, ILinkMicBattlePrecisionMatchMessageBridge {
    public static final C2489409iT Companion = C2489409iT.LIZ;

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicBattlePrecisionMatchMessageBridge, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicBattlePrecisionMatchMessageBridge, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicBattlePrecisionMatchMessageBridge, X.InterfaceC1638720sdX
    /* synthetic */ ICommonMessageData getCommonData();

    @Override // X.InterfaceC21248217yn
    /* synthetic */ Object getFlexInstance();

    IBattlePrecisionMatch getPrecisionMatch();

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicBattlePrecisionMatchMessageBridge
    /* synthetic */ void setCommonData(ICommonMessageData iCommonMessageData);
}
