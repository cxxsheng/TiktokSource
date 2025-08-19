package com.bytedance.android.livesdk.link.model;

import X.C0A9Y;
import X.InterfaceC21248217yn;
import com.bytedance.android.live.base.model.message.ICommonMessageData;
import com.bytedance.android.livesdk.link.model.bridge.IBattleReserveReserveSettleMessageBridge;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface IBattleReserveReserveSettleMessage extends InterfaceC21248217yn<IBattleReserveReserveSettleMessageBridge>, IBattleReserveReserveSettleMessageBridge {
    public static final C0A9Y Companion = C0A9Y.LIZ;

    @Override // com.bytedance.android.livesdk.link.model.bridge.IBattleReserveReserveSettleMessageBridge, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.android.livesdk.link.model.bridge.IBattleReserveReserveSettleMessageBridge, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    String getBattleAttachedInfo();

    @Override // com.bytedance.android.livesdk.link.model.bridge.IBattleReserveReserveSettleMessageBridge, X.InterfaceC1638720sdX
    /* synthetic */ ICommonMessageData getCommonData();

    @Override // X.InterfaceC21248217yn
    /* synthetic */ Object getFlexInstance();

    String getFromOpenId();

    long getFromRoomId();

    long getFromUserId();

    String getReserveId();

    String getTips();

    String getToOpenId();

    IRoom getToRoom();

    long getToRoomId();

    long getToUserId();

    long getWaitSec();

    @Override // com.bytedance.android.livesdk.link.model.bridge.IBattleReserveReserveSettleMessageBridge
    /* synthetic */ void setCommonData(ICommonMessageData iCommonMessageData);
}
