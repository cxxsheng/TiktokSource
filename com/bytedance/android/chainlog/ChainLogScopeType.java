package com.bytedance.android.chainlog;

/* loaded from: classes13.dex */
public enum ChainLogScopeType {
    BEGIN("begin"),
    END("end"),
    NONE("none");

    public final String toLog;

    public final String getToLog() {
        return this.toLog;
    }

    ChainLogScopeType(String str) {
        this.toLog = str;
    }
}
