package com.bytedance.android.ec.model.order;

import com.bytedance.android.ec.model.ECAdLogExtra;
import com.bytedance.android.ec.model.ECBoltParam;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public final class ECOrderTrackerData implements Serializable {
    public ECAdLogExtra adLogExtra;
    public String applyCouponIds;
    public final String authorId;
    public String authorOpenId;
    public String baseVerifiedCategory;
    public ECBoltParam boltParam;
    public String cardStatus;
    public final String eComEntranceFrom;
    public String enterMethod;
    public String entranceInfo;
    public Integer followStatus;
    public boolean isFromFeedProductGuessULike;
    public final String labelNameFromLive;
    public final String labelNameLive;
    public String recommendInfo;
    public final String secAuthorId;
    public String sourcePage;
    public final String videoId;

    public final ECAdLogExtra getAdLogExtra() {
        return this.adLogExtra;
    }

    public final String getApplyCouponIds() {
        return this.applyCouponIds;
    }

    public final String getAuthorId() {
        return this.authorId;
    }

    public final String getAuthorOpenId() {
        return this.authorOpenId;
    }

    public final String getBaseVerifiedCategory() {
        return this.baseVerifiedCategory;
    }

    public final ECBoltParam getBoltParam() {
        return this.boltParam;
    }

    public final String getCardStatus() {
        return this.cardStatus;
    }

    public final String getEComEntranceFrom() {
        return this.eComEntranceFrom;
    }

    public final String getEnterMethod() {
        return this.enterMethod;
    }

    public final String getEntranceInfo() {
        return this.entranceInfo;
    }

    public final Integer getFollowStatus() {
        return this.followStatus;
    }

    public final String getLabelNameFromLive() {
        return this.labelNameFromLive;
    }

    public final String getLabelNameLive() {
        return this.labelNameLive;
    }

    public final String getRecommendInfo() {
        return this.recommendInfo;
    }

    public final String getSecAuthorId() {
        return this.secAuthorId;
    }

    public final String getSourcePage() {
        return this.sourcePage;
    }

    public final String getVideoId() {
        return this.videoId;
    }

    public final boolean isFromFeedProductGuessULike() {
        return this.isFromFeedProductGuessULike;
    }

    public ECOrderTrackerData() {
        this(null, "", null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null);
    }

    public final JSONObject asJsonDescription() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("entrance_info", this.entranceInfo);
        jSONObject.put("source_page", this.sourcePage);
        jSONObject.put("follow_status", this.followStatus);
        jSONObject.put("author_id", this.authorId);
        jSONObject.put("sec_author_id", this.secAuthorId);
        jSONObject.put("video_id", this.videoId);
        jSONObject.put("e_com_entrance_from", this.eComEntranceFrom);
        jSONObject.put("enter_method", this.enterMethod);
        jSONObject.put("ad_log_extra", GsonProtectorUtils.toJson(new Gson(), this.adLogExtra));
        jSONObject.put("bolt_param", GsonProtectorUtils.toJson(new Gson(), this.boltParam));
        jSONObject.put("apply_coupon_ids", this.applyCouponIds);
        jSONObject.put("label_name_from_live", this.labelNameFromLive);
        jSONObject.put("base_verified_category", this.baseVerifiedCategory);
        jSONObject.put("label_name_live", this.labelNameLive);
        jSONObject.put("is_from_feed_product_guess_u_like", this.isFromFeedProductGuessULike);
        jSONObject.put("card_status", this.cardStatus);
        jSONObject.put("recommend_info", this.recommendInfo);
        jSONObject.put("author_open_id", this.authorOpenId);
        return jSONObject;
    }

    public final void setAdLogExtra(ECAdLogExtra eCAdLogExtra) {
        this.adLogExtra = eCAdLogExtra;
    }

    public final void setApplyCouponIds(String str) {
        this.applyCouponIds = str;
    }

    public final void setAuthorOpenId(String str) {
        this.authorOpenId = str;
    }

    public final void setBaseVerifiedCategory(String str) {
        this.baseVerifiedCategory = str;
    }

    public final void setBoltParam(ECBoltParam eCBoltParam) {
        this.boltParam = eCBoltParam;
    }

    public final void setCardStatus(String str) {
        this.cardStatus = str;
    }

    public final void setEnterMethod(String str) {
        this.enterMethod = str;
    }

    public final void setEntranceInfo(String str) {
        this.entranceInfo = str;
    }

    public final void setFollowStatus(Integer num) {
        this.followStatus = num;
    }

    public final void setFromFeedProductGuessULike(boolean z) {
        this.isFromFeedProductGuessULike = z;
    }

    public final void setRecommendInfo(String str) {
        this.recommendInfo = str;
    }

    public final void setSourcePage(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.sourcePage = str;
    }

    public ECOrderTrackerData(String str, String sourcePage, Integer num, String str2, String str3, String str4, String str5, String str6, ECAdLogExtra eCAdLogExtra, ECBoltParam eCBoltParam, String str7, String str8, String str9, String str10, boolean z, String str11, String str12, String str13) {
        Intrinsics.checkNotNullParameter(sourcePage, "sourcePage");
        this.entranceInfo = str;
        this.sourcePage = sourcePage;
        this.followStatus = num;
        this.authorId = str2;
        this.secAuthorId = str3;
        this.videoId = str4;
        this.eComEntranceFrom = str5;
        this.enterMethod = str6;
        this.adLogExtra = eCAdLogExtra;
        this.boltParam = eCBoltParam;
        this.applyCouponIds = str7;
        this.labelNameFromLive = str8;
        this.baseVerifiedCategory = str9;
        this.labelNameLive = str10;
        this.isFromFeedProductGuessULike = z;
        this.cardStatus = str11;
        this.recommendInfo = str12;
        this.authorOpenId = str13;
    }
}
