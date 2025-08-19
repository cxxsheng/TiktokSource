package com.bytedance.android.livesdk.config;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class GameLiveEnterOptimizeConfig {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("backend_configs")
    public final List<EnableEnterConfig> LIZIZ;

    @SerializedName("feed_configs")
    public final List<EnableEnterConfig> LIZJ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof GameLiveEnterOptimizeConfig) {
            return CheckNpe.checkEqual(((GameLiveEnterOptimizeConfig) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("GameLiveEnterOptimizeConfig:%s,%s,%s", LIZ());
    }

    public final List<EnableEnterConfig> getBackendConfigs() {
        return this.LIZIZ;
    }

    public final boolean getEnable() {
        return this.LIZ;
    }

    public final List<EnableEnterConfig> getFeedConfigs() {
        return this.LIZJ;
    }

    public GameLiveEnterOptimizeConfig() {
        this(false, CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList());
    }

    public GameLiveEnterOptimizeConfig(boolean z, List<EnableEnterConfig> backendConfigs, List<EnableEnterConfig> feedConfigs) {
        Intrinsics.checkNotNullParameter(backendConfigs, "backendConfigs");
        Intrinsics.checkNotNullParameter(feedConfigs, "feedConfigs");
        this.LIZ = z;
        this.LIZIZ = backendConfigs;
        this.LIZJ = feedConfigs;
    }
}
