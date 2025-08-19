package com.bytedance.android.annie.service.appruntime;

/* loaded from: classes25.dex */
public enum DegradeStatus {
    liveDegrade("live_degrade"),
    lowMemory("low_memory");

    public final String status;

    public final String getStatus() {
        return this.status;
    }

    DegradeStatus(String str) {
        this.status = str;
    }
}
