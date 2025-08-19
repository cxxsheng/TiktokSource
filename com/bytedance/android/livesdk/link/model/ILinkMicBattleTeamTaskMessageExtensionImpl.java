package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C21248617yr;
import X.C2514309mU;
import com.bytedance.android.live.base.model.message.ICommonMessageData;
import com.bytedance.android.livesdk.link.model.bridge.ILinkMicBattleTeamTaskMessageBridge;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.ModelExtensionBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class ILinkMicBattleTeamTaskMessageExtensionImpl extends ModelExtensionBase<ILinkMicBattleTeamTaskMessageBridge, ILinkMicBattleTeamTaskMessage> implements ILinkMicBattleTeamTaskMessage, C07WH {
    public final ITeamTask teamTask;
    public NullableCachedModelProperty<ITeamTask> teamTaskDelegate;
    public final String teamTaskJson;

    @Override // com.bytedance.android.livesdk.link.model.ILinkMicBattleTeamTaskMessage, com.bytedance.android.livesdk.link.model.bridge.ILinkMicBattleTeamTaskMessageBridge, X.InterfaceC1638720sdX
    public final ICommonMessageData getCommonData() {
        return getFlexInstance().getCommonData();
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkMicBattleTeamTaskMessage
    public ITeamTask getTeamTask() {
        return this.teamTaskDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkMicBattleTeamTaskMessage, com.bytedance.android.livesdk.link.model.bridge.ILinkMicBattleTeamTaskMessageBridge
    public final void setCommonData(ICommonMessageData iCommonMessageData) {
        getFlexInstance().setCommonData(iCommonMessageData);
    }

    public ILinkMicBattleTeamTaskMessageExtensionImpl() {
        this((ILinkMicBattleTeamTaskMessageBridge) ((FlexModel) C21248617yr.LIZLLL(ILinkMicBattleTeamTaskMessageBridge.class)));
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkMicBattleTeamTaskMessage
    public String getTeamTaskJson() {
        FlexDataNode dataNode = getDataNode();
        ILinkMicBattleTeamTaskMessage.Companion.getClass();
        return (String) dataNode.get(C2514309mU.LIZJ, "");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ILinkMicBattleTeamTaskMessageExtensionImpl(ILinkMicBattleTeamTaskMessageBridge flexInstance) {
        super(flexInstance);
        Intrinsics.checkNotNullParameter(flexInstance, "flexInstance");
        ILinkMicBattleTeamTaskMessage.Companion.getClass();
        this.teamTaskDelegate = new NullableCachedModelProperty<>(this.rootInternal.getDataNode(), C2514309mU.LIZIZ, null);
    }
}
