package com.bytedance.android.ec.common.impl.sku.repository.dto;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes53.dex */
public final class CommonSkusUpdateRequest implements Serializable {

    @SerializedName("param")
    public final String param;

    @SerializedName("selected_num")
    public final long selectedNum;

    public final String getParam() {
        return this.param;
    }

    public final long getSelectedNum() {
        return this.selectedNum;
    }

    public CommonSkusUpdateRequest() {
        this(0L, null);
    }

    public CommonSkusUpdateRequest(long j, String str) {
        this.selectedNum = j;
        this.param = str;
    }
}
