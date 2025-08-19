package com.bytedance.android.live.base.model.user;

import com.bytedance.android.live.api.IImageModel;
import com.bytedance.scene.Scene;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* loaded from: classes16.dex */
public class DressSuitInfo {

    @SerializedName("badge")
    public IImageModel badge;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public String extra;

    @SerializedName("name")
    public String name;

    @SerializedName(Scene.SCENE_SERVICE)
    public long scene;

    @SerializedName("schema")
    public String schema;

    @SerializedName("suit_id")
    public String suitId;

    @SerializedName("user_suit_id")
    public String userSuitId;

    public IImageModel getBadge() {
        return this.badge;
    }

    public String getExtra() {
        return this.extra;
    }

    public String getName() {
        return this.name;
    }

    public long getScene() {
        return this.scene;
    }

    public String getSchema() {
        return this.schema;
    }

    public String getSuitId() {
        return this.suitId;
    }

    public String getUserSuitId() {
        return this.userSuitId;
    }
}
