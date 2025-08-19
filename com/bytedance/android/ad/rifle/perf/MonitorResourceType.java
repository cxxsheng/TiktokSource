package com.bytedance.android.ad.rifle.perf;

/* loaded from: classes13.dex */
public enum MonitorResourceType {
    NONE_RES(-1),
    DISK_RES(0),
    CDN_RES(1),
    RAM_RES(2),
    EMBED_RES(3);

    public final int type;

    public final int getType() {
        return this.type;
    }

    MonitorResourceType(int i) {
        this.type = i;
    }
}
