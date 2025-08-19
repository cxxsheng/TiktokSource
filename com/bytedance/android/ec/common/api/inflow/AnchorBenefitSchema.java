package com.bytedance.android.ec.common.api.inflow;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes53.dex */
public final class AnchorBenefitSchema implements Serializable {

    @SerializedName("half_screen_click_schema")
    public final String halfScreenSchema;

    @SerializedName("click_schema")
    public final String schema;

    public final String getHalfScreenSchema() {
        return this.halfScreenSchema;
    }

    public final String getSchema() {
        return this.schema;
    }
}
