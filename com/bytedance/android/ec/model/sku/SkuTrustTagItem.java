package com.bytedance.android.ec.model.sku;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class SkuTrustTagItem implements Serializable {

    @SerializedName("background")
    public final BackgroundInfo background;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public final List<ContentInfo> content;

    public final SkuTrustTagItem copy(BackgroundInfo backgroundInfo, List<ContentInfo> list) {
        return new SkuTrustTagItem(backgroundInfo, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SkuTrustTagItem)) {
            return false;
        }
        SkuTrustTagItem skuTrustTagItem = (SkuTrustTagItem) obj;
        return Intrinsics.areEqual(this.background, skuTrustTagItem.background) && Intrinsics.areEqual(this.content, skuTrustTagItem.content);
    }

    public int hashCode() {
        BackgroundInfo backgroundInfo = this.background;
        int iHashCode = (backgroundInfo == null ? 0 : backgroundInfo.hashCode()) * 31;
        List<ContentInfo> list = this.content;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SkuTrustTagItem(background=");
        sb.append(this.background);
        sb.append(", content=");
        sb.append(this.content);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final BackgroundInfo getBackground() {
        return this.background;
    }

    public final List<ContentInfo> getContent() {
        return this.content;
    }

    public SkuTrustTagItem() {
        this(null, null);
    }

    public final int getHeight() {
        Integer height;
        BackgroundInfo backgroundInfo = this.background;
        if (backgroundInfo != null && (height = backgroundInfo.getHeight()) != null) {
            return height.intValue();
        }
        return 26;
    }

    public SkuTrustTagItem(BackgroundInfo backgroundInfo, List<ContentInfo> list) {
        this.background = backgroundInfo;
        this.content = list;
    }
}
