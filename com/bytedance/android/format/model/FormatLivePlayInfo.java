package com.bytedance.android.format.model;

import X.C2277581Dyb;
import X.C2277981DzF;
import com.bytedance.android.format.model.FormatLiveRoom;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.List;
import java.util.Map;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes46.dex */
public final class FormatLivePlayInfo implements Serializable {

    @SerializedName("avatar_uid")
    public final long avatarUid;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public Map<String, String> extra;

    @SerializedName("follow_relation")
    public final FollowRelation followRelation;

    @SerializedName("play_data")
    public C2277581Dyb interactPlayData;

    @SerializedName("opening_chat")
    public final TextData openingChat;

    @SerializedName("play_timeline")
    public List<FormatLiveRoom.TimelineEvent> playTimeLine;

    @SerializedName("play_type")
    public final int playType;

    @SerializedName("product")
    public final Product product;

    @SerializedName("task_type")
    public final int taskType;

    @SerializedName("video_item")
    public VideoItem videoItem;

    public static final class FollowRelation implements Serializable {

        @SerializedName("is_followed")
        public Boolean isFollowed;

        @SerializedName("is_following")
        public Boolean isFollowing;

        public final Boolean isFollowed() {
            return this.isFollowed;
        }

        public final Boolean isFollowing() {
            return this.isFollowing;
        }

        public final void setFollowed(Boolean bool) {
            this.isFollowed = bool;
        }

        public final void setFollowing(Boolean bool) {
            this.isFollowing = bool;
        }
    }

    public static final class Product implements Serializable {

        @SerializedName("name")
        public String name;

        @SerializedName("product_id")
        public long productId;

        @SerializedName("schema")
        public String schema;

        public final String getName() {
            return this.name;
        }

        public final long getProductId() {
            return this.productId;
        }

        public final String getSchema() {
            return this.schema;
        }

        public final void setName(String str) {
            this.name = str;
        }

        public final void setProductId(long j) {
            this.productId = j;
        }

        public final void setSchema(String str) {
            this.schema = str;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class TaskType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ TaskType[] $VALUES;
        public static final TaskType Accompany;
        public static final C2277981DzF Companion;
        public static final TaskType Default;
        public static final TaskType E_Commerce;
        public static final TaskType Local_Service;
        public static final TaskType ScriptInteract;
        public static final TaskType TopicInteract;
        public final int type;

        public static EnumEntries<TaskType> getEntries() {
            return $ENTRIES;
        }

        public final int getType() {
            return this.type;
        }

        public static TaskType[] values() {
            return (TaskType[]) $VALUES.clone();
        }

        static {
            TaskType taskType = new TaskType("Default", 0, 0);
            Default = taskType;
            TaskType taskType2 = new TaskType("E_Commerce", 1, 1);
            E_Commerce = taskType2;
            TaskType taskType3 = new TaskType("Accompany", 2, 2);
            Accompany = taskType3;
            TaskType taskType4 = new TaskType("Local_Service", 3, 3);
            Local_Service = taskType4;
            TaskType taskType5 = new TaskType("TopicInteract", 4, 4);
            TopicInteract = taskType5;
            TaskType taskType6 = new TaskType("ScriptInteract", 5, 5);
            ScriptInteract = taskType6;
            TaskType[] taskTypeArr = {taskType, taskType2, taskType3, taskType4, taskType5, taskType6};
            $VALUES = taskTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(taskTypeArr);
            Companion = new C2277981DzF();
        }

        public static TaskType valueOf(String str) {
            return (TaskType) Enum.valueOf(TaskType.class, str);
        }

        public TaskType(String str, int i, int i2) {
            this.type = i2;
        }
    }

    public static final class TextData implements Serializable {

        @SerializedName("audio_url")
        public String audioUrl;

        @SerializedName("text")
        public String word;

        @SerializedName("word_alignment")
        public List<WordTimestamp> wordAlignment;

        public final String getAudioUrl() {
            return this.audioUrl;
        }

        public final String getWord() {
            return this.word;
        }

        public final List<WordTimestamp> getWordAlignment() {
            return this.wordAlignment;
        }

        public final void setAudioUrl(String str) {
            this.audioUrl = str;
        }

        public final void setWord(String str) {
            this.word = str;
        }

        public final void setWordAlignment(List<WordTimestamp> list) {
            this.wordAlignment = list;
        }
    }

    public static final class VideoItem implements Serializable {

        @SerializedName("item_id")
        public String itemId;

        @SerializedName("item_title")
        public String itemTitle;

        @SerializedName("height")
        public int videoHeight;

        @SerializedName("video_url")
        public String videoUrl;

        @SerializedName("width")
        public int videoWidth;

        public final String getItemId() {
            return this.itemId;
        }

        public final String getItemTitle() {
            return this.itemTitle;
        }

        public final int getVideoHeight() {
            return this.videoHeight;
        }

        public final String getVideoUrl() {
            return this.videoUrl;
        }

        public final int getVideoWidth() {
            return this.videoWidth;
        }

        public final void setItemId(String str) {
            this.itemId = str;
        }

        public final void setItemTitle(String str) {
            this.itemTitle = str;
        }

        public final void setVideoHeight(int i) {
            this.videoHeight = i;
        }

        public final void setVideoUrl(String str) {
            this.videoUrl = str;
        }

        public final void setVideoWidth(int i) {
            this.videoWidth = i;
        }
    }

    public static final class WordTimestamp implements Serializable {

        @SerializedName("end_time")
        public double end;

        @SerializedName("start_time")
        public double start;

        @SerializedName("word")
        public String word;

        public final double getEnd() {
            return this.end;
        }

        public final double getStart() {
            return this.start;
        }

        public final String getWord() {
            return this.word;
        }

        public final void setEnd(double d) {
            this.end = d;
        }

        public final void setStart(double d) {
            this.start = d;
        }

        public final void setWord(String str) {
            this.word = str;
        }
    }

    public final long getAvatarUid() {
        return this.avatarUid;
    }

    public final Map<String, String> getExtra() {
        return this.extra;
    }

    public final FollowRelation getFollowRelation() {
        return this.followRelation;
    }

    public final C2277581Dyb getInteractPlayData() {
        return this.interactPlayData;
    }

    public final TextData getOpeningChat() {
        return this.openingChat;
    }

    public final List<FormatLiveRoom.TimelineEvent> getPlayTimeLine() {
        return this.playTimeLine;
    }

    public final int getPlayType() {
        return this.playType;
    }

    public final Product getProduct() {
        return this.product;
    }

    public final int getTaskType() {
        return this.taskType;
    }

    public final VideoItem getVideoItem() {
        return this.videoItem;
    }

    public final void setExtra(Map<String, String> map) {
        this.extra = map;
    }

    public final void setInteractPlayData(C2277581Dyb c2277581Dyb) {
        this.interactPlayData = c2277581Dyb;
    }

    public final void setPlayTimeLine(List<FormatLiveRoom.TimelineEvent> list) {
        this.playTimeLine = list;
    }

    public final void setVideoItem(VideoItem videoItem) {
        this.videoItem = videoItem;
    }
}
