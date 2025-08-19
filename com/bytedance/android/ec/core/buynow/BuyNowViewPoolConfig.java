package com.bytedance.android.ec.core.buynow;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import java.io.Serializable;

/* loaded from: classes53.dex */
public final class BuyNowViewPoolConfig implements Serializable {

    @SerializedName("image_pool_size")
    public final int imagePoolSize;

    @SerializedName("text_pool_size")
    public final int textPoolSize;

    @SerializedName("view_pool_size")
    public final int viewPoolSize;

    public final int getImagePoolSize() {
        return this.imagePoolSize;
    }

    public final int getTextPoolSize() {
        return this.textPoolSize;
    }

    public final int getViewPoolSize() {
        return this.viewPoolSize;
    }

    public BuyNowViewPoolConfig() {
        this(CameraPositionSearchWaitTime.DEFAULT, CameraPositionSearchWaitTime.DEFAULT, CameraPositionSearchWaitTime.DEFAULT);
    }

    public BuyNowViewPoolConfig(int i, int i2, int i3) {
        this.textPoolSize = i;
        this.imagePoolSize = i2;
        this.viewPoolSize = i3;
    }
}
