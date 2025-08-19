package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C0A9Y;
import X.C21248617yr;
import com.bytedance.android.live.base.model.message.ICommonMessageData;
import com.bytedance.android.livesdk.link.model.bridge.IBattleReserveReserveSettleMessageBridge;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.tools.kcp.modelx.runtime.CachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.ModelExtensionBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class IBattleReserveReserveSettleMessageExtensionImpl extends ModelExtensionBase<IBattleReserveReserveSettleMessageBridge, IBattleReserveReserveSettleMessage> implements IBattleReserveReserveSettleMessage, C07WH {
    public final String battleAttachedInfo;
    public final String fromOpenId;
    public final long fromRoomId;
    public final long fromUserId;
    public final String reserveId;
    public final String tips;
    public final String toOpenId;
    public final IRoom toRoom;
    public CachedModelProperty<IRoom> toRoomDelegate;
    public final long toRoomId;
    public final long toUserId;
    public final long waitSec;

    @Override // com.bytedance.android.livesdk.link.model.IBattleReserveReserveSettleMessage, com.bytedance.android.livesdk.link.model.bridge.IBattleReserveReserveSettleMessageBridge, X.InterfaceC1638720sdX
    public final ICommonMessageData getCommonData() {
        return getFlexInstance().getCommonData();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleReserveReserveSettleMessage
    public IRoom getToRoom() {
        return this.toRoomDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleReserveReserveSettleMessage, com.bytedance.android.livesdk.link.model.bridge.IBattleReserveReserveSettleMessageBridge
    public final void setCommonData(ICommonMessageData iCommonMessageData) {
        getFlexInstance().setCommonData(iCommonMessageData);
    }

    public IBattleReserveReserveSettleMessageExtensionImpl() {
        this((IBattleReserveReserveSettleMessageBridge) ((FlexModel) C21248617yr.LIZLLL(IBattleReserveReserveSettleMessageBridge.class)));
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleReserveReserveSettleMessage
    public String getBattleAttachedInfo() {
        FlexDataNode dataNode = getDataNode();
        IBattleReserveReserveSettleMessage.Companion.getClass();
        return (String) dataNode.get(C0A9Y.LJI, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleReserveReserveSettleMessage
    public String getFromOpenId() {
        FlexDataNode dataNode = getDataNode();
        IBattleReserveReserveSettleMessage.Companion.getClass();
        return (String) dataNode.get(C0A9Y.LJIIJ, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleReserveReserveSettleMessage
    public long getFromRoomId() {
        FlexDataNode dataNode = getDataNode();
        IBattleReserveReserveSettleMessage.Companion.getClass();
        return ((Long) dataNode.get(C0A9Y.LIZJ, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleReserveReserveSettleMessage
    public long getFromUserId() {
        FlexDataNode dataNode = getDataNode();
        IBattleReserveReserveSettleMessage.Companion.getClass();
        return ((Long) dataNode.get(C0A9Y.LIZIZ, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleReserveReserveSettleMessage
    public String getReserveId() {
        FlexDataNode dataNode = getDataNode();
        IBattleReserveReserveSettleMessage.Companion.getClass();
        return (String) dataNode.get(C0A9Y.LJIIIZ, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleReserveReserveSettleMessage
    public String getTips() {
        FlexDataNode dataNode = getDataNode();
        IBattleReserveReserveSettleMessage.Companion.getClass();
        return (String) dataNode.get(C0A9Y.LJIIIIZZ, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleReserveReserveSettleMessage
    public String getToOpenId() {
        FlexDataNode dataNode = getDataNode();
        IBattleReserveReserveSettleMessage.Companion.getClass();
        return (String) dataNode.get(C0A9Y.LJIIJJI, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleReserveReserveSettleMessage
    public long getToRoomId() {
        FlexDataNode dataNode = getDataNode();
        IBattleReserveReserveSettleMessage.Companion.getClass();
        return ((Long) dataNode.get(C0A9Y.LJ, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleReserveReserveSettleMessage
    public long getToUserId() {
        FlexDataNode dataNode = getDataNode();
        IBattleReserveReserveSettleMessage.Companion.getClass();
        return ((Long) dataNode.get(C0A9Y.LIZLLL, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleReserveReserveSettleMessage
    public long getWaitSec() {
        FlexDataNode dataNode = getDataNode();
        IBattleReserveReserveSettleMessage.Companion.getClass();
        return ((Long) dataNode.get(C0A9Y.LJFF, 0L)).longValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IBattleReserveReserveSettleMessageExtensionImpl(IBattleReserveReserveSettleMessageBridge flexInstance) {
        super(flexInstance);
        Intrinsics.checkNotNullParameter(flexInstance, "flexInstance");
        IBattleReserveReserveSettleMessage.Companion.getClass();
        this.toRoomDelegate = new CachedModelProperty<>(this.rootInternal.getDataNode(), C0A9Y.LJII, null);
    }
}
