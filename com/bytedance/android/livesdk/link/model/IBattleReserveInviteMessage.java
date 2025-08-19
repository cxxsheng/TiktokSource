package com.bytedance.android.livesdk.link.model;

import X.C268130AWa;
import X.InterfaceC21248217yn;
import com.bytedance.android.live.base.model.message.ICommonMessageData;
import com.bytedance.android.livesdk.link.model.bridge.IBattleReserveInviteMessageBridge;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.List;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface IBattleReserveInviteMessage extends InterfaceC21248217yn<IBattleReserveInviteMessageBridge>, IBattleReserveInviteMessageBridge {
    public static final C268130AWa Companion = C268130AWa.LIZ;

    @Override // com.bytedance.android.livesdk.link.model.bridge.IBattleReserveInviteMessageBridge, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.android.livesdk.link.model.bridge.IBattleReserveInviteMessageBridge, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    String getClientAttachedInfo();

    @Override // com.bytedance.android.livesdk.link.model.bridge.IBattleReserveInviteMessageBridge, X.InterfaceC1638720sdX
    /* synthetic */ ICommonMessageData getCommonData();

    @Override // X.InterfaceC21248217yn
    /* synthetic */ Object getFlexInstance();

    String getFromOpenId();

    long getFromRoomId();

    long getFromUserId();

    IRoom getInviteRoom();

    IBattleReserveOption getOption();

    String getReserveId();

    List<IBattleRivalTag> getTags();

    String getTips();

    String getToOpenId();

    long getToRoomId();

    long getToUserId();

    long getWaitSec();

    @Override // com.bytedance.android.livesdk.link.model.bridge.IBattleReserveInviteMessageBridge
    /* synthetic */ void setCommonData(ICommonMessageData iCommonMessageData);
}
