package com.bytedance.android.ec.model.response;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class ShowOrderInfo {

    @SerializedName("can_post_to_aweme")
    public boolean canPostToAweme;

    @SerializedName("empty_content")
    public boolean emptyContent;

    @SerializedName("product_name")
    public String productName;

    public final ShowOrderInfo copy(boolean z, String str, boolean z2) {
        return new ShowOrderInfo(z, str, z2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ShowOrderInfo)) {
            return false;
        }
        ShowOrderInfo showOrderInfo = (ShowOrderInfo) obj;
        return this.canPostToAweme == showOrderInfo.canPostToAweme && Intrinsics.areEqual(this.productName, showOrderInfo.productName) && this.emptyContent == showOrderInfo.emptyContent;
    }

    public int hashCode() {
        int i = (this.canPostToAweme ? 1231 : 1237) * 31;
        String str = this.productName;
        return ((i + (str == null ? 0 : str.hashCode())) * 31) + (this.emptyContent ? 1231 : 1237);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShowOrderInfo(canPostToAweme=");
        sb.append(this.canPostToAweme);
        sb.append(", productName=");
        sb.append(this.productName);
        sb.append(", emptyContent=");
        sb.append(this.emptyContent);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean getCanPostToAweme() {
        return this.canPostToAweme;
    }

    public final boolean getEmptyContent() {
        return this.emptyContent;
    }

    public final String getProductName() {
        return this.productName;
    }

    public ShowOrderInfo() {
        this(false, "", false);
    }

    public final void setCanPostToAweme(boolean z) {
        this.canPostToAweme = z;
    }

    public final void setEmptyContent(boolean z) {
        this.emptyContent = z;
    }

    public final void setProductName(String str) {
        this.productName = str;
    }

    public ShowOrderInfo(boolean z, String str, boolean z2) {
        this.canPostToAweme = z;
        this.productName = str;
        this.emptyContent = z2;
    }
}
