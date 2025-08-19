package com.bytedance.android.gamecp.host_api.im;

import com.bytedance.scene.Scene;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes51.dex */
public final class InteractionPlayRealNameAuthMessage implements IMMessage {

    @SerializedName(Scene.SCENE_SERVICE)
    public final long interactionPlayAuthScene = InteractionPlayAuthScene.InteractionPlayDefaultAuth.getScene();

    @SerializedName("client_key")
    public final String clientKey = "";

    @SerializedName("two_element_agreement")
    public final TwoElementAgreement twoElementAgreement = new TwoElementAgreement("", "");

    @SerializedName("event_param")
    public final InteractionPlayAuthEventParam event_param = new InteractionPlayAuthEventParam("", "");
}
