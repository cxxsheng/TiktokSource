package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C21248617yr;
import X.C263080ACp;
import com.bytedance.android.livesdk.link.model.bridge.IMultiChannelDataBridge;
import com.bytedance.android.livesdk.link.model.bridge.IMultiChannelInfoBridge;
import com.bytedance.android.livesdk.link.model.bridge.IPreRtcInfo;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.ModelExtensionBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class IMultiChannelDataExtensionImpl extends ModelExtensionBase<IMultiChannelDataBridge, IMultiChannelData> implements IMultiChannelData, C07WH {
    public final IPreRtcInfo preRtcInfo;
    public NullableCachedModelProperty<IPreRtcInfo> preRtcInfoDelegate;

    @Override // com.bytedance.android.livesdk.link.model.bridge.IMultiChannelDataBridge
    public final IMultiChannelInfoBridge getMultiChannel() {
        return getFlexInstance().getMultiChannel();
    }

    @Override // com.bytedance.android.livesdk.link.model.IMultiChannelData
    public IPreRtcInfo getPreRtcInfo() {
        return this.preRtcInfoDelegate.getValue();
    }

    public IMultiChannelDataExtensionImpl() {
        this((IMultiChannelDataBridge) ((FlexModel) C21248617yr.LIZLLL(IMultiChannelDataBridge.class)));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMultiChannelDataExtensionImpl(IMultiChannelDataBridge flexInstance) {
        super(flexInstance);
        Intrinsics.checkNotNullParameter(flexInstance, "flexInstance");
        IMultiChannelData.Companion.getClass();
        this.preRtcInfoDelegate = new NullableCachedModelProperty<>(this.rootInternal.getDataNode(), C263080ACp.LIZIZ, null);
    }
}
