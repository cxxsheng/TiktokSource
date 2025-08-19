package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C0AAS;
import X.C21248617yr;
import com.bytedance.android.livesdk.link.model.bridge.ILinkmicMediaInfoBridge;
import com.bytedance.android.livesdk.link.model.bridge.IMultiRtcInfoBridge;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.ModelExtensionBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class ILinkmicMediaInfoExtensionImpl extends ModelExtensionBase<ILinkmicMediaInfoBridge, ILinkmicMediaInfo> implements ILinkmicMediaInfo, C07WH {
    public final String linkMicIdStr;
    public final IMultiLiveCoreInfo multiLiveCoreInfo;
    public NullableCachedModelProperty<IMultiLiveCoreInfo> multiLiveCoreInfoDelegate;
    public final IMultiRtcInfoBridge multiRtcInfo;
    public NullableCachedModelProperty<IMultiRtcInfoBridge> multiRtcInfoDelegate;
    public final String rtcExtInfo;

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkmicMediaInfoBridge
    public final String getLiveCoreExtInfo() {
        return getFlexInstance().getLiveCoreExtInfo();
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkmicMediaInfo, com.bytedance.android.livesdk.link.model.bridge.ILinkmicMediaInfoBridge
    public IMultiLiveCoreInfo getMultiLiveCoreInfo() {
        return this.multiLiveCoreInfoDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkmicMediaInfo, com.bytedance.android.livesdk.link.model.bridge.ILinkmicMediaInfoBridge
    public IMultiRtcInfoBridge getMultiRtcInfo() {
        return this.multiRtcInfoDelegate.getValue();
    }

    public ILinkmicMediaInfoExtensionImpl() {
        this((ILinkmicMediaInfoBridge) ((FlexModel) C21248617yr.LIZLLL(ILinkmicMediaInfoBridge.class)));
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkmicMediaInfo, com.bytedance.android.livesdk.link.model.bridge.ILinkmicMediaInfoBridge
    public String getLinkMicIdStr() {
        FlexDataNode dataNode = getDataNode();
        ILinkmicMediaInfo.Companion.getClass();
        return (String) dataNode.get(C0AAS.LIZJ, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkmicMediaInfo, com.bytedance.android.livesdk.link.model.bridge.ILinkmicMediaInfoBridge
    public String getRtcExtInfo() {
        FlexDataNode dataNode = getDataNode();
        ILinkmicMediaInfo.Companion.getClass();
        return (String) dataNode.get(C0AAS.LIZIZ, "");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ILinkmicMediaInfoExtensionImpl(ILinkmicMediaInfoBridge flexInstance) {
        super(flexInstance);
        Intrinsics.checkNotNullParameter(flexInstance, "flexInstance");
        ILinkmicMediaInfo.Companion.getClass();
        this.multiRtcInfoDelegate = new NullableCachedModelProperty<>(this.rootInternal.getDataNode(), C0AAS.LIZLLL, null);
        this.multiLiveCoreInfoDelegate = new NullableCachedModelProperty<>(this.rootInternal.getDataNode(), C0AAS.LJ, null);
    }
}
