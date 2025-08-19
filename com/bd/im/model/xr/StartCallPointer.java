package com.bd.im.model.xr;

import java.io.Serializable;

/* loaded from: classes31.dex */
public final class StartCallPointer implements Serializable {
    public int callType = -1;
    public long startTime = -1;
    public long durationPreCheck = -1;
    public long durationPluginCheck = -1;
    public long durationUserQuery = -1;
    public long durationQuestParamsParse = -1;
    public long durationNetwork = -1;
    public long durationResponseParamsPars = -1;
    public long durationTotal = -1;

    public final int getCallType() {
        return this.callType;
    }

    public final long getDurationNetwork() {
        return this.durationNetwork;
    }

    public final long getDurationPluginCheck() {
        return this.durationPluginCheck;
    }

    public final long getDurationPreCheck() {
        return this.durationPreCheck;
    }

    public final long getDurationQuestParamsParse() {
        return this.durationQuestParamsParse;
    }

    public final long getDurationResponseParamsPars() {
        return this.durationResponseParamsPars;
    }

    public final long getDurationTotal() {
        return this.durationTotal;
    }

    public final long getDurationUserQuery() {
        return this.durationUserQuery;
    }

    public final long getStartTime() {
        return this.startTime;
    }

    public final long calCulateRecordTime() {
        return System.currentTimeMillis();
    }

    public final void setCallType(int i) {
        this.callType = i;
    }

    public final void setDurationNetwork(long j) {
        this.durationNetwork = j;
    }

    public final void setDurationPluginCheck(long j) {
        this.durationPluginCheck = j;
    }

    public final void setDurationPreCheck(long j) {
        this.durationPreCheck = j;
    }

    public final void setDurationQuestParamsParse(long j) {
        this.durationQuestParamsParse = j;
    }

    public final void setDurationResponseParamsPars(long j) {
        this.durationResponseParamsPars = j;
    }

    public final void setDurationTotal(long j) {
        this.durationTotal = j;
    }

    public final void setDurationUserQuery(long j) {
        this.durationUserQuery = j;
    }

    public final void setStartTime(long j) {
        this.startTime = j;
    }
}
