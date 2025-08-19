package com.bytedance.android.ec.model.response;

import com.bytedance.android.ec.model.live.ECCustomizedElement;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class BannerInfo implements Serializable {

    @SerializedName("bg_image_url")
    public final String bgImageUrl;

    @SerializedName("left_content")
    public final List<ECCustomizedElement> leftContent;

    @SerializedName("right_content")
    public final List<ECCustomizedElement> rightContent;

    public final BannerInfo copy(String str, List<ECCustomizedElement> list, List<ECCustomizedElement> list2) {
        return new BannerInfo(str, list, list2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BannerInfo)) {
            return false;
        }
        BannerInfo bannerInfo = (BannerInfo) obj;
        return Intrinsics.areEqual(this.bgImageUrl, bannerInfo.bgImageUrl) && Intrinsics.areEqual(this.leftContent, bannerInfo.leftContent) && Intrinsics.areEqual(this.rightContent, bannerInfo.rightContent);
    }

    public int hashCode() {
        String str = this.bgImageUrl;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<ECCustomizedElement> list = this.leftContent;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        List<ECCustomizedElement> list2 = this.rightContent;
        return iHashCode2 + (list2 != null ? list2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BannerInfo(bgImageUrl=");
        sb.append(this.bgImageUrl);
        sb.append(", leftContent=");
        sb.append(this.leftContent);
        sb.append(", rightContent=");
        sb.append(this.rightContent);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getBgImageUrl() {
        return this.bgImageUrl;
    }

    public final List<ECCustomizedElement> getLeftContent() {
        return this.leftContent;
    }

    public final List<ECCustomizedElement> getRightContent() {
        return this.rightContent;
    }

    public BannerInfo() {
        this(null, null, null);
    }

    public BannerInfo(String str, List<ECCustomizedElement> list, List<ECCustomizedElement> list2) {
        this.bgImageUrl = str;
        this.leftContent = list;
        this.rightContent = list2;
    }
}
