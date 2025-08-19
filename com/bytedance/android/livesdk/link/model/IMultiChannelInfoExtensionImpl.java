package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C21248617yr;
import com.bytedance.android.livesdk.link.model.bridge.IMultiChannelInfoBridge;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.ModelExtensionBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class IMultiChannelInfoExtensionImpl extends ModelExtensionBase<IMultiChannelInfoBridge, IMultiChannelInfo> implements IMultiChannelInfo, C07WH {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMultiChannelInfoExtensionImpl(IMultiChannelInfoBridge flexInstance) {
        super(flexInstance);
        Intrinsics.checkNotNullParameter(flexInstance, "flexInstance");
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IMultiChannelInfoBridge
    public final Map<Long, String> getChannelMap() {
        return getFlexInstance().getChannelMap();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IMultiChannelInfoBridge
    public final boolean getUseMultiChannel() {
        return getFlexInstance().getUseMultiChannel();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IMultiChannelInfoBridge
    public final void setChannelMap(Map<Long, String> map) {
        getFlexInstance().setChannelMap(map);
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IMultiChannelInfoBridge
    public final void setUseMultiChannel(boolean z) {
        getFlexInstance().setUseMultiChannel(z);
    }

    public IMultiChannelInfoExtensionImpl() {
        this((IMultiChannelInfoBridge) ((FlexModel) C21248617yr.LIZLLL(IMultiChannelInfoBridge.class)));
    }
}
