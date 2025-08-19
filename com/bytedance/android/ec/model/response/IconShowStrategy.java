package com.bytedance.android.ec.model.response;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes48.dex */
public final class IconShowStrategy implements Serializable {

    @SerializedName("cancel_actions")
    public List<CancelAction> cancelActions;

    @SerializedName("limit_key")
    public String limitKey;

    @SerializedName("single_times")
    public int singleTimes;

    @SerializedName("times_limit_scope")
    public TimeLimitScope timesLimitScope;

    @SerializedName("total_times")
    public int totalTimes;

    public final List<CancelAction> getCancelActions() {
        return this.cancelActions;
    }

    public final String getLimitKey() {
        return this.limitKey;
    }

    public final int getSingleTimes() {
        return this.singleTimes;
    }

    public final TimeLimitScope getTimesLimitScope() {
        return this.timesLimitScope;
    }

    public final int getTotalTimes() {
        return this.totalTimes;
    }

    public final void setCancelActions(List<CancelAction> list) {
        this.cancelActions = list;
    }

    public final void setLimitKey(String str) {
        this.limitKey = str;
    }

    public final void setSingleTimes(int i) {
        this.singleTimes = i;
    }

    public final void setTimesLimitScope(TimeLimitScope timeLimitScope) {
        this.timesLimitScope = timeLimitScope;
    }

    public final void setTotalTimes(int i) {
        this.totalTimes = i;
    }
}
