package com.bytedance.android.livesdk.link.model;

import X.C2500609kH;
import X.InterfaceC21248217yn;
import com.bytedance.android.live.base.model.message.ICommonMessageData;
import com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkAudioPunishMessageBridge;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface IAnchorLinkAudioPunishMessage extends InterfaceC21248217yn<IAnchorLinkAudioPunishMessageBridge>, IAnchorLinkAudioPunishMessageBridge {
    public static final C2500609kH Companion = C2500609kH.LIZ;

    @Override // com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkAudioPunishMessageBridge, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkAudioPunishMessageBridge, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    IAudioPunishInfo getAudioPunishInfo();

    @Override // com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkAudioPunishMessageBridge, X.InterfaceC1638720sdX
    /* synthetic */ ICommonMessageData getCommonData();

    @Override // X.InterfaceC21248217yn
    /* synthetic */ Object getFlexInstance();

    @Override // com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkAudioPunishMessageBridge
    /* synthetic */ void setCommonData(ICommonMessageData iCommonMessageData);
}
