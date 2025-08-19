package com.bytedance.android.livesdk.announce;

import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

@ProtoMessage("webcast.api.anchor.AnnouncementVideoListResponse.Data")
/* loaded from: classes51.dex */
public class AnnouncementVideoList implements Serializable {

    @SerializedName("video_list")
    public List<AnnouncementVideo> videoList = new ArrayList();
}
