package com.bytedance.android.ec.model.response.anchorv3.matchpurchase;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;

/* loaded from: classes53.dex */
public final class ImageTips implements Serializable {

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public final String content;

    public final String getContent() {
        return this.content;
    }
}
