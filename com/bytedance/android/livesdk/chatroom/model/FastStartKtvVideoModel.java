package com.bytedance.android.livesdk.chatroom.model;

import com.bytedance.android.livesdk.schema.interfaces.BaseSchemaModel;
import com.bytedance.scene.Scene;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes52.dex */
public final class FastStartKtvVideoModel extends BaseSchemaModel {

    @SerializedName("enter_from")
    public String enterFrom;

    @SerializedName("enter_from_merge")
    public final String enterFromMerge;

    @SerializedName("enter_method")
    public final String enterMethod;

    @SerializedName("live_scene")
    public final String liveScene;

    @SerializedName("live_type")
    public final String liveType;

    @SerializedName(Scene.SCENE_SERVICE)
    public final Integer scene = -1;

    @SerializedName("ktv_type")
    public final Integer ktvType = 10;

    @SerializedName("uilayout")
    public final Integer uiLayout = 0;

    @Override // com.bytedance.android.livesdk.schema.interfaces.BaseSchemaModel
    public String getSchemaHost() {
        return "webcast_fast_ktv_live";
    }

    public final String getEnterFrom() {
        return this.enterFrom;
    }

    public final String getEnterFromMerge() {
        return this.enterFromMerge;
    }

    public final String getEnterMethod() {
        return this.enterMethod;
    }

    public final Integer getKtvType() {
        return this.ktvType;
    }

    public final String getLiveScene() {
        return this.liveScene;
    }

    public final String getLiveType() {
        return this.liveType;
    }

    public final Integer getScene() {
        return this.scene;
    }

    public final Integer getUiLayout() {
        return this.uiLayout;
    }

    public final void setEnterFrom(String str) {
        this.enterFrom = str;
    }
}
