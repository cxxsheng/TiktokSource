package com.bytedance.android.live.effect.sticker.api;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class GetInteractStickerInfoResponse {

    @SerializedName("result")
    public String resultJson = "";

    @SerializedName("effect_id")
    public String effectID = "";

    public final String getEffectID() {
        return this.effectID;
    }

    public final String getResultJson() {
        return this.resultJson;
    }

    public final void setEffectID(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.effectID = str;
    }

    public final void setResultJson(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.resultJson = str;
    }
}
