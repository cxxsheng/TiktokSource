package com.bytedance.android.ec.window.base.repository.vo;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes53.dex */
public final class WindowExtraInfo implements Serializable {

    @SerializedName("enable_prefetch")
    public final String enablePrefetch;

    public final String getEnablePrefetch() {
        return this.enablePrefetch;
    }
}
