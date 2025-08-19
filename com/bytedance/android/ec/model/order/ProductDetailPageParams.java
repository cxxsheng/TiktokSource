package com.bytedance.android.ec.model.order;

import java.io.Serializable;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public final class ProductDetailPageParams implements Serializable {
    public final String bizCampaignType;
    public boolean fromLive;
    public boolean fromVideo;
    public final Boolean isFindSimilarCarry;
    public final String messagePVInfo;
    public String metaParam;
    public final String nGroupBuyToken;
    public final long pageResumeDuration;
    public final String pageType;
    public final String promotionLogId;
    public final String receiveAddressId;
    public String requestAdditions;
    public String roomId;
    public final String threeDLogData;
    public String transmissibleJson;
    public String v3EventsAdditions;
    public String whichAccount;

    public final String getBizCampaignType() {
        return this.bizCampaignType;
    }

    public final boolean getFromLive() {
        return this.fromLive;
    }

    public final boolean getFromVideo() {
        return this.fromVideo;
    }

    public final String getMessagePVInfo() {
        return this.messagePVInfo;
    }

    public final String getMetaParam() {
        return this.metaParam;
    }

    public final String getNGroupBuyToken() {
        return this.nGroupBuyToken;
    }

    public final long getPageResumeDuration() {
        return this.pageResumeDuration;
    }

    public final String getPageType() {
        return this.pageType;
    }

    public final String getPromotionLogId() {
        return this.promotionLogId;
    }

    public final String getReceiveAddressId() {
        return this.receiveAddressId;
    }

    public final String getRequestAdditions() {
        return this.requestAdditions;
    }

    public final String getRoomId() {
        return this.roomId;
    }

    public final String getThreeDLogData() {
        return this.threeDLogData;
    }

    public final String getTransmissibleJson() {
        return this.transmissibleJson;
    }

    public final String getV3EventsAdditions() {
        return this.v3EventsAdditions;
    }

    public final String getWhichAccount() {
        return this.whichAccount;
    }

    public final Boolean isFindSimilarCarry() {
        return this.isFindSimilarCarry;
    }

    public ProductDetailPageParams() {
        this(null, null, null, false, false, null, null, null, 0L, null, null, null, null, null, null, null, null);
    }

    public final JSONObject asJsonDescription() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("request_additions", this.requestAdditions);
        jSONObject.put("v3_events_additions", this.v3EventsAdditions);
        jSONObject.put("meta_param", this.metaParam);
        jSONObject.put("from_video", this.fromVideo);
        jSONObject.put("from_live", this.fromLive);
        jSONObject.put("room_id", this.roomId);
        jSONObject.put("transmissible_json", this.transmissibleJson);
        jSONObject.put("promotion_log_id", this.promotionLogId);
        jSONObject.put("page_resume_duration", this.pageResumeDuration);
        jSONObject.put("which_account", this.whichAccount);
        jSONObject.put("message_pv_info", this.messagePVInfo);
        jSONObject.put("page_type", this.pageType);
        jSONObject.put("receive_address_id", this.receiveAddressId);
        jSONObject.put("three_d_log_data", this.threeDLogData);
        return jSONObject;
    }

    public final void setFromLive(boolean z) {
        this.fromLive = z;
    }

    public final void setFromVideo(boolean z) {
        this.fromVideo = z;
    }

    public final void setMetaParam(String str) {
        this.metaParam = str;
    }

    public final void setRequestAdditions(String str) {
        this.requestAdditions = str;
    }

    public final void setRoomId(String str) {
        this.roomId = str;
    }

    public final void setTransmissibleJson(String str) {
        this.transmissibleJson = str;
    }

    public final void setV3EventsAdditions(String str) {
        this.v3EventsAdditions = str;
    }

    public final void setWhichAccount(String str) {
        this.whichAccount = str;
    }

    public ProductDetailPageParams(String str, String str2, String str3, boolean z, boolean z2, String str4, String str5, String str6, long j, String str7, String str8, String str9, String str10, String str11, String str12, String str13, Boolean bool) {
        this.requestAdditions = str;
        this.v3EventsAdditions = str2;
        this.metaParam = str3;
        this.fromVideo = z;
        this.fromLive = z2;
        this.roomId = str4;
        this.transmissibleJson = str5;
        this.promotionLogId = str6;
        this.pageResumeDuration = j;
        this.whichAccount = str7;
        this.messagePVInfo = str8;
        this.pageType = str9;
        this.receiveAddressId = str10;
        this.threeDLogData = str11;
        this.bizCampaignType = str12;
        this.nGroupBuyToken = str13;
        this.isFindSimilarCarry = bool;
    }
}
