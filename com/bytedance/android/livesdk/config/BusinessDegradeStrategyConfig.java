package com.bytedance.android.livesdk.config;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class BusinessDegradeStrategyConfig {

    @SerializedName("enable")
    public int LIZ = 1;

    @SerializedName("list")
    public List<DegradeStrategyConfig> LIZIZ;

    public static final class DegradeStrategyConfig {

        @SerializedName("key")
        public String LIZ;

        @SerializedName("level")
        public int LIZIZ;

        @SerializedName("trigger_time")
        public int LIZJ;

        @SerializedName("scenes")
        public List<Integer> LIZLLL;

        public final String LIZ() {
            return this.LIZ;
        }

        public final int LIZIZ() {
            return this.LIZIZ;
        }

        public final int LIZJ() {
            return this.LIZJ;
        }

        public final List<Integer> getScenes() {
            return this.LIZLLL;
        }

        public DegradeStrategyConfig() {
            this.LIZ = "";
        }

        public final void setLevel(int i) {
            this.LIZIZ = i;
        }

        public final void setTrigger_time(int i) {
            this.LIZJ = i;
        }

        public final void setKey(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.LIZ = str;
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public DegradeStrategyConfig(String key, int i, int i2) {
            this();
            Intrinsics.checkNotNullParameter(key, "key");
            this.LIZ = key;
            this.LIZIZ = i;
            this.LIZJ = i2;
        }
    }

    public final int LIZ() {
        return this.LIZ;
    }

    public final List<DegradeStrategyConfig> LIZIZ() {
        return this.LIZIZ;
    }
}
