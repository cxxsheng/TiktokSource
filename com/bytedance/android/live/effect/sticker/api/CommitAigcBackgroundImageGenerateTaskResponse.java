package com.bytedance.android.live.effect.sticker.api;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class CommitAigcBackgroundImageGenerateTaskResponse {

    @SerializedName("task_data")
    public AigcBackgroundImageGenerateTask task = new AigcBackgroundImageGenerateTask();

    public final AigcBackgroundImageGenerateTask getTask() {
        return this.task;
    }

    public final void setTask(AigcBackgroundImageGenerateTask aigcBackgroundImageGenerateTask) {
        Intrinsics.checkNotNullParameter(aigcBackgroundImageGenerateTask, "<set-?>");
        this.task = aigcBackgroundImageGenerateTask;
    }
}
