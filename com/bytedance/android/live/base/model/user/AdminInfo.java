package com.bytedance.android.live.base.model.user;

import com.bytedance.android.live.api.IImageModel;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes49.dex */
public class AdminInfo {

    @SerializedName("admin_badge")
    public IImageModel adminImage;

    @SerializedName("is_admin")
    public boolean isAdmin;
}
