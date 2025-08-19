package com.bytedance.android.live.base.model.follow;

import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;
import java.util.List;

@ProtoMessage("webcast.api.feed.ScheduledLive")
/* loaded from: classes51.dex */
public class ScheduledLive {

    @SerializedName("list")
    public List<ScheduledLiveItem> scheduledLiveRoomList;
}
