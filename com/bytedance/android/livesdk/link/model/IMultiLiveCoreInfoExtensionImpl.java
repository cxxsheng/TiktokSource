package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C21248617yr;
import X.C261350A5y;
import com.bytedance.android.livesdk.chatroom.model.interact.IKTVLiveCoreInfo;
import com.bytedance.android.livesdk.link.model.bridge.IMultiAnchorLinkmicLiveCoreInfoBridge;
import com.bytedance.android.livesdk.link.model.bridge.IMultiLiveCoreInfoBridge;
import com.bytedance.android.livesdk.link.model.bridge.ISingingChallengeLiveCoreInfoBridge;
import com.bytedance.android.livesdk.link.model.bridge.IVideoEqualRoomLiveCoreInfoBridge;
import com.bytedance.android.livesdk.link.model.bridge.IVideoPositionLiveCoreInfoBridge;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.ModelExtensionBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class IMultiLiveCoreInfoExtensionImpl extends ModelExtensionBase<IMultiLiveCoreInfoBridge, IMultiLiveCoreInfo> implements IMultiLiveCoreInfo, C07WH {
    public final int scene;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMultiLiveCoreInfoExtensionImpl(IMultiLiveCoreInfoBridge flexInstance) {
        super(flexInstance);
        Intrinsics.checkNotNullParameter(flexInstance, "flexInstance");
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IMultiLiveCoreInfoBridge
    public final IKTVLiveCoreInfo getKtvLiveCoreInfo() {
        return getFlexInstance().getKtvLiveCoreInfo();
    }

    @Override // com.bytedance.android.livesdk.link.model.IMultiLiveCoreInfo, com.bytedance.android.livesdk.link.model.bridge.IMultiLiveCoreInfoBridge
    public final IMultiAnchorLinkmicLiveCoreInfoBridge getMultiAnchorLiveCoreInfo() {
        return getFlexInstance().getMultiAnchorLiveCoreInfo();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IMultiLiveCoreInfoBridge
    public final ISingingChallengeLiveCoreInfoBridge getSingingChallengeLiveCoreInfo() {
        return getFlexInstance().getSingingChallengeLiveCoreInfo();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IMultiLiveCoreInfoBridge
    public final IVideoEqualRoomLiveCoreInfoBridge getVideoEqualRoomLiveCoreInfo() {
        return getFlexInstance().getVideoEqualRoomLiveCoreInfo();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IMultiLiveCoreInfoBridge
    public final IVideoPositionLiveCoreInfoBridge getVideoPositionLiveCoreInfo() {
        return getFlexInstance().getVideoPositionLiveCoreInfo();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IMultiLiveCoreInfoBridge
    public final void setKtvLiveCoreInfo(IKTVLiveCoreInfo iKTVLiveCoreInfo) {
        getFlexInstance().setKtvLiveCoreInfo(iKTVLiveCoreInfo);
    }

    public IMultiLiveCoreInfoExtensionImpl() {
        this((IMultiLiveCoreInfoBridge) ((FlexModel) C21248617yr.LIZLLL(IMultiLiveCoreInfoBridge.class)));
    }

    @Override // com.bytedance.android.livesdk.link.model.IMultiLiveCoreInfo
    public int getScene() {
        FlexDataNode dataNode = getDataNode();
        IMultiLiveCoreInfo.Companion.getClass();
        return ((Integer) dataNode.get(C261350A5y.LIZIZ, 0)).intValue();
    }
}
