package com.bytedance.android.live.effect.sticker.api;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class CheckAigcBackgroundImageGenerateTaskByTaskIDResponse {

    @SerializedName("task_map")
    public AigcBackgroundImageGenerateTaskMap taskMap = new AigcBackgroundImageGenerateTaskMap();

    public final AigcBackgroundImageGenerateTaskMap getTaskMap() {
        return this.taskMap;
    }

    public final void setTaskMap(AigcBackgroundImageGenerateTaskMap aigcBackgroundImageGenerateTaskMap) {
        Intrinsics.checkNotNullParameter(aigcBackgroundImageGenerateTaskMap, "<set-?>");
        this.taskMap = aigcBackgroundImageGenerateTaskMap;
    }
}
