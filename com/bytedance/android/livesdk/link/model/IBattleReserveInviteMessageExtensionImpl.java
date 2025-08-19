package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C21248617yr;
import X.C268130AWa;
import com.bytedance.android.live.base.model.message.ICommonMessageData;
import com.bytedance.android.livesdk.link.model.bridge.IBattleReserveInviteMessageBridge;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.tools.kcp.modelx.runtime.CachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.ModelExtensionBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class IBattleReserveInviteMessageExtensionImpl extends ModelExtensionBase<IBattleReserveInviteMessageBridge, IBattleReserveInviteMessage> implements IBattleReserveInviteMessage, C07WH {
    public final String clientAttachedInfo;
    public final String fromOpenId;
    public final long fromRoomId;
    public final long fromUserId;
    public final IRoom inviteRoom;
    public CachedModelProperty<IRoom> inviteRoomDelegate;
    public final IBattleReserveOption option;
    public CachedModelProperty<IBattleReserveOption> optionDelegate;
    public final String reserveId;
    public final List<IBattleRivalTag> tags;
    public final String tips;
    public final String toOpenId;
    public final long toRoomId;
    public final long toUserId;
    public final long waitSec;

    @Override // com.bytedance.android.livesdk.link.model.IBattleReserveInviteMessage, com.bytedance.android.livesdk.link.model.bridge.IBattleReserveInviteMessageBridge, X.InterfaceC1638720sdX
    public final ICommonMessageData getCommonData() {
        return getFlexInstance().getCommonData();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleReserveInviteMessage
    public IRoom getInviteRoom() {
        return this.inviteRoomDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleReserveInviteMessage
    public IBattleReserveOption getOption() {
        return this.optionDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleReserveInviteMessage, com.bytedance.android.livesdk.link.model.bridge.IBattleReserveInviteMessageBridge
    public final void setCommonData(ICommonMessageData iCommonMessageData) {
        getFlexInstance().setCommonData(iCommonMessageData);
    }

    public IBattleReserveInviteMessageExtensionImpl() {
        this((IBattleReserveInviteMessageBridge) ((FlexModel) C21248617yr.LIZLLL(IBattleReserveInviteMessageBridge.class)));
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleReserveInviteMessage
    public String getClientAttachedInfo() {
        FlexDataNode dataNode = getDataNode();
        IBattleReserveInviteMessage.Companion.getClass();
        return (String) dataNode.get(C268130AWa.LJI, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleReserveInviteMessage
    public String getFromOpenId() {
        FlexDataNode dataNode = getDataNode();
        IBattleReserveInviteMessage.Companion.getClass();
        return (String) dataNode.get(C268130AWa.LJIIL, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleReserveInviteMessage
    public long getFromRoomId() {
        FlexDataNode dataNode = getDataNode();
        IBattleReserveInviteMessage.Companion.getClass();
        return ((Long) dataNode.get(C268130AWa.LIZJ, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleReserveInviteMessage
    public long getFromUserId() {
        FlexDataNode dataNode = getDataNode();
        IBattleReserveInviteMessage.Companion.getClass();
        return ((Long) dataNode.get(C268130AWa.LIZIZ, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleReserveInviteMessage
    public String getReserveId() {
        FlexDataNode dataNode = getDataNode();
        IBattleReserveInviteMessage.Companion.getClass();
        return (String) dataNode.get(C268130AWa.LJII, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleReserveInviteMessage
    public List<IBattleRivalTag> getTags() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        IBattleReserveInviteMessage.Companion.getClass();
        return (List) dataNode.get(C268130AWa.LJIIJJI, arrayList);
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleReserveInviteMessage
    public String getTips() {
        FlexDataNode dataNode = getDataNode();
        IBattleReserveInviteMessage.Companion.getClass();
        return (String) dataNode.get(C268130AWa.LJIIIZ, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleReserveInviteMessage
    public String getToOpenId() {
        FlexDataNode dataNode = getDataNode();
        IBattleReserveInviteMessage.Companion.getClass();
        return (String) dataNode.get(C268130AWa.LJIILIIL, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleReserveInviteMessage
    public long getToRoomId() {
        FlexDataNode dataNode = getDataNode();
        IBattleReserveInviteMessage.Companion.getClass();
        return ((Long) dataNode.get(C268130AWa.LJ, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleReserveInviteMessage
    public long getToUserId() {
        FlexDataNode dataNode = getDataNode();
        IBattleReserveInviteMessage.Companion.getClass();
        return ((Long) dataNode.get(C268130AWa.LIZLLL, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleReserveInviteMessage
    public long getWaitSec() {
        FlexDataNode dataNode = getDataNode();
        IBattleReserveInviteMessage.Companion.getClass();
        return ((Long) dataNode.get(C268130AWa.LJFF, 0L)).longValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IBattleReserveInviteMessageExtensionImpl(IBattleReserveInviteMessageBridge flexInstance) {
        super(flexInstance);
        Intrinsics.checkNotNullParameter(flexInstance, "flexInstance");
        IBattleReserveInviteMessage.Companion.getClass();
        this.inviteRoomDelegate = new CachedModelProperty<>(this.rootInternal.getDataNode(), C268130AWa.LJIIIIZZ, null);
        this.optionDelegate = new CachedModelProperty<>(this.rootInternal.getDataNode(), C268130AWa.LJIIJ, null);
    }
}
