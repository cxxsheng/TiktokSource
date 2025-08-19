package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C21248617yr;
import X.C267480ATn;
import com.bytedance.android.livesdk.link.model.bridge.IAnchorApplyDataBridge;
import com.bytedance.android.livesdk.link.model.bridge.IMultiRtcInfoBridge;
import com.bytedance.android.livesdk.link.model.bridge.IPreRtcInfo;
import com.bytedance.android.livesdk.link.model.bridge.IUserVersionInfo;
import com.bytedance.tools.kcp.modelx.runtime.CachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.ModelExtensionBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class IAnchorApplyDataExtensionImpl extends ModelExtensionBase<IAnchorApplyDataBridge, IAnchorApplyData> implements IAnchorApplyData, C07WH {
    public final String eventTrackingInfo;
    public String linkmicId;
    public final String lynxData;
    public IMultiChannelInfo multiChannelInfo;
    public NullableCachedModelProperty<IMultiChannelInfo> multiChannelInfoDelegate;
    public IMultiLiveCoreInfo multiLiveCoreInfo;
    public NullableCachedModelProperty<IMultiLiveCoreInfo> multiLiveCoreInfoDelegate;
    public IMultiRtcInfoBridge multiRtcInfo;
    public NullableCachedModelProperty<IMultiRtcInfoBridge> multiRtcInfoDelegate;
    public IPreRtcInfo preRtcInfo;
    public NullableCachedModelProperty<IPreRtcInfo> preRtcInfoDelegate;
    public String signExtra;
    public int vendor;
    public IUserVersionInfo versionInfo;
    public CachedModelProperty<IUserVersionInfo> versionInfoDelegate;
    public long waitSec;

    @Override // com.bytedance.android.livesdk.link.model.IAnchorApplyData
    public IMultiChannelInfo getMultiChannelInfo() {
        return this.multiChannelInfoDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IAnchorApplyData
    public IMultiLiveCoreInfo getMultiLiveCoreInfo() {
        return this.multiLiveCoreInfoDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IAnchorApplyData
    public IMultiRtcInfoBridge getMultiRtcInfo() {
        return this.multiRtcInfoDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IAnchorApplyData
    public IPreRtcInfo getPreRtcInfo() {
        return this.preRtcInfoDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IAnchorApplyData
    public IUserVersionInfo getVersionInfo() {
        return this.versionInfoDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IAnchorApplyData
    public void setMultiChannelInfo(IMultiChannelInfo iMultiChannelInfo) {
        this.multiChannelInfoDelegate.setValue(iMultiChannelInfo);
    }

    @Override // com.bytedance.android.livesdk.link.model.IAnchorApplyData
    public void setMultiLiveCoreInfo(IMultiLiveCoreInfo iMultiLiveCoreInfo) {
        this.multiLiveCoreInfoDelegate.setValue(iMultiLiveCoreInfo);
    }

    @Override // com.bytedance.android.livesdk.link.model.IAnchorApplyData
    public void setMultiRtcInfo(IMultiRtcInfoBridge iMultiRtcInfoBridge) {
        this.multiRtcInfoDelegate.setValue(iMultiRtcInfoBridge);
    }

    @Override // com.bytedance.android.livesdk.link.model.IAnchorApplyData
    public void setPreRtcInfo(IPreRtcInfo iPreRtcInfo) {
        this.preRtcInfoDelegate.setValue(iPreRtcInfo);
    }

    @Override // com.bytedance.android.livesdk.link.model.IAnchorApplyData
    public void setVersionInfo(IUserVersionInfo value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.versionInfoDelegate.setValue(value);
    }

    public IAnchorApplyDataExtensionImpl() {
        this((IAnchorApplyDataBridge) ((FlexModel) C21248617yr.LIZLLL(IAnchorApplyDataBridge.class)));
    }

    @Override // com.bytedance.android.livesdk.link.model.IAnchorApplyData
    public String getEventTrackingInfo() {
        FlexDataNode dataNode = getDataNode();
        IAnchorApplyData.Companion.getClass();
        return (String) dataNode.get(C267480ATn.LJIIJJI, null);
    }

    @Override // com.bytedance.android.livesdk.link.model.IAnchorApplyData
    public String getLinkmicId() {
        FlexDataNode dataNode = getDataNode();
        IAnchorApplyData.Companion.getClass();
        return (String) dataNode.get(C267480ATn.LJFF, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.IAnchorApplyData
    public String getLynxData() {
        FlexDataNode dataNode = getDataNode();
        IAnchorApplyData.Companion.getClass();
        return (String) dataNode.get(C267480ATn.LJIIJ, null);
    }

    @Override // com.bytedance.android.livesdk.link.model.IAnchorApplyData
    public String getSignExtra() {
        FlexDataNode dataNode = getDataNode();
        IAnchorApplyData.Companion.getClass();
        return (String) dataNode.get(C267480ATn.LIZJ, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.IAnchorApplyData
    public int getVendor() {
        FlexDataNode dataNode = getDataNode();
        IAnchorApplyData.Companion.getClass();
        return ((Integer) dataNode.get(C267480ATn.LIZIZ, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IAnchorApplyData
    public long getWaitSec() {
        FlexDataNode dataNode = getDataNode();
        IAnchorApplyData.Companion.getClass();
        return ((Long) dataNode.get(C267480ATn.LIZLLL, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IAnchorApplyData
    public void setLinkmicId(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        FlexDataNode dataNode = getDataNode();
        IAnchorApplyData.Companion.getClass();
        dataNode.set(C267480ATn.LJFF, value);
    }

    @Override // com.bytedance.android.livesdk.link.model.IAnchorApplyData
    public void setSignExtra(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        FlexDataNode dataNode = getDataNode();
        IAnchorApplyData.Companion.getClass();
        dataNode.set(C267480ATn.LIZJ, value);
    }

    @Override // com.bytedance.android.livesdk.link.model.IAnchorApplyData
    public void setVendor(int i) {
        FlexDataNode dataNode = getDataNode();
        IAnchorApplyData.Companion.getClass();
        dataNode.set(C267480ATn.LIZIZ, Integer.valueOf(i));
    }

    @Override // com.bytedance.android.livesdk.link.model.IAnchorApplyData
    public void setWaitSec(long j) {
        FlexDataNode dataNode = getDataNode();
        IAnchorApplyData.Companion.getClass();
        dataNode.set(C267480ATn.LIZLLL, Long.valueOf(j));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IAnchorApplyDataExtensionImpl(IAnchorApplyDataBridge flexInstance) {
        super(flexInstance);
        Intrinsics.checkNotNullParameter(flexInstance, "flexInstance");
        IAnchorApplyData.Companion.getClass();
        this.versionInfoDelegate = new CachedModelProperty<>(this.rootInternal.getDataNode(), C267480ATn.LJ, null);
        this.multiRtcInfoDelegate = new NullableCachedModelProperty<>(this.rootInternal.getDataNode(), C267480ATn.LJI, null);
        this.multiLiveCoreInfoDelegate = new NullableCachedModelProperty<>(this.rootInternal.getDataNode(), C267480ATn.LJII, null);
        this.multiChannelInfoDelegate = new NullableCachedModelProperty<>(this.rootInternal.getDataNode(), C267480ATn.LJIIIIZZ, null);
        this.preRtcInfoDelegate = new NullableCachedModelProperty<>(this.rootInternal.getDataNode(), C267480ATn.LJIIIZ, null);
    }
}
