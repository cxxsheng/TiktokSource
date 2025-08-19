package com.bytedance.android.live.liveinteract.plantform.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;

@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class LinkedListUserInfo extends FlexModelBase<ILinkedListUserInfo> implements ILinkedListUserInfo {

    @SerializedName("current_time")
    public long currentTime;

    @SerializedName("expected_leave_time")
    public long expectLeaveTime;

    @SerializedName("join_channel_time")
    public long joinChannelTime;

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkedListUserInfo
    public long getCurrentTime() {
        return this.currentTime;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkedListUserInfo
    public long getExpectLeaveTime() {
        return this.expectLeaveTime;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkedListUserInfo
    public long getJoinChannelTime() {
        return this.joinChannelTime;
    }

    public LinkedListUserInfo() {
        super(ILinkedListUserInfo.class);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LinkedListUserInfo{joinChannelTime=");
        sb.append(this.joinChannelTime);
        sb.append(", expectLeaveTime=");
        sb.append(this.expectLeaveTime);
        sb.append(", currentTime=");
        sb.append(this.currentTime);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkedListUserInfo
    public void setCurrentTime(long j) {
        this.currentTime = j;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkedListUserInfo
    public void setExpectLeaveTime(long j) {
        this.expectLeaveTime = j;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkedListUserInfo
    public void setJoinChannelTime(long j) {
        this.joinChannelTime = j;
    }

    public boolean same(LinkedListUserInfo linkedListUserInfo) {
        if (linkedListUserInfo == null || this.joinChannelTime != linkedListUserInfo.joinChannelTime || this.expectLeaveTime != linkedListUserInfo.expectLeaveTime || this.currentTime != linkedListUserInfo.currentTime) {
            return false;
        }
        return true;
    }

    public static LinkedListUserInfo copy(long j, long j2, long j3) {
        LinkedListUserInfo linkedListUserInfo = new LinkedListUserInfo();
        linkedListUserInfo.joinChannelTime = j;
        linkedListUserInfo.expectLeaveTime = j2;
        linkedListUserInfo.currentTime = j3;
        return linkedListUserInfo;
    }
}
