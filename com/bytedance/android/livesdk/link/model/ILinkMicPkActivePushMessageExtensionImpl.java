package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C21248617yr;
import X.C2584509xo;
import com.bytedance.android.live.base.model.message.ICommonMessageData;
import com.bytedance.android.livesdk.link.model.bridge.ILinkMicPkActivePushMessageBridge;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.ModelExtensionBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class ILinkMicPkActivePushMessageExtensionImpl extends ModelExtensionBase<ILinkMicPkActivePushMessageBridge, ILinkMicPkActivePushMessage> implements ILinkMicPkActivePushMessage, C07WH {
    public final IPkActivePush pkActivePush;
    public NullableCachedModelProperty<IPkActivePush> pkActivePushDelegate;

    @Override // com.bytedance.android.livesdk.link.model.ILinkMicPkActivePushMessage, com.bytedance.android.livesdk.link.model.bridge.ILinkMicPkActivePushMessageBridge, X.InterfaceC1638720sdX
    public final ICommonMessageData getCommonData() {
        return getFlexInstance().getCommonData();
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkMicPkActivePushMessage
    public IPkActivePush getPkActivePush() {
        return this.pkActivePushDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkMicPkActivePushMessage, com.bytedance.android.livesdk.link.model.bridge.ILinkMicPkActivePushMessageBridge
    public final void setCommonData(ICommonMessageData iCommonMessageData) {
        getFlexInstance().setCommonData(iCommonMessageData);
    }

    public ILinkMicPkActivePushMessageExtensionImpl() {
        this((ILinkMicPkActivePushMessageBridge) ((FlexModel) C21248617yr.LIZLLL(ILinkMicPkActivePushMessageBridge.class)));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ILinkMicPkActivePushMessageExtensionImpl(ILinkMicPkActivePushMessageBridge flexInstance) {
        super(flexInstance);
        Intrinsics.checkNotNullParameter(flexInstance, "flexInstance");
        ILinkMicPkActivePushMessage.Companion.getClass();
        this.pkActivePushDelegate = new NullableCachedModelProperty<>(this.rootInternal.getDataNode(), C2584509xo.LIZIZ, null);
    }
}
