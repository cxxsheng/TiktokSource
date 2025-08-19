package com.bytedance.android.livesdk.config;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* loaded from: classes8.dex */
public final class LiveLinkmicDynamicIslandLayoutConfig {

    @SerializedName("track")
    public List<Float> LIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new Float[]{Float.valueOf(0.0f), Float.valueOf(0.35f), Float.valueOf(0.39f), Float.valueOf(0.42f)});

    @SerializedName("avatar_size")
    public int LIZIZ = 50;

    @SerializedName("scale")
    public double LIZJ = 0.88d;

    public final int getAvatarSize() {
        return this.LIZIZ;
    }

    public final double getScale() {
        return this.LIZJ;
    }

    public final List<Float> getTrack() {
        return this.LIZ;
    }
}
