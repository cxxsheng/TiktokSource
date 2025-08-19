package com.bytedance.android.gamecp_business_impl.service.cloudgame.feedalien.instantplay.datamodel;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes28.dex */
public final class GameInfo implements Serializable {

    @SerializedName("game_id")
    public String gameId = "";

    @SerializedName("game_name")
    public String gameName = "";

    @SerializedName("game_orientation")
    public int gameOrientation = GameOrientation.LANDSCAPE.getValue();

    @SerializedName("game_icon")
    public String gameIcon = "";

    @SerializedName("channel")
    public String channel = "";

    @SerializedName("core")
    public String core = "";

    @SerializedName("subscribe_status")
    public int subscribeStatus = SubscribeStatus.UNSUBSCRIBE.getValue();

    @SerializedName("align_type")
    public int alignType = AlignType.CENTER.getValue();

    @SerializedName("feed_card_desc")
    public String feedCardDesc = "";

    @SerializedName("feed_card_icon")
    public String feedCardIconUrl = "";

    @SerializedName("unified_game_id")
    public String promoteGameId = "";

    @SerializedName("scene_type")
    public String sceneType = "";

    @SerializedName("scene_name")
    public String sceneName = "";

    @SerializedName("cg_gameid")
    public String cloudGameId = "";

    @SerializedName("schema")
    public String schema = "";

    @SerializedName("gamecp_placeholder_url")
    public String gamecpPlaceholderUrl = "";

    @SerializedName("subscription_source")
    public int subscriptionSource = -1;

    @SerializedName("trace_id")
    public String traceId = "";

    public final int getAlignType() {
        return this.alignType;
    }

    public final String getChannel() {
        return this.channel;
    }

    public final String getCloudGameId() {
        return this.cloudGameId;
    }

    public final String getCore() {
        return this.core;
    }

    public final String getFeedCardDesc() {
        return this.feedCardDesc;
    }

    public final String getFeedCardIconUrl() {
        return this.feedCardIconUrl;
    }

    public final String getGameIcon() {
        return this.gameIcon;
    }

    public final String getGameId() {
        return this.gameId;
    }

    public final String getGameName() {
        return this.gameName;
    }

    public final int getGameOrientation() {
        return this.gameOrientation;
    }

    public final String getGamecpPlaceholderUrl() {
        return this.gamecpPlaceholderUrl;
    }

    public final String getPromoteGameId() {
        return this.promoteGameId;
    }

    public final String getSceneName() {
        return this.sceneName;
    }

    public final String getSceneType() {
        return this.sceneType;
    }

    public final String getSchema() {
        return this.schema;
    }

    public final int getSubscribeStatus() {
        return this.subscribeStatus;
    }

    public final int getSubscriptionSource() {
        return this.subscriptionSource;
    }

    public final String getTraceId() {
        return this.traceId;
    }

    public final void setAlignType(int i) {
        this.alignType = i;
    }

    public final void setChannel(String str) {
        this.channel = str;
    }

    public final void setCloudGameId(String str) {
        this.cloudGameId = str;
    }

    public final void setCore(String str) {
        this.core = str;
    }

    public final void setFeedCardDesc(String str) {
        this.feedCardDesc = str;
    }

    public final void setFeedCardIconUrl(String str) {
        this.feedCardIconUrl = str;
    }

    public final void setGameIcon(String str) {
        this.gameIcon = str;
    }

    public final void setGameId(String str) {
        this.gameId = str;
    }

    public final void setGameName(String str) {
        this.gameName = str;
    }

    public final void setGameOrientation(int i) {
        this.gameOrientation = i;
    }

    public final void setGamecpPlaceholderUrl(String str) {
        this.gamecpPlaceholderUrl = str;
    }

    public final void setPromoteGameId(String str) {
        this.promoteGameId = str;
    }

    public final void setSceneName(String str) {
        this.sceneName = str;
    }

    public final void setSceneType(String str) {
        this.sceneType = str;
    }

    public final void setSchema(String str) {
        this.schema = str;
    }

    public final void setSubscribeStatus(int i) {
        this.subscribeStatus = i;
    }

    public final void setSubscriptionSource(int i) {
        this.subscriptionSource = i;
    }

    public final void setTraceId(String str) {
        this.traceId = str;
    }
}
