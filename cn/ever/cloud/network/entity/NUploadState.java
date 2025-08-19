package cn.ever.cloud.network.entity;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class NUploadState {

    @SerializedName("chunks")
    public final List<NChunk> chunks;

    @SerializedName("part_size")
    public final long partSize;

    public final List<NChunk> getChunks() {
        return this.chunks;
    }

    public final long getPartSize() {
        return this.partSize;
    }

    public NUploadState(long j, List<NChunk> chunks) {
        Intrinsics.checkNotNullParameter(chunks, "chunks");
        this.partSize = j;
        this.chunks = chunks;
    }
}
