package com.bytedance.android.livesdk.config;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes8.dex */
public final class LiveKtvGoldRoomBgConfig {

    @SerializedName("theme_id")
    public long LIZ = 7106344463110296612L;

    @SerializedName("live_ktv_gold_room_bg")
    public String LIZIZ;

    public final String getBgImage() {
        return this.LIZIZ;
    }

    public final long getId() {
        return this.LIZ;
    }

    public LiveKtvGoldRoomBgConfig() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        sb.append("lf1-webcastcdn-tos.douyinstatic.com");
        sb.append("/obj/live-android/ttlive_ktv_gold_room_bg3x.png");
        this.LIZIZ = StringBuilderCache.release(sb);
    }
}
