package com.bytedance.android.live.base.model.user;

import com.google.gson.annotations.SerializedName;
import java.util.Map;

/* loaded from: classes16.dex */
public class ExtraInfo {

    @SerializedName("enable_tap")
    public boolean canClick;

    @SerializedName("click_event")
    public String clickEvent;

    @SerializedName("click_event_params")
    public Map<String, String> clickEventParams;

    @SerializedName("disappear_after_tap")
    public boolean dismissAfterClick;

    @SerializedName("extra_message")
    public String extraMessage;

    @SerializedName("global_click_event_params")
    public Map<String, String> globalClickEventParams;

    @SerializedName("global_show_event_params")
    public Map<String, String> globalShowEventParams;

    @SerializedName("scheme")
    public String scheme;

    @SerializedName("show_event")
    public String showEvent;

    @SerializedName("show_event_params")
    public Map<String, String> showEventParams;

    public String getClickEvent() {
        return this.clickEvent;
    }

    public Map<String, String> getClickEventParams() {
        return this.clickEventParams;
    }

    public String getExtraMessage() {
        return this.extraMessage;
    }

    public Map<String, String> getGlobalClickEventParams() {
        return this.globalClickEventParams;
    }

    public Map<String, String> getGlobalShowEventParams() {
        return this.globalShowEventParams;
    }

    public String getScheme() {
        return this.scheme;
    }

    public String getShowEvent() {
        return this.showEvent;
    }

    public Map<String, String> getShowEventParams() {
        return this.showEventParams;
    }

    public boolean isCanClick() {
        return this.canClick;
    }

    public boolean isDismissAfterClick() {
        return this.dismissAfterClick;
    }
}
