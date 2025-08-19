package com.bytedance.android.ec.window.base.preload;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes7.dex */
public final class WindowImagePreloadConfig implements Serializable {

    @SerializedName("preload_image_num_first_screen")
    public Integer firstScreenCount;

    @SerializedName("preload_image_num_load_more")
    public Integer loadMoreCount;

    public final Integer getFirstScreenCount() {
        return this.firstScreenCount;
    }

    public final Integer getLoadMoreCount() {
        return this.loadMoreCount;
    }

    public final void setFirstScreenCount(Integer num) {
        this.firstScreenCount = num;
    }

    public final void setLoadMoreCount(Integer num) {
        this.loadMoreCount = num;
    }
}
