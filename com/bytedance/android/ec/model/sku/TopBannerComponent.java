package com.bytedance.android.ec.model.sku;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class TopBannerComponent implements Serializable {

    @SerializedName("background")
    public final BackgroundInfo background;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public final List<ContentInfo> contents;

    public final TopBannerComponent copy(BackgroundInfo backgroundInfo, List<ContentInfo> list) {
        return new TopBannerComponent(backgroundInfo, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TopBannerComponent)) {
            return false;
        }
        TopBannerComponent topBannerComponent = (TopBannerComponent) obj;
        return Intrinsics.areEqual(this.background, topBannerComponent.background) && Intrinsics.areEqual(this.contents, topBannerComponent.contents);
    }

    public int hashCode() {
        BackgroundInfo backgroundInfo = this.background;
        int iHashCode = (backgroundInfo == null ? 0 : backgroundInfo.hashCode()) * 31;
        List<ContentInfo> list = this.contents;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TopBannerComponent(background=");
        sb.append(this.background);
        sb.append(", contents=");
        sb.append(this.contents);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final BackgroundInfo getBackground() {
        return this.background;
    }

    public final List<ContentInfo> getContents() {
        return this.contents;
    }

    public TopBannerComponent() {
        this(null, null);
    }

    public TopBannerComponent(BackgroundInfo backgroundInfo, List<ContentInfo> list) {
        this.background = backgroundInfo;
        this.contents = list;
    }
}
