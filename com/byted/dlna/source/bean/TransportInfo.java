package com.byted.dlna.source.bean;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes43.dex */
public class TransportInfo {
    public String currentSpeed;
    public String currentTransportState;
    public String currentTransportStatus;

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TransportInfo{currentTransportState='");
        sb.append(this.currentTransportState);
        sb.append('\'');
        sb.append(", currentTransportStatus='");
        sb.append(this.currentTransportStatus);
        sb.append('\'');
        sb.append(", currentSpeed='");
        sb.append(this.currentSpeed);
        sb.append('\'');
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
