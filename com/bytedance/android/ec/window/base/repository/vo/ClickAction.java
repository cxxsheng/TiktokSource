package com.bytedance.android.ec.window.base.repository.vo;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes52.dex */
public final class ClickAction implements Serializable {

    @SerializedName("action_type")
    public final Integer actionType;

    @SerializedName("jump_url")
    public final String jumpUrl;

    @SerializedName("toast_text")
    public final String toastText;

    public final Integer getActionType() {
        return this.actionType;
    }

    public final String getJumpUrl() {
        return this.jumpUrl;
    }

    public final String getToastText() {
        return this.toastText;
    }
}
