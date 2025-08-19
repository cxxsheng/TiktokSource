package com.bytedance.android.livesdk.chatroom.model.interact;

import X.C0AL6;
import com.google.gson.annotations.SerializedName;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes51.dex */
public class TeamFightConfig {

    @SerializedName("score_type_list")
    public List<Integer> LIZ;

    @SerializedName("score_type_info_list")
    public List<C0AL6> LIZIZ;

    @SerializedName("custom_team_config")
    public ITeamFightCustomTeamConfig LIZJ;

    @SerializedName("duration_list")
    public List<Long> durationList;

    @SerializedName("finish_fallback_delay_sec")
    public long fallbackDelay = 5;

    public static List<Integer> defaultDurationList() {
        return Arrays.asList(300, 600, 900, 1200, 1500, 1800);
    }
}
