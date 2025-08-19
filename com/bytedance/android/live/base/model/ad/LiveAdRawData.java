package com.bytedance.android.live.base.model.ad;

import X.C1484910odS;
import com.bytedance.android.live.gson.JsonToStringAdapter;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import org.json.JSONObject;

/* loaded from: classes52.dex */
public final class LiveAdRawData {

    @SerializedName("action_extra")
    public String actionExtra;

    @SerializedName("filter_words_category_details")
    public List<? extends Object> adFeedbackCategoryTags;

    @SerializedName("ad_id")
    public Long adId;

    @SerializedName("new_filter_words")
    public List<? extends Object> adNewFeedbackTags;

    @SerializedName("ad_source_type")
    public Integer adSourceType;

    @SerializedName("click_track_url_list")
    public C1484910odS clickTrackUrlList;

    @SerializedName("creative_id")
    public Long creativeId;

    @SerializedName("enter_from_merge")
    public String enterFromMerge;

    @SerializedName("enter_method")
    public String enterMethod;

    @SerializedName("liveinner_after_seconds_track")
    public Integer innerAfterTrackSeconds;

    @SerializedName("live_action_extra")
    public String liveActionExtra;

    @SerializedName("log_extra")
    public String logExtra;
    public transient JSONObject logExtraJsonObject;

    @SerializedName("original_system_origin")
    public Integer originalSystemOrigin;

    @SerializedName("raw_ad_data")
    @JsonAdapter(JsonToStringAdapter.class)
    public String rawAdDataStr;
    public transient String rit;

    @SerializedName("system_origin")
    public Integer systemOrigin;

    @SerializedName("track_url_list")
    public C1484910odS trackUrlList;

    public final String getRit() {
        String strOptString;
        if (this.rit == null) {
            JSONObject logExtraJsonObject = getLogExtraJsonObject();
            if (logExtraJsonObject == null || (strOptString = logExtraJsonObject.optString("rit")) == null) {
                strOptString = "";
            }
            this.rit = strOptString;
        }
        return this.rit;
    }

    public final JSONObject getLogExtraJsonObject() {
        JSONObject jSONObject;
        if (this.logExtraJsonObject == null) {
            try {
                jSONObject = new JSONObject(this.logExtra);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.ba.mo.ad.liv690", "glexjob", "java/lang/Exception", ProfileManager.VERSION);
                jSONObject = new JSONObject();
            }
            this.logExtraJsonObject = jSONObject;
        }
        return this.logExtraJsonObject;
    }

    public final void setLogExtraJsonObject(JSONObject jSONObject) {
        this.logExtraJsonObject = jSONObject;
    }

    public final void setRit(String str) {
        this.rit = str;
    }
}
