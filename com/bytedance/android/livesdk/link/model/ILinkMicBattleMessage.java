package com.bytedance.android.livesdk.link.model;

import X.C260500A2r;
import X.InterfaceC21248217yn;
import X.InterfaceC2479609gt;
import com.bytedance.android.live.base.model.message.ICommonMessageData;
import com.bytedance.android.livesdk.link.model.bridge.ILinkMicBattleMessageBridge;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.Map;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface ILinkMicBattleMessage extends InterfaceC21248217yn<ILinkMicBattleMessageBridge>, ILinkMicBattleMessageBridge, InterfaceC2479609gt {
    public static final C260500A2r Companion = C260500A2r.LIZ;

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicBattleMessageBridge, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicBattleMessageBridge, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    /* synthetic */ String getBattleAttachedInfo();

    /* synthetic */ IBattleMessageSetting getBattleSetting();

    /* synthetic */ Map<String, IBattleUserInfo> getBattleUserInfoMap();

    /* synthetic */ boolean getCanSwitchMulti();

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicBattleMessageBridge, X.InterfaceC1638720sdX
    /* synthetic */ ICommonMessageData getCommonData();

    /* synthetic */ String getEventTrackingInfo();

    @Override // X.InterfaceC21248217yn
    /* synthetic */ Object getFlexInstance();

    /* synthetic */ ILinkIconConfig getLinkIconConfig();

    /* synthetic */ String getRequestSource();

    /* synthetic */ IBattleSkinConfig getSkinConfig();

    /* synthetic */ int getSkinType();

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicBattleMessageBridge
    /* synthetic */ void setCommonData(ICommonMessageData iCommonMessageData);
}
