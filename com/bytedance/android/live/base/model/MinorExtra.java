package com.bytedance.android.live.base.model;

import com.bytedance.scene.Scene;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes25.dex */
public final class MinorExtra extends Extra {

    @SerializedName("flow")
    public String flow;

    @SerializedName(Scene.SCENE_SERVICE)
    public String scene;

    @SerializedName("ticket")
    public String ticket;

    @SerializedName("two_factory_auth_info")
    public String twoFactorAuthInfo;

    public final String getFlow() {
        return this.flow;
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
