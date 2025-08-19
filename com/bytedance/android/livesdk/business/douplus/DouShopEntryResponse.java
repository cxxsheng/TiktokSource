package com.bytedance.android.livesdk.business.douplus;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class DouShopEntryResponse implements Serializable {

    @SerializedName("status_code")
    public final int statusCode;

    @SerializedName("status_msg")
    public final String statusMsg;

    @SerializedName("url")
    public final String url;

    public final DouShopEntryResponse copy(String str, String str2, int i) {
        return new DouShopEntryResponse(str, str2, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DouShopEntryResponse)) {
            return false;
        }
        DouShopEntryResponse douShopEntryResponse = (DouShopEntryResponse) obj;
        return Intrinsics.areEqual(this.url, douShopEntryResponse.url) && Intrinsics.areEqual(this.statusMsg, douShopEntryResponse.statusMsg) && this.statusCode == douShopEntryResponse.statusCode;
    }

    public int hashCode() {
        String str = this.url;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.statusMsg;
        return ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.statusCode;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DouShopEntryResponse(url=");
        sb.append(this.url);
        sb.append(", statusMsg=");
        sb.append(this.statusMsg);
        sb.append(", statusCode=");
        sb.append(this.statusCode);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int getStatusCode() {
        return this.statusCode;
    }

    public final String getStatusMsg() {
        return this.statusMsg;
    }

    public final String getUrl() {
        return this.url;
    }

    public DouShopEntryResponse() {
        this("", "", -1);
    }

    public DouShopEntryResponse(String str, String str2, int i) {
        this.url = str;
        this.statusMsg = str2;
        this.statusCode = i;
    }
}
