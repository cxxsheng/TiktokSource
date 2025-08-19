package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C21248617yr;
import X.C2571009vd;
import com.bytedance.android.live.base.model.message.ICommonMessageData;
import com.bytedance.android.livesdk.link.model.IBattleToastMessage;
import com.bytedance.android.livesdk.link.model.bridge.IBattleToastMessageBridget;
import com.bytedance.tools.kcp.modelx.runtime.CachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.ModelExtensionBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class IBattleToastMessageExtensionImpl extends ModelExtensionBase<IBattleToastMessageBridget, IBattleToastMessage> implements IBattleToastMessage, C07WH {
    public long battleId;
    public String content;
    public long duration;
    public int notifyType;
    public IBattleToastMessage.IUIConfig uiConfig;
    public CachedModelProperty<IBattleToastMessage.IUIConfig> uiConfigDelegate;

    @Override // com.bytedance.android.livesdk.link.model.IBattleToastMessage, com.bytedance.android.livesdk.link.model.bridge.IBattleToastMessageBridget, X.InterfaceC1638720sdX
    public final ICommonMessageData getCommonData() {
        return getFlexInstance().getCommonData();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleToastMessage
    public IBattleToastMessage.IUIConfig getUiConfig() {
        return this.uiConfigDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleToastMessage, com.bytedance.android.livesdk.link.model.bridge.IBattleToastMessageBridget
    public final void setCommonData(ICommonMessageData iCommonMessageData) {
        getFlexInstance().setCommonData(iCommonMessageData);
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleToastMessage
    public void setUiConfig(IBattleToastMessage.IUIConfig value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.uiConfigDelegate.setValue(value);
    }

    public IBattleToastMessageExtensionImpl() {
        this((IBattleToastMessageBridget) ((FlexModel) C21248617yr.LIZLLL(IBattleToastMessageBridget.class)));
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleToastMessage
    public long getBattleId() {
        FlexDataNode dataNode = getDataNode();
        IBattleToastMessage.Companion.getClass();
        return ((Long) dataNode.get(C2571009vd.LJ, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleToastMessage
    public String getContent() {
        FlexDataNode dataNode = getDataNode();
        IBattleToastMessage.Companion.getClass();
        return (String) dataNode.get(C2571009vd.LIZIZ, null);
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleToastMessage
    public long getDuration() {
        FlexDataNode dataNode = getDataNode();
        IBattleToastMessage.Companion.getClass();
        return ((Long) dataNode.get(C2571009vd.LIZLLL, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleToastMessage
    public int getNotifyType() {
        FlexDataNode dataNode = getDataNode();
        IBattleToastMessage.Companion.getClass();
        return ((Integer) dataNode.get(C2571009vd.LIZJ, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleToastMessage
    public void setContent(String str) {
        FlexDataNode dataNode = getDataNode();
        IBattleToastMessage.Companion.getClass();
        dataNode.set(C2571009vd.LIZIZ, str);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IBattleToastMessageExtensionImpl(IBattleToastMessageBridget flexInstance) {
        super(flexInstance);
        Intrinsics.checkNotNullParameter(flexInstance, "flexInstance");
        IBattleToastMessage.Companion.getClass();
        this.uiConfigDelegate = new CachedModelProperty<>(this.rootInternal.getDataNode(), C2571009vd.LJFF, null);
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleToastMessage
    public void setBattleId(long j) {
        FlexDataNode dataNode = getDataNode();
        IBattleToastMessage.Companion.getClass();
        dataNode.set(C2571009vd.LJ, Long.valueOf(j));
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleToastMessage
    public void setDuration(long j) {
        FlexDataNode dataNode = getDataNode();
        IBattleToastMessage.Companion.getClass();
        dataNode.set(C2571009vd.LIZLLL, Long.valueOf(j));
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleToastMessage
    public void setNotifyType(int i) {
        FlexDataNode dataNode = getDataNode();
        IBattleToastMessage.Companion.getClass();
        dataNode.set(C2571009vd.LIZJ, Integer.valueOf(i));
    }
}
