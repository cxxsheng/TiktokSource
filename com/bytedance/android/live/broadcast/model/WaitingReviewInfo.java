package com.bytedance.android.live.broadcast.model;

import X.C2551909sY;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;
import java.util.List;

@ProtoMessage("webcast.api.review.AuditResponse.ResponseData")
/* loaded from: classes51.dex */
public class WaitingReviewInfo {

    @SerializedName("audit_content")
    public String content;

    @SerializedName("audit_status")
    public int status;

    @SerializedName("total_queue_cnt")
    public int totalWaitingCount;

    @SerializedName("cur_wait_cnt")
    public int waitingCount;

    @SerializedName("rule_info")
    public List<C2551909sY> waitingReviewRules;

    @SerializedName("to_wait_time")
    public int waitingTime;

    public String getContent() {
        return this.content;
    }

    public int getStatus() {
        return this.status;
    }

    public int getTotalWaitingCount() {
        return this.totalWaitingCount;
    }

    public int getWaitingCount() {
        return this.waitingCount;
    }

    public List<C2551909sY> getWaitingReviewRules() {
        return this.waitingReviewRules;
    }

    public int getWaitingTime() {
        return this.waitingTime;
    }

    public void setContent(String str) {
        this.content = str;
    }

    public void setStatus(int i) {
        this.status = i;
    }

    public void setTotalWaitingCount(int i) {
        this.totalWaitingCount = i;
    }

    public void setWaitingCount(int i) {
        this.waitingCount = i;
    }

    public void setWaitingReviewRules(List<C2551909sY> list) {
        this.waitingReviewRules = list;
    }

    public void setWaitingTime(int i) {
        this.waitingTime = i;
    }
}
