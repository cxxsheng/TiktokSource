package com.byted.dlna.source.bean;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes43.dex */
public class StateTrack {
    public String state;
    public String time;

    public String getState() {
        return this.state;
    }

    public String getTime() {
        return this.time;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StateTrack{, state=");
        sb.append(this.state);
        sb.append(", time=");
        sb.append(this.time);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public void setState(String str) {
        this.state = str;
    }

    public void setTime(String str) {
        this.time = str;
    }
}
