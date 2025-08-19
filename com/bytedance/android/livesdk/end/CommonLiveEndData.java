package com.bytedance.android.livesdk.end;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public class CommonLiveEndData {
    public String anchorId = "0";
    public String enterFromMerge = "";
    public String enterMethod = "";
    public String followStatus = "";
    public String liveGuideStoreParam = "";
    public long roomID;

    public final String getAnchorId() {
        return this.anchorId;
    }

    public final String getEnterFromMerge() {
        return this.enterFromMerge;
    }

    public final String getEnterMethod() {
        return this.enterMethod;
    }

    public final String getFollowStatus() {
        return this.followStatus;
    }

    public final String getLiveGuideStoreParam() {
        return this.liveGuideStoreParam;
    }

    public final long getRoomID() {
        return this.roomID;
    }

    public final void setEnterFromMerge(String str) {
        this.enterFromMerge = str;
    }

    public final void setEnterMethod(String str) {
        this.enterMethod = str;
    }

    public final void setFollowStatus(String str) {
        this.followStatus = str;
    }

    public final void setLiveGuideStoreParam(String str) {
        this.liveGuideStoreParam = str;
    }

    public final void setRoomID(long j) {
        this.roomID = j;
    }

    public final void setAnchorId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.anchorId = str;
    }
}
