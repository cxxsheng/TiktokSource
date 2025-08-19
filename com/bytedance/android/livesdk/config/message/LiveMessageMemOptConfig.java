package com.bytedance.android.livesdk.config.message;

import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.config.message.LiveMessageMemOptConfig;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class LiveMessageMemOptConfig {
    public static final Companion Companion = new Companion();

    @SerializedName("lazy_text_opt")
    public final boolean LIZ;

    @SerializedName("decode_opt")
    public boolean LIZIZ;

    public final boolean getDecodeOpt() {
        return this.LIZIZ;
    }

    public final boolean getLazyTextOpt() {
        return this.LIZ;
    }

    public static final class Companion {
        @JvmStatic
        public final LiveMessageMemOptConfig get() {
            LiveMessageMemOptConfig value = new SSettingKey<LiveMessageMemOptConfig>() { // from class: X.0sAa
                {
                    new LiveMessageMemOptConfig();
                    new LiveMessageMemOptConfig();
                }
            }.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            return value;
        }
    }
}
