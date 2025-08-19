package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C21248617yr;
import X.C2485509hq;
import com.bytedance.android.live.base.model.message.ICommonMessageData;
import com.bytedance.android.livesdk.link.model.bridge.IBattleNotifyPointMessageBridge;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.ModelExtensionBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class IBattleNotifyPointMessageExtensionImpl extends ModelExtensionBase<IBattleNotifyPointMessageBridge, IBattleNotifyPointMessage> implements IBattleNotifyPointMessage, C07WH {
    public final String battleAttachedInfoStr;
    public final String bizExtraStr;
    public final long type;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IBattleNotifyPointMessageExtensionImpl(IBattleNotifyPointMessageBridge flexInstance) {
        super(flexInstance);
        Intrinsics.checkNotNullParameter(flexInstance, "flexInstance");
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleNotifyPointMessage, com.bytedance.android.livesdk.link.model.bridge.IBattleNotifyPointMessageBridge, X.InterfaceC1638720sdX
    public final ICommonMessageData getCommonData() {
        return getFlexInstance().getCommonData();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IBattleNotifyPointMessageBridge
    public final String get_revUID() {
        return getFlexInstance().get_revUID();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleNotifyPointMessage, com.bytedance.android.livesdk.link.model.bridge.IBattleNotifyPointMessageBridge
    public final void setCommonData(ICommonMessageData iCommonMessageData) {
        getFlexInstance().setCommonData(iCommonMessageData);
    }

    public IBattleNotifyPointMessageExtensionImpl() {
        this((IBattleNotifyPointMessageBridge) ((FlexModel) C21248617yr.LIZLLL(IBattleNotifyPointMessageBridge.class)));
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleNotifyPointMessage
    public String getBattleAttachedInfoStr() {
        FlexDataNode dataNode = getDataNode();
        IBattleNotifyPointMessage.Companion.getClass();
        return (String) dataNode.get(C2485509hq.LIZIZ, null);
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleNotifyPointMessage
    public String getBizExtraStr() {
        FlexDataNode dataNode = getDataNode();
        IBattleNotifyPointMessage.Companion.getClass();
        return (String) dataNode.get(C2485509hq.LIZLLL, null);
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleNotifyPointMessage
    public long getType() {
        FlexDataNode dataNode = getDataNode();
        IBattleNotifyPointMessage.Companion.getClass();
        return ((Long) dataNode.get(C2485509hq.LIZJ, 0L)).longValue();
    }
}
