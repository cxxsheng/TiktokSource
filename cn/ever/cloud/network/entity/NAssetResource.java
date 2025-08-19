package cn.ever.cloud.network.entity;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class NAssetResource {

    @SerializedName("md5")
    public final String md5;

    @SerializedName("mime")
    public final String mime;

    @SerializedName("size")
    public final long size;

    public final String getMd5() {
        return this.md5;
    }

    public final String getMime() {
        return this.mime;
    }

    public final long getSize() {
        return this.size;
    }

    public NAssetResource(String md5, long j, String str) {
        Intrinsics.checkNotNullParameter(md5, "md5");
        this.md5 = md5;
        this.size = j;
        this.mime = str;
    }
}
