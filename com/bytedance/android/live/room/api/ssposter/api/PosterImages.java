package com.bytedance.android.live.room.api.ssposter.api;

import com.bytedance.android.live.base.model.ImageModel;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes25.dex */
public final class PosterImages {

    @SerializedName("preview_image")
    public final ImageModel preImage;

    @SerializedName("image")
    public final ImageModel saveImage;

    public final ImageModel getPreImage() {
        return this.preImage;
    }

    public final ImageModel getSaveImage() {
        return this.saveImage;
    }

    public PosterImages() {
        this(null, null);
    }

    public PosterImages(ImageModel imageModel, ImageModel imageModel2) {
        this.preImage = imageModel;
        this.saveImage = imageModel2;
    }
}
