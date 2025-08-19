package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C0AWY;
import X.C21248617yr;
import com.bytedance.android.live.base.model.message.ICommonMessageData;
import com.bytedance.android.livesdk.link.model.bridge.IBattleMatchInviteBridge;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.ModelExtensionBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class IBattleMatchInviteMessageExtensionImpl extends ModelExtensionBase<IBattleMatchInviteBridge, IBattleMatchInviteMessage> implements IBattleMatchInviteMessage, C07WH {
    public final String battleAttachedInfo;
    public final IBattleLinkerInviteMessageExtra battleExtra;
    public NullableCachedModelProperty<IBattleLinkerInviteMessageExtra> battleExtraDelegate;
    public final String clientInfo;
    public final long fromRoomId;
    public final int inviteType;
    public final int matchType;
    public final long toRoomId;
    public final long waitSec;

    @Override // com.bytedance.android.livesdk.link.model.IBattleMatchInviteMessage
    public IBattleLinkerInviteMessageExtra getBattleExtra() {
        return this.battleExtraDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleMatchInviteMessage, com.bytedance.android.livesdk.link.model.bridge.IBattleMatchInviteBridge, X.InterfaceC1638720sdX
    public final ICommonMessageData getCommonData() {
        return getFlexInstance().getCommonData();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IBattleMatchInviteBridge
    public final String get_fromUid() {
        return getFlexInstance().get_fromUid();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IBattleMatchInviteBridge
    public final String get_toUid() {
        return getFlexInstance().get_toUid();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleMatchInviteMessage, com.bytedance.android.livesdk.link.model.bridge.IBattleMatchInviteBridge
    public final void setCommonData(ICommonMessageData iCommonMessageData) {
        getFlexInstance().setCommonData(iCommonMessageData);
    }

    public IBattleMatchInviteMessageExtensionImpl() {
        this((IBattleMatchInviteBridge) ((FlexModel) C21248617yr.LIZLLL(IBattleMatchInviteBridge.class)));
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleMatchInviteMessage
    public String getBattleAttachedInfo() {
        FlexDataNode dataNode = getDataNode();
        IBattleMatchInviteMessage.Companion.getClass();
        return (String) dataNode.get(C0AWY.LJII, null);
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleMatchInviteMessage
    public String getClientInfo() {
        FlexDataNode dataNode = getDataNode();
        IBattleMatchInviteMessage.Companion.getClass();
        return (String) dataNode.get(C0AWY.LJI, null);
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleMatchInviteMessage
    public long getFromRoomId() {
        FlexDataNode dataNode = getDataNode();
        IBattleMatchInviteMessage.Companion.getClass();
        return ((Long) dataNode.get(C0AWY.LIZJ, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleMatchInviteMessage
    public int getInviteType() {
        FlexDataNode dataNode = getDataNode();
        IBattleMatchInviteMessage.Companion.getClass();
        return ((Integer) dataNode.get(C0AWY.LJFF, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleMatchInviteMessage
    public int getMatchType() {
        FlexDataNode dataNode = getDataNode();
        IBattleMatchInviteMessage.Companion.getClass();
        return ((Integer) dataNode.get(C0AWY.LJ, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleMatchInviteMessage
    public long getToRoomId() {
        FlexDataNode dataNode = getDataNode();
        IBattleMatchInviteMessage.Companion.getClass();
        return ((Long) dataNode.get(C0AWY.LIZLLL, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleMatchInviteMessage
    public long getWaitSec() {
        FlexDataNode dataNode = getDataNode();
        IBattleMatchInviteMessage.Companion.getClass();
        return ((Long) dataNode.get(C0AWY.LJIIIIZZ, 0L)).longValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IBattleMatchInviteMessageExtensionImpl(IBattleMatchInviteBridge flexInstance) {
        super(flexInstance);
        Intrinsics.checkNotNullParameter(flexInstance, "flexInstance");
        IBattleMatchInviteMessage.Companion.getClass();
        this.battleExtraDelegate = new NullableCachedModelProperty<>(this.rootInternal.getDataNode(), C0AWY.LIZIZ, null);
    }
}
