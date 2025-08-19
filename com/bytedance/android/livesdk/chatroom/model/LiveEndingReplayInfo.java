package com.bytedance.android.livesdk.chatroom.model;

import X.C947340aeP;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class LiveEndingReplayInfo {
    public static final C947340aeP Companion = new Object() { // from class: X.0aeP
    };

    @SerializedName("episode_id")
    public final String episodeId;

    @SerializedName("item_id")
    public final String itemId;

    @SerializedName("replay_gid")
    public final String replayGid;

    @SerializedName("replay_hint")
    public final String replayHit;

    @SerializedName("replay_schema")
    public final String replaySchema;

    @SerializedName("replay_status")
    public final int replayStatus;

    public final String getEpisodeId() {
        return this.episodeId;
    }

    public final String getItemId() {
        return this.itemId;
    }

    public final String getReplayGid() {
        return this.replayGid;
    }

    public final String getReplayHit() {
        return this.replayHit;
    }

    public final String getReplaySchema() {
        return this.replaySchema;
    }

    public final int getReplayStatus() {
        return this.replayStatus;
    }

    public LiveEndingReplayInfo(int i, String itemId, String str, String episodeId, String str2, String str3) {
        Intrinsics.checkNotNullParameter(itemId, "itemId");
        Intrinsics.checkNotNullParameter(episodeId, "episodeId");
        this.replayStatus = i;
        this.itemId = itemId;
        this.replayHit = str;
        this.episodeId = episodeId;
        this.replayGid = str2;
        this.replaySchema = str3;
    }
}
