package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C21248617yr;
import X.C2465109eY;
import com.bytedance.android.live.base.model.message.ICommonMessageData;
import com.bytedance.android.livesdk.link.model.bridge.IBattlePowerContainerBridget;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.ModelExtensionBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class IBattlePowerContainerMessageExtensionImpl extends ModelExtensionBase<IBattlePowerContainerBridget, IBattlePowerContainerMessage> implements IBattlePowerContainerMessage, C07WH {
    public long battleId;
    public String battlePowerContainerInfo;
    public long channelId;
    public String reverseInfo;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IBattlePowerContainerMessageExtensionImpl(IBattlePowerContainerBridget flexInstance) {
        super(flexInstance);
        Intrinsics.checkNotNullParameter(flexInstance, "flexInstance");
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattlePowerContainerMessage, com.bytedance.android.livesdk.link.model.bridge.IBattlePowerContainerBridget, X.InterfaceC1638720sdX
    public final ICommonMessageData getCommonData() {
        return getFlexInstance().getCommonData();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattlePowerContainerMessage, com.bytedance.android.livesdk.link.model.bridge.IBattlePowerContainerBridget
    public final void setCommonData(ICommonMessageData iCommonMessageData) {
        getFlexInstance().setCommonData(iCommonMessageData);
    }

    public IBattlePowerContainerMessageExtensionImpl() {
        this((IBattlePowerContainerBridget) ((FlexModel) C21248617yr.LIZLLL(IBattlePowerContainerBridget.class)));
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattlePowerContainerMessage
    public long getBattleId() {
        FlexDataNode dataNode = getDataNode();
        IBattlePowerContainerMessage.Companion.getClass();
        return ((Long) dataNode.get(C2465109eY.LIZJ, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattlePowerContainerMessage
    public String getBattlePowerContainerInfo() {
        FlexDataNode dataNode = getDataNode();
        IBattlePowerContainerMessage.Companion.getClass();
        return (String) dataNode.get(C2465109eY.LJ, null);
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattlePowerContainerMessage
    public long getChannelId() {
        FlexDataNode dataNode = getDataNode();
        IBattlePowerContainerMessage.Companion.getClass();
        return ((Long) dataNode.get(C2465109eY.LIZIZ, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattlePowerContainerMessage
    public String getReverseInfo() {
        FlexDataNode dataNode = getDataNode();
        IBattlePowerContainerMessage.Companion.getClass();
        return (String) dataNode.get(C2465109eY.LIZLLL, null);
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattlePowerContainerMessage
    public void setBattlePowerContainerInfo(String str) {
        FlexDataNode dataNode = getDataNode();
        IBattlePowerContainerMessage.Companion.getClass();
        dataNode.set(C2465109eY.LJ, str);
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattlePowerContainerMessage
    public void setReverseInfo(String str) {
        FlexDataNode dataNode = getDataNode();
        IBattlePowerContainerMessage.Companion.getClass();
        dataNode.set(C2465109eY.LIZLLL, str);
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattlePowerContainerMessage
    public void setBattleId(long j) {
        FlexDataNode dataNode = getDataNode();
        IBattlePowerContainerMessage.Companion.getClass();
        dataNode.set(C2465109eY.LIZJ, Long.valueOf(j));
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattlePowerContainerMessage
    public void setChannelId(long j) {
        FlexDataNode dataNode = getDataNode();
        IBattlePowerContainerMessage.Companion.getClass();
        dataNode.set(C2465109eY.LIZIZ, Long.valueOf(j));
    }
}
