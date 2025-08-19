package com.bytedance.android.live.core.feature;

/* loaded from: classes13.dex */
public final class RoomInfoItem {
    public final long anchorId;
    public final long deviceId;
    public final long fansCount;
    public final long liveType;
    public final long roomId;
    public final long roomMethod;
    public final long userCount;

    public final long getAnchorId() {
        return this.anchorId;
    }

    public final long getDeviceId() {
        return this.deviceId;
    }

    public final long getFansCount() {
        return this.fansCount;
    }

    public final long getLiveType() {
        return this.liveType;
    }

    public final long getRoomId() {
        return this.roomId;
    }

    public final long getRoomMethod() {
        return this.roomMethod;
    }

    public final long getUserCount() {
        return this.userCount;
    }

    public RoomInfoItem(long j, long j2, long j3, long j4, long j5, long j6, long j7) {
        this.anchorId = j;
        this.roomId = j2;
        this.deviceId = j3;
        this.userCount = j4;
        this.fansCount = j5;
        this.liveType = j6;
        this.roomMethod = j7;
    }
}
