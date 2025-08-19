package com.bytedance.android.livesdk.link.model;

import X.C2574509wC;
import X.InterfaceC1638720sdX;
import X.InterfaceC21248217yn;
import com.bytedance.android.live.base.model.message.ICommonMessageData;
import com.bytedance.android.livesdk.link.model.bridge.ILinkMicSignalMessageBridge;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface ILinkMicSignalMessage extends InterfaceC21248217yn<ILinkMicSignalMessageBridge>, ILinkMicSignalMessageBridge, InterfaceC1638720sdX {
    public static final C2574509wC Companion = C2574509wC.LIZ;

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicSignalMessageBridge, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicSignalMessageBridge, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    @Override // X.InterfaceC1638720sdX
    /* synthetic */ ICommonMessageData getCommonData();

    @Override // X.InterfaceC21248217yn
    /* synthetic */ Object getFlexInstance();

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicSignalMessageBridge
    /* synthetic */ String getSignal();

    /* synthetic */ void setCommonData(ICommonMessageData iCommonMessageData);
}
