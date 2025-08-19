package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C21248617yr;
import X.C263090ACq;
import com.bytedance.android.livesdk.link.model.bridge.IPreRtcInfo;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.ModelExtensionBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class ICrossRoomRTCInfoContentExtensionImpl extends ModelExtensionBase<com.bytedance.android.livesdkapi.depend.model.live.ICrossRoomRTCInfoContent, ICrossRoomRTCInfoContent> implements ICrossRoomRTCInfoContent, C07WH {
    public final IMultiChannelInfo multiChannelInfo;
    public NullableCachedModelProperty<IMultiChannelInfo> multiChannelInfoDelegate;
    public final IMultiChannelInfo otherMultiChannelInfo;
    public NullableCachedModelProperty<IMultiChannelInfo> otherMultiChannelInfoDelegate;
    public final IPreRtcInfo preRtcInfo;
    public NullableCachedModelProperty<IPreRtcInfo> preRtcInfoDelegate;

    @Override // com.bytedance.android.livesdk.link.model.ICrossRoomRTCInfoContent
    public IMultiChannelInfo getMultiChannelInfo() {
        return this.multiChannelInfoDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.ICrossRoomRTCInfoContent
    public IMultiChannelInfo getOtherMultiChannelInfo() {
        return this.otherMultiChannelInfoDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.ICrossRoomRTCInfoContent
    public IPreRtcInfo getPreRtcInfo() {
        return this.preRtcInfoDelegate.getValue();
    }

    public ICrossRoomRTCInfoContentExtensionImpl() {
        this((com.bytedance.android.livesdkapi.depend.model.live.ICrossRoomRTCInfoContent) ((FlexModel) C21248617yr.LIZLLL(com.bytedance.android.livesdkapi.depend.model.live.ICrossRoomRTCInfoContent.class)));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ICrossRoomRTCInfoContentExtensionImpl(com.bytedance.android.livesdkapi.depend.model.live.ICrossRoomRTCInfoContent flexInstance) {
        super(flexInstance);
        Intrinsics.checkNotNullParameter(flexInstance, "flexInstance");
        ICrossRoomRTCInfoContent.Companion.getClass();
        this.multiChannelInfoDelegate = new NullableCachedModelProperty<>(this.rootInternal.getDataNode(), C263090ACq.LIZIZ, null);
        this.otherMultiChannelInfoDelegate = new NullableCachedModelProperty<>(this.rootInternal.getDataNode(), C263090ACq.LIZJ, null);
        this.preRtcInfoDelegate = new NullableCachedModelProperty<>(this.rootInternal.getDataNode(), C263090ACq.LIZLLL, null);
    }
}
