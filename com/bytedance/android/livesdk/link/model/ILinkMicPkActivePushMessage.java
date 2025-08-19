package com.bytedance.android.livesdk.link.model;

import X.C2584509xo;
import X.InterfaceC21248217yn;
import com.bytedance.android.live.base.model.message.ICommonMessageData;
import com.bytedance.android.livesdk.link.model.bridge.ILinkMicPkActivePushMessageBridge;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface ILinkMicPkActivePushMessage extends InterfaceC21248217yn<ILinkMicPkActivePushMessageBridge>, ILinkMicPkActivePushMessageBridge {
    public static final C2584509xo Companion = C2584509xo.LIZ;

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicPkActivePushMessageBridge, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicPkActivePushMessageBridge, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicPkActivePushMessageBridge, X.InterfaceC1638720sdX
    /* synthetic */ ICommonMessageData getCommonData();

    @Override // X.InterfaceC21248217yn
    /* synthetic */ Object getFlexInstance();

    IPkActivePush getPkActivePush();

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicPkActivePushMessageBridge
    /* synthetic */ void setCommonData(ICommonMessageData iCommonMessageData);
}
