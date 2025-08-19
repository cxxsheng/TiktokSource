package com.bytedance.android.live.effect.sticker.api;

import com.bytedance.android.live.base.model.ImageModel;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class AigcBackgroundImageGenerateTask {

    @SerializedName("effect_id")
    public long effectID;

    @SerializedName("finish_reason")
    public int finishType;

    @SerializedName("status")
    public int status;

    @SerializedName("task_id")
    public long taskID;

    @SerializedName("prompt")
    public String keyWord = "";

    @SerializedName("aigc_background")
    public List<ImageModel> imageList = new ArrayList();

    public final long getEffectID() {
        return this.effectID;
    }

    public final int getFinishType() {
        return this.finishType;
    }

    public final List<ImageModel> getImageList() {
        return this.imageList;
    }

    public final String getKeyWord() {
        return this.keyWord;
    }

    public final int getStatus() {
        return this.status;
    }

    public final long getTaskID() {
        return this.taskID;
    }

    public final void setEffectID(long j) {
        this.effectID = j;
    }

    public final void setFinishType(int i) {
        this.finishType = i;
    }

    public final void setStatus(int i) {
        this.status = i;
    }

    public final void setTaskID(long j) {
        this.taskID = j;
    }

    public final void setImageList(List<ImageModel> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.imageList = list;
    }

    public final void setKeyWord(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.keyWord = str;
    }
}
