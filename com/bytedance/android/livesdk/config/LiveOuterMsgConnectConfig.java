package com.bytedance.android.livesdk.config;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes25.dex */
public final class LiveOuterMsgConnectConfig {

    @SerializedName("enable_search")
    public final boolean LIZ;

    @SerializedName("enable_personal_page")
    public final boolean LIZIZ;

    @SerializedName("enable_private_letter")
    public final boolean LIZJ;

    public final boolean getEnablePersonalPage() {
        return this.LIZIZ;
    }

    public final boolean getEnablePrivateLetter() {
        return this.LIZJ;
    }

    public final boolean getEnableSearch() {
        return this.LIZ;
    }
}
