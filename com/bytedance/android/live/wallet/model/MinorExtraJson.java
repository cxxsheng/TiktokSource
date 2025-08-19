package com.bytedance.android.live.wallet.model;

import X.C1415820mq1;
import com.bytedance.android.live.base.model.Extra;
import com.bytedance.scene.Scene;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes25.dex */
public final class MinorExtraJson extends Extra {

    @SerializedName("flow")
    public String flow;

    @SerializedName("prompt")
    public C1415820mq1 prompt;

    @SerializedName(Scene.SCENE_SERVICE)
    public String scene;

    @SerializedName("ticket")
    public String ticket;

    @SerializedName("two_factory_auth_info")
    public String twoFactorAuthInfo;

    public final String getFlow() {
        return this.flow;
    }

    public final C1415820mq1 getPrompt() {
        return this.prompt;
    }

    public final String getScene() {
        return this.scene;
    }

    public final String getTicket() {
        return this.ticket;
    }

    public final String getTwoFactorAuthInfo() {
        return this.twoFactorAuthInfo;
    }

    public final void setFlow(String str) {
        this.flow = str;
    }

    public final void setPrompt(C1415820mq1 c1415820mq1) {
        this.prompt = c1415820mq1;
    }

    public final void setScene(String str) {
        this.scene = str;
    }

    public final void setTicket(String str) {
        this.ticket = str;
    }

    public final void setTwoFactorAuthInfo(String str) {
        this.twoFactorAuthInfo = str;
    }
}
