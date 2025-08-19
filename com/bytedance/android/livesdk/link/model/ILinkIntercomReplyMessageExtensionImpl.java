package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C21248617yr;
import X.C2509709lk;
import com.bytedance.android.live.base.model.message.ICommonMessageData;
import com.bytedance.android.livesdk.link.model.bridge.ILinkIntercomReplyMessageBridge;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.ModelExtensionBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class ILinkIntercomReplyMessageExtensionImpl extends ModelExtensionBase<ILinkIntercomReplyMessageBridge, ILinkIntercomReplyMessage> implements ILinkIntercomReplyMessage, C07WH {
    public final long channelId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ILinkIntercomReplyMessageExtensionImpl(ILinkIntercomReplyMessageBridge flexInstance) {
        super(flexInstance);
        Intrinsics.checkNotNullParameter(flexInstance, "flexInstance");
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkIntercomReplyMessage, com.bytedance.android.livesdk.link.model.bridge.ILinkIntercomReplyMessageBridge, X.InterfaceC1638720sdX
    public final ICommonMessageData getCommonData() {
        return getFlexInstance().getCommonData();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkIntercomReplyMessageBridge
    public final long getReplyStatus() {
        return getFlexInstance().getReplyStatus();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkIntercomReplyMessageBridge
    public final String getToast() {
        return getFlexInstance().getToast();
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkIntercomReplyMessage, com.bytedance.android.livesdk.link.model.bridge.ILinkIntercomReplyMessageBridge
    public final void setCommonData(ICommonMessageData iCommonMessageData) {
        getFlexInstance().setCommonData(iCommonMessageData);
    }

    public ILinkIntercomReplyMessageExtensionImpl() {
        this((ILinkIntercomReplyMessageBridge) ((FlexModel) C21248617yr.LIZLLL(ILinkIntercomReplyMessageBridge.class)));
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkIntercomReplyMessage
    public long getChannelId() {
        FlexDataNode dataNode = getDataNode();
        ILinkIntercomReplyMessage.Companion.getClass();
        return ((Long) dataNode.get(C2509709lk.LIZIZ, 0L)).longValue();
    }
}
