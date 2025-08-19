package com.bytedance.android.ec.common.impl.sku.model;

import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class SpecChartStruct implements Serializable {

    @SerializedName("height")
    public final Integer height;

    @SerializedName("icon")
    public final String icon;

    @SerializedName("images")
    public final List<ECUrlModel> images;

    @SerializedName("text")
    public final String title;

    @SerializedName("width")
    public final Integer width;

    public final SpecChartStruct copy(String str, String str2, Integer num, Integer num2, List<? extends ECUrlModel> list) {
        return new SpecChartStruct(str, str2, num, num2, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SpecChartStruct)) {
            return false;
        }
        SpecChartStruct specChartStruct = (SpecChartStruct) obj;
        return Intrinsics.areEqual(this.title, specChartStruct.title) && Intrinsics.areEqual(this.icon, specChartStruct.icon) && Intrinsics.areEqual(this.width, specChartStruct.width) && Intrinsics.areEqual(this.height, specChartStruct.height) && Intrinsics.areEqual(this.images, specChartStruct.images);
    }

    public int hashCode() {
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.icon;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.width;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.height;
        int iHashCode4 = (iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        List<ECUrlModel> list = this.images;
        return iHashCode4 + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SpecChartStruct(title=");
        sb.append(this.title);
        sb.append(", icon=");
        sb.append(this.icon);
        sb.append(", width=");
        sb.append(this.width);
        sb.append(", height=");
        sb.append(this.height);
        sb.append(", images=");
        sb.append(this.images);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer getHeight() {
        return this.height;
    }

    public final String getIcon() {
        return this.icon;
    }

    public final List<ECUrlModel> getImages() {
        return this.images;
    }

    public final String getTitle() {
        return this.title;
    }

    public final Integer getWidth() {
        return this.width;
    }

    public SpecChartStruct() {
        this(null, null, null, null, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SpecChartStruct(String str, String str2, Integer num, Integer num2, List<? extends ECUrlModel> list) {
        this.title = str;
        this.icon = str2;
        this.width = num;
        this.height = num2;
        this.images = list;
    }
}
