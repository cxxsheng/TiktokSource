package com.bytedance.android.livesdk.link.model;

import X.C2504409kt;
import X.InterfaceC21248217yn;
import com.bytedance.android.live.base.model.message.ICommonMessageData;
import com.bytedance.android.livesdk.link.model.bridge.ILinkMicBizReplyMessageBridge;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface ILinkMicBizReplyMessage extends InterfaceC21248217yn<ILinkMicBizReplyMessageBridge>, ILinkMicBizReplyMessageBridge {
    public static final C2504409kt Companion = C2504409kt.LIZ;

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicBizReplyMessageBridge, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicBizReplyMessageBridge, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    Integer getBizType();

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicBizReplyMessageBridge, X.InterfaceC1638720sdX
    /* synthetic */ ICommonMessageData getCommonData();

    @Override // X.InterfaceC21248217yn
    /* synthetic */ Object getFlexInstance();

    int getInviteType();

    ILinkMicBizExtra getLinkMicBizExtra();

    String getRejectPrompts();

    Integer getRepCode();

    void setBizType(Integer num);

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicBizReplyMessageBridge
    /* synthetic */ void setCommonData(ICommonMessageData iCommonMessageData);

    void setInviteType(int i);

    void setLinkMicBizExtra(ILinkMicBizExtra iLinkMicBizExtra);

    void setRejectPrompts(String str);

    void setRepCode(Integer num);
}
