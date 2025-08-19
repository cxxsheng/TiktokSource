package com.bytedance.android.livesdk.chatroom.model.interact;

import com.bytedance.android.livesdk.link.model.bridge.IMultiAnchorLinkMicRtcInfoBridge;
import com.bytedance.android.livesdk.link.model.bridge.IMultiRtcInfoBridge;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;

@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class MultiRtcInfo extends FlexModelBase<IMultiRtcInfoBridge> implements IMultiRtcInfoBridge {

    @SerializedName("cross_room_linkmic_rtc_info")
    public CrossRoomLinkmicRtcInfo crossRoomLinkmicRtcInfo;

    @SerializedName("game_barrage_rtc_info")
    public GameBarrageRtcInfo gameBarrageRtcInfo;

    @SerializedName("multi_anchor_linkmic_rtc_info")
    public MultiAnchorLinkmicRtcInfo mMultiAnchorLinkmicRtcInfo;

    @SerializedName(Scene.SCENE_SERVICE)
    public int scene;

    @SerializedName("singing_challenge_rtc_info")
    public SingingChallengeRtcInfo singingChallengeRtcInfo;

    @SerializedName("video_duo_battle_rtc_info")
    public VideoDuoBattleRtcInfo videoDuoBattleRtcInfo;

    @SerializedName("video_equal_room_rtc_info")
    public VideoEqualRoomRtcInfo videoEqualRoomRtcInfo;

    @SerializedName("video_position_rtc_info")
    public VideoPositionRtcInfo videoPositionRtcInfo;

    @Override // com.bytedance.android.livesdk.link.model.bridge.IMultiRtcInfoBridge
    public CrossRoomLinkmicRtcInfo getCrossRoomLinkmicRtcInfo() {
        return this.crossRoomLinkmicRtcInfo;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IMultiRtcInfoBridge
    public GameBarrageRtcInfo getGameBarrageRtcInfo() {
        return this.gameBarrageRtcInfo;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IMultiRtcInfoBridge
    public IMultiAnchorLinkMicRtcInfoBridge getMultiAnchorLinkMicRtcInfo() {
        return this.mMultiAnchorLinkmicRtcInfo;
    }

    public MultiAnchorLinkmicRtcInfo getMultiAnchorLinkmicRtcInfo() {
        return this.mMultiAnchorLinkmicRtcInfo;
    }

    public int getScene() {
        return this.scene;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IMultiRtcInfoBridge
    public SingingChallengeRtcInfo getSingingChallengeRtcInfo() {
        return this.singingChallengeRtcInfo;
    }

    public VideoDuoBattleRtcInfo getVideoDuoBattleRtcInfo() {
        return this.videoDuoBattleRtcInfo;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IMultiRtcInfoBridge
    public VideoEqualRoomRtcInfo getVideoEqualRoomRtcInfo() {
        return this.videoEqualRoomRtcInfo;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IMultiRtcInfoBridge
    public VideoPositionRtcInfo getVideoPositionRtcInfo() {
        return this.videoPositionRtcInfo;
    }

    public MultiRtcInfo() {
        super(IMultiRtcInfoBridge.class);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MultiRtcInfo{, videoEqualRoomRtcInfo=");
        sb.append(this.videoEqualRoomRtcInfo);
        sb.append(", crossRoomLinkmicRtcInfo=");
        sb.append(this.crossRoomLinkmicRtcInfo);
        sb.append(", videoDuoBattleRtcInfo=");
        sb.append(this.videoDuoBattleRtcInfo);
        sb.append(", videoPositionRtcInfo=");
        sb.append(this.videoPositionRtcInfo);
        sb.append(", gameBarrageRtcInfo=");
        sb.append(this.gameBarrageRtcInfo);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public void setScene(int i) {
        this.scene = i;
    }
}
