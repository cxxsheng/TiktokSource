package com.bytedance.android.livesdk.chatroom.model.interact;

import com.bytedance.android.livesdk.link.model.bridge.IMultiLiveCoreInfoBridge;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;

@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class MultiLiveCoreInfo extends FlexModelBase<IMultiLiveCoreInfoBridge> implements IMultiLiveCoreInfoBridge {

    @SerializedName("ktv_live_core_info")
    public KTVLiveCoreInfo ktvLiveCoreInfo;

    @SerializedName("multi_anchor_linkmic_live_core_info")
    public MultiAnchorLinkmicLiveCoreInfo multiAnchorLiveCoreInfo;

    @SerializedName(Scene.SCENE_SERVICE)
    public int scene;

    @SerializedName("singing_challenge_live_core_info")
    public SingingChallengeLiveCoreInfo singingChallengeLiveCoreInfo;

    @SerializedName("video_duo_battle_live_core_info")
    public VideoDuoBattleLiveCoreInfo videoDuoBattleLiveCoreInfo;

    @SerializedName("video_equal_room_live_core_info")
    public VideoEqualRoomLiveCoreInfo videoEqualRoomLiveCoreInfo;

    @SerializedName("video_position_live_core_info")
    public VideoPositionLiveCoreInfo videoPositionLiveCoreInfo;

    @Override // com.bytedance.android.livesdk.link.model.bridge.IMultiLiveCoreInfoBridge
    public KTVLiveCoreInfo getKtvLiveCoreInfo() {
        return this.ktvLiveCoreInfo;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IMultiLiveCoreInfoBridge
    public MultiAnchorLinkmicLiveCoreInfo getMultiAnchorLiveCoreInfo() {
        return this.multiAnchorLiveCoreInfo;
    }

    public int getScene() {
        return this.scene;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IMultiLiveCoreInfoBridge
    public SingingChallengeLiveCoreInfo getSingingChallengeLiveCoreInfo() {
        return this.singingChallengeLiveCoreInfo;
    }

    public VideoDuoBattleLiveCoreInfo getVideoDuoBattleLiveCoreInfo() {
        return this.videoDuoBattleLiveCoreInfo;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IMultiLiveCoreInfoBridge
    public VideoEqualRoomLiveCoreInfo getVideoEqualRoomLiveCoreInfo() {
        return this.videoEqualRoomLiveCoreInfo;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IMultiLiveCoreInfoBridge
    public VideoPositionLiveCoreInfo getVideoPositionLiveCoreInfo() {
        return this.videoPositionLiveCoreInfo;
    }

    public MultiLiveCoreInfo() {
        super(IMultiLiveCoreInfoBridge.class);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MultiLiveCoreInfo{scene=");
        sb.append(this.scene);
        sb.append(", videoEqualRoomLiveCoreInfo=");
        sb.append(this.videoEqualRoomLiveCoreInfo);
        sb.append(", ktvLiveCoreInfo=");
        sb.append(this.ktvLiveCoreInfo);
        sb.append(", singingChallengeLiveCoreInfo=");
        sb.append(this.singingChallengeLiveCoreInfo);
        sb.append(", multiAnchorLiveCoreInfo=");
        sb.append(this.multiAnchorLiveCoreInfo);
        sb.append(", videoPositionLiveCoreInfo=");
        sb.append(this.videoPositionLiveCoreInfo);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public void setScene(int i) {
        this.scene = i;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IMultiLiveCoreInfoBridge
    public void setKtvLiveCoreInfo(IKTVLiveCoreInfo iKTVLiveCoreInfo) {
        this.ktvLiveCoreInfo = (KTVLiveCoreInfo) iKTVLiveCoreInfo;
    }
}
