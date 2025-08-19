package com.bytedance.android.gamecp.host_api.im;

import com.bytedance.scene.Scene;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes51.dex */
public final class InteractionPlayToastMessage implements IMMessage {

    @SerializedName(Scene.SCENE_SERVICE)
    public int scene;

    @SerializedName("toast")
    public final String toast = "";
}
