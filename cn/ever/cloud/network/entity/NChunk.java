package cn.ever.cloud.network.entity;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes6.dex */
public final class NChunk {

    @SerializedName("offset")
    public final long offset;

    @SerializedName("size")
    public final long size;

    public final long getOffset() {
        return this.offset;
    }

    public final long getSize() {
        return this.size;
    }

    public NChunk(long j, long j2) {
        this.offset = j;
        this.size = j2;
    }
}
