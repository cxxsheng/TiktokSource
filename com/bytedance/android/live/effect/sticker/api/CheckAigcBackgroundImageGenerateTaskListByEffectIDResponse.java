package com.bytedance.android.live.effect.sticker.api;

import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class CheckAigcBackgroundImageGenerateTaskListByEffectIDResponse {

    @SerializedName("task_map_by_effect")
    public Map<Long, AigcBackgroundImageGenerateTaskMap> taskMap = MapsKt__MapsKt.emptyMap();

    public final Map<Long, AigcBackgroundImageGenerateTaskMap> getTaskMap() {
        return this.taskMap;
    }

    public final void setTaskMap(Map<Long, AigcBackgroundImageGenerateTaskMap> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.taskMap = map;
    }
}
