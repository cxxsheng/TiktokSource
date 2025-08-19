package com.bytedance.android.live.base.model.user;

import com.bytedance.android.live.api.IImageModel;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes49.dex */
public class Contributor {

    @SerializedName("contribution_count")
    public long contributionCount;

    @SerializedName("index")
    public long index;

    @SerializedName("ranking")
    public IImageModel rankImage;
}
