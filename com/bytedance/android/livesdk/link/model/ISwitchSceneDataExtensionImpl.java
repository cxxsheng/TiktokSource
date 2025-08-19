package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C21248617yr;
import X.C267490ATo;
import com.bytedance.android.livesdk.link.model.bridge.IMultiAnchorExtraBridge;
import com.bytedance.android.livesdk.link.model.bridge.IMultiRtcInfoBridge;
import com.bytedance.android.livesdk.link.model.bridge.IPreRtcInfo;
import com.bytedance.android.livesdk.link.model.bridge.ISwitchSceneDataBridge;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.ModelExtensionBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class ISwitchSceneDataExtensionImpl extends ModelExtensionBase<ISwitchSceneDataBridge, ISwitchSceneData> implements ISwitchSceneData, C07WH {
    public final String battleAttachedInfoStr;
    public final int defaultUILayout;
    public final String eventTrackingInfo;
    public final IAnchorLayoutInfo layoutInfo;
    public NullableCachedModelProperty<IAnchorLayoutInfo> layoutInfoDelegate;
    public final List<IAnchorLinkUser> linkedUsers;
    public final String liveCoreExtInfo;
    public final IMultiChannelInfo multiChannelInfo;
    public NullableCachedModelProperty<IMultiChannelInfo> multiChannelInfoDelegate;
    public final IMultiLiveCoreInfo multiLiveCoreInfo;
    public NullableCachedModelProperty<IMultiLiveCoreInfo> multiLiveCoreInfoDelegate;
    public final IMultiRtcInfoBridge multiRtcInfo;
    public NullableCachedModelProperty<IMultiRtcInfoBridge> multiRtcInfoDelegate;
    public final IPreRtcInfo preRtcInfo;
    public NullableCachedModelProperty<IPreRtcInfo> preRtcInfoDelegate;
    public final String rtcExtInfo;
    public final int toScene;
    public final long version;

    @Override // com.bytedance.android.livesdk.link.model.bridge.ISwitchSceneDataBridge
    public final int getInviterFromScene() {
        return getFlexInstance().getInviterFromScene();
    }

    @Override // com.bytedance.android.livesdk.link.model.ISwitchSceneData
    public IAnchorLayoutInfo getLayoutInfo() {
        return this.layoutInfoDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ISwitchSceneDataBridge
    public final IMultiAnchorExtraBridge getMultiAnchorExtra() {
        return getFlexInstance().getMultiAnchorExtra();
    }

    @Override // com.bytedance.android.livesdk.link.model.ISwitchSceneData
    public IMultiChannelInfo getMultiChannelInfo() {
        return this.multiChannelInfoDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.ISwitchSceneData
    public IMultiLiveCoreInfo getMultiLiveCoreInfo() {
        return this.multiLiveCoreInfoDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.ISwitchSceneData
    public IMultiRtcInfoBridge getMultiRtcInfo() {
        return this.multiRtcInfoDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.ISwitchSceneData
    public IPreRtcInfo getPreRtcInfo() {
        return this.preRtcInfoDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ISwitchSceneDataBridge
    public final long getToLinkerId() {
        return getFlexInstance().getToLinkerId();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ISwitchSceneDataBridge
    public final void setMultiAnchorExtra(IMultiAnchorExtraBridge iMultiAnchorExtraBridge) {
        getFlexInstance().setMultiAnchorExtra(iMultiAnchorExtraBridge);
    }

    public ISwitchSceneDataExtensionImpl() {
        this((ISwitchSceneDataBridge) ((FlexModel) C21248617yr.LIZLLL(ISwitchSceneDataBridge.class)));
    }

    @Override // com.bytedance.android.livesdk.link.model.ISwitchSceneData
    public String getBattleAttachedInfoStr() {
        FlexDataNode dataNode = getDataNode();
        ISwitchSceneData.Companion.getClass();
        return (String) dataNode.get(C267490ATo.LJIIL, null);
    }

    @Override // com.bytedance.android.livesdk.link.model.ISwitchSceneData
    public int getDefaultUILayout() {
        FlexDataNode dataNode = getDataNode();
        ISwitchSceneData.Companion.getClass();
        return ((Integer) dataNode.get(C267490ATo.LJFF, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.ISwitchSceneData
    public String getEventTrackingInfo() {
        FlexDataNode dataNode = getDataNode();
        ISwitchSceneData.Companion.getClass();
        return (String) dataNode.get(C267490ATo.LJIILIIL, null);
    }

    @Override // com.bytedance.android.livesdk.link.model.ISwitchSceneData
    public List<IAnchorLinkUser> getLinkedUsers() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        ISwitchSceneData.Companion.getClass();
        return (List) dataNode.get(C267490ATo.LJIIJ, arrayList);
    }

    @Override // com.bytedance.android.livesdk.link.model.ISwitchSceneData
    public String getLiveCoreExtInfo() {
        FlexDataNode dataNode = getDataNode();
        ISwitchSceneData.Companion.getClass();
        return (String) dataNode.get(C267490ATo.LJII, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.ISwitchSceneData
    public String getRtcExtInfo() {
        FlexDataNode dataNode = getDataNode();
        ISwitchSceneData.Companion.getClass();
        return (String) dataNode.get(C267490ATo.LJIIIIZZ, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.ISwitchSceneData
    public int getToScene() {
        FlexDataNode dataNode = getDataNode();
        ISwitchSceneData.Companion.getClass();
        return ((Integer) dataNode.get(C267490ATo.LJI, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.ISwitchSceneData
    public long getVersion() {
        FlexDataNode dataNode = getDataNode();
        ISwitchSceneData.Companion.getClass();
        return ((Long) dataNode.get(C267490ATo.LJIIJJI, 0L)).longValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ISwitchSceneDataExtensionImpl(ISwitchSceneDataBridge flexInstance) {
        super(flexInstance);
        Intrinsics.checkNotNullParameter(flexInstance, "flexInstance");
        ISwitchSceneData.Companion.getClass();
        this.multiChannelInfoDelegate = new NullableCachedModelProperty<>(this.rootInternal.getDataNode(), C267490ATo.LIZIZ, null);
        this.preRtcInfoDelegate = new NullableCachedModelProperty<>(this.rootInternal.getDataNode(), C267490ATo.LIZJ, null);
        this.multiLiveCoreInfoDelegate = new NullableCachedModelProperty<>(this.rootInternal.getDataNode(), C267490ATo.LIZLLL, null);
        this.multiRtcInfoDelegate = new NullableCachedModelProperty<>(this.rootInternal.getDataNode(), C267490ATo.LJ, null);
        this.layoutInfoDelegate = new NullableCachedModelProperty<>(this.rootInternal.getDataNode(), C267490ATo.LJIIIZ, null);
    }
}
