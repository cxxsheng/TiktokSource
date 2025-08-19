package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C21248617yr;
import X.C2491109ik;
import com.bytedance.android.live.base.model.message.ICommonMessageData;
import com.bytedance.android.livesdk.link.model.bridge.IBattleStateSyncMessageBridge;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.ModelExtensionBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class IBattleStateSyncMessageExtensionImpl extends ModelExtensionBase<IBattleStateSyncMessageBridge, IBattleStateSyncMessage> implements IBattleStateSyncMessage, C07WH {
    public final IBattleMessageSetting battleSettings;
    public NullableCachedModelProperty<IBattleMessageSetting> battleSettingsDelegate;
    public final Long scoreVersion;
    public final ISurvivalInfo survivalInfo;
    public NullableCachedModelProperty<ISurvivalInfo> survivalInfoDelegate;

    @Override // com.bytedance.android.livesdk.link.model.IBattleStateSyncMessage
    public IBattleMessageSetting getBattleSettings() {
        return this.battleSettingsDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleStateSyncMessage, com.bytedance.android.livesdk.link.model.bridge.IBattleStateSyncMessageBridge, X.InterfaceC1638720sdX
    public final ICommonMessageData getCommonData() {
        return getFlexInstance().getCommonData();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleStateSyncMessage
    public ISurvivalInfo getSurvivalInfo() {
        return this.survivalInfoDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleStateSyncMessage, com.bytedance.android.livesdk.link.model.bridge.IBattleStateSyncMessageBridge
    public final void setCommonData(ICommonMessageData iCommonMessageData) {
        getFlexInstance().setCommonData(iCommonMessageData);
    }

    public IBattleStateSyncMessageExtensionImpl() {
        this((IBattleStateSyncMessageBridge) ((FlexModel) C21248617yr.LIZLLL(IBattleStateSyncMessageBridge.class)));
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleStateSyncMessage
    public Long getScoreVersion() {
        FlexDataNode dataNode = getDataNode();
        IBattleStateSyncMessage.Companion.getClass();
        return (Long) dataNode.get(C2491109ik.LIZLLL, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IBattleStateSyncMessageExtensionImpl(IBattleStateSyncMessageBridge flexInstance) {
        super(flexInstance);
        Intrinsics.checkNotNullParameter(flexInstance, "flexInstance");
        IBattleStateSyncMessage.Companion.getClass();
        this.battleSettingsDelegate = new NullableCachedModelProperty<>(this.rootInternal.getDataNode(), C2491109ik.LIZIZ, null);
        this.survivalInfoDelegate = new NullableCachedModelProperty<>(this.rootInternal.getDataNode(), C2491109ik.LIZJ, null);
    }
}
