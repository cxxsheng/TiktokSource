package cn.ever.cloud.network.entity;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class NUploadChunkRequest {
    public static final Companion Companion = new Companion();

    @SerializedName("chunk_crc")
    public final long chunkCrc;

    @SerializedName("chunk_md5")
    public final String chunkMd5;

    @SerializedName("chunk_offset")
    public final long chunkOffset;

    @SerializedName("chunk_size")
    public final long chunkSize;

    @SerializedName("file_md5")
    public final String fileMd5;

    public static final class Companion {
    }

    public final long getChunkCrc() {
        return this.chunkCrc;
    }

    public final String getChunkMd5() {
        return this.chunkMd5;
    }

    public final long getChunkOffset() {
        return this.chunkOffset;
    }

    public final long getChunkSize() {
        return this.chunkSize;
    }

    public final String getFileMd5() {
        return this.fileMd5;
    }

    public NUploadChunkRequest(String fileMd5, String chunkMd5, long j, long j2, long j3) {
        Intrinsics.checkNotNullParameter(fileMd5, "fileMd5");
        Intrinsics.checkNotNullParameter(chunkMd5, "chunkMd5");
        this.fileMd5 = fileMd5;
        this.chunkMd5 = chunkMd5;
        this.chunkCrc = j;
        this.chunkOffset = j2;
        this.chunkSize = j3;
    }
}
