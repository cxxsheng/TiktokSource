package com.bytedance.android.live.broadcast.livebefore.common;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes.dex */
public class XTBaseResponse {

    @SerializedName("status_code")
    public int status;

    @SerializedName("status_message")
    public String statusMessage;

    public boolean isSuccess() {
        if (this.status == 0) {
            return true;
        }
        return false;
    }
}
