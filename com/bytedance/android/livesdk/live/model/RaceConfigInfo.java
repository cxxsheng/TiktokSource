package com.bytedance.android.livesdk.live.model;

import X.C1143504So;
import com.bytedance.android.live.base.model.user.UserIdCompat;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: classes23.dex */
public class RaceConfigInfo {

    @SerializedName("top_bg_url")
    public List<String> bgUrls;

    @SerializedName("race_anchor_ids")
    public List<Long> raceAnchorIds;

    public static RaceConfigInfo getDefaultInstance() {
        return C1143504So.LIZ;
    }

    public boolean isGameRaceRoom(Room room) {
        if (room == null || CollectionUtils.isEmpty(this.raceAnchorIds)) {
            return false;
        }
        for (Long l : this.raceAnchorIds) {
            if (l != null && l.longValue() == UserIdCompat.CC.toAwemeUserId(room.getOwnerUserIdString())) {
                return true;
            }
        }
        return false;
    }
}
