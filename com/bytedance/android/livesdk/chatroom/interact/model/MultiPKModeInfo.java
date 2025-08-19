package com.bytedance.android.livesdk.chatroom.interact.model;

import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;
import java.util.Map;

@ProtoMessage("webcast.data.MultiPKModeInfo")
/* loaded from: classes51.dex */
public class MultiPKModeInfo {

    @SerializedName("mode_tab")
    public int modeTab;

    @SerializedName("open_user_id_to_team_id")
    public Map<String, Long> userIdToTeamId;

    @SerializedName("version")
    public long version;
}
