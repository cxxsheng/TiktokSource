package com.bytedance.android.ec.model.response;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes48.dex */
public final class TimeLimitScope implements Serializable {

    @SerializedName("is_natural_time")
    public boolean isNaturalTime;

    @SerializedName("period")
    public Long period;

    public final Long getPeriod() {
        return this.period;
    }

    public final boolean isNaturalTime() {
        return this.isNaturalTime;
    }

    public final void setNaturalTime(boolean z) {
        this.isNaturalTime = z;
    }

    public final void setPeriod(Long l) {
        this.period = l;
    }
}
