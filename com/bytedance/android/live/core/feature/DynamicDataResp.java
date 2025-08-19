package com.bytedance.android.live.core.feature;

import com.google.gson.annotations.SerializedName;
import java.util.Map;

/* loaded from: classes13.dex */
public final class DynamicDataResp {

    @SerializedName("anchor")
    public final Map<String, DynamicDataRespItem> anchorInfos;

    public final Map<String, DynamicDataRespItem> getAnchorInfos() {
        return this.anchorInfos;
    }
}
