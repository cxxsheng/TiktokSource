package com.bytedance.android.ec.model.response;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;

/* loaded from: classes23.dex */
public final class Action implements Serializable {

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title = "";

    @SerializedName("schema")
    public String schema = "";

    public final String getSchema() {
        return this.schema;
    }

    public final String getTitle() {
        return this.title;
    }

    public final void setSchema(String str) {
        this.schema = str;
    }

    public final void setTitle(String str) {
        this.title = str;
    }
}
