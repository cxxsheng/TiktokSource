package com.bytedance.android.ec.model.response.anchorv3;

import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes53.dex */
public final class ProductTaxStruct implements Serializable {

    @SerializedName("tax_describe")
    @JsonAdapter(JsonToStringAdapter.class)
    public final String taxDescribe;

    @SerializedName("text")
    public final String text;

    @SerializedName("url")
    public final String url;

    public final String getTaxDescribe() {
        return this.taxDescribe;
    }

    public final String getText() {
        return this.text;
    }

    public final String getUrl() {
        return this.url;
    }
}
