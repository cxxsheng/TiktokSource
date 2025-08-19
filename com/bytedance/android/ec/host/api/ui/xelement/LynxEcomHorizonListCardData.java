package com.bytedance.android.ec.host.api.ui.xelement;

import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes36.dex */
public final class LynxEcomHorizonListCardData implements Serializable {

    @SerializedName("aweme_struct")
    public JsonObject awemeStruct;

    @SerializedName("background_image")
    public JsonObject backgroundImage;

    @SerializedName("height")
    public Integer height;

    @SerializedName("horizontal_card_name")
    public String horizontalCardName;

    @SerializedName("schema")
    public String schema;

    @SerializedName("width")
    public Integer width;

    public final JsonObject getAwemeStruct() {
        return this.awemeStruct;
    }

    public final JsonObject getBackgroundImage() {
        return this.backgroundImage;
    }

    public final Integer getHeight() {
        return this.height;
    }

    public final String getHorizontalCardName() {
        return this.horizontalCardName;
    }

    public final String getSchema() {
        return this.schema;
    }

    public final Integer getWidth() {
        return this.width;
    }

    public final void setAwemeStruct(JsonObject jsonObject) {
        this.awemeStruct = jsonObject;
    }

    public final void setBackgroundImage(JsonObject jsonObject) {
        this.backgroundImage = jsonObject;
    }

    public final void setHeight(Integer num) {
        this.height = num;
    }

    public final void setHorizontalCardName(String str) {
        this.horizontalCardName = str;
    }

    public final void setSchema(String str) {
        this.schema = str;
    }

    public final void setWidth(Integer num) {
        this.width = num;
    }
}
