package com.bytedance.android.live.base;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;

/* loaded from: classes16.dex */
public final class FeedbackActionConfig {

    @SerializedName("prestream_positive_enable_enter_room")
    public boolean LIZ;

    @SerializedName("liveroom_negative_enable_delete_room")
    public boolean LIZIZ;

    @SerializedName("support_feedback_id_list")
    public ArrayList<Long> LIZJ = new ArrayList<>();

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final boolean getEnableDelete() {
        return this.LIZIZ;
    }

    public final boolean isOk(long j) {
        ArrayList<Long> arrayList;
        if ((!this.LIZ && !this.LIZIZ) || (arrayList = this.LIZJ) == null || !arrayList.contains(Long.valueOf(j))) {
            return false;
        }
        return true;
    }
}
