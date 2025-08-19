package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C0AUN;
import X.C21248617yr;
import com.bytedance.android.live.base.model.message.ICommonMessageData;
import com.bytedance.android.livesdk.link.model.bridge.IBattleMatchCancelBridge;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.ModelExtensionBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class IBattleMatchCancelMessageExtensionImpl extends ModelExtensionBase<IBattleMatchCancelBridge, IBattleMatchCancelMessage> implements IBattleMatchCancelMessage, C07WH {
    public final long cancelType;
    public final String clientInfo;
    public final String toast;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IBattleMatchCancelMessageExtensionImpl(IBattleMatchCancelBridge flexInstance) {
        super(flexInstance);
        Intrinsics.checkNotNullParameter(flexInstance, "flexInstance");
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleMatchCancelMessage, com.bytedance.android.livesdk.link.model.bridge.IBattleMatchCancelBridge, X.InterfaceC1638720sdX
    public final ICommonMessageData getCommonData() {
        return getFlexInstance().getCommonData();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IBattleMatchCancelBridge
    public final String getFromOpenUserId() {
        return getFlexInstance().getFromOpenUserId();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IBattleMatchCancelBridge
    public final long getFromUserId() {
        return getFlexInstance().getFromUserId();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IBattleMatchCancelBridge
    public final String getToOpenUserId() {
        return getFlexInstance().getToOpenUserId();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IBattleMatchCancelBridge
    public final long getToUserId() {
        return getFlexInstance().getToUserId();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleMatchCancelMessage, com.bytedance.android.livesdk.link.model.bridge.IBattleMatchCancelBridge
    public final void setCommonData(ICommonMessageData iCommonMessageData) {
        getFlexInstance().setCommonData(iCommonMessageData);
    }

    public IBattleMatchCancelMessageExtensionImpl() {
        this((IBattleMatchCancelBridge) ((FlexModel) C21248617yr.LIZLLL(IBattleMatchCancelBridge.class)));
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleMatchCancelMessage
    public long getCancelType() {
        FlexDataNode dataNode = getDataNode();
        IBattleMatchCancelMessage.Companion.getClass();
        return ((Long) dataNode.get(C0AUN.LIZIZ, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleMatchCancelMessage
    public String getClientInfo() {
        FlexDataNode dataNode = getDataNode();
        IBattleMatchCancelMessage.Companion.getClass();
        return (String) dataNode.get(C0AUN.LIZLLL, null);
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleMatchCancelMessage
    public String getToast() {
        FlexDataNode dataNode = getDataNode();
        IBattleMatchCancelMessage.Companion.getClass();
        return (String) dataNode.get(C0AUN.LIZJ, null);
    }
}
