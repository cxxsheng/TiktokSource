package com.bytedance.android.livesdk.link.model;

import X.C2509609lj;
import X.InterfaceC1638720sdX;
import X.InterfaceC21248217yn;
import com.bytedance.android.live.base.model.message.ICommonMessageData;
import com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkmicBackstageInviteMessageBridge;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface IAnchorLinkmicBackstageInviteMessage extends InterfaceC21248217yn<IAnchorLinkmicBackstageInviteMessageBridge>, IAnchorLinkmicBackstageInviteMessageBridge, InterfaceC1638720sdX {
    public static final C2509609lj Companion = C2509609lj.LIZ;

    @Override // com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkmicBackstageInviteMessageBridge, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkmicBackstageInviteMessageBridge, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    @Override // com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkmicBackstageInviteMessageBridge
    /* synthetic */ int getBizType();

    @Override // X.InterfaceC1638720sdX
    /* synthetic */ ICommonMessageData getCommonData();

    @Override // X.InterfaceC21248217yn
    /* synthetic */ Object getFlexInstance();

    @Override // com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkmicBackstageInviteMessageBridge, X.InterfaceC21052617Jx
    /* synthetic */ int getInviteSource();

    @Override // com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkmicBackstageInviteMessageBridge, X.InterfaceC21052617Jx
    /* synthetic */ int getInviteType();

    @Override // com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkmicBackstageInviteMessageBridge, X.InterfaceC21052617Jx
    /* synthetic */ int getMatchType();

    @Override // com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkmicBackstageInviteMessageBridge, X.InterfaceC21052617Jx
    /* synthetic */ int getScene();

    @Override // com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkmicBackstageInviteMessageBridge
    /* synthetic */ String getToRevInviteeFollowedUserIds();

    @Override // com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkmicBackstageInviteMessageBridge, X.InterfaceC21052617Jx
    /* synthetic */ String getToRevUid();

    @Override // com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkmicBackstageInviteMessageBridge, X.InterfaceC21052617Jx
    /* synthetic */ String getToRoomId();

    /* synthetic */ void setCommonData(ICommonMessageData iCommonMessageData);
}
