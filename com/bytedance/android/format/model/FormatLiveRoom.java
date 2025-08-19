package com.bytedance.android.format.model;

import com.bytedance.android.live.base.model.ImageModel;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.List;
import java.util.Map;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes46.dex */
public final class FormatLiveRoom implements Serializable {

    @SerializedName("avatar_info")
    public AvatarInfo avatarInfo;

    @SerializedName("character_info")
    public CharacterInfo characterInfo;

    @SerializedName("custom_config")
    public CustomConfig customConfig;

    @SerializedName("enter_tip")
    public String enterTip;

    @SerializedName("enter_tip_links")
    public List<Object> enterTipLinks;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final Map<String, String> extra;

    @SerializedName("play_timeline")
    public List<TimelineEvent> playTimeLine;

    @SerializedName("play_type")
    public final int playType;

    @SerializedName("room_id")
    public String roomId;

    @SerializedName("rtc_info")
    public RtcInfo rtcInfo;

    @SerializedName("slice_item_info")
    public SliceItemInfo sliceItemInfo;

    @SerializedName("task_type")
    public int taskType;

    @SerializedName("user_data")
    public final UserData userData;

    public static final class AvatarInfo implements Serializable {

        @SerializedName("avatar_large")
        public final ImageModel avatarLarge;

        @SerializedName("avatar_medium")
        public final ImageModel avatarMedium;

        @SerializedName("avatar_thumb")
        public final ImageModel avatarThumb;

        @SerializedName("uid")
        public final long avatarUid;

        @SerializedName("format_id")
        public final long formatId;

        @SerializedName("is_format_opened")
        public final boolean isFormatOpened;

        @SerializedName("nick_name")
        public final String nickName;

        public final ImageModel getAvatarLarge() {
            return this.avatarLarge;
        }

        public final ImageModel getAvatarMedium() {
            return this.avatarMedium;
        }

        public final ImageModel getAvatarThumb() {
            return this.avatarThumb;
        }

        public final long getAvatarUid() {
            return this.avatarUid;
        }

        public final long getFormatId() {
            return this.formatId;
        }

        public final String getNickName() {
            return this.nickName;
        }

        public final boolean isFormatOpened() {
            return this.isFormatOpened;
        }
    }

    public static final class CharacterInfo implements Serializable {

        @SerializedName("action_id")
        public String actionId;

        @SerializedName("enable_hot_load")
        public boolean enableHotLoad;

        @SerializedName(MiPushMessage.KEY_EXTRA)
        public Map<String, String> extra;

        @SerializedName("game_channel")
        public String gameChannel;

        @SerializedName("game_id")
        public String gameId;

        @SerializedName("role_asset_id")
        public String roleAssetId;

        @SerializedName("scene_asset_id")
        public String sceneAssetId;

        public final String getActionId() {
            return this.actionId;
        }

        public final boolean getEnableHotLoad() {
            return this.enableHotLoad;
        }

        public final Map<String, String> getExtra() {
            return this.extra;
        }

        public final String getGameChannel() {
            return this.gameChannel;
        }

        public final String getGameId() {
            return this.gameId;
        }

        public final String getRoleAssetId() {
            return this.roleAssetId;
        }

        public final String getSceneAssetId() {
            return this.sceneAssetId;
        }

        public final void setActionId(String str) {
            this.actionId = str;
        }

        public final void setEnableHotLoad(boolean z) {
            this.enableHotLoad = z;
        }

        public final void setExtra(Map<String, String> map) {
            this.extra = map;
        }

        public final void setGameChannel(String str) {
            this.gameChannel = str;
        }

        public final void setGameId(String str) {
            this.gameId = str;
        }

        public final void setRoleAssetId(String str) {
            this.roleAssetId = str;
        }

        public final void setSceneAssetId(String str) {
            this.sceneAssetId = str;
        }
    }

    public static final class CustomConfig implements Serializable {

        @SerializedName("enable_bgm")
        public boolean enableBgm;

        @SerializedName("enable_message_container_expand")
        public boolean enableMessageExpand;

        public final boolean getEnableBgm() {
            return this.enableBgm;
        }

        public final boolean getEnableMessageExpand() {
            return this.enableMessageExpand;
        }

        public final void setEnableBgm(boolean z) {
            this.enableBgm = z;
        }

        public final void setEnableMessageExpand(boolean z) {
            this.enableMessageExpand = z;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class PlayType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ PlayType[] $VALUES;
        public static final PlayType Unknown;
        public static final PlayType V1;
        public static final PlayType V2;
        public static final PlayType V3;
        public final int type;

        public static EnumEntries<PlayType> getEntries() {
            return $ENTRIES;
        }

        public final int getType() {
            return this.type;
        }

        public static PlayType[] values() {
            return (PlayType[]) $VALUES.clone();
        }

        static {
            PlayType playType = new PlayType("Unknown", 0, 0);
            Unknown = playType;
            PlayType playType2 = new PlayType("V1", 1, 1);
            V1 = playType2;
            PlayType playType3 = new PlayType("V2", 2, 2);
            V2 = playType3;
            PlayType playType4 = new PlayType("V3", 3, 3);
            V3 = playType4;
            PlayType[] playTypeArr = {playType, playType2, playType3, playType4};
            $VALUES = playTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(playTypeArr);
        }

        public static PlayType valueOf(String str) {
            return (PlayType) Enum.valueOf(PlayType.class, str);
        }

        public PlayType(String str, int i, int i2) {
            this.type = i2;
        }
    }

    public static final class RtcInfo implements Serializable {

        @SerializedName(Constants.APP_ID)
        public String appId;

        @SerializedName("client_uid")
        public String clinetUid;

        @SerializedName("extra_config")
        public Map<String, String> extraConfig;

        @SerializedName("extra_info")
        public String extraInfo;

        @SerializedName("ping_interval_ms")
        public Long pingIntervalMs;

        @SerializedName("room_id")
        public String roomId;

        @SerializedName("server_uid")
        public String serverUid;

        @SerializedName("token")
        public String token;

        @SerializedName("video_token")
        public String videoToken;

        @SerializedName("video_uid")
        public String videoUid;

        public final String getAppId() {
            return this.appId;
        }

        public final String getClinetUid() {
            return this.clinetUid;
        }

        public final Map<String, String> getExtraConfig() {
            return this.extraConfig;
        }

        public final String getExtraInfo() {
            return this.extraInfo;
        }

        public final Long getPingIntervalMs() {
            return this.pingIntervalMs;
        }

        public final String getRoomId() {
            return this.roomId;
        }

        public final String getServerUid() {
            return this.serverUid;
        }

        public final String getToken() {
            return this.token;
        }

        public final String getVideoToken() {
            return this.videoToken;
        }

        public final String getVideoUid() {
            return this.videoUid;
        }

        public final void setAppId(String str) {
            this.appId = str;
        }

        public final void setClinetUid(String str) {
            this.clinetUid = str;
        }

        public final void setExtraConfig(Map<String, String> map) {
            this.extraConfig = map;
        }

        public final void setExtraInfo(String str) {
            this.extraInfo = str;
        }

        public final void setPingIntervalMs(Long l) {
            this.pingIntervalMs = l;
        }

        public final void setRoomId(String str) {
            this.roomId = str;
        }

        public final void setServerUid(String str) {
            this.serverUid = str;
        }

        public final void setToken(String str) {
            this.token = str;
        }

        public final void setVideoToken(String str) {
            this.videoToken = str;
        }

        public final void setVideoUid(String str) {
            this.videoUid = str;
        }
    }

    public static final class SliceItemInfo implements Serializable {

        @SerializedName("is_scheduled")
        public boolean isScheduled;

        @SerializedName("product_id")
        public long productId;

        @SerializedName("rec_index")
        public long recIndex;

        @SerializedName("aweme_item_id")
        public long sliceItemId;

        @SerializedName("start_time_ms")
        public long startTime;

        @SerializedName("task_type")
        public int taskType;

        @SerializedName("resource_id")
        public String resourceId = "";

        @SerializedName("inner_request_id")
        public String innerRequestId = "";

        @SerializedName("slice_name")
        public String sliceName = "";

        public final String getInnerRequestId() {
            return this.innerRequestId;
        }

        public final long getProductId() {
            return this.productId;
        }

        public final long getRecIndex() {
            return this.recIndex;
        }

        public final String getResourceId() {
            return this.resourceId;
        }

        public final long getSliceItemId() {
            return this.sliceItemId;
        }

        public final String getSliceName() {
            return this.sliceName;
        }

        public final long getStartTime() {
            return this.startTime;
        }

        public final int getTaskType() {
            return this.taskType;
        }

        public final boolean isScheduled() {
            return this.isScheduled;
        }

        public final void setInnerRequestId(String str) {
            this.innerRequestId = str;
        }

        public final void setProductId(long j) {
            this.productId = j;
        }

        public final void setRecIndex(long j) {
            this.recIndex = j;
        }

        public final void setResourceId(String str) {
            this.resourceId = str;
        }

        public final void setScheduled(boolean z) {
            this.isScheduled = z;
        }

        public final void setSliceItemId(long j) {
            this.sliceItemId = j;
        }

        public final void setSliceName(String str) {
            this.sliceName = str;
        }

        public final void setStartTime(long j) {
            this.startTime = j;
        }

        public final void setTaskType(int i) {
            this.taskType = i;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes42.dex */
    public static final class TimeLineEventType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ TimeLineEventType[] $VALUES;
        public static final TimeLineEventType Slice;
        public static final TimeLineEventType SpeakEnd;
        public final int type;

        public static EnumEntries<TimeLineEventType> getEntries() {
            return $ENTRIES;
        }

        public final int getType() {
            return this.type;
        }

        public static TimeLineEventType[] values() {
            return (TimeLineEventType[]) $VALUES.clone();
        }

        static {
            TimeLineEventType timeLineEventType = new TimeLineEventType("SpeakEnd", 0, 0);
            SpeakEnd = timeLineEventType;
            TimeLineEventType timeLineEventType2 = new TimeLineEventType("Slice", 1, 1);
            Slice = timeLineEventType2;
            TimeLineEventType[] timeLineEventTypeArr = {timeLineEventType, timeLineEventType2};
            $VALUES = timeLineEventTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(timeLineEventTypeArr);
        }

        public static TimeLineEventType valueOf(String str) {
            return (TimeLineEventType) Enum.valueOf(TimeLineEventType.class, str);
        }

        public TimeLineEventType(String str, int i, int i2) {
            this.type = i2;
        }
    }

    public static final class TimelineEvent implements Serializable {

        @SerializedName("event_type")
        public int eventType;

        @SerializedName("start_timestamp_ms")
        public long startTimestamp;

        @SerializedName("text")
        public String text;

        @SerializedName("timestamp_ms")
        public long timeStamp;

        public final int getEventType() {
            return this.eventType;
        }

        public final long getStartTimestamp() {
            return this.startTimestamp;
        }

        public final String getText() {
            return this.text;
        }

        public final long getTimeStamp() {
            return this.timeStamp;
        }

        public final void setEventType(int i) {
            this.eventType = i;
        }

        public final void setStartTimestamp(long j) {
            this.startTimestamp = j;
        }

        public final void setText(String str) {
            this.text = str;
        }

        public final void setTimeStamp(long j) {
            this.timeStamp = j;
        }
    }

    public static final class UserData implements Serializable {

        @SerializedName("online_cnt")
        public long onlineNum;

        public final long getOnlineNum() {
            return this.onlineNum;
        }

        public final void setOnlineNum(long j) {
            this.onlineNum = j;
        }
    }

    public final AvatarInfo getAvatarInfo() {
        return this.avatarInfo;
    }

    public final CharacterInfo getCharacterInfo() {
        return this.characterInfo;
    }

    public final CustomConfig getCustomConfig() {
        return this.customConfig;
    }

    public final String getEnterTip() {
        return this.enterTip;
    }

    public final List<Object> getEnterTipLinks() {
        return this.enterTipLinks;
    }

    public final Map<String, String> getExtra() {
        return this.extra;
    }

    public final List<TimelineEvent> getPlayTimeLine() {
        return this.playTimeLine;
    }

    public final int getPlayType() {
        return this.playType;
    }

    public final String getRoomId() {
        return this.roomId;
    }

    public final RtcInfo getRtcInfo() {
        return this.rtcInfo;
    }

    public final SliceItemInfo getSliceItemInfo() {
        return this.sliceItemInfo;
    }

    public final int getTaskType() {
        return this.taskType;
    }

    public final UserData getUserData() {
        return this.userData;
    }

    public final boolean hasVoice() {
        String str;
        Map<String, String> map = this.extra;
        if (map == null || (str = map.get("voice_id")) == null || str.length() <= 0) {
            return false;
        }
        return true;
    }

    public final void setAvatarInfo(AvatarInfo avatarInfo) {
        this.avatarInfo = avatarInfo;
    }

    public final void setCharacterInfo(CharacterInfo characterInfo) {
        this.characterInfo = characterInfo;
    }

    public final void setCustomConfig(CustomConfig customConfig) {
        this.customConfig = customConfig;
    }

    public final void setEnterTip(String str) {
        this.enterTip = str;
    }

    public final void setEnterTipLinks(List<Object> list) {
        this.enterTipLinks = list;
    }

    public final void setPlayTimeLine(List<TimelineEvent> list) {
        this.playTimeLine = list;
    }

    public final void setRoomId(String str) {
        this.roomId = str;
    }

    public final void setRtcInfo(RtcInfo rtcInfo) {
        this.rtcInfo = rtcInfo;
    }

    public final void setSliceItemInfo(SliceItemInfo sliceItemInfo) {
        this.sliceItemInfo = sliceItemInfo;
    }

    public final void setTaskType(int i) {
        this.taskType = i;
    }
}
