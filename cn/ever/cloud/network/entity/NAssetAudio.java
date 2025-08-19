package cn.ever.cloud.network.entity;

import com.coremedia.iso.boxes.MetaBox;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class NAssetAudio {

    @SerializedName(MetaBox.TYPE)
    public final NAssetMeta meta;

    @SerializedName("resource")
    public final NAssetResource resource;

    public final NAssetMeta getMeta() {
        return this.meta;
    }

    public final NAssetResource getResource() {
        return this.resource;
    }

    public NAssetAudio(NAssetMeta meta, NAssetResource resource) {
        Intrinsics.checkNotNullParameter(meta, "meta");
        Intrinsics.checkNotNullParameter(resource, "resource");
        this.meta = meta;
        this.resource = resource;
    }
}
