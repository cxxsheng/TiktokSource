package com.bytedance.android.ec.yata.common.perf;

/* loaded from: classes53.dex */
public enum PerfTriggerSource {
    REFRESH("refresh"),
    ADJUST("adjust"),
    UPLINK("uplink"),
    UNKNOWN("unknown");

    public final String value;

    public final String getValue() {
        return this.value;
    }

    PerfTriggerSource(String str) {
        this.value = str;
    }
}
