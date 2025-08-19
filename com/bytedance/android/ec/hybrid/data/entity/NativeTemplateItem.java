package com.bytedance.android.ec.hybrid.data.entity;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes7.dex */
public final class NativeTemplateItem implements Serializable {

    @SerializedName("item_type")
    public Integer itemType;

    @SerializedName("schema")
    public String schema;

    public final Integer getItemType() {
        return this.itemType;
    }

    public final String getSchema() {
        return this.schema;
    }

    public final void setItemType(Integer num) {
        this.itemType = num;
    }

    public final void setSchema(String str) {
        this.schema = str;
    }
}
