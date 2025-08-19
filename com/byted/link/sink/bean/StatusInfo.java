package com.byted.link.sink.bean;

import com.byted.cast.common.bean.DramaBean;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes43.dex */
public class StatusInfo {
    public DramaBean[] dramaBeans;
    public String dramaId;
    public long relTime;
    public String status;
    public long trackDuration;

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StatusInfo{status='");
        sb.append(this.status);
        sb.append('\'');
        sb.append(", trackDuration=");
        sb.append(this.trackDuration);
        sb.append(", relTime=");
        sb.append(this.relTime);
        sb.append(", dramaBeans=");
        sb.append(this.dramaBeans);
        sb.append(", dramaId=");
        sb.append(this.dramaId);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
