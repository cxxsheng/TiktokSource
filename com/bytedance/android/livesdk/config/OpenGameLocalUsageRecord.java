package com.bytedance.android.livesdk.config;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class OpenGameLocalUsageRecord {

    @SerializedName(Constants.APP_ID)
    public String LIZ;

    @SerializedName(Constants.EXTRA_KEY_APP_VERSION)
    public String LIZIZ;

    public final String getAppId() {
        return this.LIZ;
    }

    public final String getAppVersion() {
        return this.LIZIZ;
    }

    public final void LIZ(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LIZIZ = str;
    }

    public OpenGameLocalUsageRecord(String appId, String appVersion) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(appVersion, "appVersion");
        this.LIZ = appId;
        this.LIZIZ = appVersion;
    }
}
