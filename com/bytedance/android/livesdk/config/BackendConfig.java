package com.bytedance.android.livesdk.config;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes16.dex */
public final class BackendConfig {

    @SerializedName("enable")
    public boolean LIZ;

    @SerializedName("invalid")
    public List<String> LIZIZ = new ArrayList();

    public final boolean getEnable() {
        return this.LIZ;
    }

    public final List<String> getInvalidList() {
        return this.LIZIZ;
    }
}
