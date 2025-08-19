package com.bytedance.android.livesdk.config;

import X.C1532405sV;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class LiveDescriptorLoadConfig {
    public static final Companion Companion = new Companion();
    public static final String LJII = "inOrder";
    public static final String LJIIIIZZ = "together";
    public static final String LJIIIZ = "trigger";

    @SerializedName("enable")
    public boolean LIZ;

    @SerializedName("enable_check_priority")
    public boolean LIZIZ;

    @SerializedName("enable_reload_priority")
    public boolean LIZJ;

    @SerializedName("enable_load_optimization")
    public final boolean LIZLLL;

    @SerializedName("digg_animation_delay")
    public final boolean LJ;

    @SerializedName("disable_p0_post")
    public final boolean LJFF;

    @SerializedName("config")
    public Map<String, C1532405sV> LJI;

    public static final class Companion {
        public final String getLOAD_STRATEGY_IN_ORDER() {
            return LiveDescriptorLoadConfig.LJII;
        }

        public final String getLOAD_STRATEGY_TOGETHER() {
            return LiveDescriptorLoadConfig.LJIIIIZZ;
        }

        public final String getLOAD_STRATEGY_TRIGGER() {
            return LiveDescriptorLoadConfig.LJIIIZ;
        }
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final boolean getEnableReloadPriority() {
        return this.LIZJ;
    }

    public final Map<String, Double> getPriorityConfig(String roomType) {
        C1532405sV c1532405sV;
        C1532405sV c1532405sV2;
        Map<String, Double> mapLIZ;
        Intrinsics.checkNotNullParameter(roomType, "roomType");
        Map<String, C1532405sV> map = this.LJI;
        if (map == null || (c1532405sV2 = map.get(roomType)) == null || (mapLIZ = c1532405sV2.LIZ()) == null) {
            Map<String, C1532405sV> map2 = this.LJI;
            if (map2 != null && (c1532405sV = map2.get("default")) != null) {
                return c1532405sV.LIZ();
            }
            return null;
        }
        return mapLIZ;
    }

    public final LoadStrategyConfig getStrategyConfig(String roomType) {
        C1532405sV c1532405sV;
        C1532405sV c1532405sV2;
        LoadStrategyConfig loadStrategyConfigLIZIZ;
        Intrinsics.checkNotNullParameter(roomType, "roomType");
        Map<String, C1532405sV> map = this.LJI;
        if (map == null || (c1532405sV2 = map.get(roomType)) == null || (loadStrategyConfigLIZIZ = c1532405sV2.LIZIZ()) == null) {
            Map<String, C1532405sV> map2 = this.LJI;
            if (map2 != null && (c1532405sV = map2.get("default")) != null) {
                return c1532405sV.LIZIZ();
            }
            return null;
        }
        return loadStrategyConfigLIZIZ;
    }
}
