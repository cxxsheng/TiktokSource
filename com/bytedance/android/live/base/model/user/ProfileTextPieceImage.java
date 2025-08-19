package com.bytedance.android.live.base.model.user;

import com.bytedance.android.live.api.IImageModel;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes16.dex */
public class ProfileTextPieceImage {

    @SerializedName("image_format")
    public ProfileImageFormat imageFormat;

    @SerializedName("image")
    public IImageModel imageModel;

    public ProfileImageFormat getImageFormat() {
        return this.imageFormat;
    }

    public IImageModel getImageModel() {
        return this.imageModel;
    }
}
