package com.bytedance.android.live.base.model.user;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes16.dex */
public class ProfileImageFormat {

    @SerializedName("image_fillet")
    public float imageRadius;

    @SerializedName("is_image_fillet")
    public boolean isImageFillet;

    public float getImageRadius() {
        return this.imageRadius;
    }

    public boolean isImageCircle() {
        return this.isImageFillet;
    }
}
