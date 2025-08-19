package com.bytedance.android.ec.model.response;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes7.dex */
public final class ECPopExtendInfo implements Serializable {

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public final List<ExtendInfoContent> content;

    @SerializedName("delay")
    public final long delay = 5000;

    public final List<ExtendInfoContent> getContent() {
        return this.content;
    }

    public final long getDelay() {
        return this.delay;
    }
}
