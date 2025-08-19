package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C21248617yr;
import X.C2489409iT;
import com.bytedance.android.live.base.model.message.ICommonMessageData;
import com.bytedance.android.livesdk.link.model.bridge.ILinkMicBattlePrecisionMatchMessageBridge;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.ModelExtensionBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class ILinkMicBattlePrecisionMatchMessageExtensionImpl extends ModelExtensionBase<ILinkMicBattlePrecisionMatchMessageBridge, ILinkMicBattlePrecisionMatchMessage> implements ILinkMicBattlePrecisionMatchMessage, C07WH {
    public final IBattlePrecisionMatch precisionMatch;
    public NullableCachedModelProperty<IBattlePrecisionMatch> precisionMatchDelegate;

    @Override // com.bytedance.android.livesdk.link.model.ILinkMicBattlePrecisionMatchMessage, com.bytedance.android.livesdk.link.model.bridge.ILinkMicBattlePrecisionMatchMessageBridge, X.InterfaceC1638720sdX
    public final ICommonMessageData getCommonData() {
        return getFlexInstance().getCommonData();
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkMicBattlePrecisionMatchMessage
    public IBattlePrecisionMatch getPrecisionMatch() {
        return this.precisionMatchDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkMicBattlePrecisionMatchMessage, com.bytedance.android.livesdk.link.model.bridge.ILinkMicBattlePrecisionMatchMessageBridge
    public final void setCommonData(ICommonMessageData iCommonMessageData) {
        getFlexInstance().setCommonData(iCommonMessageData);
    }

    public ILinkMicBattlePrecisionMatchMessageExtensionImpl() {
        this((ILinkMicBattlePrecisionMatchMessageBridge) ((FlexModel) C21248617yr.LIZLLL(ILinkMicBattlePrecisionMatchMessageBridge.class)));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ILinkMicBattlePrecisionMatchMessageExtensionImpl(ILinkMicBattlePrecisionMatchMessageBridge flexInstance) {
        super(flexInstance);
        Intrinsics.checkNotNullParameter(flexInstance, "flexInstance");
        ILinkMicBattlePrecisionMatchMessage.Companion.getClass();
        this.precisionMatchDelegate = new NullableCachedModelProperty<>(this.rootInternal.getDataNode(), C2489409iT.LIZIZ, null);
    }
}
