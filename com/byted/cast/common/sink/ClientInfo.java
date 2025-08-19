package com.byted.cast.common.sink;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes43.dex */
public class ClientInfo {
    public String clientID;
    public String icon;
    public String ip;
    public int mirrorSourceType = 101;
    public String name;
    public int port;
    public int sourceType;
    public String state;
    public boolean useCustomizedService;

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ClientInfo{clientID='");
        sb.append(this.clientID);
        sb.append('\'');
        sb.append(", name='");
        sb.append(this.name);
        sb.append('\'');
        sb.append(", icon='");
        sb.append(this.icon);
        sb.append('\'');
        sb.append(", sourceType=");
        sb.append(this.sourceType);
        sb.append(", mirrorSourceType=");
        sb.append(this.mirrorSourceType);
        sb.append(", ip='");
        sb.append(this.ip);
        sb.append('\'');
        sb.append(", port='");
        sb.append(this.port);
        sb.append('\'');
        sb.append(", useCustomizedService='");
        sb.append(this.useCustomizedService);
        sb.append('\'');
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
