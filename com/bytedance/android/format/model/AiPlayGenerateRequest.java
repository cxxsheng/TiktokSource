package com.bytedance.android.format.model;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes46.dex */
public final class AiPlayGenerateRequest {

    @SerializedName("avatar_cid")
    public String avatarCid;

    @SerializedName("avatar_uid")
    public String avatarUid;

    @SerializedName("script_data")
    public PlayGenerateScriptData scriptData;

    @SerializedName("task_type")
    public int taskType = 4;

    @SerializedName("topic_data")
    public PlayGenerateTopicData topicData;

    public final String getAvatarCid() {
        return this.avatarCid;
    }

    public final String getAvatarUid() {
        return this.avatarUid;
    }

    public final PlayGenerateScriptData getScriptData() {
        return this.scriptData;
    }

    public final int getTaskType() {
        return this.taskType;
    }

    public final PlayGenerateTopicData getTopicData() {
        return this.topicData;
    }

    public final void setAvatarCid(String str) {
        this.avatarCid = str;
    }

    public final void setAvatarUid(String str) {
        this.avatarUid = str;
    }

    public final void setScriptData(PlayGenerateScriptData playGenerateScriptData) {
        this.scriptData = playGenerateScriptData;
    }

    public final void setTaskType(int i) {
        this.taskType = i;
    }

    public final void setTopicData(PlayGenerateTopicData playGenerateTopicData) {
        this.topicData = playGenerateTopicData;
    }
}
