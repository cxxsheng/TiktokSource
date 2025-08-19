package com.bytedance.android.ec.common.impl.sku.repository.dto;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.Map;

/* loaded from: classes53.dex */
public final class CommonSkusUpdateResponse implements Serializable {

    @SerializedName("skus_update_info")
    public final Map<String, UpdateSkuVO> skusUpdateInfo;

    @SerializedName("status_code")
    public final int statusCode;

    @SerializedName("status_msg")
    public final String statusMsg;

    public final Map<String, UpdateSkuVO> getSkusUpdateInfo() {
        return this.skusUpdateInfo;
    }

    public final int getStatusCode() {
        return this.statusCode;
    }

    public final String getStatusMsg() {
        return this.statusMsg;
    }

    public CommonSkusUpdateResponse() {
        this(0, null, null);
    }

    public CommonSkusUpdateResponse(int i, String str, Map<String, UpdateSkuVO> map) {
        this.statusCode = i;
        this.statusMsg = str;
        this.skusUpdateInfo = map;
    }
}
