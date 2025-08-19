package com.bytedance.android.live.base.model.user;

import com.bytedance.android.live.api.IImageModel;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* loaded from: classes16.dex */
public class ProfilePoiInfo {

    @SerializedName("city")
    public String city;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public String content;

    @SerializedName("icon")
    public IImageModel icon;

    @SerializedName("jump_schema")
    public String jumpSchema;

    @SerializedName("poi_id")
    public long poiId;

    @SerializedName("poi_id_str")
    public String poiIdStr;

    @SerializedName("poi_name")
    public String poiName;

    @SerializedName("is_poi_enabled")
    public boolean poiPermission;

    public String getCity() {
        return this.city;
    }

    public String getContent() {
        return this.content;
    }

    public IImageModel getIcon() {
        return this.icon;
    }

    public String getJumpSchema() {
        return this.jumpSchema;
    }

    public long getPoiId() {
        return this.poiId;
    }

    public String getPoiIdStr() {
        return this.poiIdStr;
    }

    public String getPoiName() {
        return this.poiName;
    }

    public boolean isPoiPermission() {
        return this.poiPermission;
    }

    public void setCity(String str) {
        this.city = str;
    }

    public void setContent(String str) {
        this.content = str;
    }

    public void setIcon(IImageModel iImageModel) {
        this.icon = iImageModel;
    }

    public void setJumpSchema(String str) {
        this.jumpSchema = str;
    }

    public void setPoiId(long j) {
        this.poiId = j;
    }

    public void setPoiIdStr(String str) {
        this.poiIdStr = str;
    }

    public void setPoiName(String str) {
        this.poiName = str;
    }

    public void setPoiPermission(boolean z) {
        this.poiPermission = z;
    }
}
