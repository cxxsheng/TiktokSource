package com.bytedance.android.format.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes46.dex */
public final class PublishInteractPlayResponse implements Serializable {

    @SerializedName("aweme_item_id")
    public long awemeItemId;

    public final long getAwemeItemId() {
        return this.awemeItemId;
    }

    public final void setAwemeItemId(long j) {
        this.awemeItemId = j;
    }
}
