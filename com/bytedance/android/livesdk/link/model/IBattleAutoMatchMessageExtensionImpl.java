package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C21248617yr;
import X.C2489209iR;
import com.bytedance.android.live.base.model.message.ICommonMessageData;
import com.bytedance.android.livesdk.link.model.bridge.IBattleAutoMatchMessageBridge;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.ModelExtensionBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class IBattleAutoMatchMessageExtensionImpl extends ModelExtensionBase<IBattleAutoMatchMessageBridge, IBattleAutoMatchMessage> implements IBattleAutoMatchMessage, C07WH {
    public final ILinkAutoMatchModelMsg data;
    public NullableCachedModelProperty<ILinkAutoMatchModelMsg> dataDelegate;

    @Override // com.bytedance.android.livesdk.link.model.IBattleAutoMatchMessage, com.bytedance.android.livesdk.link.model.bridge.IBattleAutoMatchMessageBridge, X.InterfaceC1638720sdX
    public final ICommonMessageData getCommonData() {
        return getFlexInstance().getCommonData();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleAutoMatchMessage
    public ILinkAutoMatchModelMsg getData() {
        return this.dataDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleAutoMatchMessage, com.bytedance.android.livesdk.link.model.bridge.IBattleAutoMatchMessageBridge
    public final void setCommonData(ICommonMessageData iCommonMessageData) {
        getFlexInstance().setCommonData(iCommonMessageData);
    }

    public IBattleAutoMatchMessageExtensionImpl() {
        this((IBattleAutoMatchMessageBridge) ((FlexModel) C21248617yr.LIZLLL(IBattleAutoMatchMessageBridge.class)));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IBattleAutoMatchMessageExtensionImpl(IBattleAutoMatchMessageBridge flexInstance) {
        super(flexInstance);
        Intrinsics.checkNotNullParameter(flexInstance, "flexInstance");
        IBattleAutoMatchMessage.Companion.getClass();
        this.dataDelegate = new NullableCachedModelProperty<>(this.rootInternal.getDataNode(), C2489209iR.LIZIZ, null);
    }
}
