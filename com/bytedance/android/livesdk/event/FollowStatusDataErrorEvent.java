package com.bytedance.android.livesdk.event;

import com.bytedance.android.live.api.IFollowInfo;

/* loaded from: classes34.dex */
public class FollowStatusDataErrorEvent {
    public String adopterId;
    public String anchorId;
    public String errorInfo;
    public IFollowInfo followInfo;
    public String logId;
    public FollowDataSource source;

    public enum FollowDataSource {
        ENTER_ROOM_FOLLOW("enter_room_follow"),
        PROFILE_FOLLOW("profile_follow"),
        END_LIVE_FOLLOW("end_live_follow");

        public String source;

        public String getSource() {
            return this.source;
        }

        FollowDataSource(String str) {
            this.source = str;
        }
    }

    public FollowStatusDataErrorEvent(IFollowInfo iFollowInfo, FollowDataSource followDataSource, String str, String str2, String str3, String str4) {
        this.followInfo = iFollowInfo;
        this.source = followDataSource;
        this.errorInfo = str;
        this.logId = str2;
        this.anchorId = str3;
        this.adopterId = str4;
    }
}
