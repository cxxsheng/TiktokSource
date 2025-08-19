package com.bytedance.android.livesdk.config;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class LiveGiftConsumerRemindConfig {

    @SerializedName("delay_time")
    public final int delay;

    @SerializedName("enabled")
    public final boolean enabled;

    @SerializedName("lynx_schema")
    public final String lynxSchema;

    private Object[] getObjects() {
        return new Object[]{Boolean.valueOf(this.enabled), Integer.valueOf(this.delay), this.lynxSchema};
    }

    public final LiveGiftConsumerRemindConfig copy(boolean z, int i, String lynxSchema) {
        Intrinsics.checkNotNullParameter(lynxSchema, "lynxSchema");
        return new LiveGiftConsumerRemindConfig(z, i, lynxSchema);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof LiveGiftConsumerRemindConfig) {
            return CheckNpe.checkEqual(((LiveGiftConsumerRemindConfig) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("LiveGiftConsumerRemindConfig:%s,%s,%s", getObjects());
    }

    public final int getDelay() {
        return this.delay;
    }

    public final boolean getEnabled() {
        return this.enabled;
    }

    public final String getLynxSchema() {
        return this.lynxSchema;
    }

    public LiveGiftConsumerRemindConfig() {
        this(true, 5, "sslocal://webcast_lynxview?url=https%3A%2F%2Flf-webcast-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2F10181%2Fgecko%2Fresource%2Frevenue_consume_calm_douyin%2Fpages%2Fcalm_setting%2Ftemplate.js&gravity=bottom&type=popup&rate_height=457");
    }

    public LiveGiftConsumerRemindConfig(boolean z, int i, String lynxSchema) {
        Intrinsics.checkNotNullParameter(lynxSchema, "lynxSchema");
        this.enabled = z;
        this.delay = i;
        this.lynxSchema = lynxSchema;
    }
}
