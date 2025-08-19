package com.bytedance.android.livesdk.link.model;

import X.C2489109iQ;
import X.InterfaceC21248217yn;
import com.bytedance.android.live.base.model.message.ICommonMessageData;
import com.bytedance.android.livesdk.link.model.bridge.ILinkMicPKIconBubbleMessageBridge;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface ILinkMicPKIconBubbleMessage extends InterfaceC21248217yn<ILinkMicPKIconBubbleMessageBridge>, ILinkMicPKIconBubbleMessageBridge {
    public static final C2489109iQ Companion = C2489109iQ.LIZ;

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicPKIconBubbleMessageBridge, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicPKIconBubbleMessageBridge, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    IPKIconBubble getBubbleInfo();

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicPKIconBubbleMessageBridge, X.InterfaceC1638720sdX
    /* synthetic */ ICommonMessageData getCommonData();

    @Override // X.InterfaceC21248217yn
    /* synthetic */ Object getFlexInstance();

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicPKIconBubbleMessageBridge
    /* synthetic */ void setCommonData(ICommonMessageData iCommonMessageData);
}
