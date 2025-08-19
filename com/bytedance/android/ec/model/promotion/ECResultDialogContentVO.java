package com.bytedance.android.ec.model.promotion;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;

/* loaded from: classes52.dex */
public final class ECResultDialogContentVO implements Serializable {

    @SerializedName("cancel")
    public final String cancel;

    @SerializedName("confirm")
    public final String confirm;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public final String content;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String title;

    @SerializedName("url")
    public final String url;

    public final String getCancel() {
        return this.cancel;
    }

    public final String getConfirm() {
        return this.confirm;
    }

    public final String getContent() {
        return this.content;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getUrl() {
        return this.url;
    }
}
