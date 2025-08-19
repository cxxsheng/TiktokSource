package com.bytedance.android.ec.model;

import com.bytedance.android.ec.model.api.LogPbData;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes53.dex */
public abstract class ECApiData {
    public Long ecNetRequestEnd;

    @SerializedName("log_pb")
    public LogPbData logPb;

    @SerializedName("status_code")
    public int statusCode;

    @SerializedName("status_msg")
    public String statusMessage;
    public Object ttNetExtraInfo;

    public String getLogId() {
        LogPbData logPbData = this.logPb;
        if (logPbData != null) {
            return logPbData.getImprId();
        }
        return null;
    }
}
