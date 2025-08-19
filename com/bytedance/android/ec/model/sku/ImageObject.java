package com.bytedance.android.ec.model.sku;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class ImageObject implements Serializable {

    @SerializedName("height")
    public final Integer height;

    @SerializedName("uri")
    public final String uri;

    @SerializedName("url_list")
    public final List<String> urlList;

    @SerializedName("width")
    public final Integer width;

    public final ImageObject copy(List<String> list, String str, Integer num, Integer num2) {
        return new ImageObject(list, str, num, num2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ImageObject)) {
            return false;
        }
        ImageObject imageObject = (ImageObject) obj;
        return Intrinsics.areEqual(this.urlList, imageObject.urlList) && Intrinsics.areEqual(this.uri, imageObject.uri) && Intrinsics.areEqual(this.width, imageObject.width) && Intrinsics.areEqual(this.height, imageObject.height);
    }

    public int hashCode() {
        List<String> list = this.urlList;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.uri;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.width;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.height;
        return iHashCode3 + (num2 != null ? num2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ImageObject(urlList=");
        sb.append(this.urlList);
        sb.append(", uri=");
        sb.append(this.uri);
        sb.append(", width=");
        sb.append(this.width);
        sb.append(", height=");
        sb.append(this.height);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer getHeight() {
        return this.height;
    }

    public final String getUri() {
        return this.uri;
    }

    public final List<String> getUrlList() {
        return this.urlList;
    }

    public final Integer getWidth() {
        return this.width;
    }

    public ImageObject() {
        this(CollectionsKt__CollectionsKt.emptyList(), null, null, null);
    }

    public ImageObject(List<String> list, String str, Integer num, Integer num2) {
        this.urlList = list;
        this.uri = str;
        this.width = num;
        this.height = num2;
    }
}
