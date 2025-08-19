package com.bytedance.android.livesdk.chatroom.model.interact;

import X.C07WH;
import X.C21248617yr;
import com.bytedance.android.livesdk.chatroom.model.interact.IMultiRtcInfo;
import com.bytedance.android.livesdk.link.model.ISingingChallengeRtcInfo;
import com.bytedance.android.livesdk.link.model.bridge.IMultiAnchorLinkMicRtcInfoBridge;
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
public class IMultiRtcInfoExtensionImpl extends ModelExtensionBase<IMultiRtcInfoBridge, IMultiRtcInfo> implements IMultiRtcInfo, C07WH {
    public final ICrossRoomLinkmicRtcInfo crossRoomLinkmicRtcInfo;
    public NullableCachedModelProperty<ICrossRoomLinkmicRtcInfo> crossRoomLinkmicRtcInfoDelegate;
    public final GameBarrageRtcInfo gameBarrageRtcInfo;
    public NullableCachedModelProperty<GameBarrageRtcInfo> gameBarrageRtcInfoDelegate;
    public final int scene;
    public final ISingingChallengeRtcInfo singingChallengeRtcInfo;
    public NullableCachedModelProperty<ISingingChallengeRtcInfo> singingChallengeRtcInfoDelegate;
    public final IVideoDuoBattleRtcInfo videoDuoBattleRtcInfo;
    public NullableCachedModelProperty<IVideoDuoBattleRtcInfo> videoDuoBattleRtcInfoDelegate;
    public final IVideoEqualRoomRtcInfo videoEqualRoomRtcInfo;
    public NullableCachedModelProperty<IVideoEqualRoomRtcInfo> videoEqualRoomRtcInfoDelegate;
    public final IVideoPositionRtcInfo videoPositionRtcInfo;
    public NullableCachedModelProperty<IVideoPositionRtcInfo> videoPositionRtcInfoDelegate;

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IMultiRtcInfo, com.bytedance.android.livesdk.link.model.bridge.IMultiRtcInfoBridge
    public ICrossRoomLinkmicRtcInfo getCrossRoomLinkmicRtcInfo() {
        return this.crossRoomLinkmicRtcInfoDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IMultiRtcInfo, com.bytedance.android.livesdk.link.model.bridge.IMultiRtcInfoBridge
    public GameBarrageRtcInfo getGameBarrageRtcInfo() {
        return this.gameBarrageRtcInfoDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IMultiRtcInfo, com.bytedance.android.livesdk.link.model.bridge.IMultiRtcInfoBridge
    public final IMultiAnchorLinkMicRtcInfoBridge getMultiAnchorLinkMicRtcInfo() {
        return getFlexInstance().getMultiAnchorLinkMicRtcInfo();
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IMultiRtcInfo, com.bytedance.android.livesdk.link.model.bridge.IMultiRtcInfoBridge
    public ISingingChallengeRtcInfo getSingingChallengeRtcInfo() {
        return this.singingChallengeRtcInfoDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IMultiRtcInfo
    public IVideoDuoBattleRtcInfo getVideoDuoBattleRtcInfo() {
        return this.videoDuoBattleRtcInfoDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IMultiRtcInfo, com.bytedance.android.livesdk.link.model.bridge.IMultiRtcInfoBridge
    public IVideoEqualRoomRtcInfo getVideoEqualRoomRtcInfo() {
        return this.videoEqualRoomRtcInfoDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IMultiRtcInfo, com.bytedance.android.livesdk.link.model.bridge.IMultiRtcInfoBridge
    public IVideoPositionRtcInfo getVideoPositionRtcInfo() {
        return this.videoPositionRtcInfoDelegate.getValue();
    }

    public IMultiRtcInfoExtensionImpl() {
        this((IMultiRtcInfoBridge) ((FlexModel) C21248617yr.LIZLLL(IMultiRtcInfoBridge.class)));
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IMultiRtcInfo
    public int getScene() {
        FlexDataNode dataNode = getDataNode();
        IMultiRtcInfo.Companion.getClass();
        return ((Integer) dataNode.get(IMultiRtcInfo.Companion.LIZIZ, 0)).intValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMultiRtcInfoExtensionImpl(IMultiRtcInfoBridge flexInstance) {
        super(flexInstance);
        Intrinsics.checkNotNullParameter(flexInstance, "flexInstance");
        IMultiRtcInfo.Companion.getClass();
        this.videoEqualRoomRtcInfoDelegate = new NullableCachedModelProperty<>(this.rootInternal.getDataNode(), IMultiRtcInfo.Companion.LIZJ, null);
        this.singingChallengeRtcInfoDelegate = new NullableCachedModelProperty<>(this.rootInternal.getDataNode(), IMultiRtcInfo.Companion.LIZLLL, null);
        this.crossRoomLinkmicRtcInfoDelegate = new NullableCachedModelProperty<>(this.rootInternal.getDataNode(), IMultiRtcInfo.Companion.LJ, null);
        this.videoDuoBattleRtcInfoDelegate = new NullableCachedModelProperty<>(this.rootInternal.getDataNode(), IMultiRtcInfo.Companion.LJFF, null);
        this.videoPositionRtcInfoDelegate = new NullableCachedModelProperty<>(this.rootInternal.getDataNode(), IMultiRtcInfo.Companion.LJI, null);
        this.gameBarrageRtcInfoDelegate = new NullableCachedModelProperty<>(this.rootInternal.getDataNode(), IMultiRtcInfo.Companion.LJII, null);
    }
}
