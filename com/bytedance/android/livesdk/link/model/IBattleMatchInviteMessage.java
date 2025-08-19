package com.bytedance.android.livesdk.link.model;

import X.C0AWY;
import X.InterfaceC21248217yn;
import com.bytedance.android.live.base.model.message.ICommonMessageData;
import com.bytedance.android.livesdk.link.model.bridge.IBattleMatchInviteBridge;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface IBattleMatchInviteMessage extends InterfaceC21248217yn<IBattleMatchInviteBridge>, IBattleMatchInviteBridge {
    public static final C0AWY Companion = C0AWY.LIZ;

    @Override // com.bytedance.android.livesdk.link.model.bridge.IBattleMatchInviteBridge, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.android.livesdk.link.model.bridge.IBattleMatchInviteBridge, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    String getBattleAttachedInfo();

    IBattleLinkerInviteMessageExtra getBattleExtra();

    String getClientInfo();

    @Override // com.bytedance.android.livesdk.link.model.bridge.IBattleMatchInviteBridge, X.InterfaceC1638720sdX
    /* synthetic */ ICommonMessageData getCommonData();

    @Override // X.InterfaceC21248217yn
    /* synthetic */ Object getFlexInstance();

    long getFromRoomId();

    int getInviteType();

    int getMatchType();

    long getToRoomId();

    long getWaitSec();

    @Override // com.bytedance.android.livesdk.link.model.bridge.IBattleMatchInviteBridge
    /* synthetic */ void setCommonData(ICommonMessageData iCommonMessageData);
}
