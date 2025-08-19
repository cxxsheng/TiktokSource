package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C21248617yr;
import X.C2465009eX;
import com.bytedance.android.live.base.model.message.ICommonMessageData;
import com.bytedance.android.livesdk.link.model.bridge.IBattleEffectContainerMessageBridget;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.ModelExtensionBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class IBattleEffectContainerMessageExtensionImpl extends ModelExtensionBase<IBattleEffectContainerMessageBridget, IBattleEffectContainerMessage> implements IBattleEffectContainerMessage, C07WH {
    public final String battleEffectInfo;
    public final long battleId;
    public final long channelId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IBattleEffectContainerMessageExtensionImpl(IBattleEffectContainerMessageBridget flexInstance) {
        super(flexInstance);
        Intrinsics.checkNotNullParameter(flexInstance, "flexInstance");
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleEffectContainerMessage, com.bytedance.android.livesdk.link.model.bridge.IBattleEffectContainerMessageBridget, X.InterfaceC1638720sdX
    public final ICommonMessageData getCommonData() {
        return getFlexInstance().getCommonData();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleEffectContainerMessage, com.bytedance.android.livesdk.link.model.bridge.IBattleEffectContainerMessageBridget
    public final void setCommonData(ICommonMessageData iCommonMessageData) {
        getFlexInstance().setCommonData(iCommonMessageData);
    }

    public IBattleEffectContainerMessageExtensionImpl() {
        this((IBattleEffectContainerMessageBridget) ((FlexModel) C21248617yr.LIZLLL(IBattleEffectContainerMessageBridget.class)));
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleEffectContainerMessage
    public String getBattleEffectInfo() {
        FlexDataNode dataNode = getDataNode();
        IBattleEffectContainerMessage.Companion.getClass();
        return (String) dataNode.get(C2465009eX.LIZLLL, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleEffectContainerMessage
    public long getBattleId() {
        FlexDataNode dataNode = getDataNode();
        IBattleEffectContainerMessage.Companion.getClass();
        return ((Long) dataNode.get(C2465009eX.LIZJ, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleEffectContainerMessage
    public long getChannelId() {
        FlexDataNode dataNode = getDataNode();
        IBattleEffectContainerMessage.Companion.getClass();
        return ((Long) dataNode.get(C2465009eX.LIZIZ, 0L)).longValue();
    }
}
