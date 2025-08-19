package com.bytedance.android.live.browser.jsbridge.event;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes34.dex */
public class RoomTopRightBannerEvent {
    public long animationTime;
    public int status;

    public long getAnimationTime() {
        return this.animationTime;
    }

    public int getStatus() {
        return this.status;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RoomTopRightBannerEvent{animationTime=");
        sb.append(this.animationTime);
        sb.append(", status=");
        sb.append(this.status);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public void setAnimationTime(long j) {
        this.animationTime = j;
    }

    public void setStatus(int i) {
        this.status = i;
    }
}
