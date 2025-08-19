package com.bytedance.android.live.base.model.share;

import com.bytedance.android.live.api.IImageModel;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* loaded from: classes25.dex */
public class ShareSourceInfo {

    @SerializedName("app_name")
    public String appName;

    @SerializedName("img_title")
    public String imgTitle;

    @SerializedName("img_url")
    public IImageModel imgUrl;

    @SerializedName("pkg_name")
    public String pkgName;

    @SerializedName("schema_url")
    public String schemaUrl;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    public String getAppName() {
        return this.appName;
    }

    public String getImgTitle() {
        return this.imgTitle;
    }

    public IImageModel getImgUrl() {
        return this.imgUrl;
    }

    public String getPkgName() {
        return this.pkgName;
    }

    public String getSchemaUrl() {
        return this.schemaUrl;
    }

    public String getTitle() {
        return this.title;
    }

    public void setAppName(String str) {
        this.appName = str;
    }

    public void setImgTitle(String str) {
        this.imgTitle = str;
    }

    public void setImgUrl(IImageModel iImageModel) {
        this.imgUrl = iImageModel;
    }

    public void setPkgName(String str) {
        this.pkgName = str;
    }

    public void setSchemaUrl(String str) {
        this.schemaUrl = str;
    }

    public void setTitle(String str) {
        this.title = str;
    }
}
