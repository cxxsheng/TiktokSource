package com.bytedance.android.live.core.setting;

import X.C669200Q6p;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes8.dex */
public final class LIVE_AUDIO_LINK_GUIDE_CONFIG extends SSettingKey<C669200Q6p> {
    public static final LIVE_AUDIO_LINK_GUIDE_CONFIG INSTANCE = new LIVE_AUDIO_LINK_GUIDE_CONFIG();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_AUDIO_LINK_GUIDE_CONFIG() {
        final int i = 10;
        final int i2 = 60;
        super("live_audio_link_guide_config", "语音聊天室上麦引导配置", new Object(i, i2, i2) { // from class: X.0Q6p

            @SerializedName("repeat_count")
            public int LIZ;

            @SerializedName("anchor_rate_limit")
            public int LIZIZ;

            @SerializedName("audience_rate_limit")
            public int LIZJ;

            {
                this.LIZ = i;
                this.LIZIZ = i2;
                this.LIZJ = i2;
            }
        }, new Object(i, i2, i2) { // from class: X.0Q6p

            @SerializedName("repeat_count")
            public int LIZ;

            @SerializedName("anchor_rate_limit")
            public int LIZIZ;

            @SerializedName("audience_rate_limit")
            public int LIZJ;

            {
                this.LIZ = i;
                this.LIZIZ = i2;
                this.LIZJ = i2;
            }
        });
    }
}
