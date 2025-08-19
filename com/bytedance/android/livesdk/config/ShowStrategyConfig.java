package com.bytedance.android.livesdk.config;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: classes34.dex */
public final class ShowStrategyConfig {
    public static final Companion Companion = new Companion();
    public static final String LIZJ = "together";

    @SerializedName("show_strategy")
    public String LIZ;

    @SerializedName("relative_group")
    public List<? extends List<String>> LIZIZ;

    public static final class Companion {
        public final String getSHOW_STRATEGY_TOGETHER() {
            return ShowStrategyConfig.LIZJ;
        }
    }

    public final List<List<String>> getRelativeGroup() {
        return this.LIZIZ;
    }

    public final String getShowStrategy() {
        return this.LIZ;
    }
}
