package com.bytedance.android.ec.model.response.anchorv3;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;

/* loaded from: classes52.dex */
public final class SellingPointInfoStruct implements Serializable {

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public final String content;

    public final String getContent() {
        return this.content;
    }
}
