package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C21248617yr;
import X.C2489109iQ;
import com.bytedance.android.live.base.model.message.ICommonMessageData;
import com.bytedance.android.livesdk.link.model.bridge.ILinkMicPKIconBubbleMessageBridge;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.ModelExtensionBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class ILinkMicPKIconBubbleMessageExtensionImpl extends ModelExtensionBase<ILinkMicPKIconBubbleMessageBridge, ILinkMicPKIconBubbleMessage> implements ILinkMicPKIconBubbleMessage, C07WH {
    public final IPKIconBubble bubbleInfo;
    public NullableCachedModelProperty<IPKIconBubble> bubbleInfoDelegate;

    @Override // com.bytedance.android.livesdk.link.model.ILinkMicPKIconBubbleMessage
    public IPKIconBubble getBubbleInfo() {
        return this.bubbleInfoDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkMicPKIconBubbleMessage, com.bytedance.android.livesdk.link.model.bridge.ILinkMicPKIconBubbleMessageBridge, X.InterfaceC1638720sdX
    public final ICommonMessageData getCommonData() {
        return getFlexInstance().getCommonData();
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkMicPKIconBubbleMessage, com.bytedance.android.livesdk.link.model.bridge.ILinkMicPKIconBubbleMessageBridge
    public final void setCommonData(ICommonMessageData iCommonMessageData) {
        getFlexInstance().setCommonData(iCommonMessageData);
    }

    public ILinkMicPKIconBubbleMessageExtensionImpl() {
        this((ILinkMicPKIconBubbleMessageBridge) ((FlexModel) C21248617yr.LIZLLL(ILinkMicPKIconBubbleMessageBridge.class)));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ILinkMicPKIconBubbleMessageExtensionImpl(ILinkMicPKIconBubbleMessageBridge flexInstance) {
        super(flexInstance);
        Intrinsics.checkNotNullParameter(flexInstance, "flexInstance");
        ILinkMicPKIconBubbleMessage.Companion.getClass();
        this.bubbleInfoDelegate = new NullableCachedModelProperty<>(this.rootInternal.getDataNode(), C2489109iQ.LIZIZ, null);
    }
}
