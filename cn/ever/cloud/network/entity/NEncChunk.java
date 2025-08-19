package cn.ever.cloud.network.entity;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class NEncChunk {

    @SerializedName("link")
    public final String link;

    @SerializedName("offset")
    public final long offset;

    @SerializedName("size")
    public final long size;

    public final String getLink() {
        return this.link;
    }

    public final long getOffset() {
        return this.offset;
    }

    public final long getSize() {
        return this.size;
    }

    public NEncChunk(long j, long j2, String link) {
        Intrinsics.checkNotNullParameter(link, "link");
        this.size = j;
        this.offset = j2;
        this.link = link;
    }
}
