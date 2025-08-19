package com.bytedance.android.live.base.model.follow;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.user.UserIdCompat;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.api.feed.ScheduledItem")
/* loaded from: classes51.dex */
public class ScheduledLiveItem {

    @SerializedName("announcement_content")
    public String announcementContent;

    @SerializedName("avatar")
    public ImageModel avatar;

    @SerializedName("room_data")
    public Room room;

    @SerializedName("user_id")
    public long userId;

    @SerializedName("under_name_text")
    public String lastFinishTime = "";

    @SerializedName("right_text")
    public String nextScheduledTime = "";

    @SerializedName("scheduled_text")
    public String scheduledText = "";

    @SerializedName("nickname")
    public String nickName = "";

    @SerializedName("sec_uid")
    public String secUid = "";

    @SerializedName("open_id")
    public String openUserId = "";

    public String getUidStr() {
        return UserIdCompat.CC.userId(Long.valueOf(this.userId), this.openUserId);
    }
}
