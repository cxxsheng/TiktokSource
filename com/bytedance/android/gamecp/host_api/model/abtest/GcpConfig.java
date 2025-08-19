package com.bytedance.android.gamecp.host_api.model.abtest;

import com.google.gson.annotations.SerializedName;
import java.util.Map;

/* loaded from: classes35.dex */
public final class GcpConfig {

    @SerializedName("pkg2config")
    public final Map<String, PerformanceConfig> LIZ;

    public static final class PerformanceConfig {

        @SerializedName("expect_kbps")
        public final int LIZ;

        @SerializedName("expect_fps")
        public final int LIZIZ;

        @SerializedName("expect_resolution")
        public final String LIZJ = "720P";

        @SerializedName("expect_pod_type")
        public final String LIZLLL = "";

        public final String LIZ() {
            return this.LIZLLL;
        }

        public final int getExpectFps() {
            return this.LIZIZ;
        }

        public final int getExpectKbps() {
            return this.LIZ;
        }

        public final String getExpectResolution() {
            return this.LIZJ;
        }
    }

    public final Map<String, PerformanceConfig> getPkg2config() {
        return this.LIZ;
    }
}
