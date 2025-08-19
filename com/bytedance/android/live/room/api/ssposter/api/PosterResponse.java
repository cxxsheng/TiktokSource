package com.bytedance.android.live.room.api.ssposter.api;

import com.bytedance.android.live.base.model.ImageModel;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class PosterResponse {

    @SerializedName("image")
    public final ImageModel image;

    @SerializedName("poster_nums")
    public final int posterNumber;

    @SerializedName("poster_order")
    public final int posterOrder;

    @SerializedName("poster_text")
    public final String posterText;

    @SerializedName("image_list")
    public final List<PosterImages> posters;

    @SerializedName("share_content")
    public final String shareContent;

    @SerializedName("share_order")
    public final long shareOrder;

    public final ImageModel getImage() {
        return this.image;
    }

    public final int getPosterNumber() {
        return this.posterNumber;
    }

    public final int getPosterOrder() {
        return this.posterOrder;
    }

    public final String getPosterText() {
        return this.posterText;
    }

    public final List<PosterImages> getPosters() {
        return this.posters;
    }

    public final String getShareContent() {
        return this.shareContent;
    }

    public final long getShareOrder() {
        return this.shareOrder;
    }

    public PosterResponse(ImageModel image, long j, String shareContent, int i, int i2, String str, List<PosterImages> list) {
        Intrinsics.checkNotNullParameter(image, "image");
        Intrinsics.checkNotNullParameter(shareContent, "shareContent");
        this.image = image;
        this.shareOrder = j;
        this.shareContent = shareContent;
        this.posterOrder = i;
        this.posterNumber = i2;
        this.posterText = str;
        this.posters = list;
    }
}
