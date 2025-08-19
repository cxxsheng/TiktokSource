package com.bytedance.android.ec.model.response;

import com.bytedance.android.ec.model.ECUrlModel;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECPromotionPopHeader implements Serializable {

    @SerializedName("jump_url")
    public String jumpUrl;

    @SerializedName("left")
    public ECUrlModel leftIcon;

    @SerializedName("right")
    public ECUrlModel rightIcon;

    @SerializedName("text")
    public String text;

    @SerializedName("track_name")
    public String trackName;

    @SerializedName("track_param")
    public Map<String, String> trackParam;

    public final String getJumpUrl() {
        return this.jumpUrl;
    }

    public final ECUrlModel getLeftIcon() {
        return this.leftIcon;
    }

    public final ECUrlModel getRightIcon() {
        return this.rightIcon;
    }

    public final String getText() {
        return this.text;
    }

    public final String getTrackName() {
        return this.trackName;
    }

    public final Map<String, String> getTrackParam() {
        return this.trackParam;
    }

    public final boolean isSampleRoom() {
        Map<String, String> map = this.trackParam;
        if (map != null && Intrinsics.areEqual(map.get("model_type"), "sample_room")) {
            return true;
        }
        return false;
    }

    public final void setJumpUrl(String str) {
        this.jumpUrl = str;
    }

    public final void setLeftIcon(ECUrlModel eCUrlModel) {
        this.leftIcon = eCUrlModel;
    }

    public final void setRightIcon(ECUrlModel eCUrlModel) {
        this.rightIcon = eCUrlModel;
    }

    public final void setText(String str) {
        this.text = str;
    }

    public final void setTrackName(String str) {
        this.trackName = str;
    }

    public final void setTrackParam(Map<String, String> map) {
        this.trackParam = map;
    }
}
