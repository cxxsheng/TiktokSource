package cn.ever.cloud.network.entity;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class NAssetEnc {

    @SerializedName("chunks")
    public final List<NEncChunk> chunks;

    @SerializedName("key")
    public final String key;

    @SerializedName("size")
    public final long size;

    public final List<NEncChunk> getChunks() {
        return this.chunks;
    }

    public final String getKey() {
        return this.key;
    }

    public final long getSize() {
        return this.size;
    }

    public NAssetEnc(String key, long j, List<NEncChunk> chunks) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(chunks, "chunks");
        this.key = key;
        this.size = j;
        this.chunks = chunks;
    }
}
