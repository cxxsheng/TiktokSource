package com.bytedance.android.livesdk.chatroom.model.interact;

import X.C07WH;
import X.C21248617yr;
import com.bytedance.android.livesdk.chatroom.model.interact.IMultiLiveCoreInfo;
import com.bytedance.android.livesdk.link.model.bridge.IMultiAnchorLinkmicLiveCoreInfoBridge;
import com.bytedance.android.livesdk.link.model.bridge.IMultiLiveCoreInfoBridge;
import com.bytedance.android.livesdk.link.model.bridge.ISingingChallengeLiveCoreInfoBridge;
import com.bytedance.android.livesdk.link.model.bridge.IVideoEqualRoomLiveCoreInfoBridge;
import com.bytedance.android.livesdk.link.model.bridge.IVideoPositionLiveCoreInfoBridge;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.ModelExtensionBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class IMultiLiveCoreInfoExtensionImpl extends ModelExtensionBase<IMultiLiveCoreInfoBridge, IMultiLiveCoreInfo> implements IMultiLiveCoreInfo, C07WH {
    public IKTVLiveCoreInfo ktvLiveCoreInfo;
    public NullableCachedModelProperty<IKTVLiveCoreInfo> ktvLiveCoreInfoDelegate;
    public final int scene;
    public final IVideoDuoBattleLiveCoreInfo videoDuoBattleLiveCoreInfo;
    public NullableCachedModelProperty<IVideoDuoBattleLiveCoreInfo> videoDuoBattleLiveCoreInfoDelegate;

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IMultiLiveCoreInfo, com.bytedance.android.livesdk.link.model.bridge.IMultiLiveCoreInfoBridge
    public IKTVLiveCoreInfo getKtvLiveCoreInfo() {
        return this.ktvLiveCoreInfoDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IMultiLiveCoreInfo, com.bytedance.android.livesdk.link.model.bridge.IMultiLiveCoreInfoBridge
    public final IMultiAnchorLinkmicLiveCoreInfoBridge getMultiAnchorLiveCoreInfo() {
        return getFlexInstance().getMultiAnchorLiveCoreInfo();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IMultiLiveCoreInfoBridge
    public final ISingingChallengeLiveCoreInfoBridge getSingingChallengeLiveCoreInfo() {
        return getFlexInstance().getSingingChallengeLiveCoreInfo();
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IMultiLiveCoreInfo
    public IVideoDuoBattleLiveCoreInfo getVideoDuoBattleLiveCoreInfo() {
        return this.videoDuoBattleLiveCoreInfoDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IMultiLiveCoreInfoBridge
    public final IVideoEqualRoomLiveCoreInfoBridge getVideoEqualRoomLiveCoreInfo() {
        return getFlexInstance().getVideoEqualRoomLiveCoreInfo();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IMultiLiveCoreInfoBridge
    public final IVideoPositionLiveCoreInfoBridge getVideoPositionLiveCoreInfo() {
        return getFlexInstance().getVideoPositionLiveCoreInfo();
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IMultiLiveCoreInfo, com.bytedance.android.livesdk.link.model.bridge.IMultiLiveCoreInfoBridge
    public void setKtvLiveCoreInfo(IKTVLiveCoreInfo iKTVLiveCoreInfo) {
        this.ktvLiveCoreInfoDelegate.setValue(iKTVLiveCoreInfo);
    }

    public IMultiLiveCoreInfoExtensionImpl() {
        this((IMultiLiveCoreInfoBridge) ((FlexModel) C21248617yr.LIZLLL(IMultiLiveCoreInfoBridge.class)));
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IMultiLiveCoreInfo
    public int getScene() {
        FlexDataNode dataNode = getDataNode();
        IMultiLiveCoreInfo.Companion.getClass();
        return ((Integer) dataNode.get(IMultiLiveCoreInfo.Companion.LIZIZ, 0)).intValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMultiLiveCoreInfoExtensionImpl(IMultiLiveCoreInfoBridge flexInstance) {
        super(flexInstance);
        Intrinsics.checkNotNullParameter(flexInstance, "flexInstance");
        IMultiLiveCoreInfo.Companion.getClass();
        this.ktvLiveCoreInfoDelegate = new NullableCachedModelProperty<>(this.rootInternal.getDataNode(), IMultiLiveCoreInfo.Companion.LIZJ, null);
        this.videoDuoBattleLiveCoreInfoDelegate = new NullableCachedModelProperty<>(this.rootInternal.getDataNode(), IMultiLiveCoreInfo.Companion.LIZLLL, null);
    }
}
