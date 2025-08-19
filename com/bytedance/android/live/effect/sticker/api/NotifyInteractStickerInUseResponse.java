package com.bytedance.android.live.effect.sticker.api;

import com.bytedance.android.live.effect.base.setting.LiveEffectSettings;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class NotifyInteractStickerInUseResponse {

    @SerializedName("effect_id")
    public String effectID = "";

    @SerializedName("query_gap_time")
    public Long queryGapTime = LiveEffectSettings.LIVE_EFFECT_POLLING_INTERACT_INFO_INTERVAL.getValue();

    public final String getEffectID() {
        return this.effectID;
    }

    public final Long getQueryGapTime() {
        return this.queryGapTime;
    }

    public final void setQueryGapTime(Long l) {
        this.queryGapTime = l;
    }

    public final void setEffectID(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.effectID = str;
    }
}
