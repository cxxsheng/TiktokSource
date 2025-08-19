package com.bytedance.android.ec.model.response.anchorv3;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes53.dex */
public final class AuthorGoodsVideoComponent implements Serializable {

    @SerializedName("author_goods_videos")
    public final List<AuthorGoodsVideo> videos;

    public final List<AuthorGoodsVideo> getVideos() {
        return this.videos;
    }
}
