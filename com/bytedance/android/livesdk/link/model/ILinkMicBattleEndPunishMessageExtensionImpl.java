package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C21248617yr;
import X.C2489309iS;
import com.bytedance.android.live.base.model.message.ICommonMessageData;
import com.bytedance.android.livesdk.message.model.ILinkMicBattleEndPunishMessageBridge;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.ModelExtensionBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class ILinkMicBattleEndPunishMessageExtensionImpl extends ModelExtensionBase<ILinkMicBattleEndPunishMessageBridge, ILinkMicBattleEndPunishMessage> implements ILinkMicBattleEndPunishMessage, C07WH {
    public final IBattleMessageSetting battleSetting;
    public NullableCachedModelProperty<IBattleMessageSetting> battleSettingDelegate;
    public final int endReason;

    @Override // com.bytedance.android.livesdk.link.model.ILinkMicBattleEndPunishMessage
    public IBattleMessageSetting getBattleSetting() {
        return this.battleSettingDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkMicBattleEndPunishMessage, com.bytedance.android.livesdk.message.model.ILinkMicBattleEndPunishMessageBridge, X.InterfaceC1638720sdX
    public final ICommonMessageData getCommonData() {
        return getFlexInstance().getCommonData();
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkMicBattleEndPunishMessage, com.bytedance.android.livesdk.message.model.ILinkMicBattleEndPunishMessageBridge
    public final void setCommonData(ICommonMessageData iCommonMessageData) {
        getFlexInstance().setCommonData(iCommonMessageData);
    }

    public ILinkMicBattleEndPunishMessageExtensionImpl() {
        this((ILinkMicBattleEndPunishMessageBridge) ((FlexModel) C21248617yr.LIZLLL(ILinkMicBattleEndPunishMessageBridge.class)));
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkMicBattleEndPunishMessage
    public int getEndReason() {
        FlexDataNode dataNode = getDataNode();
        ILinkMicBattleEndPunishMessage.Companion.getClass();
        return ((Integer) dataNode.get(C2489309iS.LIZIZ, 0)).intValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ILinkMicBattleEndPunishMessageExtensionImpl(ILinkMicBattleEndPunishMessageBridge flexInstance) {
        super(flexInstance);
        Intrinsics.checkNotNullParameter(flexInstance, "flexInstance");
        ILinkMicBattleEndPunishMessage.Companion.getClass();
        this.battleSettingDelegate = new NullableCachedModelProperty<>(this.rootInternal.getDataNode(), C2489309iS.LIZJ, null);
    }
}
