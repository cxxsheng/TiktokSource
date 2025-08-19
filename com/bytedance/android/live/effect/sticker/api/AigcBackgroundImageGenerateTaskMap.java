package com.bytedance.android.live.effect.sticker.api;

import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class AigcBackgroundImageGenerateTaskMap {

    @SerializedName("task_map_by_task")
    public Map<Long, AigcBackgroundImageGenerateTask> taskMap = MapsKt__MapsKt.emptyMap();

    public final Map<Long, AigcBackgroundImageGenerateTask> getTaskMap() {
        return this.taskMap;
    }

    public final void setTaskMap(Map<Long, AigcBackgroundImageGenerateTask> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.taskMap = map;
    }
}
