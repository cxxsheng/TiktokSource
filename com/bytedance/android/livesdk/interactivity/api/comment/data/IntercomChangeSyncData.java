package com.bytedance.android.livesdk.interactivity.api.comment.data;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes27.dex */
public class IntercomChangeSyncData {

    @SerializedName("close_reason")
    public long closeReason;

    @SerializedName("intercom_status")
    public long intercomStatus;

    public boolean isInIntercom() {
        if (this.intercomStatus == 1) {
            return true;
        }
        return false;
    }
}
