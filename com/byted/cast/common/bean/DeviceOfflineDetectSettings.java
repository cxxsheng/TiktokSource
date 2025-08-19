package com.byted.cast.common.bean;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes35.dex */
public class DeviceOfflineDetectSettings {
    public long detectIntervalMills;
    public boolean enableDetect;

    public DeviceOfflineDetectSettings() {
    }

    public long getDetectIntervalMills() {
        return this.detectIntervalMills;
    }

    public boolean isEnableDetect() {
        return this.enableDetect;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DeviceOfflineDetectSettings{enableDetect=");
        sb.append(this.enableDetect);
        sb.append(", detectIntervalMills=");
        sb.append(this.detectIntervalMills);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public void setDetectIntervalMills(long j) {
        this.detectIntervalMills = j;
    }

    public void setEnableDetect(boolean z) {
        this.enableDetect = z;
    }

    public DeviceOfflineDetectSettings(boolean z, long j) {
        this.enableDetect = z;
        this.detectIntervalMills = j;
    }
}
