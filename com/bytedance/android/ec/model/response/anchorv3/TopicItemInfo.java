package com.bytedance.android.ec.model.response.anchorv3;

import com.bytedance.android.ec.model.ECUrlModel;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class TopicItemInfo implements Serializable {

    @SerializedName("category_id")
    public final String categoryId;

    @SerializedName("icon")
    public final ECUrlModel icon;

    @SerializedName("id")
    public final String id;

    @SerializedName("info")
    public final String labelInfo;

    @SerializedName("name")
    public final String name;

    @SerializedName("property_id")
    public final String propertyId;

    @SerializedName("property_name")
    public final String propertyName;

    @SerializedName("schema")
    public final String schema;

    @SerializedName("selected")
    public String selected = "0";

    @SerializedName("type")
    public final String type;

    public final String getCategoryId() {
        return this.categoryId;
    }

    public final ECUrlModel getIcon() {
        return this.icon;
    }

    public final String getId() {
        return this.id;
    }

    public final String getLabelInfo() {
        return this.labelInfo;
    }

    public final String getName() {
        return this.name;
    }

    public final String getPropertyId() {
        return this.propertyId;
    }

    public final String getPropertyName() {
        return this.propertyName;
    }

    public final String getSchema() {
        return this.schema;
    }

    public final String getSelected() {
        return this.selected;
    }

    public final String getType() {
        return this.type;
    }

    public final void setSelected(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.selected = str;
    }
}
