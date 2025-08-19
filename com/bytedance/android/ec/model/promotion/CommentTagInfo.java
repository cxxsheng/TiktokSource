package com.bytedance.android.ec.model.promotion;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;

/* loaded from: classes53.dex */
public final class CommentTagInfo implements Serializable {

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title = "";

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public String content = "";

    @SerializedName("schema")
    public String schema = "";

    public final String getContent() {
        return this.content;
    }

    public final String getSchema() {
        return this.schema;
    }

    public final String getTitle() {
        return this.title;
    }

    public final void setContent(String str) {
        this.content = str;
    }

    public final void setSchema(String str) {
        this.schema = str;
    }

    public final void setTitle(String str) {
        this.title = str;
    }
}
