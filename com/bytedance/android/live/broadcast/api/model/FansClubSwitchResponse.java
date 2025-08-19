package com.bytedance.android.live.broadcast.api.model;

import X.C2585009xt;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes23.dex */
public final class FansClubSwitchResponse {

    @SerializedName("fans_club_config")
    public C2585009xt fansClubConfig;

    @SerializedName("status_code")
    public int statusCode;

    @SerializedName("status_msg")
    public String statusMsg;

    public final C2585009xt getFansClubConfig() {
        return this.fansClubConfig;
    }

    public final int getStatusCode() {
        return this.statusCode;
    }

    public final String getStatusMsg() {
        return this.statusMsg;
    }

    public final void setFansClubConfig(C2585009xt c2585009xt) {
        this.fansClubConfig = c2585009xt;
    }

    public final void setStatusCode(int i) {
        this.statusCode = i;
    }

    public final void setStatusMsg(String str) {
        this.statusMsg = str;
    }
}
