package com.bytedance.android.ec.model.sku;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class SkuTrustTags implements Serializable {

    @SerializedName("show_event_track")
    public final Map<String, String> showEventTrack;

    @SerializedName("sku_document")
    public final List<SkuTrustTagItem> skuDocument;

    public final SkuTrustTags copy(List<SkuTrustTagItem> list, Map<String, String> map) {
        return new SkuTrustTags(list, map);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SkuTrustTags)) {
            return false;
        }
        SkuTrustTags skuTrustTags = (SkuTrustTags) obj;
        return Intrinsics.areEqual(this.skuDocument, skuTrustTags.skuDocument) && Intrinsics.areEqual(this.showEventTrack, skuTrustTags.showEventTrack);
    }

    public int hashCode() {
        List<SkuTrustTagItem> list = this.skuDocument;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        Map<String, String> map = this.showEventTrack;
        return iHashCode + (map != null ? map.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SkuTrustTags(skuDocument=");
        sb.append(this.skuDocument);
        sb.append(", showEventTrack=");
        sb.append(this.showEventTrack);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Map<String, String> getShowEventTrack() {
        return this.showEventTrack;
    }

    public final List<SkuTrustTagItem> getSkuDocument() {
        return this.skuDocument;
    }

    public SkuTrustTags() {
        this(null, null);
    }

    public SkuTrustTags(List<SkuTrustTagItem> list, Map<String, String> map) {
        this.skuDocument = list;
        this.showEventTrack = map;
    }
}
