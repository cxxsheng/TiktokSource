package com.bytedance.android.livesdk.link.model.bridge;

import X.InterfaceC21052617Jx;
import X.InterfaceC21248217yn;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface IAnchorLinkmicBackstageInviteMessageBridge extends FlexModel<IAnchorLinkmicBackstageInviteMessageBridge>, InterfaceC21052617Jx {
    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    /* synthetic */ int getBizType();

    /* synthetic */ int getInviteSource();

    /* synthetic */ int getInviteType();

    /* synthetic */ int getMatchType();

    /* synthetic */ int getScene();

    /* synthetic */ String getToRevInviteeFollowedUserIds();

    /* synthetic */ String getToRevUid();

    /* synthetic */ String getToRoomId();
}
