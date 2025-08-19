package com.bytedance.android.live.base.model.user;

import com.bytedance.android.live.api.IImageModel;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: classes16.dex */
public class MyLiveCarouselItem {

    @SerializedName("backup_scene")
    public String backupScene;

    @SerializedName("carousel_interval")
    public int carouselInterval;

    @SerializedName("icon")
    public IImageModel icon;

    @SerializedName("carousel_items")
    public List<CarouselItem> items;

    @SerializedName("lynx_container")
    public LynxContainer jumpContainer;
}
