package cn.ever.cloud.network.entity;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes6.dex */
public final class NDeleteTagParam {

    @SerializedName("tag_id")
    public final long tagId;

    public final long getTagId() {
        return this.tagId;
    }

    public NDeleteTagParam(long j) {
        this.tagId = j;
    }
}
