package com.bytedance.android.gamecp_business_impl.service.cloudgame.feedalien.instantplay.datamodel;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes28.dex */
public final class DirectPlayCloudGameInfo implements Serializable {

    @SerializedName("game_info")
    public GameInfo gameInfo = new GameInfo();

    @SerializedName("subscription_config")
    public SubscriptionConfig subscriptionConfig = new SubscriptionConfig();

    @SerializedName("game_extra")
    public String gameExtra = "";

    @SerializedName("server_extra")
    public String serverExtra = "";

    public final String getGameExtra() {
        return this.gameExtra;
    }

    public final GameInfo getGameInfo() {
        return this.gameInfo;
    }

    public final String getServerExtra() {
        return this.serverExtra;
    }

    public final SubscriptionConfig getSubscriptionConfig() {
        return this.subscriptionConfig;
    }

    public final void setGameExtra(String str) {
        this.gameExtra = str;
    }

    public final void setGameInfo(GameInfo gameInfo) {
        this.gameInfo = gameInfo;
    }

    public final void setServerExtra(String str) {
        this.serverExtra = str;
    }

    public final void setSubscriptionConfig(SubscriptionConfig subscriptionConfig) {
        this.subscriptionConfig = subscriptionConfig;
    }
}
