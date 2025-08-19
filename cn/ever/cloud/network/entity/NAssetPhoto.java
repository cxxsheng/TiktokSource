package cn.ever.cloud.network.entity;

import com.coremedia.iso.boxes.MetaBox;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class NAssetPhoto {

    @SerializedName("exif")
    public final NAssetExif exif;

    @SerializedName(MetaBox.TYPE)
    public final NAssetMeta meta;

    @SerializedName("resource")
    public final NAssetResource resource;

    public final NAssetExif getExif() {
        return this.exif;
    }

    public final NAssetMeta getMeta() {
        return this.meta;
    }

    public final NAssetResource getResource() {
        return this.resource;
    }

    public NAssetPhoto(NAssetMeta meta, NAssetResource resource, NAssetExif nAssetExif) {
        Intrinsics.checkNotNullParameter(meta, "meta");
        Intrinsics.checkNotNullParameter(resource, "resource");
        this.meta = meta;
        this.resource = resource;
        this.exif = nAssetExif;
    }
}
