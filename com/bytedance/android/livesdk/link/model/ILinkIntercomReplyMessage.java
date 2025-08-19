package com.bytedance.android.livesdk.link.model;

import X.C2509709lk;
import X.InterfaceC21248217yn;
import com.bytedance.android.live.base.model.message.ICommonMessageData;
import com.bytedance.android.livesdk.link.model.bridge.ILinkIntercomReplyMessageBridge;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface ILinkIntercomReplyMessage extends InterfaceC21248217yn<ILinkIntercomReplyMessageBridge>, ILinkIntercomReplyMessageBridge {
    public static final C2509709lk Companion = C2509709lk.LIZ;

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkIntercomReplyMessageBridge, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkIntercomReplyMessageBridge, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    long getChannelId();

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkIntercomReplyMessageBridge, X.InterfaceC1638720sdX
    /* synthetic */ ICommonMessageData getCommonData();

    @Override // X.InterfaceC21248217yn
    /* synthetic */ Object getFlexInstance();

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkIntercomReplyMessageBridge
    /* synthetic */ void setCommonData(ICommonMessageData iCommonMessageData);
}
