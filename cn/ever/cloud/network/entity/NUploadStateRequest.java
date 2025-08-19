package cn.ever.cloud.network.entity;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class NUploadStateRequest {
    public static final Companion Companion = new Companion();

    @SerializedName("file_crc")
    public final long fileCrc;

    @SerializedName("file_md5")
    public final String fileMd5;

    @SerializedName("file_size")
    public final long fileSize;

    public static final class Companion {
    }

    public final long getFileCrc() {
        return this.fileCrc;
    }

    public final String getFileMd5() {
        return this.fileMd5;
    }

    public final long getFileSize() {
        return this.fileSize;
    }

    public NUploadStateRequest(String fileMd5, long j, long j2) {
        Intrinsics.checkNotNullParameter(fileMd5, "fileMd5");
        this.fileMd5 = fileMd5;
        this.fileSize = j;
        this.fileCrc = j2;
    }
}
