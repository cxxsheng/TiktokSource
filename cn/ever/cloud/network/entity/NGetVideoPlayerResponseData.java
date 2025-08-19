package cn.ever.cloud.network.entity;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class NGetVideoPlayerResponseData {

    @SerializedName("failed_assets")
    public final List<NVideoStatus> failedAssets;

    @SerializedName("video_players")
    public final List<NPlayers> videoPlayers;

    public final List<NVideoStatus> getFailedAssets() {
        return this.failedAssets;
    }

    public final List<NPlayers> getVideoPlayers() {
        return this.videoPlayers;
    }

    public NGetVideoPlayerResponseData(List<NPlayers> videoPlayers, List<NVideoStatus> failedAssets) {
        Intrinsics.checkNotNullParameter(videoPlayers, "videoPlayers");
        Intrinsics.checkNotNullParameter(failedAssets, "failedAssets");
        this.videoPlayers = videoPlayers;
        this.failedAssets = failedAssets;
    }
}
