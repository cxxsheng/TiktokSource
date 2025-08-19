package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C0CIQ;
import X.C21248617yr;
import X.C2574509wC;
import com.bytedance.android.live.base.model.message.ICommonMessageData;
import com.bytedance.android.livesdk.link.model.bridge.ILinkMicSignalMessageBridge;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.ModelExtensionBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class ILinkMicSignalMessageExtensionImpl extends ModelExtensionBase<ILinkMicSignalMessageBridge, ILinkMicSignalMessage> implements ILinkMicSignalMessage, C07WH {
    public ICommonMessageData commonData;
    public NullableCachedModelProperty<ICommonMessageData> commonDataDelegate;

    @Override // com.bytedance.android.livesdk.link.model.ILinkMicSignalMessage, X.InterfaceC1638720sdX
    public ICommonMessageData getCommonData() {
        return this.commonDataDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicSignalMessageBridge
    public final C0CIQ getLinkMicSignalFlex() {
        return getFlexInstance().getLinkMicSignalFlex();
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkMicSignalMessage, com.bytedance.android.livesdk.link.model.bridge.ILinkMicSignalMessageBridge
    public final String getSignal() {
        return getFlexInstance().getSignal();
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkMicSignalMessage
    public void setCommonData(ICommonMessageData iCommonMessageData) {
        this.commonDataDelegate.setValue(iCommonMessageData);
    }

    public ILinkMicSignalMessageExtensionImpl() {
        this((ILinkMicSignalMessageBridge) ((FlexModel) C21248617yr.LIZLLL(ILinkMicSignalMessageBridge.class)));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ILinkMicSignalMessageExtensionImpl(ILinkMicSignalMessageBridge flexInstance) {
        super(flexInstance);
        Intrinsics.checkNotNullParameter(flexInstance, "flexInstance");
        ILinkMicSignalMessage.Companion.getClass();
        this.commonDataDelegate = new NullableCachedModelProperty<>(this.rootInternal.getDataNode(), C2574509wC.LIZIZ, null);
    }
}
